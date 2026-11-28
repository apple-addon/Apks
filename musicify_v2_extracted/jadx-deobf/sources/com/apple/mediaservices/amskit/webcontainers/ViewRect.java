package com.apple.mediaservices.amskit.webcontainers;

import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "", TtmlNode.ATTR_TTS_ORIGIN, "Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;)V", "getOrigin", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;", "getSize", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ViewRect {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ViewPoint origin;
    private final ViewSize size;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;", "", "<init>", "()V", "empty", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ViewRect empty() {
            return new ViewRect(new ViewPoint(0.0d, 0.0d), new ViewSize(0.0d, 0.0d));
        }

        private Companion() {
        }
    }

    public ViewRect(ViewPoint origin, ViewSize size) {
        C19981l.m26525g(origin, "origin");
        C19981l.m26525g(size, "size");
        this.origin = origin;
        this.size = size;
    }

    public static /* synthetic */ ViewRect copy$default(ViewRect viewRect, ViewPoint viewPoint, ViewSize viewSize, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            viewPoint = viewRect.origin;
        }
        if ((i10 & 2) != 0) {
            viewSize = viewRect.size;
        }
        return viewRect.copy(viewPoint, viewSize);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ViewPoint getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ViewSize getSize() {
        return this.size;
    }

    public final ViewRect copy(ViewPoint origin, ViewSize size) {
        C19981l.m26525g(origin, "origin");
        C19981l.m26525g(size, "size");
        return new ViewRect(origin, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewRect)) {
            return false;
        }
        ViewRect viewRect = (ViewRect) other;
        return C19981l.m26521c(this.origin, viewRect.origin) && C19981l.m26521c(this.size, viewRect.size);
    }

    public final ViewPoint getOrigin() {
        return this.origin;
    }

    public final ViewSize getSize() {
        return this.size;
    }

    public int hashCode() {
        return this.size.hashCode() + (this.origin.hashCode() * 31);
    }

    public String toString() {
        return "ViewRect(origin=" + this.origin + ", size=" + this.size + ')';
    }
}
