package com.apple.android.music.playback.connectivity;

import android.content.Context;
import kotlin.Metadata;
import p306Oc.C4446c;
import p766mb.InterfaceC20601a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/playback/connectivity/FuseConnectivityChecker;", "Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;", "<init>", "()V", "", "isConnectedToInternet", "()Z", "isWifiConnected", "isMobileConnected", "isCellularAvailable", "", "getNetworkType", "()Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lmb/a;", "getHelper", "()Lmb/a;", "helper", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FuseConnectivityChecker implements ConnectivityChecker {
    private final Context getContext() {
        return (Context) C4446c.m6770h().m26776a().f2300a;
    }

    private final InterfaceC20601a getHelper() {
        return C4446c.m6770h().m26781f();
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public String getNetworkType() {
        return getHelper().mo27162d(getContext());
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isCellularAvailable() {
        return getHelper().mo27161b(getContext());
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isConnectedToInternet() {
        return getHelper().mo27164g(getContext());
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isMobileConnected() {
        return getHelper().mo27163e(getContext());
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isWifiConnected() {
        return getHelper().mo27160a(getContext());
    }
}
