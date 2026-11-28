package com.apple.android.music.utils;

import android.content.BroadcastReceiver;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import com.apple.android.music.AppleMusicApplication;

/* JADX INFO: renamed from: com.apple.android.music.utils.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15520S0 implements InterfaceC9170h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BroadcastReceiver f52550a;

    public C15520S0(BroadcastReceiver broadcastReceiver) {
        this.f52550a = broadcastReceiver;
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onDestroy(InterfaceC9131C interfaceC9131C) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().unregisterReceiver(this.f52550a);
        interfaceC9131C.getLifecycle().mo12772d(this);
    }
}
