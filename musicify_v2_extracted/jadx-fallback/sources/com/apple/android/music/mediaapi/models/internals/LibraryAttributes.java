package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b4\b\u0017\u0018\u0000 W2\u00020\u0001:\u0002XWB¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001bB©\u0001\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001fJ'\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010,\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b\t\u00105\"\u0004\b8\u00107R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b9\u0010*\"\u0004\b:\u0010\u001bR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010;\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\bB\u0010.\"\u0004\bC\u00100R.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00103\u001a\u0004\b\u0014\u00105\"\u0004\bN\u00107R\"\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00103\u001a\u0004\b\u0015\u00105\"\u0004\bO\u00107R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010;\u001a\u0004\bP\u0010=\"\u0004\bQ\u0010?R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "Ljava/io/Serializable;", "", "persistentId", "", "cloudId", "universalCloudId", "", "inMyLibrary", "isDownloaded", "fileSize", "", "likeState", "pinAction", "fetchableArtworkToken", "", "Lcom/apple/android/music/model/ArtworkVariantType;", "allArtworkTokens", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "artworkVariants", "isPublic", "isSubscribed", "actionButtonState", "", "relevanceScore", "<init>", "(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZID)V", "(J)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Lek/b;Ldk/e;)V", "J", "getPersistentId", "()J", "setPersistentId", "Ljava/lang/String;", "getCloudId", "()Ljava/lang/String;", "setCloudId", "(Ljava/lang/String;)V", "getUniversalCloudId", "setUniversalCloudId", "Z", "getInMyLibrary", "()Z", "setInMyLibrary", "(Z)V", "setDownloaded", "getFileSize", "setFileSize", "I", "getLikeState", "()I", "setLikeState", "(I)V", "getPinAction", "setPinAction", "getFetchableArtworkToken", "setFetchableArtworkToken", "Ljava/util/Map;", "getAllArtworkTokens", "()Ljava/util/Map;", "setAllArtworkTokens", "(Ljava/util/Map;)V", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "getArtworkVariants", "()Lcom/apple/android/music/model/ArtworkVariantsInfo;", "setArtworkVariants", "(Lcom/apple/android/music/model/ArtworkVariantsInfo;)V", "setPublic", "setSubscribed", "getActionButtonState", "setActionButtonState", "D", "getRelevanceScore", "()D", "setRelevanceScore", "(D)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class LibraryAttributes implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.LibraryAttributes.Companion Companion = null;
    private int actionButtonState;
    private java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> allArtworkTokens;
    private com.apple.android.music.model.ArtworkVariantsInfo artworkVariants;
    private java.lang.String cloudId;
    private java.lang.String fetchableArtworkToken;
    private long fileSize;
    private boolean inMyLibrary;
    private boolean isDownloaded;
    private boolean isPublic;
    private boolean isSubscribed;
    private int likeState;
    private long persistentId;
    private int pinAction;
    private double relevanceScore;
    private java.lang.String universalCloudId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.LibraryAttributes> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer r0 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$Companion r0 = new com.apple.android.music.mediaapi.models.internals.LibraryAttributes$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes.Companion = r0
            fk.L r0 = new fk.L
            java.lang.String r2 = "com.apple.android.music.model.ArtworkVariantType"
            com.apple.android.music.model.ArtworkVariantType[] r3 = com.apple.android.music.model.ArtworkVariantType.values()
            fk.y r2 = L0.a.k(r2, r3)
            fk.o0 r3 = fk.o0.f58340a
            r0.<init>(r2, r3)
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
            r2[r3] = r1
            r3 = 9
            r2[r3] = r0
            r0 = 10
            r2[r0] = r1
            r0 = 11
            r2[r0] = r1
            r0 = 12
            r2[r0] = r1
            r0 = 13
            r2[r0] = r1
            r0 = 14
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes.$childSerializers = r2
            return
    }

    public LibraryAttributes(int r4, long r5, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10, long r11, int r13, int r14, java.lang.String r15, java.util.Map r16, com.apple.android.music.model.ArtworkVariantsInfo r17, boolean r18, boolean r19, int r20, double r21, fk.k0 r23) {
            r3 = this;
            r0 = r4 & 1
            r1 = 0
            r2 = 1
            if (r2 != r0) goto Laa
            r3.<init>()
            r3.persistentId = r5
            r5 = r4 & 2
            if (r5 != 0) goto L12
            r3.cloudId = r1
            goto L14
        L12:
            r3.cloudId = r7
        L14:
            r5 = r4 & 4
            if (r5 != 0) goto L1b
            r3.universalCloudId = r1
            goto L1d
        L1b:
            r3.universalCloudId = r8
        L1d:
            r5 = r4 & 8
            r6 = 0
            if (r5 != 0) goto L25
            r3.inMyLibrary = r6
            goto L27
        L25:
            r3.inMyLibrary = r9
        L27:
            r5 = r4 & 16
            if (r5 != 0) goto L2e
            r3.isDownloaded = r6
            goto L30
        L2e:
            r3.isDownloaded = r10
        L30:
            r5 = r4 & 32
            if (r5 != 0) goto L39
            r7 = 0
            r3.fileSize = r7
            goto L3b
        L39:
            r3.fileSize = r11
        L3b:
            r5 = r4 & 64
            if (r5 != 0) goto L42
            r3.likeState = r6
            goto L44
        L42:
            r3.likeState = r13
        L44:
            r5 = r4 & 128(0x80, float:1.8E-43)
            if (r5 != 0) goto L4b
            r3.pinAction = r6
            goto L4d
        L4b:
            r3.pinAction = r14
        L4d:
            r5 = r4 & 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L54
            r3.fetchableArtworkToken = r1
            goto L56
        L54:
            r3.fetchableArtworkToken = r15
        L56:
            r5 = r4 & 512(0x200, float:7.17E-43)
            if (r5 != 0) goto L6f
            java.lang.String r5 = r3.fetchableArtworkToken
            if (r5 == 0) goto L6a
            com.apple.android.music.model.ArtworkVariantType r7 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r5)
            java.util.Map r5 = p042bi.G.o(r8)
            goto L6c
        L6a:
            bi.y r5 = p042bi.y.f36259a
        L6c:
            r3.allArtworkTokens = r5
            goto L72
        L6f:
            r5 = r16
            goto L6c
        L72:
            r5 = r4 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L79
            r3.artworkVariants = r1
            goto L7d
        L79:
            r5 = r17
            r3.artworkVariants = r5
        L7d:
            r5 = r4 & 2048(0x800, float:2.87E-42)
            if (r5 != 0) goto L84
            r3.isPublic = r6
            goto L88
        L84:
            r5 = r18
            r3.isPublic = r5
        L88:
            r5 = r4 & 4096(0x1000, float:5.74E-42)
            if (r5 != 0) goto L8f
            r3.isSubscribed = r6
            goto L93
        L8f:
            r5 = r19
            r3.isSubscribed = r5
        L93:
            r5 = r4 & 8192(0x2000, float:1.148E-41)
            if (r5 != 0) goto L9a
            r3.actionButtonState = r6
            goto L9e
        L9a:
            r5 = r20
            r3.actionButtonState = r5
        L9e:
            r4 = r4 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto La7
            r4 = 0
        La4:
            r3.relevanceScore = r4
            return
        La7:
            r4 = r21
            goto La4
        Laa:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer r3 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.INSTANCE
            dk.e r3 = r3.getDescriptor()
            Ji.e.h(r4, r2, r3)
            throw r1
    }

    public LibraryAttributes(long r22) {
            r21 = this;
            r19 = 32764(0x7ffc, float:4.5912E-41)
            r20 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r0 = r21
            r1 = r22
            r0.<init>(r1, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
            return
    }

    public LibraryAttributes(long r2, java.lang.String r4, java.lang.String r5, boolean r6, boolean r7, long r8, int r10, int r11, java.lang.String r12, java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r13, com.apple.android.music.model.ArtworkVariantsInfo r14, boolean r15, boolean r16, int r17, double r18) {
            r1 = this;
            java.lang.String r0 = "allArtworkTokens"
            kotlin.jvm.internal.l.g(r13, r0)
            r1.<init>()
            r1.persistentId = r2
            r1.cloudId = r4
            r1.universalCloudId = r5
            r1.inMyLibrary = r6
            r1.isDownloaded = r7
            r1.fileSize = r8
            r1.likeState = r10
            r1.pinAction = r11
            r1.fetchableArtworkToken = r12
            r1.allArtworkTokens = r13
            r1.artworkVariants = r14
            r1.isPublic = r15
            r2 = r16
            r1.isSubscribed = r2
            r2 = r17
            r1.actionButtonState = r2
            r2 = r18
            r1.relevanceScore = r2
            return
    }

    public LibraryAttributes(long r23, java.lang.String r25, java.lang.String r26, boolean r27, boolean r28, long r29, int r31, int r32, java.lang.String r33, java.util.Map r34, com.apple.android.music.model.ArtworkVariantsInfo r35, boolean r36, boolean r37, int r38, double r39, int r41, kotlin.jvm.internal.C5263g r42) {
            r22 = this;
            r0 = r41
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L9
            r6 = r2
            goto Lb
        L9:
            r6 = r25
        Lb:
            r1 = r0 & 4
            if (r1 == 0) goto L11
            r7 = r2
            goto L13
        L11:
            r7 = r26
        L13:
            r1 = r0 & 8
            r3 = 0
            if (r1 == 0) goto L1a
            r8 = r3
            goto L1c
        L1a:
            r8 = r27
        L1c:
            r1 = r0 & 16
            if (r1 == 0) goto L22
            r9 = r3
            goto L24
        L22:
            r9 = r28
        L24:
            r1 = r0 & 32
            if (r1 == 0) goto L2c
            r4 = 0
            r10 = r4
            goto L2e
        L2c:
            r10 = r29
        L2e:
            r1 = r0 & 64
            if (r1 == 0) goto L34
            r12 = r3
            goto L36
        L34:
            r12 = r31
        L36:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L3c
            r13 = r3
            goto L3e
        L3c:
            r13 = r32
        L3e:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L44
            r14 = r2
            goto L46
        L44:
            r14 = r33
        L46:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L5c
            if (r14 == 0) goto L58
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r14)
            java.util.Map r1 = p042bi.G.o(r4)
            goto L5a
        L58:
            bi.y r1 = p042bi.y.f36259a
        L5a:
            r15 = r1
            goto L5e
        L5c:
            r15 = r34
        L5e:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L65
            r16 = r2
            goto L67
        L65:
            r16 = r35
        L67:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L6e
            r17 = r3
            goto L70
        L6e:
            r17 = r36
        L70:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L77
            r18 = r3
            goto L79
        L77:
            r18 = r37
        L79:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L80
            r19 = r3
            goto L82
        L80:
            r19 = r38
        L82:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8f
            r0 = 0
            r20 = r0
        L8a:
            r3 = r22
            r4 = r23
            goto L92
        L8f:
            r20 = r39
            goto L8a
        L92:
            r3.<init>(r4, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes.$childSerializers
            return r0
    }

    public static final void write$Self(com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5, ek.b r6, p088dk.e r7) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes.$childSerializers
            long r1 = r5.persistentId
            r3 = 0
            r6.S(r7, r3, r1)
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto Lf
            goto L13
        Lf:
            java.lang.String r1 = r5.cloudId
            if (r1 == 0) goto L1b
        L13:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.cloudId
            r3 = 1
            r6.Z(r7, r3, r1, r2)
        L1b:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L22
            goto L26
        L22:
            java.lang.String r1 = r5.universalCloudId
            if (r1 == 0) goto L2e
        L26:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.universalCloudId
            r3 = 2
            r6.Z(r7, r3, r1, r2)
        L2e:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L35
            goto L39
        L35:
            boolean r1 = r5.inMyLibrary
            if (r1 == 0) goto L3f
        L39:
            boolean r1 = r5.inMyLibrary
            r2 = 3
            r6.y(r7, r2, r1)
        L3f:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L46
            goto L4a
        L46:
            boolean r1 = r5.isDownloaded
            if (r1 == 0) goto L50
        L4a:
            boolean r1 = r5.isDownloaded
            r2 = 4
            r6.y(r7, r2, r1)
        L50:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L57
            goto L5f
        L57:
            long r1 = r5.fileSize
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L65
        L5f:
            long r1 = r5.fileSize
            r3 = 5
            r6.S(r7, r3, r1)
        L65:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L6c
            goto L70
        L6c:
            int r1 = r5.likeState
            if (r1 == 0) goto L76
        L70:
            int r1 = r5.likeState
            r2 = 6
            r6.Y(r2, r1, r7)
        L76:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L7d
            goto L81
        L7d:
            int r1 = r5.pinAction
            if (r1 == 0) goto L87
        L81:
            int r1 = r5.pinAction
            r2 = 7
            r6.Y(r2, r1, r7)
        L87:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L8e
            goto L92
        L8e:
            java.lang.String r1 = r5.fetchableArtworkToken
            if (r1 == 0) goto L9b
        L92:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.fetchableArtworkToken
            r3 = 8
            r6.Z(r7, r3, r1, r2)
        L9b:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto La2
            goto Lbc
        La2:
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r1 = r5.allArtworkTokens
            java.lang.String r2 = r5.fetchableArtworkToken
            if (r2 == 0) goto Lb4
            com.apple.android.music.model.ArtworkVariantType r3 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            java.util.Map r2 = p042bi.G.o(r4)
            goto Lb6
        Lb4:
            bi.y r2 = p042bi.y.f36259a
        Lb6:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto Lc5
        Lbc:
            r1 = 9
            r0 = r0[r1]
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r2 = r5.allArtworkTokens
            r6.v(r7, r1, r0, r2)
        Lc5:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto Lcc
            goto Ld0
        Lcc:
            com.apple.android.music.model.ArtworkVariantsInfo r0 = r5.artworkVariants
            if (r0 == 0) goto Ld9
        Ld0:
            com.apple.android.music.model.ArtworkVariantsInfo$$serializer r0 = com.apple.android.music.model.ArtworkVariantsInfo$$serializer.INSTANCE
            com.apple.android.music.model.ArtworkVariantsInfo r1 = r5.artworkVariants
            r2 = 10
            r6.Z(r7, r2, r0, r1)
        Ld9:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto Le0
            goto Le4
        Le0:
            boolean r0 = r5.isPublic
            if (r0 == 0) goto Leb
        Le4:
            boolean r0 = r5.isPublic
            r1 = 11
            r6.y(r7, r1, r0)
        Leb:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto Lf2
            goto Lf6
        Lf2:
            boolean r0 = r5.isSubscribed
            if (r0 == 0) goto Lfd
        Lf6:
            boolean r0 = r5.isSubscribed
            r1 = 12
            r6.y(r7, r1, r0)
        Lfd:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L104
            goto L108
        L104:
            int r0 = r5.actionButtonState
            if (r0 == 0) goto L10f
        L108:
            int r0 = r5.actionButtonState
            r1 = 13
            r6.Y(r1, r0, r7)
        L10f:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L116
            goto L120
        L116:
            double r0 = r5.relevanceScore
            r2 = 0
            int r0 = java.lang.Double.compare(r0, r2)
            if (r0 == 0) goto L127
        L120:
            double r0 = r5.relevanceScore
            r5 = 14
            r6.N(r7, r5, r0)
        L127:
            return
    }

    public final int getActionButtonState() {
            r0 = this;
            int r0 = r0.actionButtonState
            return r0
    }

    public final java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> getAllArtworkTokens() {
            r0 = this;
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r0 = r0.allArtworkTokens
            return r0
    }

    public final com.apple.android.music.model.ArtworkVariantsInfo getArtworkVariants() {
            r0 = this;
            com.apple.android.music.model.ArtworkVariantsInfo r0 = r0.artworkVariants
            return r0
    }

    public final java.lang.String getCloudId() {
            r0 = this;
            java.lang.String r0 = r0.cloudId
            return r0
    }

    public final java.lang.String getFetchableArtworkToken() {
            r0 = this;
            java.lang.String r0 = r0.fetchableArtworkToken
            return r0
    }

    public final long getFileSize() {
            r2 = this;
            long r0 = r2.fileSize
            return r0
    }

    public final boolean getInMyLibrary() {
            r0 = this;
            boolean r0 = r0.inMyLibrary
            return r0
    }

    public final int getLikeState() {
            r0 = this;
            int r0 = r0.likeState
            return r0
    }

    public final long getPersistentId() {
            r2 = this;
            long r0 = r2.persistentId
            return r0
    }

    public final int getPinAction() {
            r0 = this;
            int r0 = r0.pinAction
            return r0
    }

    public final double getRelevanceScore() {
            r2 = this;
            double r0 = r2.relevanceScore
            return r0
    }

    public final java.lang.String getUniversalCloudId() {
            r0 = this;
            java.lang.String r0 = r0.universalCloudId
            return r0
    }

    public final boolean isDownloaded() {
            r0 = this;
            boolean r0 = r0.isDownloaded
            return r0
    }

    public final boolean isPublic() {
            r0 = this;
            boolean r0 = r0.isPublic
            return r0
    }

    public final boolean isSubscribed() {
            r0 = this;
            boolean r0 = r0.isSubscribed
            return r0
    }

    public final void setActionButtonState(int r1) {
            r0 = this;
            r0.actionButtonState = r1
            return
    }

    public final void setAllArtworkTokens(java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.allArtworkTokens = r2
            return
    }

    public final void setArtworkVariants(com.apple.android.music.model.ArtworkVariantsInfo r1) {
            r0 = this;
            r0.artworkVariants = r1
            return
    }

    public final void setCloudId(java.lang.String r1) {
            r0 = this;
            r0.cloudId = r1
            return
    }

    public final void setDownloaded(boolean r1) {
            r0 = this;
            r0.isDownloaded = r1
            return
    }

    public final void setFetchableArtworkToken(java.lang.String r1) {
            r0 = this;
            r0.fetchableArtworkToken = r1
            return
    }

    public final void setFileSize(long r1) {
            r0 = this;
            r0.fileSize = r1
            return
    }

    public final void setInMyLibrary(boolean r1) {
            r0 = this;
            r0.inMyLibrary = r1
            return
    }

    public final void setLikeState(int r1) {
            r0 = this;
            r0.likeState = r1
            return
    }

    public final void setPersistentId(long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }

    public final void setPinAction(int r1) {
            r0 = this;
            r0.pinAction = r1
            return
    }

    public final void setPublic(boolean r1) {
            r0 = this;
            r0.isPublic = r1
            return
    }

    public final void setRelevanceScore(double r1) {
            r0 = this;
            r0.relevanceScore = r1
            return
    }

    public final void setSubscribed(boolean r1) {
            r0 = this;
            r0.isSubscribed = r1
            return
    }

    public final void setUniversalCloudId(java.lang.String r1) {
            r0 = this;
            r0.universalCloudId = r1
            return
    }
}
