package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3561u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42668a;

    public C3561u(Nj.C1709l r1) {
            r0 = this;
            r0.<init>()
            r0.f42668a = r1
            return
    }

    public final void onEventMainThread(com.apple.android.music.events.PlayerFragmentExpandedEvent r1) {
            r0 = this;
            lh.b r1 = p248lh.b.b()
            r1.l(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            Nj.l r0 = r0.f42668a
            r0.resumeWith(r1)
            return
    }
}
