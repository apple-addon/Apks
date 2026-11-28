package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0087\b\u0018\u0000 q2\u00020\u00012\u00020\u0002:\u0004rstqBÍ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u001aBÃ\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0012\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b.\u0010 J\u0012\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b0\u0010 J\u0012\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b1\u0010 J\u0018\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0000HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0000HÆ\u0003¢\u0006\u0004\b9\u00108J\u0012\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b<\u00103JÖ\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b?\u0010 J\u0010\u0010@\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b@\u0010(J\u001a\u0010C\u001a\u00020\u00142\b\u0010B\u001a\u0004\u0018\u00010AHÖ\u0003¢\u0006\u0004\bC\u0010DJ'\u0010L\u001a\u00020$2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0001¢\u0006\u0004\bJ\u0010KR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010M\u0012\u0004\bO\u0010P\u001a\u0004\bN\u0010*R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010M\u0012\u0004\bR\u0010P\u001a\u0004\bQ\u0010*R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010S\u0012\u0004\bU\u0010P\u001a\u0004\bT\u0010 R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010S\u0012\u0004\bW\u0010P\u001a\u0004\bV\u0010 R\"\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010S\u0012\u0004\bY\u0010P\u001a\u0004\bX\u0010 R\"\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010S\u0012\u0004\b[\u0010P\u001a\u0004\bZ\u0010 R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010S\u0012\u0004\b]\u0010P\u001a\u0004\b\\\u0010 R\"\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010S\u0012\u0004\b_\u0010P\u001a\u0004\b^\u0010 R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010`\u001a\u0004\ba\u00103R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010`\u001a\u0004\bb\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010c\u001a\u0004\bd\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010e\u001a\u0004\bf\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010e\u001a\u0004\bg\u00108R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010h\u0012\u0004\bj\u0010P\u001a\u0004\bi\u0010;R(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010`\u0012\u0004\bl\u0010P\u001a\u0004\bk\u00103R\u001b\u0010p\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010 ¨\u0006u"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "width", "height", "", "url", "bgColor", "textColor1", "textColor2", "textColor3", "textColor4", "", "imageTraits", "textGradient", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "gradient", "darkFlavor", "lightFlavor", "", "hasP3", "recommendedCropCodes", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)V", "artworkUrl", "(Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;Lfk/k0;)V", "toJSON", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()[Ljava/lang/String;", "component10", "component11", "()Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "component12", "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "component13", "component14", "()Ljava/lang/Boolean;", "component15", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Integer;", "getWidth", "getWidth$annotations", "()V", "getHeight", "getHeight$annotations", "Ljava/lang/String;", "getUrl", "getUrl$annotations", "getBgColor", "getBgColor$annotations", "getTextColor1", "getTextColor1$annotations", "getTextColor2", "getTextColor2$annotations", "getTextColor3", "getTextColor3$annotations", "getTextColor4", "getTextColor4$annotations", "[Ljava/lang/String;", "getImageTraits", "getTextGradient", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "getGradient", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getDarkFlavor", "getLightFlavor", "Ljava/lang/Boolean;", "getHasP3", "getHasP3$annotations", "getRecommendedCropCodes", "getRecommendedCropCodes$annotations", "lazyJsonString$delegate", "Lai/k;", "getLazyJsonString", "lazyJsonString", "Companion", "EditorialFlavor", "ImageTrait", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Artwork implements java.io.Serializable, android.os.Parcelable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final android.os.Parcelable.Creator<com.apple.android.music.mediaapi.models.internals.Artwork> CREATOR = null;
    public static final com.apple.android.music.mediaapi.models.internals.Artwork.Companion Companion = null;
    private final java.lang.String bgColor;
    private final com.apple.android.music.mediaapi.models.internals.Artwork darkFlavor;
    private final com.apple.android.music.mediaapi.models.internals.Gradient gradient;
    private final java.lang.Boolean hasP3;
    private final java.lang.Integer height;
    private final java.lang.String[] imageTraits;
    private final p020ai.k lazyJsonString$delegate;
    private final com.apple.android.music.mediaapi.models.internals.Artwork lightFlavor;
    private final java.lang.String[] recommendedCropCodes;
    private final java.lang.String textColor1;
    private final java.lang.String textColor2;
    private final java.lang.String textColor3;
    private final java.lang.String textColor4;
    private final java.lang.String[] textGradient;
    private final java.lang.String url;
    private final java.lang.Integer width;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Artwork> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements android.os.Parcelable.Creator<com.apple.android.music.mediaapi.models.internals.Artwork> {
        public Creator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.mediaapi.models.internals.Artwork createFromParcel(android.os.Parcel r19) {
                r18 = this;
                r0 = r19
                java.lang.String r1 = "parcel"
                kotlin.jvm.internal.l.g(r0, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork r2 = new com.apple.android.music.mediaapi.models.internals.Artwork
                int r1 = r0.readInt()
                r3 = 0
                if (r1 != 0) goto L12
                r1 = r3
                goto L1a
            L12:
                int r1 = r0.readInt()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            L1a:
                int r4 = r0.readInt()
                if (r4 != 0) goto L22
                r4 = r3
                goto L2a
            L22:
                int r4 = r0.readInt()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            L2a:
                java.lang.String r5 = r0.readString()
                java.lang.String r6 = r0.readString()
                java.lang.String r7 = r0.readString()
                java.lang.String r8 = r0.readString()
                java.lang.String r9 = r0.readString()
                java.lang.String r10 = r0.readString()
                java.lang.String[] r11 = r0.createStringArray()
                java.lang.String[] r12 = r0.createStringArray()
                int r13 = r0.readInt()
                if (r13 != 0) goto L52
                r13 = r3
                goto L58
            L52:
                android.os.Parcelable$Creator<com.apple.android.music.mediaapi.models.internals.Gradient> r13 = com.apple.android.music.mediaapi.models.internals.Gradient.CREATOR
                java.lang.Object r13 = r13.createFromParcel(r0)
            L58:
                com.apple.android.music.mediaapi.models.internals.Gradient r13 = (com.apple.android.music.mediaapi.models.internals.Gradient) r13
                int r14 = r0.readInt()
                if (r14 != 0) goto L62
                r14 = r3
                goto L68
            L62:
                android.os.Parcelable$Creator<com.apple.android.music.mediaapi.models.internals.Artwork> r14 = com.apple.android.music.mediaapi.models.internals.Artwork.CREATOR
                java.lang.Object r14 = r14.createFromParcel(r0)
            L68:
                com.apple.android.music.mediaapi.models.internals.Artwork r14 = (com.apple.android.music.mediaapi.models.internals.Artwork) r14
                int r15 = r0.readInt()
                if (r15 != 0) goto L72
                r15 = r3
                goto L78
            L72:
                android.os.Parcelable$Creator<com.apple.android.music.mediaapi.models.internals.Artwork> r15 = com.apple.android.music.mediaapi.models.internals.Artwork.CREATOR
                java.lang.Object r15 = r15.createFromParcel(r0)
            L78:
                com.apple.android.music.mediaapi.models.internals.Artwork r15 = (com.apple.android.music.mediaapi.models.internals.Artwork) r15
                int r16 = r0.readInt()
                if (r16 != 0) goto L83
            L80:
                r16 = r3
                goto L91
            L83:
                int r3 = r0.readInt()
                if (r3 == 0) goto L8b
                r3 = 1
                goto L8c
            L8b:
                r3 = 0
            L8c:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                goto L80
            L91:
                java.lang.String[] r17 = r0.createStringArray()
                r3 = r1
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                return r2
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.mediaapi.models.internals.Artwork createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.mediaapi.models.internals.Artwork[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Artwork[] r0 = new com.apple.android.music.mediaapi.models.internals.Artwork[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.mediaapi.models.internals.Artwork[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Artwork[] r0 = r0.newArray(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;", "", "title", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "SUPER_HERO_TALL", "SUPER_HERO_WIDE", "SUBSCRIPTION_HERO", "SUBSCRIPTION_COVER", "STORE_FLOWCASE", "EMAIL_FEATURE", "BANNER_UBER", "STATIC_DETAIL_TALL", "STATIC_DETAIL_SQUARE", "VIP_SQUARE", "CENTERED_FULLSCREEN", "BRAND_LOGO", "BACKGROUND_STATIC_1X1", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum EditorialFlavor extends java.lang.Enum<com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor BACKGROUND_STATIC_1X1 = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor BANNER_UBER = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor BRAND_LOGO = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor CENTERED_FULLSCREEN = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor EMAIL_FEATURE = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor STATIC_DETAIL_SQUARE = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor STATIC_DETAIL_TALL = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor STORE_FLOWCASE = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor SUBSCRIPTION_COVER = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor SUBSCRIPTION_HERO = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor SUPER_HERO_TALL = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor SUPER_HERO_WIDE = null;
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor VIP_SQUARE = null;
        private final java.lang.String title;

        private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor[] $values() {
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUPER_HERO_TALL
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUPER_HERO_WIDE
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r3 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.STORE_FLOWCASE
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r5 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.EMAIL_FEATURE
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r6 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BANNER_UBER
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r7 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.STATIC_DETAIL_TALL
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r8 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.STATIC_DETAIL_SQUARE
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r9 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.VIP_SQUARE
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r10 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.CENTERED_FULLSCREEN
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r11 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BRAND_LOGO
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r12 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BACKGROUND_STATIC_1X1
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor[] r0 = new com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "superHeroTall"
                java.lang.String r2 = "SUPER_HERO_TALL"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUPER_HERO_TALL = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "superHeroWide"
                java.lang.String r2 = "SUPER_HERO_WIDE"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUPER_HERO_WIDE = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "subscriptionHero"
                java.lang.String r2 = "SUBSCRIPTION_HERO"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "subscriptionCover"
                java.lang.String r2 = "SUBSCRIPTION_COVER"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "storeFlowcase"
                java.lang.String r2 = "STORE_FLOWCASE"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.STORE_FLOWCASE = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "emailFeature"
                java.lang.String r2 = "EMAIL_FEATURE"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.EMAIL_FEATURE = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "bannerUber"
                java.lang.String r2 = "BANNER_UBER"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BANNER_UBER = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "staticDetailTall"
                java.lang.String r2 = "STATIC_DETAIL_TALL"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.STATIC_DETAIL_TALL = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "staticDetailSquare"
                java.lang.String r2 = "STATIC_DETAIL_SQUARE"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.STATIC_DETAIL_SQUARE = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "vipSquare"
                java.lang.String r2 = "VIP_SQUARE"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.VIP_SQUARE = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "centeredFullscreenBackground"
                java.lang.String r2 = "CENTERED_FULLSCREEN"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.CENTERED_FULLSCREEN = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "brandLogo"
                java.lang.String r2 = "BRAND_LOGO"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BRAND_LOGO = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor
                java.lang.String r1 = "backgroundStatic1x1"
                java.lang.String r2 = "BACKGROUND_STATIC_1X1"
                r3 = 12
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BACKGROUND_STATIC_1X1 = r0
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor[] r0 = $values()
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.$ENTRIES = r0
                return
        }

        private EditorialFlavor(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.title = r3
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor> r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = (com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor[] values() {
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor[] r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor[] r0 = (com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor[]) r0
                return r0
        }

        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.title
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork$ImageTrait;", "", "<init>", "()V", "HAS_TITLE", "", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ImageTrait {
        public static final java.lang.String HAS_TITLE = "hasTitle";
        public static final com.apple.android.music.mediaapi.models.internals.Artwork.ImageTrait INSTANCE = null;

        static {
                com.apple.android.music.mediaapi.models.internals.Artwork$ImageTrait r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$ImageTrait
                r0.<init>()
                com.apple.android.music.mediaapi.models.internals.Artwork.ImageTrait.INSTANCE = r0
                return
        }

        private ImageTrait() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Artwork$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Artwork.Companion = r0
            com.apple.android.music.mediaapi.models.internals.Artwork$Creator r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$Creator
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Artwork.CREATOR = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            vi.d r4 = r2.b(r3)
            fk.o0 r5 = fk.o0.f58340a
            r0.<init>(r4, r5)
            fk.i0 r4 = new fk.i0
            vi.d r6 = r2.b(r3)
            r4.<init>(r6, r5)
            fk.i0 r6 = new fk.i0
            vi.d r2 = r2.b(r3)
            r6.<init>(r2, r5)
            r2 = 15
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r3 = 2
            r2[r3] = r1
            r3 = 3
            r2[r3] = r1
            r3 = 4
            r2[r3] = r1
            r3 = 5
            r2[r3] = r1
            r3 = 6
            r2[r3] = r1
            r3 = 7
            r2[r3] = r1
            r3 = 8
            r2[r3] = r0
            r0 = 9
            r2[r0] = r4
            r0 = 10
            r2[r0] = r1
            r0 = 11
            r2[r0] = r1
            r0 = 12
            r2[r0] = r1
            r0 = 13
            r2[r0] = r1
            r0 = 14
            r2[r0] = r6
            com.apple.android.music.mediaapi.models.internals.Artwork.$childSerializers = r2
            return
    }

    public Artwork() {
            r18 = this;
            r16 = 32767(0x7fff, float:4.5916E-41)
            r17 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r0 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public /* synthetic */ Artwork(int r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String[] r12, java.lang.String[] r13, com.apple.android.music.mediaapi.models.internals.Gradient r14, com.apple.android.music.mediaapi.models.internals.Artwork r15, com.apple.android.music.mediaapi.models.internals.Artwork r16, java.lang.Boolean r17, java.lang.String[] r18, fk.k0 r19) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.width = r1
            goto Ld
        Lb:
            r2.width = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.height = r1
            goto L16
        L14:
            r2.height = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.url = r1
            goto L1f
        L1d:
            r2.url = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.bgColor = r1
            goto L28
        L26:
            r2.bgColor = r7
        L28:
            r4 = r3 & 16
            if (r4 != 0) goto L2f
            r2.textColor1 = r1
            goto L31
        L2f:
            r2.textColor1 = r8
        L31:
            r4 = r3 & 32
            if (r4 != 0) goto L38
            r2.textColor2 = r1
            goto L3a
        L38:
            r2.textColor2 = r9
        L3a:
            r4 = r3 & 64
            if (r4 != 0) goto L41
            r2.textColor3 = r1
            goto L43
        L41:
            r2.textColor3 = r10
        L43:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4a
            r2.textColor4 = r1
            goto L4c
        L4a:
            r2.textColor4 = r11
        L4c:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L53
            r2.imageTraits = r1
            goto L55
        L53:
            r2.imageTraits = r12
        L55:
            r4 = r3 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5c
            r2.textGradient = r1
            goto L5e
        L5c:
            r2.textGradient = r13
        L5e:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L65
            r2.gradient = r1
            goto L67
        L65:
            r2.gradient = r14
        L67:
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L6e
            r2.darkFlavor = r1
            goto L70
        L6e:
            r2.darkFlavor = r15
        L70:
            r4 = r3 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L77
            r2.lightFlavor = r1
            goto L7b
        L77:
            r4 = r16
            r2.lightFlavor = r4
        L7b:
            r4 = r3 & 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L82
            r2.hasP3 = r1
            goto L86
        L82:
            r4 = r17
            r2.hasP3 = r4
        L86:
            r3 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L8d
            r2.recommendedCropCodes = r1
            goto L91
        L8d:
            r3 = r18
            r2.recommendedCropCodes = r3
        L91:
            O.l r3 = new O.l
            r4 = 8
            r3.<init>(r2, r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.lazyJsonString$delegate = r3
            return
    }

    public Artwork(java.lang.Integer r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String[] r9, java.lang.String[] r10, com.apple.android.music.mediaapi.models.internals.Gradient r11, com.apple.android.music.mediaapi.models.internals.Artwork r12, com.apple.android.music.mediaapi.models.internals.Artwork r13, java.lang.Boolean r14, java.lang.String[] r15) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.height = r2
            r0.url = r3
            r0.bgColor = r4
            r0.textColor1 = r5
            r0.textColor2 = r6
            r0.textColor3 = r7
            r0.textColor4 = r8
            r0.imageTraits = r9
            r0.textGradient = r10
            r0.gradient = r11
            r0.darkFlavor = r12
            r0.lightFlavor = r13
            r0.hasP3 = r14
            r0.recommendedCropCodes = r15
            Sa.t r1 = new Sa.t
            r2 = 8
            r1.<init>(r0, r2)
            ai.t r1 = p020ai.l.b(r1)
            r0.lazyJsonString$delegate = r1
            return
    }

    public /* synthetic */ Artwork(java.lang.Integer r17, java.lang.Integer r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String[] r25, java.lang.String[] r26, com.apple.android.music.mediaapi.models.internals.Gradient r27, com.apple.android.music.mediaapi.models.internals.Artwork r28, com.apple.android.music.mediaapi.models.internals.Artwork r29, java.lang.Boolean r30, java.lang.String[] r31, int r32, kotlin.jvm.internal.C5263g r33) {
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto Lb
        L9:
            r1 = r17
        Lb:
            r3 = r0 & 2
            if (r3 == 0) goto L11
            r3 = r2
            goto L13
        L11:
            r3 = r18
        L13:
            r4 = r0 & 4
            if (r4 == 0) goto L19
            r4 = r2
            goto L1b
        L19:
            r4 = r19
        L1b:
            r5 = r0 & 8
            if (r5 == 0) goto L21
            r5 = r2
            goto L23
        L21:
            r5 = r20
        L23:
            r6 = r0 & 16
            if (r6 == 0) goto L29
            r6 = r2
            goto L2b
        L29:
            r6 = r21
        L2b:
            r7 = r0 & 32
            if (r7 == 0) goto L31
            r7 = r2
            goto L33
        L31:
            r7 = r22
        L33:
            r8 = r0 & 64
            if (r8 == 0) goto L39
            r8 = r2
            goto L3b
        L39:
            r8 = r23
        L3b:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L41
            r9 = r2
            goto L43
        L41:
            r9 = r24
        L43:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L49
            r10 = r2
            goto L4b
        L49:
            r10 = r25
        L4b:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L51
            r11 = r2
            goto L53
        L51:
            r11 = r26
        L53:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L59
            r12 = r2
            goto L5b
        L59:
            r12 = r27
        L5b:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L61
            r13 = r2
            goto L63
        L61:
            r13 = r28
        L63:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L69
            r14 = r2
            goto L6b
        L69:
            r14 = r29
        L6b:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L71
            r15 = r2
            goto L73
        L71:
            r15 = r30
        L73:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L98
            r32 = r2
        L79:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            goto L9b
        L98:
            r32 = r31
            goto L79
        L9b:
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
    }

    public Artwork(java.lang.String r20) {
            r19 = this;
            java.lang.String r0 = "artworkUrl"
            r4 = r20
            kotlin.jvm.internal.l.g(r4, r0)
            r17 = 30720(0x7800, float:4.3048E-41)
            r18 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r1 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    private static final java.lang.String _init_$lambda$29(com.apple.android.music.mediaapi.models.internals.Artwork r3) {
            gk.z r0 = new gk.z
            r0.<init>()
            java.lang.Integer r1 = r3.width
            if (r1 == 0) goto L17
            int r1 = r1.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            if (r1 != 0) goto L19
        L17:
            gk.w r1 = gk.w.INSTANCE
        L19:
            java.lang.String r2 = "width"
            r0.b(r1, r2)
            java.lang.Integer r1 = r3.height
            if (r1 == 0) goto L30
            int r1 = r1.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            if (r1 != 0) goto L32
        L30:
            gk.w r1 = gk.w.INSTANCE
        L32:
            java.lang.String r2 = "height"
            r0.b(r1, r2)
            java.lang.String r1 = r3.url
            if (r1 == 0) goto L41
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L43
        L41:
            gk.w r1 = gk.w.INSTANCE
        L43:
            java.lang.String r2 = "url"
            r0.b(r1, r2)
            java.lang.String r1 = r3.bgColor
            if (r1 == 0) goto L52
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L54
        L52:
            gk.w r1 = gk.w.INSTANCE
        L54:
            java.lang.String r2 = "bgColor"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor1
            if (r1 == 0) goto L63
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L65
        L63:
            gk.w r1 = gk.w.INSTANCE
        L65:
            java.lang.String r2 = "textColor1"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor2
            if (r1 == 0) goto L74
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L76
        L74:
            gk.w r1 = gk.w.INSTANCE
        L76:
            java.lang.String r2 = "textColor2"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor3
            if (r1 == 0) goto L85
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L87
        L85:
            gk.w r1 = gk.w.INSTANCE
        L87:
            java.lang.String r2 = "textColor3"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor4
            if (r1 == 0) goto L96
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L98
        L96:
            gk.w r1 = gk.w.INSTANCE
        L98:
            java.lang.String r2 = "textColor4"
            r0.b(r1, r2)
            gk.e r1 = new gk.e
            r1.<init>()
            _init_$lambda$29$lambda$28$lambda$24(r3, r1)
            gk.d r1 = r1.b()
            java.lang.String r2 = "imageTraits"
            r0.b(r1, r2)
            gk.e r1 = new gk.e
            r1.<init>()
            _init_$lambda$29$lambda$28$lambda$26(r3, r1)
            gk.d r1 = r1.b()
            java.lang.String r2 = "textGradient"
            r0.b(r1, r2)
            com.apple.android.music.mediaapi.models.internals.Gradient r3 = r3.gradient
            if (r3 == 0) goto Lcc
            java.lang.String r1 = "gradient"
            gk.l r3 = r3.toJsonElement()
            r0.b(r3, r1)
        Lcc:
            gk.y r3 = r0.a()
            java.lang.String r3 = r3.toString()
            return r3
    }

    private static final kotlin.Unit _init_$lambda$29$lambda$28$lambda$24(com.apple.android.music.mediaapi.models.internals.Artwork r3, gk.e r4) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String[] r3 = r3.imageTraits
            if (r3 == 0) goto L19
            int r0 = r3.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L19
            r2 = r3[r1]
            gk.B r2 = gk.m.c(r2)
            r4.a(r2)
            int r1 = r1 + 1
            goto Lb
        L19:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit _init_$lambda$29$lambda$28$lambda$26(com.apple.android.music.mediaapi.models.internals.Artwork r3, gk.e r4) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String[] r3 = r3.textGradient
            if (r3 == 0) goto L19
            int r0 = r3.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L19
            r2 = r3[r1]
            gk.B r2 = gk.m.c(r2)
            r4.a(r2)
            int r1 = r1 + 1
            goto Lb
        L19:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static /* synthetic */ java.lang.String a(com.apple.android.music.mediaapi.models.internals.Artwork r0) {
            java.lang.String r0 = _init_$lambda$29(r0)
            return r0
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Artwork.$childSerializers
            return r0
    }

    public static /* synthetic */ java.lang.String b(com.apple.android.music.mediaapi.models.internals.Artwork r0) {
            java.lang.String r0 = lazyJsonString_delegate$lambda$14(r0)
            return r0
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.Artwork copy$default(com.apple.android.music.mediaapi.models.internals.Artwork r16, java.lang.Integer r17, java.lang.Integer r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String[] r25, java.lang.String[] r26, com.apple.android.music.mediaapi.models.internals.Gradient r27, com.apple.android.music.mediaapi.models.internals.Artwork r28, com.apple.android.music.mediaapi.models.internals.Artwork r29, java.lang.Boolean r30, java.lang.String[] r31, int r32, java.lang.Object r33) {
            r0 = r16
            r1 = r32
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            java.lang.Integer r2 = r0.width
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            java.lang.Integer r3 = r0.height
            goto L16
        L14:
            r3 = r18
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            java.lang.String r4 = r0.url
            goto L1f
        L1d:
            r4 = r19
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            java.lang.String r5 = r0.bgColor
            goto L28
        L26:
            r5 = r20
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            java.lang.String r6 = r0.textColor1
            goto L31
        L2f:
            r6 = r21
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            java.lang.String r7 = r0.textColor2
            goto L3a
        L38:
            r7 = r22
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            java.lang.String r8 = r0.textColor3
            goto L43
        L41:
            r8 = r23
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            java.lang.String r9 = r0.textColor4
            goto L4c
        L4a:
            r9 = r24
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            java.lang.String[] r10 = r0.imageTraits
            goto L55
        L53:
            r10 = r25
        L55:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L5c
            java.lang.String[] r11 = r0.textGradient
            goto L5e
        L5c:
            r11 = r26
        L5e:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L65
            com.apple.android.music.mediaapi.models.internals.Gradient r12 = r0.gradient
            goto L67
        L65:
            r12 = r27
        L67:
            r13 = r1 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = r0.darkFlavor
            goto L70
        L6e:
            r13 = r28
        L70:
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L77
            com.apple.android.music.mediaapi.models.internals.Artwork r14 = r0.lightFlavor
            goto L79
        L77:
            r14 = r29
        L79:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L80
            java.lang.Boolean r15 = r0.hasP3
            goto L82
        L80:
            r15 = r30
        L82:
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto La9
            java.lang.String[] r1 = r0.recommendedCropCodes
            r32 = r1
        L8a:
            r17 = r0
            r18 = r2
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            goto Lac
        La9:
            r32 = r31
            goto L8a
        Lac:
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r17.copy(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return r0
    }

    public static /* synthetic */ void getBgColor$annotations() {
            return
    }

    public static /* synthetic */ void getHasP3$annotations() {
            return
    }

    public static /* synthetic */ void getHeight$annotations() {
            return
    }

    private final java.lang.String getLazyJsonString() {
            r0 = this;
            ai.k r0 = r0.lazyJsonString$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public static /* synthetic */ void getRecommendedCropCodes$annotations() {
            return
    }

    public static /* synthetic */ void getTextColor1$annotations() {
            return
    }

    public static /* synthetic */ void getTextColor2$annotations() {
            return
    }

    public static /* synthetic */ void getTextColor3$annotations() {
            return
    }

    public static /* synthetic */ void getTextColor4$annotations() {
            return
    }

    public static /* synthetic */ void getUrl$annotations() {
            return
    }

    public static /* synthetic */ void getWidth$annotations() {
            return
    }

    private static final java.lang.String lazyJsonString_delegate$lambda$14(com.apple.android.music.mediaapi.models.internals.Artwork r3) {
            gk.z r0 = new gk.z
            r0.<init>()
            java.lang.Integer r1 = r3.width
            if (r1 == 0) goto L17
            int r1 = r1.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            if (r1 != 0) goto L19
        L17:
            gk.w r1 = gk.w.INSTANCE
        L19:
            java.lang.String r2 = "width"
            r0.b(r1, r2)
            java.lang.Integer r1 = r3.height
            if (r1 == 0) goto L30
            int r1 = r1.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            if (r1 != 0) goto L32
        L30:
            gk.w r1 = gk.w.INSTANCE
        L32:
            java.lang.String r2 = "height"
            r0.b(r1, r2)
            java.lang.String r1 = r3.url
            if (r1 == 0) goto L41
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L43
        L41:
            gk.w r1 = gk.w.INSTANCE
        L43:
            java.lang.String r2 = "url"
            r0.b(r1, r2)
            java.lang.String r1 = r3.bgColor
            if (r1 == 0) goto L52
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L54
        L52:
            gk.w r1 = gk.w.INSTANCE
        L54:
            java.lang.String r2 = "bgColor"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor1
            if (r1 == 0) goto L63
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L65
        L63:
            gk.w r1 = gk.w.INSTANCE
        L65:
            java.lang.String r2 = "textColor1"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor2
            if (r1 == 0) goto L74
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L76
        L74:
            gk.w r1 = gk.w.INSTANCE
        L76:
            java.lang.String r2 = "textColor2"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor3
            if (r1 == 0) goto L85
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L87
        L85:
            gk.w r1 = gk.w.INSTANCE
        L87:
            java.lang.String r2 = "textColor3"
            r0.b(r1, r2)
            java.lang.String r1 = r3.textColor4
            if (r1 == 0) goto L96
            gk.B r1 = gk.m.c(r1)
            if (r1 != 0) goto L98
        L96:
            gk.w r1 = gk.w.INSTANCE
        L98:
            java.lang.String r2 = "textColor4"
            r0.b(r1, r2)
            gk.e r1 = new gk.e
            r1.<init>()
            lazyJsonString_delegate$lambda$14$lambda$13$lambda$9(r3, r1)
            gk.d r1 = r1.b()
            java.lang.String r2 = "imageTraits"
            r0.b(r1, r2)
            gk.e r1 = new gk.e
            r1.<init>()
            lazyJsonString_delegate$lambda$14$lambda$13$lambda$11(r3, r1)
            gk.d r1 = r1.b()
            java.lang.String r2 = "textGradient"
            r0.b(r1, r2)
            com.apple.android.music.mediaapi.models.internals.Gradient r3 = r3.gradient
            if (r3 == 0) goto Lcc
            java.lang.String r1 = "gradient"
            gk.l r3 = r3.toJsonElement()
            r0.b(r3, r1)
        Lcc:
            gk.y r3 = r0.a()
            java.lang.String r3 = r3.toString()
            return r3
    }

    private static final kotlin.Unit lazyJsonString_delegate$lambda$14$lambda$13$lambda$11(com.apple.android.music.mediaapi.models.internals.Artwork r3, gk.e r4) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String[] r3 = r3.textGradient
            if (r3 == 0) goto L19
            int r0 = r3.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L19
            r2 = r3[r1]
            gk.B r2 = gk.m.c(r2)
            r4.a(r2)
            int r1 = r1 + 1
            goto Lb
        L19:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit lazyJsonString_delegate$lambda$14$lambda$13$lambda$9(com.apple.android.music.mediaapi.models.internals.Artwork r3, gk.e r4) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String[] r3 = r3.imageTraits
            if (r3 == 0) goto L19
            int r0 = r3.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L19
            r2 = r3[r1]
            gk.B r2 = gk.m.c(r2)
            r4.a(r2)
            int r1 = r1 + 1
            goto Lb
        L19:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Artwork r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Artwork.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.Integer r1 = r4.width
            if (r1 == 0) goto L15
        Ld:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r4.width
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.Integer r1 = r4.height
            if (r1 == 0) goto L28
        L20:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r4.height
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r1 = r4.url
            if (r1 == 0) goto L3b
        L33:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.url
            r3 = 2
            r5.Z(r6, r3, r1, r2)
        L3b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L42
            goto L46
        L42:
            java.lang.String r1 = r4.bgColor
            if (r1 == 0) goto L4e
        L46:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.bgColor
            r3 = 3
            r5.Z(r6, r3, r1, r2)
        L4e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L55
            goto L59
        L55:
            java.lang.String r1 = r4.textColor1
            if (r1 == 0) goto L61
        L59:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.textColor1
            r3 = 4
            r5.Z(r6, r3, r1, r2)
        L61:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L68
            goto L6c
        L68:
            java.lang.String r1 = r4.textColor2
            if (r1 == 0) goto L74
        L6c:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.textColor2
            r3 = 5
            r5.Z(r6, r3, r1, r2)
        L74:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L7b
            goto L7f
        L7b:
            java.lang.String r1 = r4.textColor3
            if (r1 == 0) goto L87
        L7f:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.textColor3
            r3 = 6
            r5.Z(r6, r3, r1, r2)
        L87:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L8e
            goto L92
        L8e:
            java.lang.String r1 = r4.textColor4
            if (r1 == 0) goto L9a
        L92:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.textColor4
            r3 = 7
            r5.Z(r6, r3, r1, r2)
        L9a:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto La1
            goto La5
        La1:
            java.lang.String[] r1 = r4.imageTraits
            if (r1 == 0) goto Lae
        La5:
            r1 = 8
            r2 = r0[r1]
            java.lang.String[] r3 = r4.imageTraits
            r5.Z(r6, r1, r2, r3)
        Lae:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lb5
            goto Lb9
        Lb5:
            java.lang.String[] r1 = r4.textGradient
            if (r1 == 0) goto Lc2
        Lb9:
            r1 = 9
            r2 = r0[r1]
            java.lang.String[] r3 = r4.textGradient
            r5.Z(r6, r1, r2, r3)
        Lc2:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc9
            goto Lcd
        Lc9:
            com.apple.android.music.mediaapi.models.internals.Gradient r1 = r4.gradient
            if (r1 == 0) goto Ld6
        Lcd:
            com.apple.android.music.mediaapi.models.internals.Gradient$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Gradient$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Gradient r2 = r4.gradient
            r3 = 10
            r5.Z(r6, r3, r1, r2)
        Ld6:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Ldd
            goto Le1
        Ldd:
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r4.darkFlavor
            if (r1 == 0) goto Lea
        Le1:
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r4.darkFlavor
            r3 = 11
            r5.Z(r6, r3, r1, r2)
        Lea:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lf1
            goto Lf5
        Lf1:
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r4.lightFlavor
            if (r1 == 0) goto Lfe
        Lf5:
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r4.lightFlavor
            r3 = 12
            r5.Z(r6, r3, r1, r2)
        Lfe:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L105
            goto L109
        L105:
            java.lang.Boolean r1 = r4.hasP3
            if (r1 == 0) goto L112
        L109:
            fk.h r1 = fk.C4965h.f58317a
            java.lang.Boolean r2 = r4.hasP3
            r3 = 13
            r5.Z(r6, r3, r1, r2)
        L112:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L119
            goto L11d
        L119:
            java.lang.String[] r1 = r4.recommendedCropCodes
            if (r1 == 0) goto L126
        L11d:
            r1 = 14
            r0 = r0[r1]
            java.lang.String[] r4 = r4.recommendedCropCodes
            r5.Z(r6, r1, r0, r4)
        L126:
            return
    }

    public final java.lang.Integer component1() {
            r0 = this;
            java.lang.Integer r0 = r0.width
            return r0
    }

    public final java.lang.String[] component10() {
            r0 = this;
            java.lang.String[] r0 = r0.textGradient
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Gradient component11() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Gradient r0 = r0.gradient
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Artwork component12() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.darkFlavor
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Artwork component13() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.lightFlavor
            return r0
    }

    public final java.lang.Boolean component14() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasP3
            return r0
    }

    public final java.lang.String[] component15() {
            r0 = this;
            java.lang.String[] r0 = r0.recommendedCropCodes
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.height
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.bgColor
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.textColor1
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.textColor2
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.textColor3
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.textColor4
            return r0
    }

    public final java.lang.String[] component9() {
            r0 = this;
            java.lang.String[] r0 = r0.imageTraits
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Artwork copy(java.lang.Integer r17, java.lang.Integer r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String[] r25, java.lang.String[] r26, com.apple.android.music.mediaapi.models.internals.Gradient r27, com.apple.android.music.mediaapi.models.internals.Artwork r28, com.apple.android.music.mediaapi.models.internals.Artwork r29, java.lang.Boolean r30, java.lang.String[] r31) {
            r16 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = new com.apple.android.music.mediaapi.models.internals.Artwork
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r28
            r13 = r29
            r14 = r30
            r15 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.Artwork
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = (com.apple.android.music.mediaapi.models.internals.Artwork) r5
            java.lang.Integer r1 = r4.width
            java.lang.Integer r3 = r5.width
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.height
            java.lang.Integer r3 = r5.height
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.bgColor
            java.lang.String r3 = r5.bgColor
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.textColor1
            java.lang.String r3 = r5.textColor1
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.textColor2
            java.lang.String r3 = r5.textColor2
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.textColor3
            java.lang.String r3 = r5.textColor3
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.textColor4
            java.lang.String r3 = r5.textColor4
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String[] r1 = r4.imageTraits
            java.lang.String[] r3 = r5.imageTraits
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.String[] r1 = r4.textGradient
            java.lang.String[] r3 = r5.textGradient
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            com.apple.android.music.mediaapi.models.internals.Gradient r1 = r4.gradient
            com.apple.android.music.mediaapi.models.internals.Gradient r3 = r5.gradient
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r4.darkFlavor
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r5.darkFlavor
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r4.lightFlavor
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r5.lightFlavor
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L9b
            return r2
        L9b:
            java.lang.Boolean r1 = r4.hasP3
            java.lang.Boolean r3 = r5.hasP3
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto La6
            return r2
        La6:
            java.lang.String[] r4 = r4.recommendedCropCodes
            java.lang.String[] r5 = r5.recommendedCropCodes
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto Lb1
            return r2
        Lb1:
            return r0
    }

    public final java.lang.String getBgColor() {
            r0 = this;
            java.lang.String r0 = r0.bgColor
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Artwork getDarkFlavor() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.darkFlavor
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Gradient getGradient() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Gradient r0 = r0.gradient
            return r0
    }

    public final java.lang.Boolean getHasP3() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasP3
            return r0
    }

    public final java.lang.Integer getHeight() {
            r0 = this;
            java.lang.Integer r0 = r0.height
            return r0
    }

    public final java.lang.String[] getImageTraits() {
            r0 = this;
            java.lang.String[] r0 = r0.imageTraits
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Artwork getLightFlavor() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.lightFlavor
            return r0
    }

    public final java.lang.String[] getRecommendedCropCodes() {
            r0 = this;
            java.lang.String[] r0 = r0.recommendedCropCodes
            return r0
    }

    public final java.lang.String getTextColor1() {
            r0 = this;
            java.lang.String r0 = r0.textColor1
            return r0
    }

    public final java.lang.String getTextColor2() {
            r0 = this;
            java.lang.String r0 = r0.textColor2
            return r0
    }

    public final java.lang.String getTextColor3() {
            r0 = this;
            java.lang.String r0 = r0.textColor3
            return r0
    }

    public final java.lang.String getTextColor4() {
            r0 = this;
            java.lang.String r0 = r0.textColor4
            return r0
    }

    public final java.lang.String[] getTextGradient() {
            r0 = this;
            java.lang.String[] r0 = r0.textGradient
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
            java.lang.Integer r0 = r3.width
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.height
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.url
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.bgColor
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.textColor1
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.textColor2
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.textColor3
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.textColor4
            if (r2 != 0) goto L61
            r2 = r1
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String[] r2 = r3.imageTraits
            if (r2 != 0) goto L6e
            r2 = r1
            goto L72
        L6e:
            int r2 = java.util.Arrays.hashCode(r2)
        L72:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String[] r2 = r3.textGradient
            if (r2 != 0) goto L7b
            r2 = r1
            goto L7f
        L7b:
            int r2 = java.util.Arrays.hashCode(r2)
        L7f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.mediaapi.models.internals.Gradient r2 = r3.gradient
            if (r2 != 0) goto L88
            r2 = r1
            goto L8c
        L88:
            int r2 = r2.hashCode()
        L8c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r3.darkFlavor
            if (r2 != 0) goto L95
            r2 = r1
            goto L99
        L95:
            int r2 = r2.hashCode()
        L99:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r3.lightFlavor
            if (r2 != 0) goto La2
            r2 = r1
            goto La6
        La2:
            int r2 = r2.hashCode()
        La6:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.hasP3
            if (r2 != 0) goto Laf
            r2 = r1
            goto Lb3
        Laf:
            int r2 = r2.hashCode()
        Lb3:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String[] r3 = r3.recommendedCropCodes
            if (r3 != 0) goto Lbb
            goto Lbf
        Lbb:
            int r1 = java.util.Arrays.hashCode(r3)
        Lbf:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toJSON() {
            r0 = this;
            java.lang.String r0 = r0.getLazyJsonString()
            return r0
    }

    public java.lang.String toString() {
            r16 = this;
            r0 = r16
            java.lang.Integer r1 = r0.width
            java.lang.Integer r2 = r0.height
            java.lang.String r3 = r0.url
            java.lang.String r4 = r0.bgColor
            java.lang.String r5 = r0.textColor1
            java.lang.String r6 = r0.textColor2
            java.lang.String r7 = r0.textColor3
            java.lang.String r8 = r0.textColor4
            java.lang.String[] r9 = r0.imageTraits
            java.lang.String r9 = java.util.Arrays.toString(r9)
            java.lang.String[] r10 = r0.textGradient
            java.lang.String r10 = java.util.Arrays.toString(r10)
            com.apple.android.music.mediaapi.models.internals.Gradient r11 = r0.gradient
            com.apple.android.music.mediaapi.models.internals.Artwork r12 = r0.darkFlavor
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = r0.lightFlavor
            java.lang.Boolean r14 = r0.hasP3
            java.lang.String[] r0 = r0.recommendedCropCodes
            java.lang.String r0 = java.util.Arrays.toString(r0)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r16 = r0
            java.lang.String r0 = "Artwork(width="
            r15.<init>(r0)
            r15.append(r1)
            java.lang.String r0 = ", height="
            r15.append(r0)
            r15.append(r2)
            java.lang.String r0 = ", url="
            r15.append(r0)
            java.lang.String r0 = ", bgColor="
            java.lang.String r1 = ", textColor1="
            G4.A.c(r15, r3, r0, r4, r1)
            java.lang.String r0 = ", textColor2="
            java.lang.String r1 = ", textColor3="
            G4.A.c(r15, r5, r0, r6, r1)
            java.lang.String r0 = ", textColor4="
            java.lang.String r1 = ", imageTraits="
            G4.A.c(r15, r7, r0, r8, r1)
            java.lang.String r0 = ", textGradient="
            java.lang.String r1 = ", gradient="
            G4.A.c(r15, r9, r0, r10, r1)
            r15.append(r11)
            java.lang.String r0 = ", darkFlavor="
            r15.append(r0)
            r15.append(r12)
            java.lang.String r0 = ", lightFlavor="
            r15.append(r0)
            r15.append(r13)
            java.lang.String r0 = ", hasP3="
            r15.append(r0)
            r15.append(r14)
            java.lang.String r0 = ", recommendedCropCodes="
            r15.append(r0)
            java.lang.String r0 = ")"
            r1 = r16
            java.lang.String r0 = J3.B.a(r15, r1, r0)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            java.lang.String r0 = "dest"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Integer r0 = r3.width
            r1 = 1
            r2 = 0
            if (r0 != 0) goto Lf
            r4.writeInt(r2)
            goto L19
        Lf:
            r4.writeInt(r1)
            int r0 = r0.intValue()
            r4.writeInt(r0)
        L19:
            java.lang.Integer r0 = r3.height
            if (r0 != 0) goto L21
            r4.writeInt(r2)
            goto L2b
        L21:
            r4.writeInt(r1)
            int r0 = r0.intValue()
            r4.writeInt(r0)
        L2b:
            java.lang.String r0 = r3.url
            r4.writeString(r0)
            java.lang.String r0 = r3.bgColor
            r4.writeString(r0)
            java.lang.String r0 = r3.textColor1
            r4.writeString(r0)
            java.lang.String r0 = r3.textColor2
            r4.writeString(r0)
            java.lang.String r0 = r3.textColor3
            r4.writeString(r0)
            java.lang.String r0 = r3.textColor4
            r4.writeString(r0)
            java.lang.String[] r0 = r3.imageTraits
            r4.writeStringArray(r0)
            java.lang.String[] r0 = r3.textGradient
            r4.writeStringArray(r0)
            com.apple.android.music.mediaapi.models.internals.Gradient r0 = r3.gradient
            if (r0 != 0) goto L5b
            r4.writeInt(r2)
            goto L61
        L5b:
            r4.writeInt(r1)
            r0.writeToParcel(r4, r5)
        L61:
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r3.darkFlavor
            if (r0 != 0) goto L69
            r4.writeInt(r2)
            goto L6f
        L69:
            r4.writeInt(r1)
            r0.writeToParcel(r4, r5)
        L6f:
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r3.lightFlavor
            if (r0 != 0) goto L77
            r4.writeInt(r2)
            goto L7d
        L77:
            r4.writeInt(r1)
            r0.writeToParcel(r4, r5)
        L7d:
            java.lang.Boolean r5 = r3.hasP3
            if (r5 != 0) goto L85
            r4.writeInt(r2)
            goto L8f
        L85:
            r4.writeInt(r1)
            boolean r5 = r5.booleanValue()
            r4.writeInt(r5)
        L8f:
            java.lang.String[] r3 = r3.recommendedCropCodes
            r4.writeStringArray(r3)
            return
    }
}
