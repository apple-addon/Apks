package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;", "", "native", "", "<init>", "(Ljava/lang/String;IB)V", "getNative$AMSKit_fullRelease", "()B", "All", "Apps", "Books", "Music", "Podcasts", "Video", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum RatingsInfoMediaType extends java.lang.Enum<com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[] $VALUES = null;
    public static final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType All = null;
    public static final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType Apps = null;
    public static final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType Books = null;
    public static final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Companion Companion = null;
    public static final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType Music = null;
    public static final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType Podcasts = null;
    public static final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType Video = null;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private final byte f17native;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType$Companion;", "", "<init>", "()V", "fromNative", "Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;", "value", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType fromNative(byte r3) {
                r2 = this;
                hi.a r2 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.getEntries()
                java.util.Iterator r2 = r2.iterator()
            L8:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1b
                java.lang.Object r0 = r2.next()
                com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = (com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType) r0
                byte r1 = r0.getNative$AMSKit_fullRelease()
                if (r1 != r3) goto L8
                return r0
            L1b:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                java.lang.String r3 = "Collection contains no element matching the predicate."
                r2.<init>(r3)
                throw r2
        }
    }

    private static final /* synthetic */ com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[] $values() {
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.All
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r1 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Apps
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r2 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Books
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r3 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Music
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r4 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Podcasts
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r5 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Video
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[] r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType
            java.lang.String r1 = "All"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.All = r0
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType
            java.lang.String r1 = "Apps"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Apps = r0
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType
            java.lang.String r1 = "Books"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Books = r0
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType
            java.lang.String r1 = "Music"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Music = r0
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType
            java.lang.String r1 = "Podcasts"
            r2 = 4
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Podcasts = r0
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType
            java.lang.String r1 = "Video"
            r2 = 5
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Video = r0
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[] r0 = $values()
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.$ENTRIES = r0
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType$Companion r0 = new com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Companion = r0
            return
    }

    private RatingsInfoMediaType(java.lang.String r1, int r2, byte r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f17native = r3
            return
    }

    public static p169hi.a<com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType> getEntries() {
            hi.a r0 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType> r0 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r1 = (com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType) r1
            return r1
    }

    public static com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[] values() {
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[] r0 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[] r0 = (com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType[]) r0
            return r0
    }

    public final byte getNative$AMSKit_fullRelease() {
            r0 = this;
            byte r0 = r0.f17native
            return r0
    }
}
