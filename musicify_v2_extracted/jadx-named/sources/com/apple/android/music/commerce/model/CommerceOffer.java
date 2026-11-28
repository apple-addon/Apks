package com.apple.android.music.commerce.model;

import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p006A6.C0087m;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b%\b\u0017\u0018\u0000 ?2\u00020\u0001:\u0002@?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0089\u0001\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0002\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010 \"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010 \"\u0004\b&\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b'\u0010 \"\u0004\b(\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b\u000b\u0010*\"\u0004\b+\u0010,R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b\f\u0010*\"\u0004\b-\u0010,R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b3\u0010 \"\u0004\b4\u0010$R$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010!\u001a\u0004\b5\u0010 \"\u0004\b6\u0010$R$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010!\u001a\u0004\b7\u0010 \"\u0004\b8\u0010$R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010!\u001a\u0004\b9\u0010 \"\u0004\b:\u0010$R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010.\u001a\u0004\b;\u00100\"\u0004\b<\u00102R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010.\u001a\u0004\b=\u00100\"\u0004\b>\u00102¨\u0006A"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffer;", "", "<init>", "()V", "", "seen0", "", "title", "skuId", "priceForDisplay", "", "isFamily", "isStudent", "prorationMode", "localizedIntroOfferPeriod", "priceForDisplayTemplate", "id", "buyParams", "offerType", "replacementMode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lek/b;Ldk/e;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getSkuId", "setSkuId", "getPriceForDisplay", "setPriceForDisplay", "Z", "()Z", "setFamily", "(Z)V", "setStudent", "I", "getProrationMode", "()I", "setProrationMode", "(I)V", "getLocalizedIntroOfferPeriod", "setLocalizedIntroOfferPeriod", "getPriceForDisplayTemplate", "setPriceForDisplayTemplate", "getId", "setId", "getBuyParams", "setBuyParams", "getOfferType", "setOfferType", "getReplacementMode", "setReplacementMode", "Companion", "$serializer", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class CommerceOffer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String buyParams;
    private String id;
    private boolean isFamily;
    private boolean isStudent;
    private String localizedIntroOfferPeriod;
    private int offerType;
    private String priceForDisplay;
    private String priceForDisplayTemplate;
    private int prorationMode;
    private int replacementMode;
    private String skuId;
    private String title;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffer$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<CommerceOffer> serializer() {
            return CommerceOffer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public CommerceOffer() {
    }

    public static final /* synthetic */ void write$Self(CommerceOffer self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.skuId != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.skuId);
        }
        if (output.mo24452u0(serialDesc) || self.priceForDisplay != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.priceForDisplay);
        }
        if (output.mo24452u0(serialDesc) || self.isFamily) {
            output.mo3462y(serialDesc, 3, self.isFamily);
        }
        if (output.mo24452u0(serialDesc) || self.isStudent) {
            output.mo3462y(serialDesc, 4, self.isStudent);
        }
        if (output.mo24452u0(serialDesc) || self.prorationMode != 0) {
            output.mo3433Y(5, self.prorationMode, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || self.localizedIntroOfferPeriod != null) {
            output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.localizedIntroOfferPeriod);
        }
        if (output.mo24452u0(serialDesc) || self.priceForDisplayTemplate != null) {
            output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.priceForDisplayTemplate);
        }
        if (output.mo24452u0(serialDesc) || self.id != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.id);
        }
        if (output.mo24452u0(serialDesc) || self.buyParams != null) {
            output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.buyParams);
        }
        if (output.mo24452u0(serialDesc) || self.offerType != 0) {
            output.mo3433Y(10, self.offerType, serialDesc);
        }
        if (!output.mo24452u0(serialDesc) && self.replacementMode == 0) {
            return;
        }
        output.mo3433Y(11, self.replacementMode, serialDesc);
    }

    public final String getBuyParams() {
        return this.buyParams;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLocalizedIntroOfferPeriod() {
        return this.localizedIntroOfferPeriod;
    }

    public final int getOfferType() {
        return this.offerType;
    }

    public final String getPriceForDisplay() {
        return this.priceForDisplay;
    }

    public final String getPriceForDisplayTemplate() {
        return this.priceForDisplayTemplate;
    }

    public final int getProrationMode() {
        return this.prorationMode;
    }

    public final int getReplacementMode() {
        return this.replacementMode;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isFamily, reason: from getter */
    public final boolean getIsFamily() {
        return this.isFamily;
    }

    /* JADX INFO: renamed from: isStudent, reason: from getter */
    public final boolean getIsStudent() {
        return this.isStudent;
    }

    public final void setBuyParams(String str) {
        this.buyParams = str;
    }

    public final void setFamily(boolean z10) {
        this.isFamily = z10;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLocalizedIntroOfferPeriod(String str) {
        this.localizedIntroOfferPeriod = str;
    }

    public final void setOfferType(int i10) {
        this.offerType = i10;
    }

    public final void setPriceForDisplay(String str) {
        this.priceForDisplay = str;
    }

    public final void setPriceForDisplayTemplate(String str) {
        this.priceForDisplayTemplate = str;
    }

    public final void setProrationMode(int i10) {
        this.prorationMode = i10;
    }

    public final void setReplacementMode(int i10) {
        this.replacementMode = i10;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }

    public final void setStudent(boolean z10) {
        this.isStudent = z10;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.skuId;
        String str3 = this.priceForDisplay;
        boolean z10 = this.isFamily;
        boolean z11 = this.isStudent;
        String str4 = this.buyParams;
        StringBuilder sbM226b = C0087m.m226b("CommerceOffer(title=", str, ", skuId=", str2, ", priceForDisplay=");
        sbM226b.append(str3);
        sbM226b.append(", isFamily=");
        sbM226b.append(z10);
        sbM226b.append(", isStudent=");
        sbM226b.append(z11);
        sbM226b.append(", buyParams=");
        sbM226b.append(str4);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ CommerceOffer(int i10, String str, String str2, String str3, boolean z10, boolean z11, int i11, String str4, String str5, String str6, String str7, int i12, int i13, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i10 & 2) == 0) {
            this.skuId = null;
        } else {
            this.skuId = str2;
        }
        if ((i10 & 4) == 0) {
            this.priceForDisplay = null;
        } else {
            this.priceForDisplay = str3;
        }
        if ((i10 & 8) == 0) {
            this.isFamily = false;
        } else {
            this.isFamily = z10;
        }
        if ((i10 & 16) == 0) {
            this.isStudent = false;
        } else {
            this.isStudent = z11;
        }
        if ((i10 & 32) == 0) {
            this.prorationMode = 0;
        } else {
            this.prorationMode = i11;
        }
        if ((i10 & 64) == 0) {
            this.localizedIntroOfferPeriod = null;
        } else {
            this.localizedIntroOfferPeriod = str4;
        }
        if ((i10 & 128) == 0) {
            this.priceForDisplayTemplate = null;
        } else {
            this.priceForDisplayTemplate = str5;
        }
        if ((i10 & 256) == 0) {
            this.id = null;
        } else {
            this.id = str6;
        }
        if ((i10 & 512) == 0) {
            this.buyParams = null;
        } else {
            this.buyParams = str7;
        }
        if ((i10 & 1024) == 0) {
            this.offerType = 0;
        } else {
            this.offerType = i12;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.replacementMode = 0;
        } else {
            this.replacementMode = i13;
        }
    }
}
