package com.apple.mediaservices.amskit.marketing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\nJ\u0006\u0010\u0017\u001a\u00020\u000eJ\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0019\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014J\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/MarketingItem;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MarketingItem;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MarketingItem;", "getActions", "", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "getArtwork", "", "", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "getBadge", "getCampaignID", "getIdentifier", "getMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPlacement", "getRelatedContent", "getServiceType", "getSubtitle", "getTemplateID", "getTemplateParameters", "getTitle", "getType", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarketingItem {
    public static final com.apple.mediaservices.amskit.marketing.MarketingItem.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.MarketingItem internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItem$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "make$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.marketing.MarketingItem> make$AMSKit_fullRelease(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r1 = "map"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$SPtr r1 = r1.copyToSharedPtr()
                com.apple.mediaservices.amskit.bindings.ExpectedMarketingItem r1 = com.apple.mediaservices.amskit.bindings.MarketingItem.make(r1)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r2 == 0) goto L30
                com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
                java.lang.Object r1 = r1.getValue()
                com.apple.mediaservices.amskit.bindings.MarketingItem r1 = (com.apple.mediaservices.amskit.bindings.MarketingItem) r1
                com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.marketing.MarketingItem r0 = new com.apple.mediaservices.amskit.marketing.MarketingItem
                kotlin.jvm.internal.l.d(r1)
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r2.success(r0)
                return r1
            L30:
                boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r2 == 0) goto L41
                com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
                com.apple.mediaservices.amskit.AMSException r1 = r1.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
                return r1
            L41:
                ai.n r1 = new ai.n
                r1.<init>()
                throw r1
        }
    }

    static {
            com.apple.mediaservices.amskit.marketing.MarketingItem$Companion r0 = new com.apple.mediaservices.amskit.marketing.MarketingItem$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.marketing.MarketingItem.Companion = r0
            return
    }

    public MarketingItem(com.apple.mediaservices.amskit.bindings.MarketingItem r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap a(com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = getRelatedContent$lambda$2(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getRelatedContent$lambda$2(com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.get()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.marketing.MarketingItemAction> getActions() {
            r5 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r5 = r5.internal
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r5 = r5.getActions()
            if (r5 != 0) goto Lb
            bi.x r5 = p042bi.x.f36258a
            return r5
        Lb:
            long r0 = r5.limit()
            ui.i r0 = p425ui.j.o(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L22:
            r2 = r0
            ui.h r2 = (p425ui.h) r2
            boolean r2 = r2.f76989c
            if (r2 == 0) goto L44
            r2 = r0
            bi.E r2 = (p042bi.E) r2
            long r2 = r2.a()
            com.apple.mediaservices.amskit.marketing.MarketingItemAction r4 = new com.apple.mediaservices.amskit.marketing.MarketingItemAction
            org.bytedeco.javacpp.Pointer r2 = r5.getPointer(r2)
            java.lang.String r3 = "getPointer(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.mediaservices.amskit.bindings.MarketingItemAction r2 = (com.apple.mediaservices.amskit.bindings.MarketingItemAction) r2
            r4.<init>(r2)
            r1.add(r4)
            goto L22
        L44:
            return r1
    }

    public final java.util.Map<java.lang.String, com.apple.mediaservices.amskit.marketing.MediaArtwork> getArtwork() {
            r5 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r5 = r5.internal
            com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap r5 = r5.getArtwork()
            java.lang.String r0 = "getArtwork(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            int r0 = p042bi.G.n(r0)
            r1 = 16
            if (r0 >= r1) goto L1a
            r0 = r1
        L1a:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L23:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r5.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Object r3 = r0.getFirst()
            com.apple.mediaservices.amskit.marketing.MediaArtwork r4 = new com.apple.mediaservices.amskit.marketing.MediaArtwork
            java.lang.Object r0 = r0.getSecond()
            com.apple.mediaservices.amskit.bindings.MediaArtwork r0 = (com.apple.mediaservices.amskit.bindings.MediaArtwork) r0
            r4.<init>(r0)
            r2.<init>(r3, r4)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r1.put(r0, r2)
            goto L23
        L4f:
            return r1
    }

    public final java.lang.String getBadge() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getBadge()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getCampaignID() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getCampaignID()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getIdentifier() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getIdentifier()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.MarketingItem getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getMap() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getMap()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final java.lang.String getPlacement() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getPlacement()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> getRelatedContent() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper r2 = r2.getRelatedContent()
            Fj.i r2 = com.apple.mediaservices.amskit.bindings.utils.PointerExtKt.fromPointerVector(r2)
            I.Y0 r0 = new I.Y0
            r1 = 5
            r0.<init>(r1)
            Fj.x r2 = Fj.t.H(r2, r0)
            java.util.List r2 = Fj.t.M(r2)
            return r2
    }

    public final java.lang.String getServiceType() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getServiceType()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final java.lang.String getSubtitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getSubtitle()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getTemplateID() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getTemplateID()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getTemplateParameters() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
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
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getTitle()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final java.lang.String getType() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MarketingItem r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getType()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getString()
            return r0
        Ld:
            r0 = 0
            return r0
    }
}
