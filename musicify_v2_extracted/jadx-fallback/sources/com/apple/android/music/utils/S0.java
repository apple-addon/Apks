package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S0 implements androidx.lifecycle.InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.BroadcastReceiver f51170a;

    public S0(android.content.BroadcastReceiver r1) {
            r0 = this;
            r0.<init>()
            r0.f51170a = r1
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(androidx.lifecycle.C r3) {
            r2 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.BroadcastReceiver r1 = r2.f51170a
            r0.unregisterReceiver(r1)
            androidx.lifecycle.u r3 = r3.getLifecycle()
            r3.d(r2)
            return
    }
}
