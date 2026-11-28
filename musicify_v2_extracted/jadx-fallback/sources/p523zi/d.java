package p523zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements java.lang.reflect.InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class f87542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map f87543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f87544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f87545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List f87546e;

    public d(java.lang.Class r1, java.util.Map r2, p020ai.t r3, p020ai.t r4, java.util.List r5) {
            r0 = this;
            r0.<init>()
            r0.f87542a = r1
            r0.f87543b = r2
            r0.f87544c = r3
            r0.f87545d = r4
            r0.f87546e = r5
            return
    }

    @Override // java.lang.reflect.InvocationHandler
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.reflect.Method r7, java.lang.Object[] r8) {
            r5 = this;
            java.lang.String r6 = r7.getName()
            java.lang.Class r0 = r5.f87542a
            if (r6 == 0) goto L52
            int r1 = r6.hashCode()
            r2 = -1776922004(0xffffffff9616526c, float:-1.2142911E-25)
            if (r1 == r2) goto L40
            r2 = 147696667(0x8cdac1b, float:1.23784505E-33)
            if (r1 == r2) goto L26
            r2 = 1444986633(0x5620bf09, float:4.4185588E13)
            if (r1 == r2) goto L1c
            goto L52
        L1c:
            java.lang.String r1 = "annotationType"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L25
            goto L52
        L25:
            return r0
        L26:
            java.lang.String r1 = "hashCode"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L2f
            goto L52
        L2f:
            ai.t r5 = r5.f87545d
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            return r5
        L40:
            java.lang.String r1 = "toString"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L49
            goto L52
        L49:
            ai.t r5 = r5.f87544c
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            return r5
        L52:
            java.lang.String r1 = "equals"
            boolean r1 = kotlin.jvm.internal.l.c(r6, r1)
            java.util.Map r2 = r5.f87543b
            r3 = 0
            if (r1 == 0) goto L167
            if (r8 == 0) goto L167
            int r1 = r8.length
            r4 = 1
            if (r1 != r4) goto L167
            java.lang.Object r6 = p042bi.n.f0(r8)
            boolean r7 = r6 instanceof java.lang.annotation.Annotation
            r8 = 0
            if (r7 == 0) goto L70
            r7 = r6
            java.lang.annotation.Annotation r7 = (java.lang.annotation.Annotation) r7
            goto L71
        L70:
            r7 = r8
        L71:
            if (r7 == 0) goto L7b
            vi.d r7 = p287ni.a.f(r7)
            java.lang.Class r8 = p287ni.a.h(r7)
        L7b:
            boolean r7 = kotlin.jvm.internal.l.c(r8, r0)
            if (r7 == 0) goto L162
            java.util.List r5 = r5.f87546e
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r7 = r5 instanceof java.util.Collection
            if (r7 == 0) goto L95
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L95
        L92:
            r5 = r4
            goto L15f
        L95:
            java.util.Iterator r5 = r5.iterator()
        L99:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L92
            java.lang.Object r7 = r5.next()
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            java.lang.String r8 = r7.getName()
            java.lang.Object r8 = r2.get(r8)
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.Object r7 = r7.invoke(r6, r0)
            boolean r0 = r8 instanceof boolean[]
            if (r0 == 0) goto Lc6
            boolean[] r8 = (boolean[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.BooleanArray"
            kotlin.jvm.internal.l.e(r7, r0)
            boolean[] r7 = (boolean[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        Lc6:
            boolean r0 = r8 instanceof char[]
            if (r0 == 0) goto Ld9
            char[] r8 = (char[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.CharArray"
            kotlin.jvm.internal.l.e(r7, r0)
            char[] r7 = (char[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        Ld9:
            boolean r0 = r8 instanceof byte[]
            if (r0 == 0) goto Lec
            byte[] r8 = (byte[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.ByteArray"
            kotlin.jvm.internal.l.e(r7, r0)
            byte[] r7 = (byte[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        Lec:
            boolean r0 = r8 instanceof short[]
            if (r0 == 0) goto Lfe
            short[] r8 = (short[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.ShortArray"
            kotlin.jvm.internal.l.e(r7, r0)
            short[] r7 = (short[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        Lfe:
            boolean r0 = r8 instanceof int[]
            if (r0 == 0) goto L110
            int[] r8 = (int[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.IntArray"
            kotlin.jvm.internal.l.e(r7, r0)
            int[] r7 = (int[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        L110:
            boolean r0 = r8 instanceof float[]
            if (r0 == 0) goto L122
            float[] r8 = (float[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.FloatArray"
            kotlin.jvm.internal.l.e(r7, r0)
            float[] r7 = (float[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        L122:
            boolean r0 = r8 instanceof long[]
            if (r0 == 0) goto L134
            long[] r8 = (long[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.LongArray"
            kotlin.jvm.internal.l.e(r7, r0)
            long[] r7 = (long[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        L134:
            boolean r0 = r8 instanceof double[]
            if (r0 == 0) goto L146
            double[] r8 = (double[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.DoubleArray"
            kotlin.jvm.internal.l.e(r7, r0)
            double[] r7 = (double[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        L146:
            boolean r0 = r8 instanceof java.lang.Object[]
            if (r0 == 0) goto L158
            java.lang.Object[] r8 = (java.lang.Object[]) r8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<*>"
            kotlin.jvm.internal.l.e(r7, r0)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            boolean r7 = java.util.Arrays.equals(r8, r7)
            goto L15c
        L158:
            boolean r7 = kotlin.jvm.internal.l.c(r8, r7)
        L15c:
            if (r7 != 0) goto L99
            r5 = r3
        L15f:
            if (r5 == 0) goto L162
            r3 = r4
        L162:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L167:
            boolean r5 = r2.containsKey(r6)
            if (r5 == 0) goto L172
            java.lang.Object r5 = r2.get(r6)
            return r5
        L172:
            yi.h0 r5 = new yi.h0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Method is not supported: "
            r6.<init>(r0)
            r6.append(r7)
            java.lang.String r7 = " (args: "
            r6.append(r7)
            if (r8 != 0) goto L187
            java.lang.Object[] r8 = new java.lang.Object[r3]
        L187:
            java.util.List r7 = p042bi.n.m0(r8)
            r6.append(r7)
            r7 = 41
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }
}
