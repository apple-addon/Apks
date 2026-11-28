package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/activities/SonosAuthActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SonosAuthActivity extends p089e.i {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1", f = "SonosAuthActivity.kt", l = {51}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.activities.SonosAuthActivity f39968b;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAuthActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1$event$1", f = "SonosAuthActivity.kt", l = {53}, m = "invokeSuspend")
        public static final class C0478a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super P9.a>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39969a;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1$event$1$1", f = "SonosAuthActivity.kt", l = {}, m = "invokeSuspend")
            public static final class C0479a extends p150gi.i implements p308oi.p<P9.a, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f39970a;

                public C0479a() {
                        r0 = this;
                        r0 = 0
                        throw r0
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a r1 = new com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a
                        r0 = 2
                        r1.<init>(r0, r3)
                        r1.f39970a = r2
                        return r1
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(P9.a r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                        r0 = this;
                        P9.a r1 = (P9.a) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a r0 = (com.apple.android.music.commerce.activities.SonosAuthActivity.a.C0478a.C0479a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        p020ai.r.b(r2)
                        java.lang.Object r1 = r1.f39970a
                        P9.a r1 = (P9.a) r1
                        com.apple.android.music.viewmodel.e r1 = r1.f15327a
                        com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.SONOS_AUTH_RESULT
                        if (r1 != r2) goto L11
                        r1 = 1
                        goto L12
                    L11:
                        r1 = 0
                    L12:
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                        return r1
                }
            }

            public C0478a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.commerce.activities.SonosAuthActivity$a$a r0 = new com.apple.android.music.commerce.activities.SonosAuthActivity$a$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super P9.a> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.commerce.activities.SonosAuthActivity$a$a r0 = (com.apple.android.music.commerce.activities.SonosAuthActivity.a.C0478a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f39969a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r6)
                    return r6
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    p020ai.r.b(r6)
                    P9.f r6 = P9.f.f15333a
                    r6.getClass()
                    Qj.k0 r6 = P9.f.f15342j
                    com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a r1 = new com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a
                    r3 = 2
                    r4 = 0
                    r1.<init>(r3, r4)
                    r5.f39969a = r2
                    java.lang.Object r5 = com.apple.android.music.library3.Q0.w(r6, r1, r5)
                    if (r5 != r0) goto L2f
                    return r0
                L2f:
                    return r5
            }
        }

        public a(com.apple.android.music.commerce.activities.SonosAuthActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.activities.SonosAuthActivity.a> r2) {
                r0 = this;
                r0.f39968b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.activities.SonosAuthActivity$a r1 = new com.apple.android.music.commerce.activities.SonosAuthActivity$a
                com.apple.android.music.commerce.activities.SonosAuthActivity r0 = r0.f39968b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.activities.SonosAuthActivity$a r0 = (com.apple.android.music.commerce.activities.SonosAuthActivity.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39967a
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r5)
                goto L2a
            Le:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L16:
                p020ai.r.b(r5)
                com.apple.android.music.commerce.activities.SonosAuthActivity$a$a r5 = new com.apple.android.music.commerce.activities.SonosAuthActivity$a$a
                r1 = 2
                r5.<init>(r1, r3)
                r4.f39967a = r2
                r1 = 30000(0x7530, double:1.4822E-319)
                java.lang.Object r5 = Nj.S0.d(r1, r5, r4)
                if (r5 != r0) goto L2a
                return r0
            L2a:
                P9.a r5 = (P9.a) r5
                if (r5 == 0) goto L31
                java.lang.Object r5 = r5.f15328b
                goto L32
            L31:
                r5 = r3
            L32:
                boolean r0 = r5 instanceof com.apple.android.music.commerce.activities.d
                if (r0 == 0) goto L39
                com.apple.android.music.commerce.activities.d r5 = (com.apple.android.music.commerce.activities.d) r5
                goto L3a
            L39:
                r5 = r3
            L3a:
                if (r5 == 0) goto L3f
                int r0 = r5.f39988a
                goto L40
            L3f:
                r0 = 0
            L40:
                if (r5 == 0) goto L44
                android.content.Intent r3 = r5.f39989b
            L44:
                com.apple.android.music.commerce.activities.SonosAuthActivity r4 = r4.f39968b
                r4.setResult(r0, r3)
                r4.finish()
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public SonosAuthActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            android.content.Intent r0 = r5.getIntent()
            android.net.Uri r0 = r0.getData()
            if (r0 != 0) goto L15
            r6 = 0
            r5.setResult(r6)
            r5.finish()
            return
        L15:
            androidx.lifecycle.x r1 = E.a.g(r5)
            com.apple.android.music.commerce.activities.SonosAuthActivity$a r2 = new com.apple.android.music.commerce.activities.SonosAuthActivity$a
            r3 = 0
            r2.<init>(r5, r3)
            r4 = 3
            Nj.C1699g.c(r1, r3, r3, r2, r4)
            if (r6 != 0) goto L37
            android.content.Intent r6 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r1 = com.apple.android.music.common.MainActivity.class
            r6.<init>(r5, r1)
            r6.setData(r0)
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r6.addFlags(r0)
            r5.startActivity(r6)
        L37:
            return
    }
}
