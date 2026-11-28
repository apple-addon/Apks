package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"com/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay", "", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "artwork", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "cropCode", "LO1/h;", "size", "<init>", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;Ljava/lang/String;JLkotlin/jvm/internal/g;)V", "component1", "()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "component2", "()Ljava/lang/String;", "component3", "()J", "copy", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;Ljava/lang/String;J)Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay;", "", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "getArtwork", "Ljava/lang/String;", "getCropCode", "J", "getSize", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay {
    private final com.apple.mediaservices.amskit.marketing.MediaArtwork artwork;
    private final java.lang.String cropCode;
    private final long size;

    private ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(com.apple.mediaservices.amskit.marketing.MediaArtwork r2, java.lang.String r3, long r4) {
            r1 = this;
            java.lang.String r0 = "artwork"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "cropCode"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.artwork = r2
            r1.cropCode = r3
            r1.size = r4
            return
    }

    public /* synthetic */ ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(com.apple.mediaservices.amskit.marketing.MediaArtwork r1, java.lang.String r2, long r3, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay copy$default(com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay r0, com.apple.mediaservices.amskit.marketing.MediaArtwork r1, java.lang.String r2, long r3, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r0.artwork
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.cropCode
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L12
            long r3 = r0.size
        L12:
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final com.apple.mediaservices.amskit.marketing.MediaArtwork component1() {
            r0 = this;
            com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r0.artwork
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.cropCode
            return r0
    }

    public final long component3() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay copy(com.apple.mediaservices.amskit.marketing.MediaArtwork r7, java.lang.String r8, long r9) {
            r6 = this;
            java.lang.String r6 = "artwork"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "cropCode"
            kotlin.jvm.internal.l.g(r8, r6)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay
            r5 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay
            r2 = 0
            if (r1 != 0) goto La
            goto L21
        La:
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay r6 = (com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay) r6
            com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r5.artwork
            com.apple.mediaservices.amskit.marketing.MediaArtwork r3 = r6.artwork
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            goto L21
        L17:
            java.lang.String r1 = r5.cropCode
            java.lang.String r3 = r6.cropCode
            boolean r1 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.m232equalsimpl0(r1, r3)
            if (r1 != 0) goto L22
        L21:
            return r2
        L22:
            long r3 = r5.size
            long r5 = r6.size
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public final com.apple.mediaservices.amskit.marketing.MediaArtwork getArtwork() {
            r0 = this;
            com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r0.artwork
            return r0
    }

    public final java.lang.String getCropCode() {
            r0 = this;
            java.lang.String r0 = r0.cropCode
            return r0
    }

    public final long getSize() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    public int hashCode() {
            r4 = this;
            com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r4.artwork
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r4.cropCode
            int r1 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.m233hashCodeimpl(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            long r2 = r4.size
            int r4 = java.lang.Long.hashCode(r2)
            int r4 = r4 + r1
            return r4
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ArtworkToDisplay(artwork="
            r0.<init>(r1)
            com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r3.artwork
            r0.append(r1)
            java.lang.String r1 = ", cropCode="
            r0.append(r1)
            java.lang.String r1 = r3.cropCode
            java.lang.String r1 = com.apple.mediaservices.amskit.marketing.MediaArtwork.CropStyle.m234toStringimpl(r1)
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            long r1 = r3.size
            java.lang.String r3 = O1.h.d(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
