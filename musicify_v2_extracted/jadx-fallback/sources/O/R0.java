package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cc.a f13846a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O.R0.b f13847b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O.R0.a f13848c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O.R0.c f13849d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O0.k {
        @Override // p108ei.e
        public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
                r0 = this;
                java.lang.Object r0 = r2.invoke(r1, r0)
                return r0
        }

        @Override // p108ei.e
        public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
                r0 = this;
                ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
                return r0
        }

        @Override // O0.k
        public final float m() {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }

        @Override // p108ei.e
        public final p108ei.e minusKey(ei.e.b<?> r1) {
                r0 = this;
                ei.e r0 = ei.e.a.C0675a.b(r0, r1)
                return r0
        }

        @Override // p108ei.e
        public final p108ei.e plus(p108ei.e r1) {
                r0 = this;
                ei.e r0 = ei.e.a.C0675a.c(r0, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O.O0 {
        @Override // O.O0
        public final float c(float r1) {
                r0 = this;
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements O1.c {
        @Override // O1.c
        public final float getDensity() {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }

        @Override // O1.c
        public final float y1() {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }
    }

    static {
            Cc.a r0 = new Cc.a
            r1 = 2
            r0.<init>(r1)
            O.R0.f13846a = r0
            O.R0$b r0 = new O.R0$b
            r0.<init>()
            O.R0.f13847b = r0
            O.R0$a r0 = new O.R0$a
            r0.<init>()
            O.R0.f13848c = r0
            O.R0$c r0 = new O.R0$c
            r0.<init>()
            O.R0.f13849d = r0
            return
    }

    public static final java.lang.Object a(O.m1 r10, long r11, p150gi.c r13) {
            boolean r0 = r13 instanceof O.S0
            if (r0 == 0) goto L13
            r0 = r13
            O.S0 r0 = (O.S0) r0
            int r1 = r0.f13854d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13854d = r1
            goto L18
        L13:
            O.S0 r0 = new O.S0
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f13853c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13854d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.jvm.internal.C r10 = r0.f13852b
            O.m1 r11 = r0.f13851a
            p020ai.r.b(r13)
            r8 = r10
            r10 = r11
            goto L55
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            p020ai.r.b(r13)
            kotlin.jvm.internal.C r8 = new kotlin.jvm.internal.C
            r8.<init>()
            K.O0 r13 = K.O0.Default
            O.U0 r4 = new O.U0
            r9 = 0
            r5 = r10
            r6 = r11
            r4.<init>(r5, r6, r8, r9)
            r0.f13851a = r5
            r0.f13852b = r8
            r0.f13854d = r3
            java.lang.Object r10 = r5.f(r13, r4, r0)
            if (r10 != r1) goto L54
            return r1
        L54:
            r10 = r5
        L55:
            float r11 = r8.f62966a
            long r10 = r10.h(r11)
            U0.c r12 = new U0.c
            r12.<init>(r10)
            return r12
    }

    public static O0.i b(O0.i r6, O.e1 r7, O.D0 r8, boolean r9, boolean r10, Q.k r11) {
            O.Q0 r0 = new O.Q0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            O0.i r6 = r6.d1(r0)
            return r6
    }
}
