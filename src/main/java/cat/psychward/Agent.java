package cat.psychward;

import cat.psychward.goober.Utility;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

public class Agent {

    private final Logger logger = LogManager.getLogger("meow");

    public void onAgentLoad() {
        System.out.println("hello from da java hack");
        System.out.println("ermmmm meow??");
        logger.info("we meowing good tonight");

        Utility.onClassLoad((name, bytes) -> {
            if (name.equals("net/minecraft/client/Minecraft")) {
                final ClassReader cr = new ClassReader(bytes);

                final ClassNode cn = new ClassNode();
                cr.accept(cn, 0);

                for (MethodNode mn : cn.methods) {
                    System.out.println(mn.name + mn.desc);
                    //if (mn.name.equals("s") && mn.desc.equals("()V")) {
                    if (mn.name.equals("func_71407_l") && mn.desc.equals("()V")) {

                        final InsnList list = new InsnList();
                        list.add(new FieldInsnNode(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;"));
                        list.add(new LdcInsnNode("hello from da java hack"));
                        list.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println", "(Ljava/lang/String;)V", false));

                        mn.instructions.insertBefore(mn.instructions.getFirst(), list);

                        System.out.println("retransformed!");
                    }
                }

                final ClassWriter cw = new ClassWriter(0);
                cn.accept(cw);

                return cw.toByteArray();
            }
            return null;
        });
        //System.out.println(Utility.retransformClass("ave"));
        System.out.println(Utility.retransformClass("net.minecraft.client.Minecraft"));
    }

    /*public static int randomInt() {
        long seed = System.currentTimeMillis();
        seed = (0x41C64E6D * seed + 0x3039) & 0xFFFFFFFFL;
        return (int)((seed >> 16) & 0x7FFF);
    }

    public static int randomInt(final int min, final int max) {
        return min + randomInt() % (max - min + 1);
    }*/

}