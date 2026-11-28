package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3915k0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment.l f46799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f46800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46801c;

    public RunnableC3915k0(com.apple.android.music.player.fragment.PlayerMainFragment r1, com.apple.android.music.player.fragment.PlayerMainFragment.l r2, android.os.Bundle r3) {
            r0 = this;
            r0.<init>()
            r0.f46801c = r1
            r0.f46799a = r2
            r0.f46800b = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = r2.f46799a
            android.os.Bundle r1 = r2.f46800b
            com.apple.android.music.player.fragment.PlayerMainFragment r2 = r2.f46801c
            r2.s1(r0, r1)
            return
    }
}
