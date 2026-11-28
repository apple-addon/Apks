package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50243c;

    public /* synthetic */ r(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f50241a = r2
            r0.f50242b = r1
            r0.f50243c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f50241a
            switch(r0) {
                case 0: goto L4b;
                case 1: goto L35;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f50242b
            z0.U0 r0 = (p506z0.U0) r0
            java.lang.Object r4 = r4.f50243c
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r1 = r0.f85932d
            monitor-enter(r1)
            r2 = 0
            if (r4 == 0) goto L25
            if (r5 == 0) goto L26
            boolean r3 = r5 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L23
            if (r3 != 0) goto L1c
            goto L1d
        L1c:
            r5 = r2
        L1d:
            if (r5 == 0) goto L26
            L0.a.g(r4, r5)     // Catch: java.lang.Throwable -> L23
            goto L26
        L23:
            r4 = move-exception
            goto L33
        L25:
            r4 = r2
        L26:
            r0.f85934f = r4     // Catch: java.lang.Throwable -> L23
            Qj.y0 r4 = r0.f85949v     // Catch: java.lang.Throwable -> L23
            z0.U0$d r5 = z0.U0.d.ShutDown     // Catch: java.lang.Throwable -> L23
            r4.setValue(r5)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L33:
            monitor-exit(r1)
            throw r4
        L35:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r5 = r4.f50242b
            w0.n4 r5 = (p446w0.C6461n4) r5
            boolean r5 = r5.d()
            if (r5 != 0) goto L48
            java.lang.Object r4 = r4.f50243c
            oi.a r4 = (p308oi.a) r4
            r4.invoke()
        L48:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4b:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r4.f50242b
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment r0 = (com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment) r0
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0 = r0.i1()
            androidx.lifecycle.MutableLiveData r0 = r0.getSelectedPlaylistIds()
            java.lang.Object r4 = r4.f50243c
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Object r1 = r4.getValue()
            java.util.Set r1 = (java.util.Set) r1
            boolean r1 = r1.contains(r5)
            java.lang.String r2 = "SheetContent$lambda$3(...)"
            if (r1 == 0) goto L7e
            java.lang.Object r4 = r4.getValue()
            java.util.Set r4 = (java.util.Set) r4
            kotlin.jvm.internal.l.f(r4, r2)
            java.util.LinkedHashSet r4 = p042bi.L.r(r4, r5)
            goto L8b
        L7e:
            java.lang.Object r4 = r4.getValue()
            java.util.Set r4 = (java.util.Set) r4
            kotlin.jvm.internal.l.f(r4, r2)
            java.util.LinkedHashSet r4 = p042bi.L.v(r4, r5)
        L8b:
            r0.setValue(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
