package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Qj.k0 f41212a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Qj.InterfaceC1832g<com.apple.android.music.common.v0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.n0 f41213a;

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0498a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f41214a;

            /* JADX INFO: renamed from: com.apple.android.music.common.activity.F$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.common.activity.FavoritingHelper$special$$inlined$map$1$2", f = "FavoritingHelper.kt", l = {50}, m = "emit")
            public static final class C0499a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f41215a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f41216b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.common.activity.F.a.C0498a f41217c;

                public C0499a(com.apple.android.music.common.activity.F.a.C0498a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f41217c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f41215a = r2
                        int r2 = r1.f41216b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f41216b = r2
                        com.apple.android.music.common.activity.F$a$a r2 = r1.f41217c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public C0498a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41214a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof com.apple.android.music.common.activity.F.a.C0498a.C0499a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.apple.android.music.common.activity.F$a$a$a r0 = (com.apple.android.music.common.activity.F.a.C0498a.C0499a) r0
                    int r1 = r0.f41216b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41216b = r1
                    goto L18
                L13:
                    com.apple.android.music.common.activity.F$a$a$a r0 = new com.apple.android.music.common.activity.F$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f41215a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f41216b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L41
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    P9.c r5 = (P9.c) r5
                    com.apple.android.music.common.v0 r5 = r5.f15329a
                    r0.f41216b = r3
                    Qj.h r4 = r4.f41214a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L41
                    return r1
                L41:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public a(Qj.n0 r1) {
                r0 = this;
                r0.<init>()
                r0.f41213a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.music.common.v0> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.apple.android.music.common.activity.F$a$a r0 = new com.apple.android.music.common.activity.F$a$a
                r0.<init>(r2)
                Qj.n0 r1 = r1.f41213a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            P9.f r1 = P9.f.f15333a
            r1.getClass()
            Qj.k0 r1 = P9.f.l
            com.apple.android.music.common.activity.F$a r2 = new com.apple.android.music.common.activity.F$a
            r2.<init>(r1)
            E5.c r4 = Qj.u0.a.f16218a
            r1 = 0
            Qj.t0 r2 = Qj.Z.a(r2, r1)
            int r3 = r2.f16212b
            Pj.a r5 = r2.f16213c
            Qj.o0 r6 = Qj.q0.a(r1, r3, r5)
            Uj.y r7 = Qj.q0.f16186a
            boolean r1 = r4.equals(r4)
            if (r1 == 0) goto L34
            Nj.I r1 = Nj.I.DEFAULT
            goto L36
        L34:
            Nj.I r1 = Nj.I.UNDISPATCHED
        L36:
            Qj.Y r3 = new Qj.Y
            r8 = 0
            Qj.g<T> r5 = r2.f16211a
            r3.<init>(r4, r5, r6, r7, r8)
            ei.e r2 = r2.f16214d
            Nj.J0 r0 = Nj.C1699g.b(r0, r2, r1, r3)
            Qj.k0 r1 = new Qj.k0
            r1.<init>(r6, r0)
            com.apple.android.music.common.activity.F.f41212a = r1
            return
    }
}
