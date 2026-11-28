package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements javax.net.ssl.HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(java.lang.String r1, javax.net.ssl.SSLSession r2) {
            r0 = this;
            boolean r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProviderKt.a(r1, r2)
            return r0
    }
}
