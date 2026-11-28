package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\fJ.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "fairPlayDeviceIdentityType", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FairPlayDeviceIdentityType", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IFairPlayDeviceIdentityProvider {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "", "value", "Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "<init>", "(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;)V", "getValue$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "Basic", "Full", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum FairPlayDeviceIdentityType extends java.lang.Enum<com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType Basic = null;
        public static final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType Full = null;
        private final com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[] $values() {
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.Basic
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r1 = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.Full
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = new com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = new com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r1 = com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.basic
                java.lang.String r2 = "Basic"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.Basic = r0
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = new com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r1 = com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.full
                java.lang.String r2 = "Full"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.Full = r0
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = $values()
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.$ENTRIES = r0
                return
        }

        private FairPlayDeviceIdentityType(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType> r0 = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r1 = (com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[] values() {
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = (com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[]) r0
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType getValue$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = r0.value
                return r0
        }
    }

    java.lang.Object sign(byte[] r1, com.apple.mediaservices.amskit.bag.Bag r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType r4, kotlin.coroutines.Continuation<? super byte[]> r5) throws java.lang.Exception;
}
