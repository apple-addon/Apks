package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u000b\u001a\u00020\u0000J\u0018\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0007J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0000J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u001d\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001eJ\u0013\u0010\u001f\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "", "internal", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "()V", "other", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "copy", "toJson", "", "option", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "toPlist", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "toString", "isEmpty", "", "merge", "", "insert", "key", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "insert$AMSKit_fullRelease", "insertByMove", "insertByMove$AMSKit_fullRelease", "equals", "hashCode", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSAnyMap {
    public static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion Companion = null;
    private final com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap$Companion;", "", "<init>", "()V", "fromJson", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "json", "", "fromPlist", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap a(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = fromPlist$lambda$1(r0)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap b(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = fromJson$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap fromJson$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap fromPlist$lambda$1(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> fromJson(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "json"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Companion r1 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Companion
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1 = r1.decode(r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                Bc.c r2 = new Bc.c
                r0 = 0
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> fromPlist(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "json"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Companion r1 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Companion
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1 = r1.decodePlistMap(r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                Bc.b r2 = new Bc.b
                r0 = 0
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap$Companion r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMap$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion = r0
            return
    }

    public AMSAnyMap() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public AMSAnyMap(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.internal
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AMSAnyMap(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ java.lang.String toJson$default(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0, java.util.EnumSet r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            com.apple.mediaservices.amskit.datastorage.EncodeOptions r1 = com.apple.mediaservices.amskit.datastorage.EncodeOptions.None
            java.util.EnumSet r1 = java.util.EnumSet.of(r1)
        La:
            java.lang.String r0 = r0.toJson(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap copy() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMap
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.datastorage.AMSAnyMap
            if (r0 == 0) goto L13
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.internal
            boolean r1 = r1.isEqualTo(r2)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.internal
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.internal
            int r1 = r0.hash(r1)
            return r1
    }

    public final void insert$AMSKit_fullRelease(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAny r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r3 = r3.getInternal$AMSKit_fullRelease()
            r1.emplace(r2, r3)
            return
    }

    public final void insertByMove$AMSKit_fullRelease(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAny r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r3 = r3.getInternal$AMSKit_fullRelease()
            r1.emplaceByMove(r2, r3)
            return
    }

    public final boolean isEmpty() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.internal
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final void merge(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.internal
            r1.merge(r2)
            return
    }

    public final java.lang.String toJson(java.util.EnumSet<com.apple.mediaservices.amskit.datastorage.EncodeOptions> r2) {
            r1 = this;
            java.lang.String r0 = "option"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.internal
            byte r2 = com.apple.mediaservices.amskit.datastorage.EncodeOptionsKt.toByte(r2)
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.encode(r1, r2)
            java.lang.String r1 = r1.intoString()
            return r1
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<java.lang.String> toPlist() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.ExpectedString r1 = r0.encodePlist(r1)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = toJson$default(r2, r0, r1, r0)
            return r2
    }
}
