package p523zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map f87539a;

    public b(java.util.Map r1) {
            r0 = this;
            r0.<init>()
            r0.f87539a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.util.Map r4 = r4.f87539a
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L94
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            boolean r3 = r1 instanceof boolean[]
            if (r3 == 0) goto L2e
            boolean[] r1 = (boolean[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L2e:
            boolean r3 = r1 instanceof char[]
            if (r3 == 0) goto L39
            char[] r1 = (char[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L39:
            boolean r3 = r1 instanceof byte[]
            if (r3 == 0) goto L44
            byte[] r1 = (byte[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L44:
            boolean r3 = r1 instanceof short[]
            if (r3 == 0) goto L4f
            short[] r1 = (short[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L4f:
            boolean r3 = r1 instanceof int[]
            if (r3 == 0) goto L5a
            int[] r1 = (int[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L5a:
            boolean r3 = r1 instanceof float[]
            if (r3 == 0) goto L65
            float[] r1 = (float[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L65:
            boolean r3 = r1 instanceof long[]
            if (r3 == 0) goto L70
            long[] r1 = (long[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L70:
            boolean r3 = r1 instanceof double[]
            if (r3 == 0) goto L7b
            double[] r1 = (double[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L7b:
            boolean r3 = r1 instanceof java.lang.Object[]
            if (r3 == 0) goto L86
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L8a
        L86:
            int r1 = r1.hashCode()
        L8a:
            int r2 = r2.hashCode()
            int r2 = r2 * 127
            r1 = r1 ^ r2
            int r0 = r0 + r1
            goto Ld
        L94:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            return r4
    }
}
