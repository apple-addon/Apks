package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0002%&BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006'"}, d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileImage;", "", "url", "", "width", "", "height", "token", "tokenType", "imageType", "Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;)V", "getUrl", "()Ljava/lang/String;", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "getToken", "getTokenType", "getImageType", "()Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", "key", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;)Lcom/apple/android/music/storeapi/model/UserProfileImage;", "equals", "", "other", "hashCode", "toString", "ImageType", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserProfileImage {
    public static final com.apple.android.music.storeapi.model.UserProfileImage.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final java.lang.Integer height;
    private final com.apple.android.music.storeapi.model.UserProfileImage.ImageType imageType;
    private final java.lang.String token;
    private final java.lang.String tokenType;
    private final java.lang.String url;
    private final java.lang.Integer width;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0005J\u001c\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\fJ\"\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "from", "Lcom/apple/android/music/storeapi/model/UserProfileImage;", "jsonString", "map", "", "fromUpdateUser", "imageType", "Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", "token", "tokenType", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.UserProfileImage from(java.lang.String r9) {
                r8 = this;
                java.lang.String r8 = "jsonString"
                kotlin.jvm.internal.l.g(r9, r8)
                int r8 = r9.length()
                r0 = 0
                if (r8 != 0) goto Ld
                return r0
            Ld:
                com.google.gson.Gson r8 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L7f
                r8.<init>()     // Catch: java.lang.Exception -> L7f
                java.lang.Class<java.util.Map> r1 = java.util.Map.class
                java.lang.Object r8 = r8.fromJson(r9, r1)     // Catch: java.lang.Exception -> L7f
                java.util.Map r8 = (java.util.Map) r8     // Catch: java.lang.Exception -> L7f
                if (r8 == 0) goto L2f
                java.lang.String r9 = "url"
                java.lang.Object r9 = r8.get(r9)     // Catch: java.lang.Exception -> L7f
                boolean r1 = r9 instanceof java.lang.String     // Catch: java.lang.Exception -> L7f
                if (r1 == 0) goto L29
                java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L7f
                goto L2a
            L29:
                r9 = r0
            L2a:
                if (r9 != 0) goto L2d
                goto L2f
            L2d:
                r2 = r9
                goto L30
            L2f:
                r2 = r0
            L30:
                if (r8 == 0) goto L52
                java.lang.String r9 = "width"
                java.lang.Object r9 = r8.get(r9)     // Catch: java.lang.Exception -> L7f
                boolean r1 = r9 instanceof java.lang.Double     // Catch: java.lang.Exception -> L7f
                if (r1 == 0) goto L3f
                java.lang.Double r9 = (java.lang.Double) r9     // Catch: java.lang.Exception -> L7f
                goto L40
            L3f:
                r9 = r0
            L40:
                if (r9 == 0) goto L4c
                double r3 = r9.doubleValue()     // Catch: java.lang.Exception -> L7f
                int r9 = (int) r3     // Catch: java.lang.Exception -> L7f
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Exception -> L7f
                goto L4d
            L4c:
                r9 = r0
            L4d:
                if (r9 != 0) goto L50
                goto L52
            L50:
                r3 = r9
                goto L53
            L52:
                r3 = r0
            L53:
                if (r8 == 0) goto L75
                java.lang.String r9 = "height"
                java.lang.Object r8 = r8.get(r9)     // Catch: java.lang.Exception -> L7f
                boolean r9 = r8 instanceof java.lang.Double     // Catch: java.lang.Exception -> L7f
                if (r9 == 0) goto L62
                java.lang.Double r8 = (java.lang.Double) r8     // Catch: java.lang.Exception -> L7f
                goto L63
            L62:
                r8 = r0
            L63:
                if (r8 == 0) goto L6f
                double r8 = r8.doubleValue()     // Catch: java.lang.Exception -> L7f
                int r8 = (int) r8     // Catch: java.lang.Exception -> L7f
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> L7f
                goto L70
            L6f:
                r8 = r0
            L70:
                if (r8 != 0) goto L73
                goto L75
            L73:
                r4 = r8
                goto L76
            L75:
                r4 = r0
            L76:
                com.apple.android.music.storeapi.model.UserProfileImage r1 = new com.apple.android.music.storeapi.model.UserProfileImage     // Catch: java.lang.Exception -> L7f
                r6 = 0
                r7 = 0
                r5 = 0
                r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L7f
                return r1
            L7f:
                com.apple.android.music.storeapi.model.UserProfileImage.access$getTAG$cp()
                return r0
        }

        public final com.apple.android.music.storeapi.model.UserProfileImage from(java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
                r7 = this;
                java.lang.String r7 = "map"
                kotlin.jvm.internal.l.g(r8, r7)
                r7 = 0
                com.apple.android.music.storeapi.model.UserProfileImage r0 = new com.apple.android.music.storeapi.model.UserProfileImage     // Catch: java.lang.Exception -> L53
                java.lang.String r1 = "url"
                java.lang.Object r1 = r8.get(r1)     // Catch: java.lang.Exception -> L53
                boolean r2 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L53
                if (r2 == 0) goto L15
                java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L53
                goto L16
            L15:
                r1 = r7
            L16:
                java.lang.String r2 = "width"
                java.lang.Object r2 = r8.get(r2)     // Catch: java.lang.Exception -> L53
                boolean r3 = r2 instanceof java.lang.Double     // Catch: java.lang.Exception -> L53
                if (r3 == 0) goto L23
                java.lang.Double r2 = (java.lang.Double) r2     // Catch: java.lang.Exception -> L53
                goto L24
            L23:
                r2 = r7
            L24:
                if (r2 == 0) goto L30
                double r2 = r2.doubleValue()     // Catch: java.lang.Exception -> L53
                int r2 = (int) r2     // Catch: java.lang.Exception -> L53
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L53
                goto L31
            L30:
                r2 = r7
            L31:
                java.lang.String r3 = "height"
                java.lang.Object r3 = r8.get(r3)     // Catch: java.lang.Exception -> L53
                boolean r4 = r3 instanceof java.lang.Double     // Catch: java.lang.Exception -> L53
                if (r4 == 0) goto L3e
                java.lang.Double r3 = (java.lang.Double) r3     // Catch: java.lang.Exception -> L53
                goto L3f
            L3e:
                r3 = r7
            L3f:
                if (r3 == 0) goto L4b
                double r3 = r3.doubleValue()     // Catch: java.lang.Exception -> L53
                int r3 = (int) r3     // Catch: java.lang.Exception -> L53
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L53
                goto L4c
            L4b:
                r3 = r7
            L4c:
                r5 = 0
                r6 = 0
                r4 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L53
                return r0
            L53:
                com.apple.android.music.storeapi.model.UserProfileImage.access$getTAG$cp()
                r8.toString()
                return r7
        }

        public final com.apple.android.music.storeapi.model.UserProfileImage fromUpdateUser(com.apple.android.music.storeapi.model.UserProfileImage.ImageType r8, java.lang.String r9, java.lang.String r10) {
                r7 = this;
                java.lang.String r7 = "imageType"
                kotlin.jvm.internal.l.g(r8, r7)
                com.apple.android.music.storeapi.model.UserProfileImage r0 = new com.apple.android.music.storeapi.model.UserProfileImage
                r2 = 0
                r3 = 0
                r1 = 0
                r6 = r8
                r4 = r9
                r5 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", "", "<init>", "(Ljava/lang/String;I)V", "ProfileImage", "BackgroundImage", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ImageType extends java.lang.Enum<com.apple.android.music.storeapi.model.UserProfileImage.ImageType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.storeapi.model.UserProfileImage.ImageType[] $VALUES = null;
        public static final com.apple.android.music.storeapi.model.UserProfileImage.ImageType BackgroundImage = null;
        public static final com.apple.android.music.storeapi.model.UserProfileImage.ImageType ProfileImage = null;

        private static final /* synthetic */ com.apple.android.music.storeapi.model.UserProfileImage.ImageType[] $values() {
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType r0 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.ProfileImage
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType r1 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.BackgroundImage
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType[] r0 = new com.apple.android.music.storeapi.model.UserProfileImage.ImageType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType r0 = new com.apple.android.music.storeapi.model.UserProfileImage$ImageType
                java.lang.String r1 = "ProfileImage"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.UserProfileImage.ImageType.ProfileImage = r0
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType r0 = new com.apple.android.music.storeapi.model.UserProfileImage$ImageType
                java.lang.String r1 = "BackgroundImage"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.UserProfileImage.ImageType.BackgroundImage = r0
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType[] r0 = $values()
                com.apple.android.music.storeapi.model.UserProfileImage.ImageType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.storeapi.model.UserProfileImage.ImageType.$ENTRIES = r0
                return
        }

        private ImageType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.storeapi.model.UserProfileImage.ImageType> getEntries() {
                hi.a r0 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.storeapi.model.UserProfileImage.ImageType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.storeapi.model.UserProfileImage$ImageType> r0 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType r1 = (com.apple.android.music.storeapi.model.UserProfileImage.ImageType) r1
                return r1
        }

        public static com.apple.android.music.storeapi.model.UserProfileImage.ImageType[] values() {
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType[] r0 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType[] r0 = (com.apple.android.music.storeapi.model.UserProfileImage.ImageType[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.UserProfileImage$Companion r0 = new com.apple.android.music.storeapi.model.UserProfileImage$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.UserProfileImage.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.storeapi.model.UserProfileImage.TAG = r0
            return
    }

    public UserProfileImage(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.UserProfileImage.ImageType r6) {
            r0 = this;
            r0.<init>()
            r0.url = r1
            r0.width = r2
            r0.height = r3
            r0.token = r4
            r0.tokenType = r5
            r0.imageType = r6
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.model.UserProfileImage.TAG
            return r0
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.UserProfileImage copy$default(com.apple.android.music.storeapi.model.UserProfileImage r0, java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.UserProfileImage.ImageType r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r1 = r0.url
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            java.lang.Integer r2 = r0.width
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            java.lang.Integer r3 = r0.height
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            java.lang.String r4 = r0.token
        L18:
            r8 = r7 & 16
            if (r8 == 0) goto L1e
            java.lang.String r5 = r0.tokenType
        L1e:
            r7 = r7 & 32
            if (r7 == 0) goto L24
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r6 = r0.imageType
        L24:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.storeapi.model.UserProfileImage r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.width
            return r0
    }

    public final java.lang.Integer component3() {
            r0 = this;
            java.lang.Integer r0 = r0.height
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.tokenType
            return r0
    }

    public final com.apple.android.music.storeapi.model.UserProfileImage.ImageType component6() {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r0 = r0.imageType
            return r0
    }

    public final com.apple.android.music.storeapi.model.UserProfileImage copy(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.UserProfileImage.ImageType r6) {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfileImage r0 = new com.apple.android.music.storeapi.model.UserProfileImage
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.UserProfileImage
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.UserProfileImage r5 = (com.apple.android.music.storeapi.model.UserProfileImage) r5
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.width
            java.lang.Integer r3 = r5.width
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Integer r1 = r4.height
            java.lang.Integer r3 = r5.height
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.token
            java.lang.String r3 = r5.token
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.tokenType
            java.lang.String r3 = r5.tokenType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r4 = r4.imageType
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r5 = r5.imageType
            if (r4 == r5) goto L4a
            return r2
        L4a:
            return r0
    }

    public final java.lang.Integer getHeight() {
            r0 = this;
            java.lang.Integer r0 = r0.height
            return r0
    }

    public final com.apple.android.music.storeapi.model.UserProfileImage.ImageType getImageType() {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r0 = r0.imageType
            return r0
    }

    public final java.lang.String getToken() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final java.lang.String getTokenType() {
            r0 = this;
            java.lang.String r0 = r0.tokenType
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.Integer getWidth() {
            r0 = this;
            java.lang.Integer r0 = r0.width
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.url
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.width
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.height
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.token
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.tokenType
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r3 = r3.imageType
            if (r3 != 0) goto L46
            goto L4a
        L46:
            int r1 = r3.hashCode()
        L4a:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String key() {
            r1 = this;
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r1 = r1.imageType
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r0 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.ProfileImage
            if (r1 != r0) goto L9
            java.lang.String r1 = "profileImage"
            return r1
        L9:
            java.lang.String r1 = "backgroundImage"
            return r1
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.String r0 = r7.url
            java.lang.Integer r1 = r7.width
            java.lang.Integer r2 = r7.height
            java.lang.String r3 = r7.token
            java.lang.String r4 = r7.tokenType
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r7 = r7.imageType
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "UserProfileImage(url="
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ", width="
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = ", height="
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = ", token="
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = ", tokenType="
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = ", imageType="
            r5.append(r0)
            r5.append(r7)
            java.lang.String r7 = ")"
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            return r7
    }
}
