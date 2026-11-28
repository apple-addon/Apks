package com.apple.android.music.playback.connectivity;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;", "", "isConnectedToInternet", "", "isWifiConnected", "isMobileConnected", "isCellularAvailable", "getNetworkType", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ConnectivityChecker {
    String getNetworkType();

    boolean isCellularAvailable();

    boolean isConnectedToInternet();

    boolean isMobileConnected();

    boolean isWifiConnected();
}
