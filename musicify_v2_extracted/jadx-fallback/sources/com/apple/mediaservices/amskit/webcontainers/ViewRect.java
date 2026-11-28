package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "", "origin", "Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;", "size", "Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;)V", "getOrigin", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;", "getSize", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewRect {
    public static final com.apple.mediaservices.amskit.webcontainers.ViewRect.Companion Companion = null;
    private final com.apple.mediaservices.amskit.webcontainers.ViewPoint origin;
    private final com.apple.mediaservices.amskit.webcontainers.ViewSize size;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;", "", "<init>", "()V", "empty", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.webcontainers.ViewRect empty() {
                r4 = this;
                com.apple.mediaservices.amskit.webcontainers.ViewRect r4 = new com.apple.mediaservices.amskit.webcontainers.ViewRect
                com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = new com.apple.mediaservices.amskit.webcontainers.ViewPoint
                r1 = 0
                r0.<init>(r1, r1)
                com.apple.mediaservices.amskit.webcontainers.ViewSize r3 = new com.apple.mediaservices.amskit.webcontainers.ViewSize
                r3.<init>(r1, r1)
                r4.<init>(r0, r3)
                return r4
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.ViewRect$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRect$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.ViewRect.Companion = r0
            return
    }

    public ViewRect(com.apple.mediaservices.amskit.webcontainers.ViewPoint r2, com.apple.mediaservices.amskit.webcontainers.ViewSize r3) {
            r1 = this;
            java.lang.String r0 = "origin"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "size"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.origin = r2
            r1.size = r3
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ViewRect copy$default(com.apple.mediaservices.amskit.webcontainers.ViewRect r0, com.apple.mediaservices.amskit.webcontainers.ViewPoint r1, com.apple.mediaservices.amskit.webcontainers.ViewSize r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r1 = r0.origin
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.mediaservices.amskit.webcontainers.ViewSize r2 = r0.size
        Lc:
            com.apple.mediaservices.amskit.webcontainers.ViewRect r0 = r0.copy(r1, r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.ViewPoint component1() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = r0.origin
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.ViewSize component2() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.ViewSize r0 = r0.size
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.ViewRect copy(com.apple.mediaservices.amskit.webcontainers.ViewPoint r1, com.apple.mediaservices.amskit.webcontainers.ViewSize r2) {
            r0 = this;
            java.lang.String r0 = "origin"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "size"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.ViewRect r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRect
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.webcontainers.ViewRect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.webcontainers.ViewRect r5 = (com.apple.mediaservices.amskit.webcontainers.ViewRect) r5
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r1 = r4.origin
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r3 = r5.origin
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.mediaservices.amskit.webcontainers.ViewSize r4 = r4.size
            com.apple.mediaservices.amskit.webcontainers.ViewSize r5 = r5.size
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.ViewPoint getOrigin() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = r0.origin
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.ViewSize getSize() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.ViewSize r0 = r0.size
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = r1.origin
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.mediaservices.amskit.webcontainers.ViewSize r1 = r1.size
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewRect(origin="
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r1 = r2.origin
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            com.apple.mediaservices.amskit.webcontainers.ViewSize r2 = r2.size
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
