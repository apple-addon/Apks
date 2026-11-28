package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/storeapi/model/NetworkTransport;", "", "<init>", "(Ljava/lang/String;I)V", "WIFI", "ETHERNET", "CELLULAR", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum NetworkTransport extends java.lang.Enum<com.apple.android.music.storeapi.model.NetworkTransport> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.NetworkTransport[] $VALUES = null;
    public static final com.apple.android.music.storeapi.model.NetworkTransport CELLULAR = null;
    public static final com.apple.android.music.storeapi.model.NetworkTransport ETHERNET = null;
    public static final com.apple.android.music.storeapi.model.NetworkTransport WIFI = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.NetworkTransport[] $values() {
            com.apple.android.music.storeapi.model.NetworkTransport r0 = com.apple.android.music.storeapi.model.NetworkTransport.WIFI
            com.apple.android.music.storeapi.model.NetworkTransport r1 = com.apple.android.music.storeapi.model.NetworkTransport.ETHERNET
            com.apple.android.music.storeapi.model.NetworkTransport r2 = com.apple.android.music.storeapi.model.NetworkTransport.CELLULAR
            com.apple.android.music.storeapi.model.NetworkTransport[] r0 = new com.apple.android.music.storeapi.model.NetworkTransport[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.NetworkTransport r0 = new com.apple.android.music.storeapi.model.NetworkTransport
            java.lang.String r1 = "WIFI"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.NetworkTransport.WIFI = r0
            com.apple.android.music.storeapi.model.NetworkTransport r0 = new com.apple.android.music.storeapi.model.NetworkTransport
            java.lang.String r1 = "ETHERNET"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.NetworkTransport.ETHERNET = r0
            com.apple.android.music.storeapi.model.NetworkTransport r0 = new com.apple.android.music.storeapi.model.NetworkTransport
            java.lang.String r1 = "CELLULAR"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.NetworkTransport.CELLULAR = r0
            com.apple.android.music.storeapi.model.NetworkTransport[] r0 = $values()
            com.apple.android.music.storeapi.model.NetworkTransport.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.NetworkTransport.$ENTRIES = r0
            return
    }

    private NetworkTransport(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.NetworkTransport> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.NetworkTransport.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.NetworkTransport valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.NetworkTransport> r0 = com.apple.android.music.storeapi.model.NetworkTransport.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.NetworkTransport r1 = (com.apple.android.music.storeapi.model.NetworkTransport) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.NetworkTransport[] values() {
            com.apple.android.music.storeapi.model.NetworkTransport[] r0 = com.apple.android.music.storeapi.model.NetworkTransport.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.NetworkTransport[] r0 = (com.apple.android.music.storeapi.model.NetworkTransport[]) r0
            return r0
    }
}
