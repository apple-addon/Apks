package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4190w extends com.apple.android.music.AbstractC3841o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.AppleMusicApplication f51554a;

    public C4190w(com.apple.android.music.AppleMusicApplication r1) {
            r0 = this;
            r0.<init>()
            r0.f51554a = r1
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity r4) {
            r3 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r0 != 0) goto La
            goto L50
        La:
            com.apple.android.music.AppleMusicApplication r0 = r3.f51554a
            r0.unregisterActivityLifecycleCallbacks(r3)
            boolean r3 = r0.f37878M
            if (r3 == 0) goto L14
            goto L50
        L14:
            r3 = 1
            r0.f37878M = r3
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L47
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L47
            Kf.i r1 = new Kf.i     // Catch: java.lang.Exception -> L47
            Kf.p r2 = new Kf.p     // Catch: java.lang.Exception -> L47
            r2.<init>(r3)     // Catch: java.lang.Exception -> L47
            r1.<init>(r2)     // Catch: java.lang.Exception -> L47
            Kf.q r3 = new Kf.q     // Catch: java.lang.Exception -> L47
            r3.<init>(r4)     // Catch: java.lang.Exception -> L47
            Ve.F r3 = r1.a(r3)     // Catch: java.lang.Exception -> L47
            I3.B r4 = new I3.B     // Catch: java.lang.Exception -> L47
            r4.<init>(r0)     // Catch: java.lang.Exception -> L47
            r3.d(r4)     // Catch: java.lang.Exception -> L47
            Ba.g r4 = new Ba.g     // Catch: java.lang.Exception -> L47
            r2 = 2
            r4.<init>(r0, r2, r1)     // Catch: java.lang.Exception -> L47
            A6.c r1 = new A6.c     // Catch: java.lang.Exception -> L47
            r1.<init>(r4)     // Catch: java.lang.Exception -> L47
            r3.f(r1)     // Catch: java.lang.Exception -> L47
            return
        L47:
            com.apple.android.music.u r3 = new com.apple.android.music.u
            r4 = 0
            r3.<init>(r4)
            C3.C0984b.j(r0, r3)
        L50:
            return
    }
}
