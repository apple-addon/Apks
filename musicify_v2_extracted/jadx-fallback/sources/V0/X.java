package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface X {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<V0.X.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ V0.X.a[] $VALUES = null;
        public static final V0.X.a Clockwise = null;
        public static final V0.X.a CounterClockwise = null;

        static {
                V0.X$a r0 = new V0.X$a
                java.lang.String r1 = "CounterClockwise"
                r2 = 0
                r0.<init>(r1, r2)
                V0.X.a.CounterClockwise = r0
                V0.X$a r1 = new V0.X$a
                java.lang.String r2 = "Clockwise"
                r3 = 1
                r1.<init>(r2, r3)
                V0.X.a.Clockwise = r1
                V0.X$a[] r0 = new V0.X.a[]{r0, r1}
                V0.X.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                V0.X.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static V0.X.a valueOf(java.lang.String r1) {
                java.lang.Class<V0.X$a> r0 = V0.X.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                V0.X$a r1 = (V0.X.a) r1
                return r1
        }

        public static V0.X.a[] values() {
                V0.X$a[] r0 = V0.X.a.$VALUES
                java.lang.Object r0 = r0.clone()
                V0.X$a[] r0 = (V0.X.a[]) r0
                return r0
        }
    }

    static void B(V0.C2545k r2, V0.X r3) {
            r2.getClass()
            boolean r0 = r3 instanceof V0.C2545k
            if (r0 == 0) goto L1c
            V0.k r3 = (V0.C2545k) r3
            android.graphics.Path r3 = r3.f23283a
            r0 = 0
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            android.graphics.Path r2 = r2.f23283a
            r2.addPath(r3, r1, r0)
            return
        L1c:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Unable to obtain android.graphics.Path"
            r2.<init>(r3)
            throw r2
    }

    static /* synthetic */ void F(V0.X r1, U0.e r2) {
            V0.X$a r0 = V0.X.a.CounterClockwise
            r1.A(r2, r0)
            return
    }

    static /* synthetic */ void H(V0.X r1, U0.d r2) {
            V0.X$a r0 = V0.X.a.CounterClockwise
            r1.E(r2, r0)
            return
    }

    void A(U0.e r1, V0.X.a r2);

    void C(long r1);

    default void D(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.x(r1, r2, r3, r4)
            return
    }

    void E(U0.d r1, V0.X.a r2);

    void G(U0.d r1, V0.X.a r2);

    int I();

    void J(float r1, float r2);

    void K(float r1, float r2, float r3, float r4, float r5, float r6);

    void L(float r1, float r2);

    void M(float r1, float r2);

    void close();

    void reset();

    default void t() {
            r0 = this;
            r0.reset()
            return
    }

    void u(float r1, float r2);

    void v(float r1, float r2, float r3, float r4, float r5, float r6);

    @p020ai.InterfaceC2824d
    void w(float r1, float r2, float r3, float r4);

    @p020ai.InterfaceC2824d
    void x(float r1, float r2, float r3, float r4);

    void y(int r1);

    default void z(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.w(r1, r2, r3, r4)
            return
    }
}
