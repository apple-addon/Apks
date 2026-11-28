package com.apple.mediaservices.amskit.marketing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0002'(B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\b\u0010\u0013\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0014\u001a\u00020\nJ\b\u0010\u0015\u001a\u0004\u0018\u00010\nJ\b\u0010\u0016\u001a\u0004\u0018\u00010\fJ\b\u0010\u0017\u001a\u0004\u0018\u00010\fJ\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ\b\u0010\u0019\u001a\u0004\u0018\u00010\fJ\b\u0010\u001a\u001a\u0004\u0018\u00010\fJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\fJ\b\u0010\u001e\u001a\u0004\u0018\u00010\u0000J\b\u0010\u001f\u001a\u0004\u0018\u00010\nJ\b\u0010 \u001a\u0004\u0018\u00010\fJ\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u0004\u0018\u00010$J\b\u0010%\u001a\u0004\u0018\u00010\fJ\b\u0010&\u001a\u0004\u0018\u00010\fR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemActionBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;", "getBuyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getCallToActionLabel", "", "getDisclaimerText", "getIsActiveSubscription", "", "getIsDefault", "getIsFamily", "getIsRecommended", "getLinkParams", "getMap", "getMetricsOverlay", "getOfferName", "getPriceDifferenceForDisplay", "getPriceForDisplay", "getProductCode", "getServiceTitle", "getServiceTypes", "", "getSubtitle", "getSuccessAction", "getTemplateParameters", "getTitle", "getType", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;", "getURL", "Ljava/net/URL;", "getValuePropositionDetails", "getValuePropositionInformation", "Type", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarketingItemAction {
    public static final com.apple.mediaservices.amskit.marketing.MarketingItemAction.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.MarketingItemAction internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "itemMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "actionMap", "make$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.marketing.MarketingItemAction> make$AMSKit_fullRelease(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r0 = this;
                java.lang.String r0 = "itemMap"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "actionMap"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r1.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$SPtr r0 = r0.copyToSharedPtr()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$SPtr r1 = r1.copyToSharedPtr()
                com.apple.mediaservices.amskit.bindings.ExpectedMarketingItemAction r0 = com.apple.mediaservices.amskit.bindings.MarketingItemAction.make(r0, r1)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.toExpected()
                boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L3d
                com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                java.lang.Object r0 = r0.getValue()
                com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = (com.apple.mediaservices.amskit.bindings.MarketingItemAction) r0
                com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.marketing.MarketingItemAction r2 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction
                kotlin.jvm.internal.l.d(r0)
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r2)
                return r0
            L3d:
                boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r1 == 0) goto L4e
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
                return r0
            L4e:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Buy", "ChannelLink", "Link", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type Buy = null;
        public static final com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type ChannelLink = null;
        public static final com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type Link = null;
        private final byte value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type[] $values() {
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r0 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.Buy
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r1 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.ChannelLink
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r2 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.Link
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type[] r0 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r0 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type
                java.lang.String r1 = "Buy"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.Buy = r0
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r0 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type
                java.lang.String r1 = "ChannelLink"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.ChannelLink = r0
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r0 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type
                java.lang.String r1 = "Link"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.Link = r0
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type[] r0 = $values()
                com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.$ENTRIES = r0
                return
        }

        private Type(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type> r0 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r1 = (com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type[] values() {
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type[] r0 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type[] r0 = (com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.marketing.MarketingItemAction$Companion r0 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.marketing.MarketingItemAction.Companion = r0
            return
    }

    public MarketingItemAction(com.apple.mediaservices.amskit.bindings.MarketingItemAction r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ java.lang.String a(com.apple.mediaservices.amskit.bindings.StringReferenceWrapper r0) {
            java.lang.String r0 = getServiceTypes$lambda$0(r0)
            return r0
    }

    private static final java.lang.String getServiceTypes$lambda$0(com.apple.mediaservices.amskit.bindings.StringReferenceWrapper r0) {
            java.lang.String r0 = r0.get()
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBuyParams() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getBuyParams()
            if (r0 == 0) goto Ld
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getCallToActionLabel() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getCallToActionLabel()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getDisclaimerText() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getDisclaimerText()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.MarketingItemAction getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            return r0
    }

    public final boolean getIsActiveSubscription() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            boolean r0 = r0.getIsActiveSubscription()
            return r0
    }

    public final boolean getIsDefault() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            boolean r0 = r0.getIsDefault()
            return r0
    }

    public final boolean getIsFamily() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            boolean r0 = r0.getIsFamily()
            return r0
    }

    public final boolean getIsRecommended() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            boolean r0 = r0.getIsRecommended()
            return r0
    }

    public final java.lang.String getLinkParams() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getLinkParams()
            java.lang.String r0 = r0.getString()
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getMap() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getMap()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getMetricsOverlay() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getMetricsOverlay()
            if (r0 == 0) goto Ld
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getOfferName() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getOfferName()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getPriceDifferenceForDisplay() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getPriceDifferenceForDisplay()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getPriceForDisplay() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getPriceForDisplay()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getProductCode() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getProductCode()
            java.lang.String r0 = r0.getString()
            return r0
    }

    public final java.lang.String getServiceTitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getServiceTitle()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.util.List<java.lang.String> getServiceTypes() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.StringReferenceWrapper r2 = r2.getServiceTypes()
            Fj.i r2 = com.apple.mediaservices.amskit.bindings.utils.PointerExtKt.fromPointerVector(r2)
            I.Z0 r0 = new I.Z0
            r1 = 2
            r0.<init>(r1)
            Fj.x r2 = Fj.t.H(r2, r0)
            java.util.List r2 = Fj.t.M(r2)
            return r2
    }

    public final java.lang.String getSubtitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getSubtitle()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final com.apple.mediaservices.amskit.marketing.MarketingItemAction getSuccessAction() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r1 = r1.getSuccessAction()
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            com.apple.mediaservices.amskit.marketing.MarketingItemAction r0 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction
            r0.<init>(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getTemplateParameters() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getTemplateParameters()
            if (r0 == 0) goto Ld
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getTitle()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type getType() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r3 = r3.internal
            byte r3 = r3.getType()
            hi.a r0 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.getEntries()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r1 = (com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type) r1
            byte r2 = r1.getValue$AMSKit_fullRelease()
            if (r2 != r3) goto Le
            return r1
        L21:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r3.<init>(r0)
            throw r3
    }

    public final java.net.URL getURL() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.AMSURL r0 = r0.getURL()
            if (r0 == 0) goto Ld
            java.net.URL r0 = r0.toURL$AMSKit_fullRelease()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getValuePropositionDetails() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getValuePropositionDetails()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getValuePropositionInformation() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getValuePropositionInformation()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }
}
