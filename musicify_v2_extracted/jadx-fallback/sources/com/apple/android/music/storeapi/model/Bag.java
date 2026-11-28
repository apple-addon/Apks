package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001?B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0002JA\u0010!\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010$\u001a\u0004\u0018\u0001H\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&H\u0002¢\u0006\u0002\u0010'J!\u0010!\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\u0006\u0010$\u001a\u0002H\"2\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0002\u0010)J'\u0010!\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\u0006\u0010$\u001a\u0002H\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0003J'\u0010.\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&H\u0007¢\u0006\u0002\u0010/J!\u00100\u001a\u0002012\u0006\u0010$\u001a\u0002012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0004\u0018\u00010\u00032\u0006\u0010-\u001a\u00020\u0003J\u0016\u00104\u001a\u0002012\u0006\u0010-\u001a\u00020\u00032\u0006\u0010$\u001a\u000201J\u000e\u00105\u001a\u0002062\u0006\u0010-\u001a\u00020\u0003J&\u00107\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H80\u0007\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u001082\u0006\u0010-\u001a\u00020\u0003J\u0006\u00109\u001a\u000206J\u000e\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020\u0000J\b\u0010>\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006@"}, d2 = {"Lcom/apple/android/music/storeapi/model/Bag;", "", "json", "", "<init>", "(Ljava/lang/String;)V", "rawModel", "", "source", "Lcom/apple/android/music/storeapi/model/Bag$Source;", "getSource", "()Lcom/apple/android/music/storeapi/model/Bag$Source;", "setSource", "(Lcom/apple/android/music/storeapi/model/Bag$Source;)V", "maxAge", "", "getMaxAge", "()J", "setMaxAge", "(J)V", "accountIdentifier", "getAccountIdentifier", "setAccountIdentifier", "storeFrontIdentifier", "getStoreFrontIdentifier", "()Ljava/lang/String;", "setStoreFrontIdentifier", "varyHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getVaryHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setVaryHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "valueFromPath", "T", "model", "defaultValue", "keys", "", "(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;", "path", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;", "uriFromPath", "Landroid/net/Uri;", "key", "urlFromPath", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "intFromPath", "", "(I[Ljava/lang/String;)I", "urlFromKey", "intFromKey", "containsKey", "", "dictionaryValueForKey", "U", "expired", "equals", "other", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "clone", "toString", "Source", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bag {
    private long accountIdentifier;
    private java.lang.String json;
    private long maxAge;
    private java.util.Map<java.lang.String, ? extends java.lang.Object> rawModel;
    private com.apple.android.music.storeapi.model.Bag.Source source;
    private java.lang.String storeFrontIdentifier;
    private com.apple.android.music.storeapi.modelprivate.Headers varyHeaders;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/Bag$Source;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Network", "Cache", "NetworkInFlight", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Source extends java.lang.Enum<com.apple.android.music.storeapi.model.Bag.Source> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.storeapi.model.Bag.Source[] $VALUES = null;
        public static final com.apple.android.music.storeapi.model.Bag.Source Cache = null;
        public static final com.apple.android.music.storeapi.model.Bag.Source Empty = null;
        public static final com.apple.android.music.storeapi.model.Bag.Source Network = null;
        public static final com.apple.android.music.storeapi.model.Bag.Source NetworkInFlight = null;

        private static final /* synthetic */ com.apple.android.music.storeapi.model.Bag.Source[] $values() {
                com.apple.android.music.storeapi.model.Bag$Source r0 = com.apple.android.music.storeapi.model.Bag.Source.Empty
                com.apple.android.music.storeapi.model.Bag$Source r1 = com.apple.android.music.storeapi.model.Bag.Source.Network
                com.apple.android.music.storeapi.model.Bag$Source r2 = com.apple.android.music.storeapi.model.Bag.Source.Cache
                com.apple.android.music.storeapi.model.Bag$Source r3 = com.apple.android.music.storeapi.model.Bag.Source.NetworkInFlight
                com.apple.android.music.storeapi.model.Bag$Source[] r0 = new com.apple.android.music.storeapi.model.Bag.Source[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.storeapi.model.Bag$Source r0 = new com.apple.android.music.storeapi.model.Bag$Source
                java.lang.String r1 = "Empty"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.Bag.Source.Empty = r0
                com.apple.android.music.storeapi.model.Bag$Source r0 = new com.apple.android.music.storeapi.model.Bag$Source
                java.lang.String r1 = "Network"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.Bag.Source.Network = r0
                com.apple.android.music.storeapi.model.Bag$Source r0 = new com.apple.android.music.storeapi.model.Bag$Source
                java.lang.String r1 = "Cache"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.Bag.Source.Cache = r0
                com.apple.android.music.storeapi.model.Bag$Source r0 = new com.apple.android.music.storeapi.model.Bag$Source
                java.lang.String r1 = "NetworkInFlight"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.Bag.Source.NetworkInFlight = r0
                com.apple.android.music.storeapi.model.Bag$Source[] r0 = $values()
                com.apple.android.music.storeapi.model.Bag.Source.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.storeapi.model.Bag.Source.$ENTRIES = r0
                return
        }

        private Source(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.storeapi.model.Bag.Source> getEntries() {
                hi.a r0 = com.apple.android.music.storeapi.model.Bag.Source.$ENTRIES
                return r0
        }

        public static com.apple.android.music.storeapi.model.Bag.Source valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.storeapi.model.Bag$Source> r0 = com.apple.android.music.storeapi.model.Bag.Source.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.storeapi.model.Bag$Source r1 = (com.apple.android.music.storeapi.model.Bag.Source) r1
                return r1
        }

        public static com.apple.android.music.storeapi.model.Bag.Source[] values() {
                com.apple.android.music.storeapi.model.Bag$Source[] r0 = com.apple.android.music.storeapi.model.Bag.Source.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.storeapi.model.Bag$Source[] r0 = (com.apple.android.music.storeapi.model.Bag.Source[]) r0
                return r0
        }
    }

    public Bag(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            com.apple.android.music.storeapi.model.Bag$Source r0 = com.apple.android.music.storeapi.model.Bag.Source.Empty
            r1.source = r0
            java.lang.String r0 = ""
            r1.storeFrontIdentifier = r0
            com.apple.android.music.storeapi.modelprivate.Headers r0 = new com.apple.android.music.storeapi.modelprivate.Headers
            r0.<init>()
            r1.varyHeaders = r0
            r1.json = r2
            return
    }

    private final java.util.Map<java.lang.String, java.lang.Object> rawModel() {
            r3 = this;
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r3.rawModel
            if (r0 != 0) goto L15
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r1 = r3.json
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            java.lang.Object r0 = r0.fromJson(r1, r2)
            java.util.Map r0 = (java.util.Map) r0
            r3.rawModel = r0
        L15:
            java.util.Map<java.lang.String, ? extends java.lang.Object> r3 = r3.rawModel
            kotlin.jvm.internal.l.d(r3)
            return r3
    }

    public static /* synthetic */ java.lang.String urlFromPath$default(com.apple.android.music.storeapi.model.Bag r0, java.lang.String r1, java.lang.String[] r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L6
            java.lang.String r1 = ""
        L6:
            java.lang.String r0 = r0.urlFromPath(r1, r2)
            return r0
    }

    private final <T> T valueFromPath(java.util.Map<java.lang.String, ? extends java.lang.Object> r4, T r5, java.lang.String[] r6) {
            r3 = this;
            java.lang.Object r0 = p042bi.n.Q(r6)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = r4.containsKey(r0)
            if (r1 != 0) goto Ld
            return r5
        Ld:
            int r1 = r6.length
            r2 = 1
            if (r1 != r2) goto L16
            java.lang.Object r3 = r4.get(r0)
            return r3
        L16:
            java.lang.Object r1 = r4.get(r0)
            boolean r1 = r1 instanceof java.util.ArrayList
            if (r1 == 0) goto L2e
            java.lang.Object r3 = r4.get(r0)
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"
            kotlin.jvm.internal.l.e(r3, r4)
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = p042bi.v.b0(r3)
            return r3
        L2e:
            java.lang.Object r4 = r4.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>"
            kotlin.jvm.internal.l.e(r4, r0)
            java.util.Map r4 = (java.util.Map) r4
            int r0 = r6.length
            java.lang.Object[] r6 = p242la.C5335f0.n(r6, r2, r0)
            java.lang.String[] r6 = (java.lang.String[]) r6
            java.lang.Object r3 = r3.valueFromPath(r4, r5, r6)
            return r3
    }

    public final com.apple.android.music.storeapi.model.Bag clone() {
            r3 = this;
            com.apple.android.music.storeapi.model.Bag r0 = new com.apple.android.music.storeapi.model.Bag
            java.lang.String r1 = r3.json
            if (r1 != 0) goto L8
            java.lang.String r1 = ""
        L8:
            r0.<init>(r1)
            long r1 = r3.maxAge
            r0.maxAge = r1
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r3.varyHeaders
            r0.varyHeaders = r1
            com.apple.android.music.storeapi.model.Bag$Source r1 = r3.source
            r0.source = r1
            java.lang.String r1 = r3.json
            r0.json = r1
            java.lang.String r1 = r3.storeFrontIdentifier
            r0.storeFrontIdentifier = r1
            long r1 = r3.accountIdentifier
            r0.accountIdentifier = r1
            java.util.Map<java.lang.String, ? extends java.lang.Object> r3 = r3.rawModel
            r0.rawModel = r3
            return r0
    }

    public final boolean containsKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map r1 = r1.rawModel()
            boolean r1 = r1.containsKey(r2)
            return r1
    }

    public final <T, U> java.util.Map<T, U> dictionaryValueForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map r1 = r1.rawModel()
            java.lang.Object r1 = r1.get(r2)
            boolean r2 = r1 instanceof java.util.Map
            if (r2 == 0) goto L14
            java.util.Map r1 = (java.util.Map) r1
            goto L15
        L14:
            r1 = 0
        L15:
            if (r1 != 0) goto L19
            bi.y r1 = p042bi.y.f36259a
        L19:
            return r1
    }

    public final boolean equals(com.apple.android.music.storeapi.modelprivate.BagKey r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.modelprivate.BagKey$Companion r0 = com.apple.android.music.storeapi.modelprivate.BagKey.Companion
            com.apple.android.music.storeapi.modelprivate.BagKey r1 = r0.fromBag(r1)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final boolean expired() {
            r4 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.maxAge
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lc
            r4 = 1
            return r4
        Lc:
            r4 = 0
            return r4
    }

    public final long getAccountIdentifier() {
            r2 = this;
            long r0 = r2.accountIdentifier
            return r0
    }

    public final long getMaxAge() {
            r2 = this;
            long r0 = r2.maxAge
            return r0
    }

    public final com.apple.android.music.storeapi.model.Bag.Source getSource() {
            r0 = this;
            com.apple.android.music.storeapi.model.Bag$Source r0 = r0.source
            return r0
    }

    public final java.lang.String getStoreFrontIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.storeFrontIdentifier
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Headers getVaryHeaders() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.varyHeaders
            return r0
    }

    public final int intFromKey(java.lang.String r2, int r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            int r1 = r1.intFromPath(r3, r2)
            return r1
    }

    public final int intFromPath(int r2, java.lang.String[] r3) {
            r1 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.valueFromPath(r2, r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }

    public final void setAccountIdentifier(long r1) {
            r0 = this;
            r0.accountIdentifier = r1
            return
    }

    public final void setMaxAge(long r1) {
            r0 = this;
            r0.maxAge = r1
            return
    }

    public final void setSource(com.apple.android.music.storeapi.model.Bag.Source r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.source = r2
            return
    }

    public final void setStoreFrontIdentifier(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.storeFrontIdentifier = r2
            return
    }

    public final void setVaryHeaders(com.apple.android.music.storeapi.modelprivate.Headers r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.varyHeaders = r2
            return
    }

    public java.lang.String toString() {
            r8 = this;
            java.lang.String r0 = super.toString()
            java.lang.String r1 = "@"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 6
            java.util.List r0 = Gj.A.a0(r0, r1, r2)
            java.lang.Object r0 = p042bi.v.l0(r0)
            com.apple.android.music.storeapi.model.Bag$Source r1 = r8.source
            long r2 = r8.accountIdentifier
            java.lang.String r4 = r8.storeFrontIdentifier
            long r5 = r8.maxAge
            com.apple.android.music.storeapi.modelprivate.Headers r8 = r8.varyHeaders
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r0)
            java.lang.String r0 = " source="
            r7.append(r0)
            r7.append(r1)
            java.lang.String r0 = " dsid="
            r7.append(r0)
            r7.append(r2)
            java.lang.String r0 = " sf="
            r7.append(r0)
            r7.append(r4)
            java.lang.String r0 = " maxAge="
            java.lang.String r1 = " varryHeaders="
            J3.B.c(r7, r0, r5, r1)
            r7.append(r8)
            java.lang.String r8 = r7.toString()
            return r8
    }

    public final android.net.Uri uriFromPath(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            java.lang.Object r1 = r1.valueFromPath(r0, r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L13
            java.lang.String r1 = com.apple.android.music.storeapi.model.BagConfigKt.replaceCookie(r1)
            goto L14
        L13:
            r1 = r0
        L14:
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L19
            goto L1a
        L19:
            r1 = r0
        L1a:
            if (r1 != 0) goto L1d
            return r0
        L1d:
            return r1
    }

    public final java.lang.String urlFromKey(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map r0 = r2.rawModel()
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1 = 0
            java.lang.Object r2 = r2.valueFromPath(r0, r1, r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L1b
            java.lang.String r2 = com.apple.android.music.storeapi.model.BagConfigKt.replaceCookie(r2)
            return r2
        L1b:
            return r1
    }

    public final java.lang.String urlFromPath(java.lang.String r2, java.lang.String[] r3) {
            r1 = this;
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r1 = r1.valueFromPath(r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = com.apple.android.music.storeapi.model.BagConfigKt.replaceCookie(r1)
            return r1
    }

    public final java.lang.String urlFromPath(java.lang.String[] r3) {
            r2 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1 = 1
            java.lang.String r2 = urlFromPath$default(r2, r0, r3, r1, r0)
            return r2
    }

    public final <T> T valueFromPath(T r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.Map r0 = r3.rawModel()
            java.lang.String r1 = "/"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 6
            java.util.List r5 = Gj.A.a0(r5, r1, r2)
            java.util.Collection r5 = (java.util.Collection) r5
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r5 = r5.toArray(r1)
            java.lang.String[] r5 = (java.lang.String[]) r5
            java.lang.Object r3 = r3.valueFromPath(r0, r4, r5)
            if (r3 != 0) goto L26
            return r4
        L26:
            return r3
    }

    public final <T> T valueFromPath(T r2, java.lang.String[] r3) {
            r1 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map r0 = r1.rawModel()
            java.lang.Object r1 = r1.valueFromPath(r0, r2, r3)
            if (r1 != 0) goto L10
            return r2
        L10:
            return r1
    }
}
