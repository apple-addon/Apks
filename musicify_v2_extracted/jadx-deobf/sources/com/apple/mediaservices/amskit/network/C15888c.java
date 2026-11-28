package com.apple.mediaservices.amskit.network;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15888c implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return AMSOKHTTPNetworkProviderKt.customHostnameVerifier$lambda$0(str, sSLSession);
    }
}
