package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0081\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "BuyProduct", "BackgroundUpdateProduct", "DownloadProduct", "InAppBuy", "UpdateProduct", "VolumeStoreDownloadProduct", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer.class)
public final enum BuyType extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.action.BuyType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.action.BuyType[] $VALUES = null;
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyType BackgroundUpdateProduct = null;
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyType BuyProduct = null;
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyType.Companion Companion = null;
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyType DownloadProduct = null;
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyType InAppBuy = null;
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyType UpdateProduct = null;
    public static final com.apple.mediaservices.amskit.webcontainers.action.BuyType VolumeStoreDownloadProduct = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.mediaservices.amskit.webcontainers.action.BuyType> serializer() {
                r0 = this;
                com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer r0 = com.apple.mediaservices.amskit.webcontainers.action.BuyTypeSerializer.INSTANCE
                return r0
        }
    }

    private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.action.BuyType[] $values() {
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.BuyProduct
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.BackgroundUpdateProduct
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r2 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.DownloadProduct
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r3 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.InAppBuy
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r4 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.UpdateProduct
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r5 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.VolumeStoreDownloadProduct
            com.apple.mediaservices.amskit.webcontainers.action.BuyType[] r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType
            java.lang.String r1 = "BuyProduct"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.BuyProduct = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType
            java.lang.String r1 = "BackgroundUpdateProduct"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.BackgroundUpdateProduct = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType
            java.lang.String r1 = "DownloadProduct"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.DownloadProduct = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType
            java.lang.String r1 = "InAppBuy"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.InAppBuy = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType
            java.lang.String r1 = "UpdateProduct"
            r2 = 4
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.UpdateProduct = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType
            java.lang.String r1 = "VolumeStoreDownloadProduct"
            r2 = 5
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.VolumeStoreDownloadProduct = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType[] r0 = $values()
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.$ENTRIES = r0
            com.apple.mediaservices.amskit.webcontainers.action.BuyType$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.action.BuyType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType.Companion = r0
            return
    }

    private BuyType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.action.BuyType> getEntries() {
            hi.a r0 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amskit.webcontainers.action.BuyType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amskit.webcontainers.action.BuyType> r0 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = (com.apple.mediaservices.amskit.webcontainers.action.BuyType) r1
            return r1
    }

    public static com.apple.mediaservices.amskit.webcontainers.action.BuyType[] values() {
            com.apple.mediaservices.amskit.webcontainers.action.BuyType[] r0 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amskit.webcontainers.action.BuyType[] r0 = (com.apple.mediaservices.amskit.webcontainers.action.BuyType[]) r0
            return r0
    }

    public final int getValue() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
