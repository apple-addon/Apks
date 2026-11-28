package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.marketing.MediaArtwork;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p295O1.C4294h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00003\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m26487d2 = {"com/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay", "", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "artwork", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;", "cropCode", "LO1/h;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "<init>", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;Ljava/lang/String;JLkotlin/jvm/internal/g;)V", "component1", "()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "component2", "()Ljava/lang/String;", "component3", "()J", "copy", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;Ljava/lang/String;J)Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay;", "", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "getArtwork", "Ljava/lang/String;", "getCropCode", "J", "getSize", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay {
    private final MediaArtwork artwork;
    private final String cropCode;
    private final long size;

    public /* synthetic */ ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(MediaArtwork mediaArtwork, String str, long j10, C19976g c19976g) {
        this(mediaArtwork, str, j10);
    }

    public static /* synthetic */ ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay copy$default(ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay, MediaArtwork mediaArtwork, String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mediaArtwork = serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.artwork;
        }
        if ((i10 & 2) != 0) {
            str = serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.cropCode;
        }
        if ((i10 & 4) != 0) {
            j10 = serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.size;
        }
        return serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.copy(mediaArtwork, str, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaArtwork getArtwork() {
        return this.artwork;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCropCode() {
        return this.cropCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay copy(MediaArtwork artwork, String cropCode, long size) {
        C19981l.m26525g(artwork, "artwork");
        C19981l.m26525g(cropCode, "cropCode");
        return new ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(artwork, cropCode, size, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay) {
            ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay = (ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay) other;
            return C19981l.m26521c(this.artwork, serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.artwork) && MediaArtwork.CropStyle.m32537equalsimpl0(this.cropCode, serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.cropCode) && this.size == serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.size;
        }
        return false;
    }

    public final MediaArtwork getArtwork() {
        return this.artwork;
    }

    public final String getCropCode() {
        return this.cropCode;
    }

    public final long getSize() {
        return this.size;
    }

    public int hashCode() {
        return Long.hashCode(this.size) + ((MediaArtwork.CropStyle.m32538hashCodeimpl(this.cropCode) + (this.artwork.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "ArtworkToDisplay(artwork=" + this.artwork + ", cropCode=" + ((Object) MediaArtwork.CropStyle.m32539toStringimpl(this.cropCode)) + ", size=" + ((Object) C4294h.m6478d(this.size)) + ')';
    }

    private ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(MediaArtwork artwork, String cropCode, long j10) {
        C19981l.m26525g(artwork, "artwork");
        C19981l.m26525g(cropCode, "cropCode");
        this.artwork = artwork;
        this.cropCode = cropCode;
        this.size = j10;
    }
}
