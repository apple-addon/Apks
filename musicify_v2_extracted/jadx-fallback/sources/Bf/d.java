package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static final boolean a(android.os.Bundle r6, android.os.Bundle r7) {
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            int r1 = r6.size()
            int r2 = r7.size()
            r3 = 0
            if (r1 == r2) goto L10
            return r3
        L10:
            java.util.Set r1 = r6.keySet()
            java.util.Iterator r1 = r1.iterator()
        L18:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lff
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r6.get(r2)
            java.lang.Object r2 = r7.get(r2)
            if (r4 == r2) goto L18
            boolean r5 = kotlin.jvm.internal.l.c(r4, r2)
            if (r5 != 0) goto L18
            if (r4 == 0) goto Lfe
            if (r2 != 0) goto L3a
            goto Lfe
        L3a:
            boolean r5 = r4 instanceof android.os.Bundle
            if (r5 == 0) goto L4d
            boolean r5 = r2 instanceof android.os.Bundle
            if (r5 == 0) goto L4d
            android.os.Bundle r4 = (android.os.Bundle) r4
            android.os.Bundle r2 = (android.os.Bundle) r2
            boolean r2 = a(r4, r2)
            if (r2 != 0) goto L18
            return r3
        L4d:
            boolean r5 = r4 instanceof java.lang.Object[]
            if (r5 == 0) goto L60
            boolean r5 = r2 instanceof java.lang.Object[]
            if (r5 == 0) goto L60
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            boolean r2 = p242la.C5335f0.e(r4, r2)
            if (r2 != 0) goto L18
            return r3
        L60:
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L73
            boolean r5 = r2 instanceof byte[]
            if (r5 == 0) goto L73
            byte[] r4 = (byte[]) r4
            byte[] r2 = (byte[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        L73:
            boolean r5 = r4 instanceof short[]
            if (r5 == 0) goto L86
            boolean r5 = r2 instanceof short[]
            if (r5 == 0) goto L86
            short[] r4 = (short[]) r4
            short[] r2 = (short[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        L86:
            boolean r5 = r4 instanceof int[]
            if (r5 == 0) goto L99
            boolean r5 = r2 instanceof int[]
            if (r5 == 0) goto L99
            int[] r4 = (int[]) r4
            int[] r2 = (int[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        L99:
            boolean r5 = r4 instanceof long[]
            if (r5 == 0) goto Lac
            boolean r5 = r2 instanceof long[]
            if (r5 == 0) goto Lac
            long[] r4 = (long[]) r4
            long[] r2 = (long[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        Lac:
            boolean r5 = r4 instanceof float[]
            if (r5 == 0) goto Lbf
            boolean r5 = r2 instanceof float[]
            if (r5 == 0) goto Lbf
            float[] r4 = (float[]) r4
            float[] r2 = (float[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        Lbf:
            boolean r5 = r4 instanceof double[]
            if (r5 == 0) goto Ld2
            boolean r5 = r2 instanceof double[]
            if (r5 == 0) goto Ld2
            double[] r4 = (double[]) r4
            double[] r2 = (double[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        Ld2:
            boolean r5 = r4 instanceof char[]
            if (r5 == 0) goto Le5
            boolean r5 = r2 instanceof char[]
            if (r5 == 0) goto Le5
            char[] r4 = (char[]) r4
            char[] r2 = (char[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        Le5:
            boolean r5 = r4 instanceof boolean[]
            if (r5 == 0) goto Lf8
            boolean r5 = r2 instanceof boolean[]
            if (r5 == 0) goto Lf8
            boolean[] r4 = (boolean[]) r4
            boolean[] r2 = (boolean[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L18
            return r3
        Lf8:
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L18
        Lfe:
            return r3
        Lff:
            return r0
    }

    public static final int b(android.os.Bundle r4) {
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
            r1 = 1
        L9:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L95
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r4.get(r2)
            boolean r3 = r2 instanceof android.os.Bundle
            if (r3 == 0) goto L25
            android.os.Bundle r2 = (android.os.Bundle) r2
            int r2 = b(r2)
            goto L90
        L25:
            boolean r3 = r2 instanceof java.lang.Object[]
            if (r3 == 0) goto L30
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r2 = java.util.Arrays.deepHashCode(r2)
            goto L90
        L30:
            boolean r3 = r2 instanceof byte[]
            if (r3 == 0) goto L3b
            byte[] r2 = (byte[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L3b:
            boolean r3 = r2 instanceof short[]
            if (r3 == 0) goto L46
            short[] r2 = (short[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L46:
            boolean r3 = r2 instanceof int[]
            if (r3 == 0) goto L51
            int[] r2 = (int[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L51:
            boolean r3 = r2 instanceof long[]
            if (r3 == 0) goto L5c
            long[] r2 = (long[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L5c:
            boolean r3 = r2 instanceof float[]
            if (r3 == 0) goto L67
            float[] r2 = (float[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L67:
            boolean r3 = r2 instanceof double[]
            if (r3 == 0) goto L72
            double[] r2 = (double[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L72:
            boolean r3 = r2 instanceof char[]
            if (r3 == 0) goto L7d
            char[] r2 = (char[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L7d:
            boolean r3 = r2 instanceof boolean[]
            if (r3 == 0) goto L88
            boolean[] r2 = (boolean[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L90
        L88:
            if (r2 == 0) goto L8f
            int r2 = r2.hashCode()
            goto L90
        L8f:
            r2 = 0
        L90:
            int r1 = r1 * 31
            int r1 = r1 + r2
            goto L9
        L95:
            return r1
    }

    public static final p065cj.e d(p348qj.C6250m r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            cj.e r1 = p065cj.e.f37353g
            return r1
    }

    public void c(Bf.m r1, float r2, float r3) {
            r0 = this;
            r0 = 0
            throw r0
    }
}
