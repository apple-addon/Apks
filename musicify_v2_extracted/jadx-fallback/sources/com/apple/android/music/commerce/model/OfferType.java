package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/apple/android/music/commerce/model/OfferType;", "", "offerType", "", "<init>", "(Ljava/lang/String;II)V", "getOfferType", "()I", "NO_OFFER", "FREE_TRIAL", "INTRO_OFFER", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum OfferType extends java.lang.Enum<com.apple.android.music.commerce.model.OfferType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.commerce.model.OfferType[] $VALUES = null;
    public static final com.apple.android.music.commerce.model.OfferType.Companion Companion = null;
    public static final com.apple.android.music.commerce.model.OfferType FREE_TRIAL = null;
    public static final com.apple.android.music.commerce.model.OfferType INTRO_OFFER = null;
    public static final com.apple.android.music.commerce.model.OfferType NO_OFFER = null;
    private final int offerType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/model/OfferType$Companion;", "", "<init>", "()V", "getOffer", "Lcom/apple/android/music/commerce/model/OfferType;", "offerId", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.commerce.model.OfferType getOffer(int r6) {
                r5 = this;
                com.apple.android.music.commerce.model.OfferType r5 = com.apple.android.music.commerce.model.OfferType.NO_OFFER
                com.apple.android.music.commerce.model.OfferType[] r0 = com.apple.android.music.commerce.model.OfferType.values()
                int r1 = r0.length
                r2 = 0
            L8:
                if (r2 >= r1) goto L16
                r3 = r0[r2]
                int r4 = r3.getOfferType()
                if (r4 != r6) goto L13
                r5 = r3
            L13:
                int r2 = r2 + 1
                goto L8
            L16:
                return r5
        }
    }

    private static final /* synthetic */ com.apple.android.music.commerce.model.OfferType[] $values() {
            com.apple.android.music.commerce.model.OfferType r0 = com.apple.android.music.commerce.model.OfferType.NO_OFFER
            com.apple.android.music.commerce.model.OfferType r1 = com.apple.android.music.commerce.model.OfferType.FREE_TRIAL
            com.apple.android.music.commerce.model.OfferType r2 = com.apple.android.music.commerce.model.OfferType.INTRO_OFFER
            com.apple.android.music.commerce.model.OfferType[] r0 = new com.apple.android.music.commerce.model.OfferType[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.commerce.model.OfferType r0 = new com.apple.android.music.commerce.model.OfferType
            java.lang.String r1 = "NO_OFFER"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.commerce.model.OfferType.NO_OFFER = r0
            com.apple.android.music.commerce.model.OfferType r0 = new com.apple.android.music.commerce.model.OfferType
            java.lang.String r1 = "FREE_TRIAL"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.commerce.model.OfferType.FREE_TRIAL = r0
            com.apple.android.music.commerce.model.OfferType r0 = new com.apple.android.music.commerce.model.OfferType
            java.lang.String r1 = "INTRO_OFFER"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.commerce.model.OfferType.INTRO_OFFER = r0
            com.apple.android.music.commerce.model.OfferType[] r0 = $values()
            com.apple.android.music.commerce.model.OfferType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.commerce.model.OfferType.$ENTRIES = r0
            com.apple.android.music.commerce.model.OfferType$Companion r0 = new com.apple.android.music.commerce.model.OfferType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.OfferType.Companion = r0
            return
    }

    private OfferType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.offerType = r3
            return
    }

    public static p169hi.a<com.apple.android.music.commerce.model.OfferType> getEntries() {
            hi.a r0 = com.apple.android.music.commerce.model.OfferType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.commerce.model.OfferType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.commerce.model.OfferType> r0 = com.apple.android.music.commerce.model.OfferType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.commerce.model.OfferType r1 = (com.apple.android.music.commerce.model.OfferType) r1
            return r1
    }

    public static com.apple.android.music.commerce.model.OfferType[] values() {
            com.apple.android.music.commerce.model.OfferType[] r0 = com.apple.android.music.commerce.model.OfferType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.commerce.model.OfferType[] r0 = (com.apple.android.music.commerce.model.OfferType[]) r0
            return r0
    }

    public final int getOfferType() {
            r0 = this;
            int r0 = r0.offerType
            return r0
    }
}
