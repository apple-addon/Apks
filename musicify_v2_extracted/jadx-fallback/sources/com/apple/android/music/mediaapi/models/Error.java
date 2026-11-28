package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000278BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"JX\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b0\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u00103R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b4\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\"¨\u00069"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Error;", "", "", "id", "", "status", "code", "title", "detail", "Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Error;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "()Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;)Lcom/apple/android/music/mediaapi/models/Error;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/lang/Integer;", "getStatus", "getCode", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getDetail", "Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "getMeta", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Error {
    public static final java.lang.String CODE_NO_RELATED_RESOURCES = "40403";
    public static final com.apple.android.music.mediaapi.models.Error.Companion Companion = null;
    private final java.lang.String code;
    private final java.lang.String detail;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f45355id;
    private final com.apple.android.music.mediaapi.models.ErrorMeta meta;
    private final java.lang.Integer status;
    private java.lang.String title;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Error$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Error;", "serializer", "()Lbk/c;", "", "CODE_NO_RELATED_RESOURCES", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.Error> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Error$$serializer r0 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Error$Companion r0 = new com.apple.android.music.mediaapi.models.Error$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Error.Companion = r0
            return
    }

    public Error() {
            r9 = this;
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public /* synthetic */ Error(int r2, java.lang.String r3, java.lang.Integer r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, com.apple.android.music.mediaapi.models.ErrorMeta r8, fk.k0 r9) {
            r1 = this;
            r1.<init>()
            r9 = r2 & 1
            r0 = 0
            if (r9 != 0) goto Lb
            r1.f45355id = r0
            goto Ld
        Lb:
            r1.f45355id = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.status = r0
            goto L16
        L14:
            r1.status = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.code = r0
            goto L1f
        L1d:
            r1.code = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.title = r0
            goto L28
        L26:
            r1.title = r6
        L28:
            r3 = r2 & 16
            if (r3 != 0) goto L2f
            r1.detail = r0
            goto L31
        L2f:
            r1.detail = r7
        L31:
            r2 = r2 & 32
            if (r2 != 0) goto L38
            r1.meta = r0
            return
        L38:
            r1.meta = r8
            return
    }

    public Error(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.ErrorMeta r6) {
            r0 = this;
            r0.<init>()
            r0.f45355id = r1
            r0.status = r2
            r0.code = r3
            r0.title = r4
            r0.detail = r5
            r0.meta = r6
            return
    }

    public /* synthetic */ Error(java.lang.String r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, com.apple.android.music.mediaapi.models.ErrorMeta r7, int r8, kotlin.jvm.internal.C5263g r9) {
            r1 = this;
            r9 = r8 & 1
            r0 = 0
            if (r9 == 0) goto L6
            r2 = r0
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lb
            r3 = r0
        Lb:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = r0
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L15
            r5 = r0
        L15:
            r9 = r8 & 16
            if (r9 == 0) goto L1a
            r6 = r0
        L1a:
            r8 = r8 & 32
            if (r8 == 0) goto L1f
            r7 = r0
        L1f:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.Error copy$default(com.apple.android.music.mediaapi.models.Error r0, java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.ErrorMeta r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r1 = r0.f45355id
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            java.lang.Integer r2 = r0.status
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            java.lang.String r3 = r0.code
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            java.lang.String r4 = r0.title
        L18:
            r8 = r7 & 16
            if (r8 == 0) goto L1e
            java.lang.String r5 = r0.detail
        L1e:
            r7 = r7 & 32
            if (r7 == 0) goto L24
            com.apple.android.music.mediaapi.models.ErrorMeta r6 = r0.meta
        L24:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.mediaapi.models.Error r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.Error r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.f45355id
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.f45355id
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.Integer r0 = r3.status
            if (r0 == 0) goto L26
        L1e:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.status
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.code
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.code
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.title
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.title
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            java.lang.String r0 = r3.detail
            if (r0 == 0) goto L5f
        L57:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.detail
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L5f:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L66
            goto L6a
        L66:
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = r3.meta
            if (r0 == 0) goto L72
        L6a:
            com.apple.android.music.mediaapi.models.ErrorMeta$$serializer r0 = com.apple.android.music.mediaapi.models.ErrorMeta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.ErrorMeta r3 = r3.meta
            r1 = 5
            r4.Z(r5, r1, r0, r3)
        L72:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f45355id
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.code
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.detail
            return r0
    }

    public final com.apple.android.music.mediaapi.models.ErrorMeta component6() {
            r0 = this;
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = r0.meta
            return r0
    }

    public final com.apple.android.music.mediaapi.models.Error copy(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.ErrorMeta r6) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.Error
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.Error r5 = (com.apple.android.music.mediaapi.models.Error) r5
            java.lang.String r1 = r4.f45355id
            java.lang.String r3 = r5.f45355id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.status
            java.lang.Integer r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.code
            java.lang.String r3 = r5.code
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.title
            java.lang.String r3 = r5.title
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.detail
            java.lang.String r3 = r5.detail
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            com.apple.android.music.mediaapi.models.ErrorMeta r4 = r4.meta
            com.apple.android.music.mediaapi.models.ErrorMeta r5 = r5.meta
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final java.lang.String getCode() {
            r0 = this;
            java.lang.String r0 = r0.code
            return r0
    }

    public final java.lang.String getDetail() {
            r0 = this;
            java.lang.String r0 = r0.detail
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45355id
            return r0
    }

    public final com.apple.android.music.mediaapi.models.ErrorMeta getMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = r0.meta
            return r0
    }

    public final java.lang.Integer getStatus() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f45355id
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.status
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.code
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.title
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.detail
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.mediaapi.models.ErrorMeta r3 = r3.meta
            if (r3 != 0) goto L46
            goto L4a
        L46:
            int r1 = r3.hashCode()
        L4a:
            int r0 = r0 + r1
            return r0
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.String r0 = r7.f45355id
            java.lang.Integer r1 = r7.status
            java.lang.String r2 = r7.code
            java.lang.String r3 = r7.title
            java.lang.String r4 = r7.detail
            com.apple.android.music.mediaapi.models.ErrorMeta r7 = r7.meta
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Error(id="
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ", status="
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = ", code="
            r5.append(r0)
            java.lang.String r0 = ", title="
            java.lang.String r1 = ", detail="
            G4.A.c(r5, r2, r0, r3, r1)
            r5.append(r4)
            java.lang.String r0 = ", meta="
            r5.append(r0)
            r5.append(r7)
            java.lang.String r7 = ")"
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            return r7
    }
}
