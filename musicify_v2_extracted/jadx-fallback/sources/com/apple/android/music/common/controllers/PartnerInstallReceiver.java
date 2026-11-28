package com.apple.android.music.common.controllers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/controllers/PartnerInstallReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PartnerInstallReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f41410a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                int r0 = com.apple.android.music.common.controllers.PartnerInstallReceiver.f41410a
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.controllers.PartnerInstallReceiver$onReceive$1", f = "PartnerInstallReceiver.kt", l = {35}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.BroadcastReceiver.PendingResult f41412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41413c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.controllers.PartnerInstallReceiver$onReceive$1$1", f = "PartnerInstallReceiver.kt", l = {36}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41414a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f41415b;

            public a(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.controllers.PartnerInstallReceiver.b.a> r2) {
                    r0 = this;
                    r0.f41415b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.controllers.PartnerInstallReceiver$b$a r1 = new com.apple.android.music.common.controllers.PartnerInstallReceiver$b$a
                    java.lang.String r0 = r0.f41415b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.controllers.PartnerInstallReceiver$b$a r0 = (com.apple.android.music.common.controllers.PartnerInstallReceiver.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f41414a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L35
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    ja.c r4 = p202ja.C5107c.f60731a
                    java.lang.String r1 = r3.f41415b
                    r3.f41414a = r2
                    r4.getClass()
                    p202ja.C5107c.f60727W = r1
                    ja.E0 r4 = p202ja.C5107c.f()
                    O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60753p
                    java.lang.Object r3 = r4.g(r2, r1, r3)
                    if (r3 != r0) goto L30
                    goto L32
                L30:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                L32:
                    if (r3 != r0) goto L35
                    return r0
                L35:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public b(android.content.BroadcastReceiver.PendingResult r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.controllers.PartnerInstallReceiver.b> r3) {
                r0 = this;
                r0.f41412b = r1
                r0.f41413c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.controllers.PartnerInstallReceiver$b r2 = new com.apple.android.music.common.controllers.PartnerInstallReceiver$b
                android.content.BroadcastReceiver$PendingResult r0 = r1.f41412b
                java.lang.String r1 = r1.f41413c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.controllers.PartnerInstallReceiver$b r0 = (com.apple.android.music.common.controllers.PartnerInstallReceiver.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f41411a
                android.content.BroadcastReceiver$PendingResult r2 = r5.f41412b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> Lf
                goto L2f
            Lf:
                r5 = move-exception
                goto L35
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                com.apple.android.music.common.controllers.PartnerInstallReceiver$b$a r6 = new com.apple.android.music.common.controllers.PartnerInstallReceiver$b$a     // Catch: java.lang.Throwable -> Lf
                java.lang.String r1 = r5.f41413c     // Catch: java.lang.Throwable -> Lf
                r4 = 0
                r6.<init>(r1, r4)     // Catch: java.lang.Throwable -> Lf
                r5.f41411a = r3     // Catch: java.lang.Throwable -> Lf
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r5 = Nj.S0.b(r3, r6, r5)     // Catch: java.lang.Throwable -> Lf
                if (r5 != r0) goto L2f
                return r0
            L2f:
                r2.finish()
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L35:
                r2.finish()
                throw r5
        }
    }

    public PartnerInstallReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "intent"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "sourceName"
            java.lang.String r3 = r4.getStringExtra(r3)
            if (r3 != 0) goto L14
            java.lang.String r3 = ""
        L14:
            android.content.BroadcastReceiver$PendingResult r2 = r2.goAsync()
            Nj.D$a r4 = Nj.D.a.f13561a
            com.apple.android.music.common.controllers.PartnerInstallReceiver$a r0 = new com.apple.android.music.common.controllers.PartnerInstallReceiver$a
            r0.<init>(r4)
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            Nj.L0 r1 = Gj.p.c()
            ei.e r4 = r4.plus(r1)
            ei.e r4 = r4.plus(r0)
            Uj.d r4 = Nj.H.a(r4)
            com.apple.android.music.common.controllers.PartnerInstallReceiver$b r0 = new com.apple.android.music.common.controllers.PartnerInstallReceiver$b
            r1 = 0
            r0.<init>(r2, r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            return
    }
}
