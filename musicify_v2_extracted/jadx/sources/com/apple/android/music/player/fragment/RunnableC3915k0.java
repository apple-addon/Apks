package com.apple.android.music.player.fragment;

import android.os.Bundle;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3915k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment.l f46799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f46800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46801c;

    public RunnableC3915k0(PlayerMainFragment playerMainFragment, PlayerMainFragment.l lVar, Bundle bundle) {
        this.f46801c = playerMainFragment;
        this.f46799a = lVar;
        this.f46800b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = PlayerMainFragment.f46629g0;
        this.f46801c.s1(this.f46799a, this.f46800b);
    }
}
