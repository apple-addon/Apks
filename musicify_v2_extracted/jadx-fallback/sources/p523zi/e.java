package p523zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p523zi.e f87547a = null;

    static {
            zi.e r0 = new zi.e
            r0.<init>()
            p523zi.e.f87547a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.String r2 = "entry"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.Object r2 = r3.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r3.getValue()
            boolean r0 = r3 instanceof boolean[]
            java.lang.String r1 = "toString(...)"
            if (r0 == 0) goto L22
            boolean[] r3 = (boolean[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L22:
            boolean r0 = r3 instanceof char[]
            if (r0 == 0) goto L30
            char[] r3 = (char[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L30:
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L3e
            byte[] r3 = (byte[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L3e:
            boolean r0 = r3 instanceof short[]
            if (r0 == 0) goto L4c
            short[] r3 = (short[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L4c:
            boolean r0 = r3 instanceof int[]
            if (r0 == 0) goto L5a
            int[] r3 = (int[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L5a:
            boolean r0 = r3 instanceof float[]
            if (r0 == 0) goto L68
            float[] r3 = (float[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L68:
            boolean r0 = r3 instanceof long[]
            if (r0 == 0) goto L76
            long[] r3 = (long[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L76:
            boolean r0 = r3 instanceof double[]
            if (r0 == 0) goto L84
            double[] r3 = (double[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L84:
            boolean r0 = r3 instanceof java.lang.Object[]
            if (r0 == 0) goto L92
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L96
        L92:
            java.lang.String r3 = r3.toString()
        L96:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            r2 = 61
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
