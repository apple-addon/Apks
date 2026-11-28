package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f40431a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f40432b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.common.D.a f40433a = null;

        static {
                com.apple.android.music.common.D$a r0 = new com.apple.android.music.common.D$a
                r0.<init>()
                com.apple.android.music.common.D.a.f40433a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
                r5 = this;
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r7 = (java.lang.Number) r7
                int r5 = r7.intValue()
                r5 = r5 & 3
                r7 = 2
                if (r5 != r7) goto L18
                boolean r5 = r6.j()
                if (r5 != 0) goto L14
                goto L18
            L14:
                r6.I()
                goto L7e
            L18:
                O0.i$a r5 = O0.i.a.f14365a
                r7 = 1065353216(0x3f800000, float:1.0)
                O0.i r5 = S.C2062f1.d(r5, r7)
                S.e$h r7 = S.C2057e.f18737g
                O0.e$a r0 = O0.c.a.f14350m
                r1 = 6
                S.z r7 = S.C2099x.a(r7, r0, r6, r1)
                long r2 = r6.m()
                int r0 = java.lang.Long.hashCode(r2)
                z0.J0 r2 = r6.q()
                O0.i r5 = O0.h.c(r5, r6)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r4 = r6.k()
                if (r4 == 0) goto L81
                r6.G()
                boolean r4 = r6.g()
                if (r4 == 0) goto L53
                r6.H(r3)
                goto L56
            L53:
                r6.r()
            L56:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r7, r3, r6)
                o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r7, r6)
                java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
                o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r6, r7, r0)
                o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r6, r7)
                o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r5, r7, r6)
                Ba.j0 r5 = Ba.j0.f1143a
                r5.b(r6, r1)
                r5.a(r6, r1)
                r6.u()
            L7e:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L81:
                Nj.K.g()
                r5 = 0
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.common.D.b f40434a = null;

        static {
                com.apple.android.music.common.D$b r0 = new com.apple.android.music.common.D$b
                r0.<init>()
                com.apple.android.music.common.D.b.f40434a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r2 = r4.intValue()
                r2 = r2 & 3
                r4 = 2
                if (r2 != r4) goto L18
                boolean r2 = r3.j()
                if (r2 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L21
            L18:
                H0.h r2 = com.apple.android.music.common.D.f40431a
                r4 = 0
                r0 = 48
                r1 = 1
                p036bc.e.b(r4, r2, r3, r0, r1)
            L21:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            com.apple.android.music.common.D$a r0 = com.apple.android.music.common.D.a.f40433a
            H0.h r1 = new H0.h
            r2 = -190026892(0xfffffffff4ac6b74, float:-1.0928399E32)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.common.D.f40431a = r1
            com.apple.android.music.common.D$b r0 = com.apple.android.music.common.D.b.f40434a
            H0.h r1 = new H0.h
            r2 = 1231046498(0x49604762, float:918646.1)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.common.D.f40432b = r1
            return
    }
}
