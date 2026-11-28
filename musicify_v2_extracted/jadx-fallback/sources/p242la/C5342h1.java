package p242la;

/* JADX INFO: renamed from: la.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.profiles2.ArtistInfoSheetKt$ArtistInfoScrollableContent$1$1", f = "ArtistInfoSheet.kt", l = {338}, m = "invokeSuspend")
public final class C5342h1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<java.lang.Float> f63992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f63993c;

    /* JADX INFO: renamed from: la.h1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f63994a;

        public a(com.apple.android.music.viewmodel.FloatingElementsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f63994a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.f63994a
                r0.setContainerTopGradientOverlayColor(r1)
                r0.setContainerBottomGradientOverlayColor(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: la.h1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Qj.InterfaceC1832g<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.m0 f63995a;

        /* JADX INFO: renamed from: la.h1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f63996a;

            /* JADX INFO: renamed from: la.h1$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.profiles2.ArtistInfoSheetKt$ArtistInfoScrollableContent$1$1$invokeSuspend$$inlined$map$1$2", f = "ArtistInfoSheet.kt", l = {50}, m = "emit")
            public static final class C0758a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f63997a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f63998b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p242la.C5342h1.b.a f63999c;

                public C0758a(p242la.C5342h1.b.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f63999c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f63997a = r2
                        int r2 = r1.f63998b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f63998b = r2
                        la.h1$b$a r2 = r1.f63999c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f63996a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    r6 = this;
                    boolean r0 = r8 instanceof p242la.C5342h1.b.a.C0758a
                    if (r0 == 0) goto L13
                    r0 = r8
                    la.h1$b$a$a r0 = (p242la.C5342h1.b.a.C0758a) r0
                    int r1 = r0.f63998b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f63998b = r1
                    goto L18
                L13:
                    la.h1$b$a$a r0 = new la.h1$b$a$a
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f63997a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f63998b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r8)
                    goto L5e
                L27:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L2f:
                    p020ai.r.b(r8)
                    java.lang.Number r7 = (java.lang.Number) r7
                    float r7 = r7.floatValue()
                    r8 = 0
                    int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                    if (r8 <= 0) goto L48
                    long r4 = V0.C2558y.f23304b
                    long r7 = V0.C2558y.b(r4, r7)
                    int r7 = F3.m.L(r7)
                    goto L4e
                L48:
                    long r7 = V0.C2558y.f23310h
                    int r7 = F3.m.L(r7)
                L4e:
                    java.lang.Integer r8 = new java.lang.Integer
                    r8.<init>(r7)
                    r0.f63998b = r3
                    Qj.h r6 = r6.f63996a
                    java.lang.Object r6 = r6.emit(r8, r0)
                    if (r6 != r1) goto L5e
                    return r1
                L5e:
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
            }
        }

        public b(Qj.m0 r1) {
                r0 = this;
                r0.<init>()
                r0.f63995a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Integer> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                la.h1$b$a r0 = new la.h1$b$a
                r0.<init>(r2)
                Qj.m0 r1 = r1.f63995a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C5342h1(p506z0.D1<java.lang.Float> r1, com.apple.android.music.viewmodel.FloatingElementsViewModel r2, kotlin.coroutines.Continuation<? super p242la.C5342h1> r3) {
            r0 = this;
            r0.f63992b = r1
            r0.f63993c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            la.h1 r2 = new la.h1
            z0.D1<java.lang.Float> r0 = r1.f63992b
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.f63993c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            la.h1 r0 = (p242la.C5342h1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f63991a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L3e
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            I.x0 r5 = new I.x0
            z0.D1<java.lang.Float> r1 = r4.f63992b
            r3 = 10
            r5.<init>(r1, r3)
            Qj.m0 r5 = C4.f.l(r5)
            la.h1$b r1 = new la.h1$b
            r1.<init>(r5)
            Qj.g r5 = com.apple.android.music.library3.Q0.o(r1)
            la.h1$a r1 = new la.h1$a
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r4.f63993c
            r1.<init>(r3)
            r4.f63991a = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L3e
            return r0
        L3e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
