package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010'\u001a\u00020(H\u0016J\u0013\u0010)\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010+\u001a\u00020\u0007H\u0016R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006."}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "", "builder", "Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;", "<init>", "(Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "accountId", "", "getAccountId", "()Ljava/lang/Long;", "setAccountId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "type", "Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "getType", "()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "setType", "(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V", "customBag", "", "getCustomBag", "()Ljava/lang/Boolean;", "setCustomBag", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "storeIdentifier", "getStoreIdentifier", "()Ljava/lang/String;", "setStoreIdentifier", "(Ljava/lang/String;)V", "varyHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getVaryHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "hashCode", "", "equals", "other", "toString", "Companion", "Builder", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BagKey {
    public static final com.apple.android.music.storeapi.modelprivate.BagKey.Companion Companion = null;
    private final java.lang.String TAG;
    private java.lang.Long accountId;
    private java.lang.Boolean customBag;
    private java.lang.String storeIdentifier;
    private com.apple.android.music.storeapi.stores.BagInMemoryStore.Type type;
    private final com.apple.android.music.storeapi.modelprivate.Headers varyHeaders;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\fJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0012J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001fJ\u0006\u0010*\u001a\u00020+R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006,"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;", "", "<init>", "()V", "accountId", "", "getAccountId$StoreApi_musicRelease", "()Ljava/lang/Long;", "setAccountId$StoreApi_musicRelease", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "type", "Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "getType$StoreApi_musicRelease", "()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "setType$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V", "customBag", "", "getCustomBag$StoreApi_musicRelease", "()Ljava/lang/Boolean;", "setCustomBag$StoreApi_musicRelease", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "storeIdentifier", "", "getStoreIdentifier$StoreApi_musicRelease", "()Ljava/lang/String;", "setStoreIdentifier$StoreApi_musicRelease", "(Ljava/lang/String;)V", "varyHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getVaryHeaders$StoreApi_musicRelease", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setVaryHeaders$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "setAccountId", "value", "setType", "setCustomBag", "setStoreIdentifier", "setVaryHeaders", "build", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        private java.lang.Long accountId;
        private java.lang.Boolean customBag;
        private java.lang.String storeIdentifier;
        private com.apple.android.music.storeapi.stores.BagInMemoryStore.Type type;
        private com.apple.android.music.storeapi.modelprivate.Headers varyHeaders;

        public Builder() {
                r1 = this;
                r1.<init>()
                com.apple.android.music.storeapi.modelprivate.Headers r0 = new com.apple.android.music.storeapi.modelprivate.Headers
                r0.<init>()
                r1.varyHeaders = r0
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.BagKey build() {
                r1 = this;
                com.apple.android.music.storeapi.modelprivate.BagKey r0 = new com.apple.android.music.storeapi.modelprivate.BagKey
                r0.<init>(r1)
                return r0
        }

        public final java.lang.Long getAccountId$StoreApi_musicRelease() {
                r0 = this;
                java.lang.Long r0 = r0.accountId
                return r0
        }

        public final java.lang.Boolean getCustomBag$StoreApi_musicRelease() {
                r0 = this;
                java.lang.Boolean r0 = r0.customBag
                return r0
        }

        public final java.lang.String getStoreIdentifier$StoreApi_musicRelease() {
                r0 = this;
                java.lang.String r0 = r0.storeIdentifier
                return r0
        }

        public final com.apple.android.music.storeapi.stores.BagInMemoryStore.Type getType$StoreApi_musicRelease() {
                r0 = this;
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r0 = r0.type
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Headers getVaryHeaders$StoreApi_musicRelease() {
                r0 = this;
                com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.varyHeaders
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.BagKey.Builder setAccountId(long r1) {
                r0 = this;
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                r0.accountId = r1
                return r0
        }

        public final void setAccountId$StoreApi_musicRelease(java.lang.Long r1) {
                r0 = this;
                r0.accountId = r1
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.BagKey.Builder setCustomBag(boolean r1) {
                r0 = this;
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.customBag = r1
                return r0
        }

        public final void setCustomBag$StoreApi_musicRelease(java.lang.Boolean r1) {
                r0 = this;
                r0.customBag = r1
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.BagKey.Builder setStoreIdentifier(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.storeIdentifier = r2
                return r1
        }

        public final void setStoreIdentifier$StoreApi_musicRelease(java.lang.String r1) {
                r0 = this;
                r0.storeIdentifier = r1
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.BagKey.Builder setType(com.apple.android.music.storeapi.stores.BagInMemoryStore.Type r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.type = r2
                return r1
        }

        public final void setType$StoreApi_musicRelease(com.apple.android.music.storeapi.stores.BagInMemoryStore.Type r1) {
                r0 = this;
                r0.type = r1
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.BagKey.Builder setVaryHeaders(com.apple.android.music.storeapi.modelprivate.Headers r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.storeapi.modelprivate.Headers r0 = r1.varyHeaders
                r0.putAll(r2)
                return r1
        }

        public final void setVaryHeaders$StoreApi_musicRelease(com.apple.android.music.storeapi.modelprivate.Headers r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.varyHeaders = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;", "", "<init>", "()V", "fromBag", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "bag", "Lcom/apple/android/music/storeapi/model/Bag;", "fromCurrent", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.modelprivate.BagKey fromBag(com.apple.android.music.storeapi.model.Bag r3) {
                r2 = this;
                java.lang.String r2 = "bag"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r2 = new com.apple.android.music.storeapi.modelprivate.BagKey$Builder
                r2.<init>()
                long r0 = r3.getAccountIdentifier()
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r2 = r2.setAccountId(r0)
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r0 = com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.Prod
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r2 = r2.setType(r0)
                r0 = 0
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r2 = r2.setCustomBag(r0)
                java.lang.String r0 = r3.getStoreFrontIdentifier()
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r2 = r2.setStoreIdentifier(r0)
                com.apple.android.music.storeapi.modelprivate.Headers r3 = r3.getVaryHeaders()
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r2 = r2.setVaryHeaders(r3)
                com.apple.android.music.storeapi.modelprivate.BagKey r2 = r2.build()
                return r2
        }

        public final com.apple.android.music.storeapi.modelprivate.BagKey fromCurrent() {
                r4 = this;
                com.apple.android.music.storeapi.modelprivate.Headers r4 = new com.apple.android.music.storeapi.modelprivate.Headers
                r4.<init>()
                lb.b r0 = D1.v.e()     // Catch: java.lang.Exception -> Le
                java.lang.String r0 = r0.k()     // Catch: java.lang.Exception -> Le
                goto Lf
            Le:
                r0 = 0
            Lf:
                if (r0 == 0) goto L16
                java.lang.String r1 = "X-Apple-Store-Front"
                r4.set(r1, r0)
            L16:
                Oc.c.h()
                java.lang.String r1 = p243lb.a.j()
                java.lang.String r2 = "User-Agent"
                r4.set(r2, r1)
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r1 = new com.apple.android.music.storeapi.modelprivate.BagKey$Builder
                r1.<init>()
                r2 = 0
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r1 = r1.setAccountId(r2)
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r2 = com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.Prod
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r1 = r1.setType(r2)
                r2 = 0
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r1 = r1.setCustomBag(r2)
                if (r0 == 0) goto L3d
                r1.setStoreIdentifier(r0)
            L3d:
                com.apple.android.music.storeapi.modelprivate.BagKey$Builder r4 = r1.setVaryHeaders(r4)
                com.apple.android.music.storeapi.modelprivate.BagKey r4 = r4.build()
                return r4
        }
    }

    static {
            com.apple.android.music.storeapi.modelprivate.BagKey$Companion r0 = new com.apple.android.music.storeapi.modelprivate.BagKey$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.modelprivate.BagKey.Companion = r0
            return
    }

    public BagKey(com.apple.android.music.storeapi.modelprivate.BagKey.Builder r3) {
            r2 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            java.lang.String r0 = "BagKey"
            r2.TAG = r0
            com.apple.android.music.storeapi.modelprivate.Headers r0 = new com.apple.android.music.storeapi.modelprivate.Headers
            r0.<init>()
            r2.varyHeaders = r0
            java.lang.Long r1 = r3.getAccountId$StoreApi_musicRelease()
            r2.accountId = r1
            com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r1 = r3.getType$StoreApi_musicRelease()
            r2.type = r1
            java.lang.Boolean r1 = r3.getCustomBag$StoreApi_musicRelease()
            r2.customBag = r1
            java.lang.String r1 = r3.getStoreIdentifier$StoreApi_musicRelease()
            r2.storeIdentifier = r1
            com.apple.android.music.storeapi.modelprivate.Headers r2 = r3.getVaryHeaders$StoreApi_musicRelease()
            r0.putAll(r2)
            return
    }

    public static /* synthetic */ java.lang.CharSequence a(kotlin.Pair r0) {
            java.lang.CharSequence r0 = hashCode$lambda$0(r0)
            return r0
    }

    private static final java.lang.CharSequence hashCode$lambda$0(kotlin.Pair r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "{it.first}{it.second}"
            return r1
    }

    public boolean equals(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L5
            goto La5
        L5:
            boolean r1 = r11 instanceof com.apple.android.music.storeapi.modelprivate.BagKey
            if (r1 != 0) goto Lb
            goto La5
        Lb:
            com.apple.android.music.storeapi.modelprivate.BagKey r11 = (com.apple.android.music.storeapi.modelprivate.BagKey) r11
            java.lang.Long r1 = r11.accountId
            java.lang.Long r2 = r10.accountId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto La7
            java.lang.Boolean r1 = r11.customBag
            java.lang.Boolean r2 = r10.customBag
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto La7
            java.lang.String r1 = r11.storeIdentifier
            java.lang.String r2 = r10.storeIdentifier
            r3 = 1
            boolean r1 = Gj.w.y(r1, r2, r3)
            if (r1 == 0) goto La7
            com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r1 = r11.type
            com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r2 = r10.type
            if (r1 != r2) goto La7
            com.apple.android.music.storeapi.modelprivate.Headers r10 = r10.varyHeaders
            java.util.Iterator r10 = r10.iterator()
        L38:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto La6
            java.lang.Object r1 = r10.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getSecond()
            com.apple.android.music.storeapi.modelprivate.Headers r4 = r11.varyHeaders
            java.util.Iterator r4 = r4.iterator()
            r5 = r0
        L55:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto La3
            java.lang.Object r6 = r4.next()
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r7 = r6.getFirst()
            java.lang.String r7 = (java.lang.String) r7
            int r7 = Gj.w.t(r7, r2)
            if (r7 != 0) goto L6f
            r7 = r3
            goto L70
        L6f:
            r7 = r0
        L70:
            if (r7 == 0) goto L9c
            java.lang.Object r8 = r6.getSecond()
            boolean r9 = r8 instanceof java.lang.String
            if (r9 == 0) goto L7d
            java.lang.String r8 = (java.lang.String) r8
            goto L7e
        L7d:
            r8 = 0
        L7e:
            if (r8 == 0) goto L90
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r1, r9)
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9
            int r8 = Gj.w.t(r8, r9)
            if (r8 != 0) goto L90
            r8 = r3
            goto L91
        L90:
            r8 = r0
        L91:
            java.lang.Object r6 = r6.getSecond()
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r6)
            goto L9d
        L9c:
            r8 = r0
        L9d:
            if (r7 == 0) goto L55
            if (r8 != 0) goto L55
            r5 = r3
            goto L55
        La3:
            if (r5 == 0) goto L38
        La5:
            return r0
        La6:
            return r3
        La7:
            r10.toString()
            r11.toString()
            return r0
    }

    public final java.lang.Long getAccountId() {
            r0 = this;
            java.lang.Long r0 = r0.accountId
            return r0
    }

    public final java.lang.Boolean getCustomBag() {
            r0 = this;
            java.lang.Boolean r0 = r0.customBag
            return r0
    }

    public final java.lang.String getStoreIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.storeIdentifier
            return r0
    }

    public final com.apple.android.music.storeapi.stores.BagInMemoryStore.Type getType() {
            r0 = this;
            com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r0 = r0.type
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Headers getVaryHeaders() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.varyHeaders
            return r0
    }

    public int hashCode() {
            r10 = this;
            java.lang.Long r0 = r10.accountId
            java.lang.Boolean r1 = r10.customBag
            java.lang.String r2 = r10.storeIdentifier
            com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r3 = r10.type
            com.apple.android.music.storeapi.modelprivate.Headers r4 = r10.varyHeaders
            b0.A r8 = new b0.A
            r10 = 5
            r8.<init>(r10)
            r6 = 0
            r7 = 0
            r5 = 0
            r9 = 31
            java.lang.String r10 = p042bi.v.j0(r4, r5, r6, r7, r8, r9)
            java.lang.Object[] r10 = new java.lang.Object[]{r0, r1, r2, r3, r10}
            int r10 = java.util.Objects.hash(r10)
            return r10
    }

    public final void setAccountId(java.lang.Long r1) {
            r0 = this;
            r0.accountId = r1
            return
    }

    public final void setCustomBag(java.lang.Boolean r1) {
            r0 = this;
            r0.customBag = r1
            return
    }

    public final void setStoreIdentifier(java.lang.String r1) {
            r0 = this;
            r0.storeIdentifier = r1
            return
    }

    public final void setType(com.apple.android.music.storeapi.stores.BagInMemoryStore.Type r1) {
            r0 = this;
            r0.type = r1
            return
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = super.toString()
            java.lang.Long r1 = r6.accountId
            com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r2 = r6.type
            java.lang.Boolean r3 = r6.customBag
            java.lang.String r4 = r6.storeIdentifier
            com.apple.android.music.storeapi.modelprivate.Headers r6 = r6.varyHeaders
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r0)
            java.lang.String r0 = " accountId: "
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = " type: "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = " customBag: "
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = " storeIdentifier: "
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = " varyHeaders: "
            r5.append(r0)
            r5.append(r6)
            java.lang.String r6 = r5.toString()
            return r6
    }
}
