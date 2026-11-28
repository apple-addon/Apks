package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b%\b\u0017\u0018\u0000 ?2\u00020\u0001:\u0002@?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0089\u0001\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0002\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010 \"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010 \"\u0004\b&\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b'\u0010 \"\u0004\b(\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b\u000b\u0010*\"\u0004\b+\u0010,R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b\f\u0010*\"\u0004\b-\u0010,R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b3\u0010 \"\u0004\b4\u0010$R$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010!\u001a\u0004\b5\u0010 \"\u0004\b6\u0010$R$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010!\u001a\u0004\b7\u0010 \"\u0004\b8\u0010$R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010!\u001a\u0004\b9\u0010 \"\u0004\b:\u0010$R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010.\u001a\u0004\b;\u00100\"\u0004\b<\u00102R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010.\u001a\u0004\b=\u00100\"\u0004\b>\u00102¨\u0006A"}, d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffer;", "", "<init>", "()V", "", "seen0", "", "title", "skuId", "priceForDisplay", "", "isFamily", "isStudent", "prorationMode", "localizedIntroOfferPeriod", "priceForDisplayTemplate", "id", "buyParams", "offerType", "replacementMode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lek/b;Ldk/e;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getSkuId", "setSkuId", "getPriceForDisplay", "setPriceForDisplay", "Z", "()Z", "setFamily", "(Z)V", "setStudent", "I", "getProrationMode", "()I", "setProrationMode", "(I)V", "getLocalizedIntroOfferPeriod", "setLocalizedIntroOfferPeriod", "getPriceForDisplayTemplate", "setPriceForDisplayTemplate", "getId", "setId", "getBuyParams", "setBuyParams", "getOfferType", "setOfferType", "getReplacementMode", "setReplacementMode", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class CommerceOffer {
    public static final com.apple.android.music.commerce.model.CommerceOffer.Companion Companion = null;
    private java.lang.String buyParams;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f40291id;
    private boolean isFamily;
    private boolean isStudent;
    private java.lang.String localizedIntroOfferPeriod;
    private int offerType;
    private java.lang.String priceForDisplay;
    private java.lang.String priceForDisplayTemplate;
    private int prorationMode;
    private int replacementMode;
    private java.lang.String skuId;
    private java.lang.String title;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffer$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.commerce.model.CommerceOffer> serializer() {
                r0 = this;
                com.apple.android.music.commerce.model.CommerceOffer$$serializer r0 = com.apple.android.music.commerce.model.CommerceOffer$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.commerce.model.CommerceOffer$Companion r0 = new com.apple.android.music.commerce.model.CommerceOffer$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.CommerceOffer.Companion = r0
            return
    }

    public CommerceOffer() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ CommerceOffer(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, boolean r7, int r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, int r14, fk.k0 r15) {
            r1 = this;
            r1.<init>()
            r15 = r2 & 1
            r0 = 0
            if (r15 != 0) goto Lb
            r1.title = r0
            goto Ld
        Lb:
            r1.title = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.skuId = r0
            goto L16
        L14:
            r1.skuId = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.priceForDisplay = r0
            goto L1f
        L1d:
            r1.priceForDisplay = r5
        L1f:
            r3 = r2 & 8
            r4 = 0
            if (r3 != 0) goto L27
            r1.isFamily = r4
            goto L29
        L27:
            r1.isFamily = r6
        L29:
            r3 = r2 & 16
            if (r3 != 0) goto L30
            r1.isStudent = r4
            goto L32
        L30:
            r1.isStudent = r7
        L32:
            r3 = r2 & 32
            if (r3 != 0) goto L39
            r1.prorationMode = r4
            goto L3b
        L39:
            r1.prorationMode = r8
        L3b:
            r3 = r2 & 64
            if (r3 != 0) goto L42
            r1.localizedIntroOfferPeriod = r0
            goto L44
        L42:
            r1.localizedIntroOfferPeriod = r9
        L44:
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L4b
            r1.priceForDisplayTemplate = r0
            goto L4d
        L4b:
            r1.priceForDisplayTemplate = r10
        L4d:
            r3 = r2 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L54
            r1.f40291id = r0
            goto L56
        L54:
            r1.f40291id = r11
        L56:
            r3 = r2 & 512(0x200, float:7.17E-43)
            if (r3 != 0) goto L5d
            r1.buyParams = r0
            goto L5f
        L5d:
            r1.buyParams = r12
        L5f:
            r3 = r2 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L66
            r1.offerType = r4
            goto L68
        L66:
            r1.offerType = r13
        L68:
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 != 0) goto L6f
            r1.replacementMode = r4
            return
        L6f:
            r1.replacementMode = r14
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.commerce.model.CommerceOffer r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.title
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.title
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.skuId
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.skuId
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.priceForDisplay
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.priceForDisplay
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            boolean r0 = r3.isFamily
            if (r0 == 0) goto L4a
        L44:
            boolean r0 = r3.isFamily
            r1 = 3
            r4.y(r5, r1, r0)
        L4a:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L51
            goto L55
        L51:
            boolean r0 = r3.isStudent
            if (r0 == 0) goto L5b
        L55:
            boolean r0 = r3.isStudent
            r1 = 4
            r4.y(r5, r1, r0)
        L5b:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L62
            goto L66
        L62:
            int r0 = r3.prorationMode
            if (r0 == 0) goto L6c
        L66:
            int r0 = r3.prorationMode
            r1 = 5
            r4.Y(r1, r0, r5)
        L6c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L73
            goto L77
        L73:
            java.lang.String r0 = r3.localizedIntroOfferPeriod
            if (r0 == 0) goto L7f
        L77:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.localizedIntroOfferPeriod
            r2 = 6
            r4.Z(r5, r2, r0, r1)
        L7f:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L86
            goto L8a
        L86:
            java.lang.String r0 = r3.priceForDisplayTemplate
            if (r0 == 0) goto L92
        L8a:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.priceForDisplayTemplate
            r2 = 7
            r4.Z(r5, r2, r0, r1)
        L92:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L99
            goto L9d
        L99:
            java.lang.String r0 = r3.f40291id
            if (r0 == 0) goto La6
        L9d:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.f40291id
            r2 = 8
            r4.Z(r5, r2, r0, r1)
        La6:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lad
            goto Lb1
        Lad:
            java.lang.String r0 = r3.buyParams
            if (r0 == 0) goto Lba
        Lb1:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.buyParams
            r2 = 9
            r4.Z(r5, r2, r0, r1)
        Lba:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lc1
            goto Lc5
        Lc1:
            int r0 = r3.offerType
            if (r0 == 0) goto Lcc
        Lc5:
            int r0 = r3.offerType
            r1 = 10
            r4.Y(r1, r0, r5)
        Lcc:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Ld3
            goto Ld7
        Ld3:
            int r0 = r3.replacementMode
            if (r0 == 0) goto Lde
        Ld7:
            int r3 = r3.replacementMode
            r0 = 11
            r4.Y(r0, r3, r5)
        Lde:
            return
    }

    public final java.lang.String getBuyParams() {
            r0 = this;
            java.lang.String r0 = r0.buyParams
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f40291id
            return r0
    }

    public final java.lang.String getLocalizedIntroOfferPeriod() {
            r0 = this;
            java.lang.String r0 = r0.localizedIntroOfferPeriod
            return r0
    }

    public final int getOfferType() {
            r0 = this;
            int r0 = r0.offerType
            return r0
    }

    public final java.lang.String getPriceForDisplay() {
            r0 = this;
            java.lang.String r0 = r0.priceForDisplay
            return r0
    }

    public final java.lang.String getPriceForDisplayTemplate() {
            r0 = this;
            java.lang.String r0 = r0.priceForDisplayTemplate
            return r0
    }

    public final int getProrationMode() {
            r0 = this;
            int r0 = r0.prorationMode
            return r0
    }

    public final int getReplacementMode() {
            r0 = this;
            int r0 = r0.replacementMode
            return r0
    }

    public final java.lang.String getSkuId() {
            r0 = this;
            java.lang.String r0 = r0.skuId
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final boolean isFamily() {
            r0 = this;
            boolean r0 = r0.isFamily
            return r0
    }

    public final boolean isStudent() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public final void setBuyParams(java.lang.String r1) {
            r0 = this;
            r0.buyParams = r1
            return
    }

    public final void setFamily(boolean r1) {
            r0 = this;
            r0.isFamily = r1
            return
    }

    public final void setId(java.lang.String r1) {
            r0 = this;
            r0.f40291id = r1
            return
    }

    public final void setLocalizedIntroOfferPeriod(java.lang.String r1) {
            r0 = this;
            r0.localizedIntroOfferPeriod = r1
            return
    }

    public final void setOfferType(int r1) {
            r0 = this;
            r0.offerType = r1
            return
    }

    public final void setPriceForDisplay(java.lang.String r1) {
            r0 = this;
            r0.priceForDisplay = r1
            return
    }

    public final void setPriceForDisplayTemplate(java.lang.String r1) {
            r0 = this;
            r0.priceForDisplayTemplate = r1
            return
    }

    public final void setProrationMode(int r1) {
            r0 = this;
            r0.prorationMode = r1
            return
    }

    public final void setReplacementMode(int r1) {
            r0 = this;
            r0.replacementMode = r1
            return
    }

    public final void setSkuId(java.lang.String r1) {
            r0 = this;
            r0.skuId = r1
            return
    }

    public final void setStudent(boolean r1) {
            r0 = this;
            r0.isStudent = r1
            return
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    public java.lang.String toString() {
            r8 = this;
            java.lang.String r0 = r8.title
            java.lang.String r1 = r8.skuId
            java.lang.String r2 = r8.priceForDisplay
            boolean r3 = r8.isFamily
            boolean r4 = r8.isStudent
            java.lang.String r8 = r8.buyParams
            java.lang.String r5 = "CommerceOffer(title="
            java.lang.String r6 = ", skuId="
            java.lang.String r7 = ", priceForDisplay="
            java.lang.StringBuilder r0 = A6.m.b(r5, r0, r6, r1, r7)
            r0.append(r2)
            java.lang.String r1 = ", isFamily="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", isStudent="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", buyParams="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = ")"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            return r8
    }
}
