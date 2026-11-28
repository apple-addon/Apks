package com.apple.android.music.common.controllers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/controllers/UpgradeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpgradeReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f41416a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                int r0 = com.apple.android.music.common.controllers.UpgradeReceiver.f41416a
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.controllers.UpgradeReceiver$onReceive$1", f = "UpgradeReceiver.kt", l = {36}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.BroadcastReceiver.PendingResult f41418b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.controllers.UpgradeReceiver$onReceive$1$1", f = "UpgradeReceiver.kt", l = {37, 38}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41419a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.controllers.UpgradeReceiver$b$a r0 = new com.apple.android.music.common.controllers.UpgradeReceiver$b$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.controllers.UpgradeReceiver$b$a r0 = (com.apple.android.music.common.controllers.UpgradeReceiver.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f41419a
                    r2 = 0
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r5) goto L1a
                    if (r1 != r4) goto L12
                    p020ai.r.b(r8)
                    goto L5f
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1a:
                    p020ai.r.b(r8)
                    goto L3a
                L1e:
                    p020ai.r.b(r8)
                    ja.c r8 = p202ja.C5107c.f60731a
                    r7.f41419a = r5
                    r8.getClass()
                    ja.E0 r8 = p202ja.C5107c.f()
                    java.lang.Long r1 = new java.lang.Long
                    r1.<init>(r2)
                    O2.e$a<java.lang.Long> r5 = p202ja.C5107c.f60747i
                    java.lang.Object r8 = r8.e(r5, r1, r7)
                    if (r8 != r0) goto L3a
                    goto L5e
                L3a:
                    java.lang.Number r8 = (java.lang.Number) r8
                    long r5 = r8.longValue()
                    int r8 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                    if (r8 != 0) goto L5f
                    ja.c r8 = p202ja.C5107c.f60731a
                    r7.f41419a = r4
                    r8.getClass()
                    ja.E0 r8 = p202ja.C5107c.f()
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60752o
                    java.lang.Object r7 = r8.g(r2, r1, r7)
                    if (r7 != r0) goto L5a
                    goto L5c
                L5a:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                L5c:
                    if (r7 != r0) goto L5f
                L5e:
                    return r0
                L5f:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public b(android.content.BroadcastReceiver.PendingResult r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.controllers.UpgradeReceiver.b> r2) {
                r0 = this;
                r0.f41418b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.controllers.UpgradeReceiver$b r1 = new com.apple.android.music.common.controllers.UpgradeReceiver$b
                android.content.BroadcastReceiver$PendingResult r0 = r0.f41418b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.controllers.UpgradeReceiver$b r0 = (com.apple.android.music.common.controllers.UpgradeReceiver.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f41417a
                android.content.BroadcastReceiver$PendingResult r2 = r5.f41418b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> Lf
                goto L2e
            Lf:
                r5 = move-exception
                goto L34
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                com.apple.android.music.common.controllers.UpgradeReceiver$b$a r6 = new com.apple.android.music.common.controllers.UpgradeReceiver$b$a     // Catch: java.lang.Throwable -> Lf
                r1 = 2
                r4 = 0
                r6.<init>(r1, r4)     // Catch: java.lang.Throwable -> Lf
                r5.f41417a = r3     // Catch: java.lang.Throwable -> Lf
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r5 = Nj.S0.b(r3, r6, r5)     // Catch: java.lang.Throwable -> Lf
                if (r5 != r0) goto L2e
                return r0
            L2e:
                r2.finish()
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L34:
                r2.finish()
                throw r5
        }
    }

    public UpgradeReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
            r1 = this;
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r2)
            if (r2 != 0) goto L9
            return
        L9:
            android.content.BroadcastReceiver$PendingResult r1 = r1.goAsync()
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.common.controllers.UpgradeReceiver$a r3 = new com.apple.android.music.common.controllers.UpgradeReceiver$a
            r3.<init>(r2)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.L0 r0 = Gj.p.c()
            ei.e r2 = r2.plus(r0)
            ei.e r2 = r2.plus(r3)
            Uj.d r2 = Nj.H.a(r2)
            com.apple.android.music.common.controllers.UpgradeReceiver$b r3 = new com.apple.android.music.common.controllers.UpgradeReceiver$b
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }
}
