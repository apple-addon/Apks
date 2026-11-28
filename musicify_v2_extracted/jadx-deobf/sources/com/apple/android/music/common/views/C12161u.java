package com.apple.android.music.common.views;

import com.apple.android.music.events.PlayerFragmentExpandedEvent;
import kotlin.Unit;
import p292Nj.C4111l;
import p753lh.C20390b;

/* JADX INFO: renamed from: com.apple.android.music.common.views.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12161u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4111l f43874a;

    public C12161u(C4111l c4111l) {
        this.f43874a = c4111l;
    }

    public final void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
        C20390b.m26863b().m26873l(this);
        this.f43874a.resumeWith(Unit.f64582a);
    }
}
