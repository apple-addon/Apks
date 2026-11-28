package com.apple.android.music.common.views;

import Nj.C1709l;
import com.apple.android.music.events.PlayerFragmentExpandedEvent;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3561u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1709l f42668a;

    public C3561u(C1709l c1709l) {
        this.f42668a = c1709l;
    }

    public final void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
        p248lh.b.b().l(this);
        this.f42668a.resumeWith(Unit.f62964a);
    }
}
