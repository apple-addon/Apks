package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkAuthActivity extends p089e.i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f45598W = 0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.navigation.deeplink.SdkAuthActivity$onCreate$1", f = "SdkAuthActivity.kt", l = {50}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.navigation.deeplink.SdkAuthActivity f45600b;

        public a(com.apple.android.music.navigation.deeplink.SdkAuthActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.navigation.deeplink.SdkAuthActivity.a> r2) {
                r0 = this;
                r0.f45600b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.navigation.deeplink.SdkAuthActivity$a r1 = new com.apple.android.music.navigation.deeplink.SdkAuthActivity$a
                com.apple.android.music.navigation.deeplink.SdkAuthActivity r0 = r0.f45600b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.navigation.deeplink.SdkAuthActivity$a r0 = (com.apple.android.music.navigation.deeplink.SdkAuthActivity.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45599a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.navigation.deeplink.A r4 = com.apple.android.music.navigation.deeplink.A.f45557a
                r3.f45599a = r2
                java.lang.Object r4 = r4.a(r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                com.apple.android.music.navigation.deeplink.D r4 = (com.apple.android.music.navigation.deeplink.D) r4
                int r0 = com.apple.android.music.navigation.deeplink.SdkAuthActivity.f45598W
                if (r4 == 0) goto L30
                java.lang.Integer r0 = new java.lang.Integer
                int r1 = r4.f45571a
                r0.<init>(r1)
            L30:
                if (r4 == 0) goto L35
                int r0 = r4.f45571a
                goto L36
            L35:
                r0 = 0
            L36:
                if (r4 == 0) goto L3b
                android.content.Intent r4 = r4.f45572b
                goto L3c
            L3b:
                r4 = 0
            L3c:
                com.apple.android.music.navigation.deeplink.SdkAuthActivity r3 = r3.f45600b
                r3.setResult(r0, r4)
                r3.finish()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public SdkAuthActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r5) {
            r4 = this;
            super.onCreate(r5)
            android.content.Intent r5 = r4.getIntent()
            android.net.Uri r5 = r5.getData()
            r0 = 0
            if (r5 != 0) goto L15
            r4.setResult(r0)
            r4.finish()
            return
        L15:
            com.apple.android.music.navigation.deeplink.A r1 = com.apple.android.music.navigation.deeplink.A.f45557a
            r1.getClass()
            boolean r1 = com.apple.android.music.navigation.deeplink.A.f45560d
            if (r1 == 0) goto L28
            r5.toString()
            r4.setResult(r0)
            r4.finish()
            return
        L28:
            r0 = 1
            com.apple.android.music.navigation.deeplink.A.f45560d = r0
            androidx.lifecycle.x r0 = E.a.g(r4)
            com.apple.android.music.navigation.deeplink.SdkAuthActivity$a r1 = new com.apple.android.music.navigation.deeplink.SdkAuthActivity$a
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r1 = com.apple.android.music.common.MainActivity.class
            r0.<init>(r4, r1)
            r0.setData(r5)
            r5 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r5)
            r4.startActivity(r0)
            return
    }
}
