package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0003#$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0007J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0012J\u0006\u0010\u001a\u001a\u00020\u0007J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cJ\u0006\u0010\u001d\u001a\u00020\fJ\u0006\u0010\u001e\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bJ\u0016\u0010 \u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u001cR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "", "<init>", "()V", "_error", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;", "_cancelsPurchaseBatch", "", "_isPartial", "_invalidateURLBags", "_metrics", "", "", "_items", "", "Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;", "_itemErrors", "", "", "_didRequestPermission", "_permissionRequestIdentifier", "cancelsPurchaseBatch", "didRequestPermission", "error", "errorForItemIdentifier", "itemIdentifier", "isPartial", "items", "", "permissionRequestIdentifier", "shouldInvalidateURLBags", "metrics", "assetForFlavor", "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "desiredFlavorTypes", "Companion", "ErrorCode", "StoreErrorCondition", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseResponse {
    public static final com.apple.android.music.playback.player.mediasource.PurchaseResponse.Companion Companion = null;
    private static final java.lang.String TAG = "PurchaseResponse";
    private boolean _cancelsPurchaseBatch;
    private boolean _didRequestPermission;
    private com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition _error;
    private boolean _invalidateURLBags;
    private boolean _isPartial;
    private final java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition> _itemErrors;
    private final java.util.List<com.apple.android.music.playback.player.mediasource.PurchaseItem> _items;
    private java.util.Map<java.lang.String, ? extends java.lang.Object> _metrics;
    private java.lang.String _permissionRequestIdentifier;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005J9\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0012\"\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;", "", "<init>", "()V", "TAG", "", "fromProtocolDictionary", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "protocolDictionary", "", "fromError", "error", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;", "fromPermissionRequest", "permissionRequestIdentifier", "firstValueForKeys", "dictionary", "keys", "", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Object;", "longValueForAny", "", "value", "boolValueForAny", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private final boolean boolValueForAny(java.lang.Object r4) {
                r3 = this;
                boolean r3 = r4 instanceof java.lang.Boolean
                if (r3 == 0) goto Lb
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r3 = r4.booleanValue()
                return r3
            Lb:
                boolean r3 = r4 instanceof java.lang.Number
                r0 = 0
                r1 = 1
                if (r3 == 0) goto L1b
                java.lang.Number r4 = (java.lang.Number) r4
                int r3 = r4.intValue()
                if (r3 == 0) goto L1a
                return r1
            L1a:
                return r0
            L1b:
                boolean r3 = r4 instanceof java.lang.String
                if (r3 == 0) goto L35
                r3 = r4
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String r2 = "true"
                boolean r3 = Gj.w.y(r3, r2, r1)
                if (r3 != 0) goto L34
                java.lang.String r3 = "1"
                boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
                if (r3 == 0) goto L33
                goto L34
            L33:
                return r0
            L34:
                return r1
            L35:
                return r0
        }

        private final java.lang.Object firstValueForKeys(java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.lang.String... r4) {
                r2 = this;
                int r2 = r4.length
                r0 = 0
            L2:
                if (r0 >= r2) goto L10
                r1 = r4[r0]
                java.lang.Object r1 = r3.get(r1)
                if (r1 == 0) goto Ld
                return r1
            Ld:
                int r0 = r0 + 1
                goto L2
            L10:
                r2 = 0
                return r2
        }

        private final long longValueForAny(java.lang.Object r3) {
                r2 = this;
                boolean r2 = r3 instanceof java.lang.Long
                if (r2 == 0) goto Lb
                java.lang.Number r3 = (java.lang.Number) r3
                long r2 = r3.longValue()
                return r2
            Lb:
                boolean r2 = r3 instanceof java.lang.Integer
                if (r2 == 0) goto L17
                java.lang.Number r3 = (java.lang.Number) r3
                int r2 = r3.intValue()
                long r2 = (long) r2
                return r2
            L17:
                boolean r2 = r3 instanceof java.lang.String
                r0 = 0
                if (r2 == 0) goto L2b
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Long r2 = Gj.v.r(r3)
                if (r2 == 0) goto L2a
                long r2 = r2.longValue()
                return r2
            L2a:
                return r0
            L2b:
                boolean r2 = r3 instanceof java.lang.Number
                if (r2 == 0) goto L36
                java.lang.Number r3 = (java.lang.Number) r3
                long r2 = r3.longValue()
                return r2
            L36:
                return r0
        }

        public final com.apple.android.music.playback.player.mediasource.PurchaseResponse fromError(com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition r2) {
                r1 = this;
                java.lang.String r1 = "error"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse r1 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse
                r0 = 0
                r1.<init>(r0)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_error$p(r1, r2)
                r0 = 0
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_cancelsPurchaseBatch$p(r1, r0)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r2.getCode()
                r2.getDescription()
                r2.getExtErrorCode()
                java.util.Objects.toString(r0)
                return r1
        }

        public final com.apple.android.music.playback.player.mediasource.PurchaseResponse fromPermissionRequest(java.lang.String r3) {
                r2 = this;
                java.lang.String r2 = "permissionRequestIdentifier"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse r2 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse
                r0 = 0
                r2.<init>(r0)
                r1 = 1
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_didRequestPermission$p(r2, r1)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_error$p(r2, r0)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_permissionRequestIdentifier$p(r2, r3)
                r3 = 0
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_cancelsPurchaseBatch$p(r2, r3)
                return r2
        }

        public final com.apple.android.music.playback.player.mediasource.PurchaseResponse fromProtocolDictionary(java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
                r7 = this;
                com.apple.android.music.playback.player.mediasource.PurchaseResponse r0 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse
                r1 = 0
                r0.<init>(r1)
                r2 = 0
                if (r8 == 0) goto La9
                java.lang.String r4 = "metrics"
                boolean r5 = r8.containsKey(r4)
                if (r5 == 0) goto L21
                java.lang.Object r4 = r8.get(r4)
                boolean r5 = r4 instanceof java.util.Map
                if (r5 == 0) goto L1d
                java.util.Map r4 = (java.util.Map) r4
                goto L1e
            L1d:
                r4 = r1
            L1e:
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_metrics$p(r0, r4)
            L21:
                java.lang.String r4 = "cancel-purchase-batch"
                java.lang.Object r4 = r8.get(r4)
                boolean r4 = r7.boolValueForAny(r4)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_cancelsPurchaseBatch$p(r0, r4)
                java.lang.String r4 = "trigger-download"
                java.lang.Object r4 = r8.get(r4)
                boolean r4 = r7.boolValueForAny(r4)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_isPartial$p(r0, r4)
                java.lang.String r4 = "invalidate-url-bags"
                java.lang.Object r4 = r8.get(r4)
                boolean r4 = r7.boolValueForAny(r4)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_invalidateURLBags$p(r0, r4)
                java.lang.String r4 = "failureType"
                java.lang.Object r4 = r8.get(r4)
                long r4 = r7.longValueForAny(r4)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$get_cancelsPurchaseBatch$p(r0)
                int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r2 != 0) goto L5f
                boolean r2 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$get_cancelsPurchaseBatch$p(r0)
                if (r2 == 0) goto L6b
            L5f:
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r2 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r3 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.ITUNES_STORE_ERROR
                java.lang.String r6 = "iTunesStoreError"
                r2.<init>(r3, r6, r4)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_error$p(r0, r2)
            L6b:
                java.lang.String r2 = "items"
                java.lang.String r3 = "songList"
                java.lang.String[] r2 = new java.lang.String[]{r2, r3}
                java.lang.Object r7 = r7.firstValueForKeys(r8, r2)
                boolean r8 = r7 instanceof java.util.List
                if (r8 == 0) goto L7e
                java.util.List r7 = (java.util.List) r7
                goto L7f
            L7e:
                r7 = r1
            L7f:
                if (r7 == 0) goto La8
                java.util.Iterator r7 = r7.iterator()
            L85:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto La8
                java.lang.Object r8 = r7.next()
                boolean r2 = r8 instanceof java.util.Map
                if (r2 == 0) goto L85
                if (r8 == 0) goto L98
                java.util.Map r8 = (java.util.Map) r8
                goto L99
            L98:
                r8 = r1
            L99:
                if (r8 == 0) goto L85
                com.apple.android.music.playback.player.mediasource.PurchaseItem r2 = new com.apple.android.music.playback.player.mediasource.PurchaseItem
                r2.<init>(r8)
                java.util.List r8 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$get_items$p(r0)
                r8.add(r2)
                goto L85
            La8:
                return r0
            La9:
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r7 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r8 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.UNKNOWN
                java.lang.String r1 = "Unknown error"
                r7.<init>(r8, r1, r2)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.access$set_error$p(r0, r7)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "ITUNES_STORE_ERROR", "PLATFORM", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ErrorCode extends java.lang.Enum<com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode[] $VALUES = null;
        public static final com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode ITUNES_STORE_ERROR = null;
        public static final com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode PLATFORM = null;
        public static final com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode UNKNOWN = null;

        private static final /* synthetic */ com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode[] $values() {
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.UNKNOWN
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.ITUNES_STORE_ERROR
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r2 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.PLATFORM
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode[] r0 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.UNKNOWN = r0
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode
                java.lang.String r1 = "ITUNES_STORE_ERROR"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.ITUNES_STORE_ERROR = r0
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode
                java.lang.String r1 = "PLATFORM"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.PLATFORM = r0
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode[] r0 = $values()
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.$ENTRIES = r0
                return
        }

        private ErrorCode(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode> getEntries() {
                hi.a r0 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.$ENTRIES
                return r0
        }

        public static com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode> r0 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = (com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode) r1
                return r1
        }

        public static com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode[] values() {
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode[] r0 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode[] r0 = (com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;", "", "code", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;", "description", "", "extErrorCode", "", "<init>", "(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V", "getCode", "()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;", "getDescription", "()Ljava/lang/String;", "getExtErrorCode", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StoreErrorCondition {
        private final com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode code;
        private final java.lang.String description;
        private final long extErrorCode;

        public StoreErrorCondition(com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode r2, java.lang.String r3, long r4) {
                r1 = this;
                java.lang.String r0 = "code"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.code = r2
                r1.description = r3
                r1.extErrorCode = r4
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition copy$default(com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition r0, com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode r1, java.lang.String r2, long r3, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = r0.code
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                java.lang.String r2 = r0.description
            Lc:
                r5 = r5 & 4
                if (r5 == 0) goto L12
                long r3 = r0.extErrorCode
            L12:
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode component1() {
                r0 = this;
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r0.code
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.description
                return r0
        }

        public final long component3() {
                r2 = this;
                long r0 = r2.extErrorCode
                return r0
        }

        public final com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition copy(com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode r1, java.lang.String r2, long r3) {
                r0 = this;
                java.lang.String r0 = "code"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r0 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition
                r0.<init>(r1, r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r6 = (com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition) r6
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = r5.code
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r3 = r6.code
                if (r1 == r3) goto L13
                return r2
            L13:
                java.lang.String r1 = r5.description
                java.lang.String r3 = r6.description
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                long r3 = r5.extErrorCode
                long r5 = r6.extErrorCode
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 == 0) goto L27
                return r2
            L27:
                return r0
        }

        public final com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode getCode() {
                r0 = this;
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r0.code
                return r0
        }

        public final java.lang.String getDescription() {
                r0 = this;
                java.lang.String r0 = r0.description
                return r0
        }

        public final long getExtErrorCode() {
                r2 = this;
                long r0 = r2.extErrorCode
                return r0
        }

        public int hashCode() {
                r3 = this;
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r3.code
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r3.description
                if (r1 != 0) goto Le
                r1 = 0
                goto L12
            Le:
                int r1 = r1.hashCode()
            L12:
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.extErrorCode
                int r3 = java.lang.Long.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r5 = this;
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r5.code
                java.lang.String r1 = r5.description
                long r2 = r5.extErrorCode
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r4 = "StoreErrorCondition(code="
                r5.<init>(r4)
                r5.append(r0)
                java.lang.String r0 = ", description="
                r5.append(r0)
                r5.append(r1)
                java.lang.String r0 = ", extErrorCode="
                r5.append(r0)
                java.lang.String r0 = ")"
                java.lang.String r5 = F9.k.b(r2, r0, r5)
                return r5
        }
    }

    static {
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$Companion r0 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse.Companion = r0
            return
    }

    private PurchaseResponse() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1._items = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1._itemErrors = r0
            java.lang.String r0 = ""
            r1._permissionRequestIdentifier = r0
            return
    }

    public /* synthetic */ PurchaseResponse(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ boolean access$get_cancelsPurchaseBatch$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0) {
            boolean r0 = r0._cancelsPurchaseBatch
            return r0
    }

    public static final /* synthetic */ java.util.List access$get_items$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0) {
            java.util.List<com.apple.android.music.playback.player.mediasource.PurchaseItem> r0 = r0._items
            return r0
    }

    public static final /* synthetic */ void access$set_cancelsPurchaseBatch$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0, boolean r1) {
            r0._cancelsPurchaseBatch = r1
            return
    }

    public static final /* synthetic */ void access$set_didRequestPermission$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0, boolean r1) {
            r0._didRequestPermission = r1
            return
    }

    public static final /* synthetic */ void access$set_error$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0, com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition r1) {
            r0._error = r1
            return
    }

    public static final /* synthetic */ void access$set_invalidateURLBags$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0, boolean r1) {
            r0._invalidateURLBags = r1
            return
    }

    public static final /* synthetic */ void access$set_isPartial$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0, boolean r1) {
            r0._isPartial = r1
            return
    }

    public static final /* synthetic */ void access$set_metrics$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0, java.util.Map r1) {
            r0._metrics = r1
            return
    }

    public static final /* synthetic */ void access$set_permissionRequestIdentifier$p(com.apple.android.music.playback.player.mediasource.PurchaseResponse r0, java.lang.String r1) {
            r0._permissionRequestIdentifier = r1
            return
    }

    public final com.apple.android.music.playback.player.mediasource.PurchaseAsset assetForFlavor(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "desiredFlavorTypes"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<com.apple.android.music.playback.player.mediasource.PurchaseItem> r1 = r1._items
            java.lang.Object r1 = p042bi.v.d0(r1)
            com.apple.android.music.playback.player.mediasource.PurchaseItem r1 = (com.apple.android.music.playback.player.mediasource.PurchaseItem) r1
            if (r1 != 0) goto L11
            r1 = 0
            return r1
        L11:
            java.util.Iterator r2 = r2.iterator()
        L15:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r0 = r1.assetForFlavor(r0)
            if (r0 == 0) goto L15
            return r0
        L28:
            java.util.List r1 = r1.assets()
            java.lang.Object r1 = p042bi.v.d0(r1)
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r1 = (com.apple.android.music.playback.player.mediasource.PurchaseAsset) r1
            return r1
    }

    public final boolean cancelsPurchaseBatch() {
            r0 = this;
            boolean r0 = r0._cancelsPurchaseBatch
            return r0
    }

    public final boolean didRequestPermission() {
            r0 = this;
            boolean r0 = r0._didRequestPermission
            return r0
    }

    public final com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition error() {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r0 = r0._error
            return r0
    }

    public final com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition errorForItemIdentifier(long r1) {
            r0 = this;
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition> r0 = r0._itemErrors
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r0 = (com.apple.android.music.playback.player.mediasource.PurchaseResponse.StoreErrorCondition) r0
            return r0
    }

    public final boolean isPartial() {
            r0 = this;
            boolean r0 = r0._isPartial
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.mediasource.PurchaseItem> items() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.mediasource.PurchaseItem> r0 = r0._items
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> metrics() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0._metrics
            return r0
    }

    public final java.lang.String permissionRequestIdentifier() {
            r0 = this;
            java.lang.String r0 = r0._permissionRequestIdentifier
            return r0
    }

    public final boolean shouldInvalidateURLBags() {
            r0 = this;
            boolean r0 = r0._invalidateURLBags
            return r0
    }
}
