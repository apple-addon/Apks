package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver$logAppInstallerSource$1", f = "AMApplicationObserver.kt", l = {385, 388}, m = "invokeSuspend")
public final class C3588f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.AMApplicationObserver f43094b;

    public C3588f(com.apple.android.music.AMApplicationObserver r1, kotlin.coroutines.Continuation<? super com.apple.android.music.C3588f> r2) {
            r0 = this;
            r0.f43094b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.f r1 = new com.apple.android.music.f
            com.apple.android.music.AMApplicationObserver r0 = r0.f43094b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.f r0 = (com.apple.android.music.C3588f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f43093a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r7)
            goto L53
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            p020ai.r.b(r7)
            goto L33
        L1c:
            p020ai.r.b(r7)
            ja.c r7 = p202ja.C5107c.f60731a
            r6.f43093a = r3
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5107c.f60735c
            java.lang.Object r7 = r7.f(r1, r6)
            if (r7 != r0) goto L33
            goto L52
        L33:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r7 = kotlin.jvm.internal.l.c(r7, r1)
            if (r7 == 0) goto L3e
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3e:
            lb.b r7 = D1.v.e()
            java.lang.String r7 = r7.k()
            if (r7 != 0) goto L53
            r6.f43093a = r2
            r1 = 6000(0x1770, double:2.9644E-320)
            java.lang.Object r7 = Nj.S.b(r1, r6)
            if (r7 != r0) goto L53
        L52:
            return r0
        L53:
            lb.b r7 = D1.v.e()
            java.lang.String r7 = r7.k()
            if (r7 == 0) goto Ld2
            com.apple.android.music.AMApplicationObserver r6 = r6.f43094b
            android.content.Context r6 = r6.f37858a
            android.content.pm.PackageManager r7 = r6.getPackageManager()
            java.lang.String r0 = r6.getPackageName()
            r1 = 0
            android.content.pm.PackageInfo r7 = r7.getPackageInfo(r0, r1)
            long r0 = r7.getLongVersionCode()
            com.apple.android.music.utils.i r7 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r7 = "context"
            kotlin.jvm.internal.l.g(r6, r7)
            android.content.pm.PackageManager r7 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r6 = r6.getPackageName()     // Catch: java.lang.Throwable -> L8a
            android.content.pm.InstallSourceInfo r6 = r7.getInstallSourceInfo(r6)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r6 = r6.getInstallingPackageName()     // Catch: java.lang.Throwable -> L8a
            goto L8b
        L8a:
            r6 = 0
        L8b:
            boolean r7 = com.apple.android.music.AMApplicationObserver.f37857h
            lb.b r7 = D1.v.e()
            r7.k()
            com.google.firebase.crashlytics.FirebaseCrashlytics r7 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            java.lang.Throwable r2 = new java.lang.Throwable
            lb.b r3 = D1.v.e()
            java.lang.String r3 = r3.k()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "AM: storefront: "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = ", Version: "
            r4.append(r3)
            r4.append(r0)
            java.lang.String r0 = ", Installer: "
            java.lang.String r1 = " "
            java.lang.String r6 = F9.k.c(r4, r0, r6, r1)
            r2.<init>(r6)
            r7.recordException(r2)
            ja.c r6 = p202ja.C5107c.f60731a
            r6.getClass()
            ja.E0 r6 = p202ja.C5107c.f()
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60735c
            r6.h(r0, r7)
        Ld2:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
