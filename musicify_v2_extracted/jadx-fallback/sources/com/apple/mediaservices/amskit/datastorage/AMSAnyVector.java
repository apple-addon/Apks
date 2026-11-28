package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "", "internal", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V", "()V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "add", "", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "addByMove", "toJson", "", "option", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "toString", "equals", "", "other", "hashCode", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSAnyVector {
    public static final com.apple.mediaservices.amskit.datastorage.AMSAnyVector.Companion Companion = null;
    private final com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;", "", "<init>", "()V", "fromJson", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "json", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyVector a(com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0 = fromJson$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAnyVector fromJson$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0 = r0.wrap()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyVector> fromJson(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "json"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl$Companion r1 = com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl.Companion
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyVectorImpl r1 = r1.decode(r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                Bc.d r2 = new Bc.d
                r0 = 0
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector$Companion r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVector$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector.Companion = r0
            return
    }

    public AMSAnyVector() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public AMSAnyVector(com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ java.lang.String toJson$default(com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0, java.util.EnumSet r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            com.apple.mediaservices.amskit.datastorage.EncodeOptions r1 = com.apple.mediaservices.amskit.datastorage.EncodeOptions.None
            java.util.EnumSet r1 = java.util.EnumSet.of(r1)
        La:
            java.lang.String r0 = r0.toJson(r1)
            return r0
    }

    public final void add(com.apple.mediaservices.amskit.datastorage.AMSAny r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2 = r2.getInternal$AMSKit_fullRelease()
            r1.pushBack(r2)
            return
    }

    public final void addByMove(com.apple.mediaservices.amskit.datastorage.AMSAny r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2 = r2.getInternal$AMSKit_fullRelease()
            r1.pushBack(r2)
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.datastorage.AMSAnyVector
            if (r0 == 0) goto L13
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r2 = (com.apple.mediaservices.amskit.datastorage.AMSAnyVector) r2
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r2 = r2.internal
            boolean r1 = r1.isEqualTo(r2)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0 = r0.internal
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1 = r1.internal
            int r1 = r0.hash(r1)
            return r1
    }

    public final java.lang.String toJson(java.util.EnumSet<com.apple.mediaservices.amskit.datastorage.EncodeOptions> r2) {
            r1 = this;
            java.lang.String r0 = "option"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1 = r1.internal
            byte r2 = com.apple.mediaservices.amskit.datastorage.EncodeOptionsKt.toByte(r2)
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.encode(r1, r2)
            java.lang.String r1 = r1.intoString()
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
