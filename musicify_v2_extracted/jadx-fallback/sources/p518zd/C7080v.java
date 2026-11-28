package p518zd;

/* JADX INFO: renamed from: zd.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7080v extends p518zd.T<java.lang.Number> implements p478xd.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p518zd.C7080v f87441c = null;

    /* JADX INFO: renamed from: zd.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87442a = null;

        static {
                hd.i$c[] r0 = p164hd.InterfaceC5015i.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p518zd.C7080v.a.f87442a = r0
                hd.i$c r1 = p164hd.InterfaceC5015i.c.STRING     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                return
        }
    }

    static {
            zd.v r0 = new zd.v
            java.lang.Class<java.lang.Number> r1 = java.lang.Number.class
            r0.<init>(r1)
            p518zd.C7080v.f87441c = r0
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r2, p303od.c r3) throws p303od.i {
            r1 = this;
            java.lang.Class<T> r0 = r1.f87388a
            hd.i$d r2 = p518zd.U.k(r2, r3, r0)
            if (r2 == 0) goto L18
            int[] r3 = p518zd.C7080v.a.f87442a
            hd.i$c r2 = r2.f59204b
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L16
            goto L18
        L16:
            zd.X r1 = p518zd.X.f87389c
        L18:
            return r1
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            boolean r0 = r1 instanceof java.math.BigDecimal
            if (r0 == 0) goto Lc
            java.math.BigDecimal r1 = (java.math.BigDecimal) r1
            r2.x(r1)
            return
        Lc:
            boolean r0 = r1 instanceof java.math.BigInteger
            if (r0 == 0) goto L16
            java.math.BigInteger r1 = (java.math.BigInteger) r1
            r2.z(r1)
            return
        L16:
            boolean r0 = r1 instanceof java.lang.Long
            if (r0 == 0) goto L22
            long r0 = r1.longValue()
            r2.v(r0)
            return
        L22:
            boolean r0 = r1 instanceof java.lang.Double
            if (r0 == 0) goto L2e
            double r0 = r1.doubleValue()
            r2.r(r0)
            return
        L2e:
            boolean r0 = r1 instanceof java.lang.Float
            if (r0 == 0) goto L3a
            float r0 = r1.floatValue()
            r2.t(r0)
            return
        L3a:
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 != 0) goto L4f
            boolean r0 = r1 instanceof java.lang.Byte
            if (r0 != 0) goto L4f
            boolean r0 = r1 instanceof java.lang.Short
            if (r0 == 0) goto L47
            goto L4f
        L47:
            java.lang.String r0 = r1.toString()
            r2.w(r0)
            return
        L4f:
            int r0 = r1.intValue()
            r2.u(r0)
            return
    }
}
