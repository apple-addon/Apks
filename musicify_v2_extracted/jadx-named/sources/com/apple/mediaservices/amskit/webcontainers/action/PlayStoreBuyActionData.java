package com.apple.mediaservices.amskit.webcontainers.action;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0002.-B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ>\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u001b¨\u0006/"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;", "", "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "type", "", "externalStoreSKU", "externalOfferTag", "redeemCode", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/mediaservices/amskit/webcontainers/action/BuyType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "getType", "Ljava/lang/String;", "getExternalStoreSKU", "getExternalOfferTag", "getRedeemCode", "Companion", "$serializer", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class PlayStoreBuyActionData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String externalOfferTag;
    private final String externalStoreSKU;
    private final String redeemCode;
    private final BuyType type;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<PlayStoreBuyActionData> serializer() {
            return PlayStoreBuyActionData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ PlayStoreBuyActionData(int i10, BuyType buyType, String str, String str2, String str3, C18558k0 c18558k0) {
        if (1 != (i10 & 1)) {
            C2933e.m4762h(i10, 1, PlayStoreBuyActionData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.type = buyType;
        if ((i10 & 2) == 0) {
            this.externalStoreSKU = null;
        } else {
            this.externalStoreSKU = str;
        }
        if ((i10 & 4) == 0) {
            this.externalOfferTag = null;
        } else {
            this.externalOfferTag = str2;
        }
        if ((i10 & 8) == 0) {
            this.redeemCode = null;
        } else {
            this.redeemCode = str3;
        }
    }

    public static /* synthetic */ PlayStoreBuyActionData copy$default(PlayStoreBuyActionData playStoreBuyActionData, BuyType buyType, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            buyType = playStoreBuyActionData.type;
        }
        if ((i10 & 2) != 0) {
            str = playStoreBuyActionData.externalStoreSKU;
        }
        if ((i10 & 4) != 0) {
            str2 = playStoreBuyActionData.externalOfferTag;
        }
        if ((i10 & 8) != 0) {
            str3 = playStoreBuyActionData.redeemCode;
        }
        return playStoreBuyActionData.copy(buyType, str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(PlayStoreBuyActionData self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        output.mo3458v(serialDesc, 0, BuyTypeSerializer.INSTANCE, self.type);
        if (output.mo24452u0(serialDesc) || self.externalStoreSKU != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.externalStoreSKU);
        }
        if (output.mo24452u0(serialDesc) || self.externalOfferTag != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.externalOfferTag);
        }
        if (!output.mo24452u0(serialDesc) && self.redeemCode == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.redeemCode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BuyType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalStoreSKU() {
        return this.externalStoreSKU;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExternalOfferTag() {
        return this.externalOfferTag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedeemCode() {
        return this.redeemCode;
    }

    public final PlayStoreBuyActionData copy(BuyType type, String externalStoreSKU, String externalOfferTag, String redeemCode) {
        C19981l.m26525g(type, "type");
        return new PlayStoreBuyActionData(type, externalStoreSKU, externalOfferTag, redeemCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayStoreBuyActionData)) {
            return false;
        }
        PlayStoreBuyActionData playStoreBuyActionData = (PlayStoreBuyActionData) other;
        return this.type == playStoreBuyActionData.type && C19981l.m26521c(this.externalStoreSKU, playStoreBuyActionData.externalStoreSKU) && C19981l.m26521c(this.externalOfferTag, playStoreBuyActionData.externalOfferTag) && C19981l.m26521c(this.redeemCode, playStoreBuyActionData.redeemCode);
    }

    public final String getExternalOfferTag() {
        return this.externalOfferTag;
    }

    public final String getExternalStoreSKU() {
        return this.externalStoreSKU;
    }

    public final String getRedeemCode() {
        return this.redeemCode;
    }

    public final BuyType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.externalStoreSKU;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.externalOfferTag;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.redeemCode;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PlayStoreBuyActionData(type=");
        sb2.append(this.type);
        sb2.append(", externalStoreSKU=");
        sb2.append(this.externalStoreSKU);
        sb2.append(", externalOfferTag=");
        sb2.append(this.externalOfferTag);
        sb2.append(", redeemCode=");
        return C1787a.m3020f(sb2, this.redeemCode, ')');
    }

    public PlayStoreBuyActionData(BuyType type, String str, String str2, String str3) {
        C19981l.m26525g(type, "type");
        this.type = type;
        this.externalStoreSKU = str;
        this.externalOfferTag = str2;
        this.redeemCode = str3;
    }

    public /* synthetic */ PlayStoreBuyActionData(BuyType buyType, String str, String str2, String str3, int i10, C19976g c19976g) {
        this(buyType, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }
}
