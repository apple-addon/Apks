package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50258d;

    public /* synthetic */ v(p195j3.G r1, p195j3.F r2, p195j3.AbstractC5090j r3, p195j3.C5088h r4) {
            r0 = this;
            r3 = 1
            r0.f50255a = r3
            r0.<init>()
            r0.f50256b = r1
            r0.f50257c = r2
            r0.f50258d = r4
            return
    }

    public /* synthetic */ v(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f50255a = r4
            r0.f50256b = r1
            r0.f50257c = r2
            r0.f50258d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 0
            java.lang.Object r1 = r6.f50258d
            java.lang.Object r2 = r6.f50256b
            java.lang.Object r3 = r6.f50257c
            int r6 = r6.f50255a
            switch(r6) {
                case 0: goto L4c;
                case 1: goto L29;
                default: goto Lc;
            }
        Lc:
            z0.S r7 = (p506z0.S) r7
            java.lang.String r6 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r7, r6)
            la.a r3 = (p242la.C5319a) r3
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r2
            r2.propagate(r3)
            la.d r1 = (p242la.C5328d) r1
            Ba.W r6 = r1.f63894c
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.invoke(r7)
            la.G r6 = new la.G
            r6.<init>()
            return r6
        L29:
            j3.G r2 = (p195j3.G) r2
            long r6 = r2.c0()
            j3.F r3 = (p195j3.F) r3
            long r4 = r3.f60011b
            int r6 = Hj.a.g(r6, r4)
            if (r6 >= 0) goto L3e
            long r6 = r3.f60011b
            r2.h(r6)
        L3e:
            j3.z r6 = new j3.z
            j3.h r1 = (p195j3.C5088h) r1
            r6.<init>(r1, r0)
            r7 = 3
            Nj.C1699g.c(r2, r0, r0, r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4c:
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            com.apple.android.music.common.U0 r6 = r7.f40702a
            if (r6 != 0) goto L54
            r6 = -1
            goto L5c
        L54:
            int[] r7 = com.apple.android.music.social.fragments.onboarding.w.a.f50264a
            int r6 = r6.ordinal()
            r6 = r7[r6]
        L5c:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r7 = 1
            if (r6 == r7) goto Laa
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r4 = 2
            if (r6 == r4) goto L70
            r6 = 0
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.g1(r3, r6)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r1.setValue(r6)
            goto Lad
        L70:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r1.setValue(r6)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.Y r4 = p202ja.Y.f60604a
            r4.getClass()
            ja.E0 r4 = p202ja.Y.j()
            O2.e$a<java.lang.Boolean> r5 = p202ja.Y.f60611h
            java.lang.Object r6 = r4.d(r5, r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L98
            com.apple.android.medialibrary.library.MediaLibrary$g r6 = com.apple.android.medialibrary.library.MediaLibrary.g.InitialLoad
            r1.l(r6, r0, r0)
            goto L9d
        L98:
            com.apple.android.medialibrary.library.MediaLibrary$g r6 = com.apple.android.medialibrary.library.MediaLibrary.g.AppLaunchPoll
            r1.l(r6, r0, r0)
        L9d:
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.g1(r3, r7)
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment r2 = (com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment) r2
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r6 = r2.i1()
            r6.fetchProfileId()
            goto Lad
        Laa:
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.g1(r3, r7)
        Lad:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
