package com.apple.android.music.utils;

import android.content.BroadcastReceiver;
import androidx.lifecycle.InterfaceC2910h;
import com.apple.android.music.AppleMusicApplication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S0 implements InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver f51170a;

    public S0(BroadcastReceiver broadcastReceiver) {
        this.f51170a = broadcastReceiver;
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(androidx.lifecycle.C c10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().unregisterReceiver(this.f51170a);
        c10.getLifecycle().d(this);
    }
}
