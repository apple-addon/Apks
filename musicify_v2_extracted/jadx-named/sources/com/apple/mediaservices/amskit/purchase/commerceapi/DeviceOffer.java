package com.apple.mediaservices.amskit.purchase.commerceapi;

import com.apple.mediaservices.amskit.AMSException;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002('B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J4\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0017¨\u0006)"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;", "", "", "offerIdentifier", "adamId", AMSException.ErrorDescription, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOfferIdentifier", "getAdamId", "getDescription", "Companion", "$serializer", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class DeviceOffer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String adamId;
    private final String description;
    private final String offerIdentifier;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<DeviceOffer> serializer() {
            return DeviceOffer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public DeviceOffer() {
        this((String) null, (String) null, (String) null, 7, (C19976g) null);
    }

    public static /* synthetic */ DeviceOffer copy$default(DeviceOffer deviceOffer, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceOffer.offerIdentifier;
        }
        if ((i10 & 2) != 0) {
            str2 = deviceOffer.adamId;
        }
        if ((i10 & 4) != 0) {
            str3 = deviceOffer.description;
        }
        return deviceOffer.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(DeviceOffer self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.offerIdentifier != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.offerIdentifier);
        }
        if (output.mo24452u0(serialDesc) || self.adamId != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.adamId);
        }
        if (!output.mo24452u0(serialDesc) && self.description == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.description);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferIdentifier() {
        return this.offerIdentifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdamId() {
        return this.adamId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final DeviceOffer copy(String offerIdentifier, String adamId, String description) {
        return new DeviceOffer(offerIdentifier, adamId, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceOffer)) {
            return false;
        }
        DeviceOffer deviceOffer = (DeviceOffer) other;
        return C19981l.m26521c(this.offerIdentifier, deviceOffer.offerIdentifier) && C19981l.m26521c(this.adamId, deviceOffer.adamId) && C19981l.m26521c(this.description, deviceOffer.description);
    }

    public final String getAdamId() {
        return this.adamId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getOfferIdentifier() {
        return this.offerIdentifier;
    }

    public int hashCode() {
        String str = this.offerIdentifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.adamId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceOffer(offerIdentifier=");
        sb2.append(this.offerIdentifier);
        sb2.append(", adamId=");
        sb2.append(this.adamId);
        sb2.append(", description=");
        return C1787a.m3020f(sb2, this.description, ')');
    }

    public /* synthetic */ DeviceOffer(int i10, String str, String str2, String str3, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.offerIdentifier = null;
        } else {
            this.offerIdentifier = str;
        }
        if ((i10 & 2) == 0) {
            this.adamId = null;
        } else {
            this.adamId = str2;
        }
        if ((i10 & 4) == 0) {
            this.description = null;
        } else {
            this.description = str3;
        }
    }

    public DeviceOffer(String str, String str2, String str3) {
        this.offerIdentifier = str;
        this.adamId = str2;
        this.description = str3;
    }

    public /* synthetic */ DeviceOffer(String str, String str2, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
