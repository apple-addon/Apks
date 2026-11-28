package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p190ij.h f59906a = null;

    static {
            ij.h r0 = new ij.h
            r0.<init>()
            p190ij.h.f59906a = r0
            return
    }

    public final p190ij.C5079b a(java.util.List r4, Hi.N r5, Bi.p r6) {
            r3 = this;
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = p042bi.v.M0(r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r4.next()
            r2 = 0
            ij.g r1 = r3.b(r2, r1)
            if (r1 == 0) goto L11
            r0.add(r1)
            goto L11
        L26:
            if (r5 == 0) goto L34
            ij.y r3 = new ij.y
            Bi.m r4 = r5.f6405d
            uj.H r4 = r4.r(r6)
            r3.<init>(r0, r4)
            return r3
        L34:
            ij.b r3 = new ij.b
            Aj.B r4 = new Aj.B
            r5 = 1
            r4.<init>(r6, r5)
            r3.<init>(r0, r4)
            return r3
    }

    public final p190ij.g b(Hi.N r7, java.lang.Object r8) {
            r6 = this;
            boolean r0 = r8 instanceof java.lang.Byte
            if (r0 == 0) goto L10
            ij.d r6 = new ij.d
            java.lang.Number r8 = (java.lang.Number) r8
            byte r7 = r8.byteValue()
            r6.<init>(r7)
            return r6
        L10:
            boolean r0 = r8 instanceof java.lang.Short
            if (r0 == 0) goto L20
            ij.w r6 = new ij.w
            java.lang.Number r8 = (java.lang.Number) r8
            short r7 = r8.shortValue()
            r6.<init>(r7)
            return r6
        L20:
            boolean r0 = r8 instanceof java.lang.Integer
            if (r0 == 0) goto L30
            ij.m r6 = new ij.m
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r6.<init>(r7)
            return r6
        L30:
            boolean r0 = r8 instanceof java.lang.Long
            if (r0 == 0) goto L40
            ij.u r6 = new ij.u
            java.lang.Number r8 = (java.lang.Number) r8
            long r7 = r8.longValue()
            r6.<init>(r7)
            return r6
        L40:
            boolean r0 = r8 instanceof java.lang.Character
            if (r0 == 0) goto L4f
            ij.e r6 = new ij.e
            java.lang.Character r8 = (java.lang.Character) r8
            r8.getClass()
            r6.<init>(r8)
            return r6
        L4f:
            boolean r0 = r8 instanceof java.lang.Float
            if (r0 == 0) goto L5f
            ij.l r6 = new ij.l
            java.lang.Number r8 = (java.lang.Number) r8
            float r7 = r8.floatValue()
            r6.<init>(r7)
            return r6
        L5f:
            boolean r0 = r8 instanceof java.lang.Double
            if (r0 == 0) goto L6f
            ij.i r6 = new ij.i
            java.lang.Number r8 = (java.lang.Number) r8
            double r7 = r8.doubleValue()
            r6.<init>(r7)
            return r6
        L6f:
            boolean r0 = r8 instanceof java.lang.Boolean
            if (r0 == 0) goto L7e
            ij.c r6 = new ij.c
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.getClass()
            r6.<init>(r8)
            return r6
        L7e:
            boolean r0 = r8 instanceof java.lang.String
            if (r0 == 0) goto L8f
            ij.x r6 = new ij.x
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r7 = "value"
            kotlin.jvm.internal.l.g(r8, r7)
            r6.<init>(r8)
            return r6
        L8f:
            boolean r0 = r8 instanceof byte[]
            if (r0 == 0) goto La0
            byte[] r8 = (byte[]) r8
            java.util.List r8 = p042bi.n.i0(r8)
            Bi.p r0 = Bi.p.BYTE
            ij.b r6 = r6.a(r8, r7, r0)
            return r6
        La0:
            boolean r0 = r8 instanceof short[]
            bi.x r1 = p042bi.x.f36258a
            r2 = 1
            r3 = 0
            java.lang.String r4 = "<this>"
            if (r0 == 0) goto Lda
            short[] r8 = (short[]) r8
            kotlin.jvm.internal.l.g(r8, r4)
            int r0 = r8.length
            if (r0 == 0) goto Ld3
            if (r0 == r2) goto Lc9
            java.util.ArrayList r1 = new java.util.ArrayList
            int r0 = r8.length
            r1.<init>(r0)
            int r0 = r8.length
        Lbb:
            if (r3 >= r0) goto Ld3
            short r2 = r8[r3]
            java.lang.Short r2 = java.lang.Short.valueOf(r2)
            r1.add(r2)
            int r3 = r3 + 1
            goto Lbb
        Lc9:
            short r8 = r8[r3]
            java.lang.Short r8 = java.lang.Short.valueOf(r8)
            java.util.List r1 = Bd.c.l(r8)
        Ld3:
            Bi.p r8 = Bi.p.SHORT
            ij.b r6 = r6.a(r1, r7, r8)
            return r6
        Lda:
            boolean r0 = r8 instanceof int[]
            if (r0 == 0) goto Leb
            int[] r8 = (int[]) r8
            java.util.List r8 = p042bi.n.k0(r8)
            Bi.p r0 = Bi.p.INT
            ij.b r6 = r6.a(r8, r7, r0)
            return r6
        Leb:
            boolean r0 = r8 instanceof long[]
            if (r0 == 0) goto Lfc
            long[] r8 = (long[]) r8
            java.util.List r8 = p042bi.n.l0(r8)
            Bi.p r0 = Bi.p.LONG
            ij.b r6 = r6.a(r8, r7, r0)
            return r6
        Lfc:
            boolean r0 = r8 instanceof char[]
            if (r0 == 0) goto L130
            char[] r8 = (char[]) r8
            kotlin.jvm.internal.l.g(r8, r4)
            int r0 = r8.length
            if (r0 == 0) goto L129
            if (r0 == r2) goto L11f
            java.util.ArrayList r1 = new java.util.ArrayList
            int r0 = r8.length
            r1.<init>(r0)
            int r0 = r8.length
        L111:
            if (r3 >= r0) goto L129
            char r2 = r8[r3]
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            r1.add(r2)
            int r3 = r3 + 1
            goto L111
        L11f:
            char r8 = r8[r3]
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            java.util.List r1 = Bd.c.l(r8)
        L129:
            Bi.p r8 = Bi.p.CHAR
            ij.b r6 = r6.a(r1, r7, r8)
            return r6
        L130:
            boolean r0 = r8 instanceof float[]
            if (r0 == 0) goto L141
            float[] r8 = (float[]) r8
            java.util.List r8 = p042bi.n.j0(r8)
            Bi.p r0 = Bi.p.FLOAT
            ij.b r6 = r6.a(r8, r7, r0)
            return r6
        L141:
            boolean r0 = r8 instanceof double[]
            if (r0 == 0) goto L175
            double[] r8 = (double[]) r8
            kotlin.jvm.internal.l.g(r8, r4)
            int r0 = r8.length
            if (r0 == 0) goto L16e
            if (r0 == r2) goto L164
            java.util.ArrayList r1 = new java.util.ArrayList
            int r0 = r8.length
            r1.<init>(r0)
            int r0 = r8.length
        L156:
            if (r3 >= r0) goto L16e
            r4 = r8[r3]
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
            r1.add(r2)
            int r3 = r3 + 1
            goto L156
        L164:
            r0 = r8[r3]
            java.lang.Double r8 = java.lang.Double.valueOf(r0)
            java.util.List r1 = Bd.c.l(r8)
        L16e:
            Bi.p r8 = Bi.p.DOUBLE
            ij.b r6 = r6.a(r1, r7, r8)
            return r6
        L175:
            boolean r0 = r8 instanceof boolean[]
            if (r0 == 0) goto L186
            boolean[] r8 = (boolean[]) r8
            java.util.List r8 = p042bi.n.n0(r8)
            Bi.p r0 = Bi.p.BOOLEAN
            ij.b r6 = r6.a(r8, r7, r0)
            return r6
        L186:
            r6 = 0
            if (r8 != 0) goto L18f
            ij.v r7 = new ij.v
            r7.<init>(r6)
            return r7
        L18f:
            return r6
    }
}
