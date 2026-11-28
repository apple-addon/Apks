package com.apple.mediaservices.amskit.fairplay;

import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\fJ.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "fairPlayDeviceIdentityType", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FairPlayDeviceIdentityType", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IFairPlayDeviceIdentityProvider {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "", "value", "Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "<init>", "(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;)V", "getValue$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "Basic", "Full", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum FairPlayDeviceIdentityType {
        Basic(com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.basic),
        Full(com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.full);

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());
        private final com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType value;

        FairPlayDeviceIdentityType(com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType fairPlayDeviceIdentityType) {
            this.value = fairPlayDeviceIdentityType;
        }

        public static p169hi.a<FairPlayDeviceIdentityType> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType getValue() {
            return this.value;
        }
    }

    Object sign(byte[] bArr, Bag bag, AndroidBundleInfo androidBundleInfo, FairPlayDeviceIdentityType fairPlayDeviceIdentityType, Continuation<? super byte[]> continuation) throws Exception;
}
