package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;", "", "native", "", "<init>", "(Ljava/lang/String;IB)V", "getNative$AMSKit_fullRelease", "()B", "Video", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AgeGroupContentPolicyMediaType extends java.lang.Enum<com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[] $VALUES = null;
    public static final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.Companion Companion = null;
    public static final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType Video = null;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private final byte f15native;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType$Companion;", "", "<init>", "()V", "fromNative", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;", "value", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType fromNative(byte r3) {
                r2 = this;
                hi.a r2 = com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.getEntries()
                java.util.Iterator r2 = r2.iterator()
            L8:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1b
                java.lang.Object r0 = r2.next()
                com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType r0 = (com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType) r0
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

    private static final /* synthetic */ com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[] $values() {
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType r0 = com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.Video
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[] r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[]{r0}
            return r0
    }

    static {
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType
            java.lang.String r1 = "Video"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.Video = r0
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[] r0 = $values()
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.$ENTRIES = r0
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType$Companion r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.Companion = r0
            return
    }

    private AgeGroupContentPolicyMediaType(java.lang.String r1, int r2, byte r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f15native = r3
            return
    }

    public static p169hi.a<com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType> getEntries() {
            hi.a r0 = com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType> r0 = com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType r1 = (com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType) r1
            return r1
    }

    public static com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[] values() {
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[] r0 = com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[] r0 = (com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType[]) r0
            return r0
    }

    public final byte getNative$AMSKit_fullRelease() {
            r0 = this;
            byte r0 = r0.f15native
            return r0
    }
}
