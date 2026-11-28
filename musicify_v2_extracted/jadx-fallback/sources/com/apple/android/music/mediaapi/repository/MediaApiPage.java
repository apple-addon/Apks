package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002$%B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0015¨\u0006&"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "", "", "offset", "limit", "<init>", "(II)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IIILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lek/b;Ldk/e;)V", "write$Self", "component1", "()I", "component2", "copy", "(II)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getOffset", "getLimit", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MediaApiPage {
    public static final com.apple.android.music.mediaapi.repository.MediaApiPage.Companion Companion = null;
    public static final int DEFAULT_PAGE_LIMIT = 100;
    private final int limit;
    private final int offset;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPage$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "serializer", "()Lbk/c;", "", "DEFAULT_PAGE_LIMIT", "I", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiPage> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer r0 = com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiPage$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiPage$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiPage.Companion = r0
            return
    }

    public MediaApiPage() {
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
    }

    public MediaApiPage(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.offset = r1
            r0.limit = r2
            return
    }

    public /* synthetic */ MediaApiPage(int r1, int r2, int r3, fk.k0 r4) {
            r0 = this;
            r0.<init>()
            r4 = r1 & 1
            if (r4 != 0) goto L8
            r2 = 0
        L8:
            r0.offset = r2
            r1 = r1 & 2
            if (r1 != 0) goto L13
            r1 = 100
            r0.limit = r1
            return
        L13:
            r0.limit = r3
            return
    }

    public /* synthetic */ MediaApiPage(int r1, int r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto Lb
            r2 = 100
        Lb:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPage copy$default(com.apple.android.music.mediaapi.repository.MediaApiPage r0, int r1, int r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            int r1 = r0.offset
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            int r2 = r0.limit
        Lc:
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = r0.copy(r1, r2)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.MediaApiPage r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            int r0 = r2.offset
            if (r0 == 0) goto L11
        Lb:
            int r0 = r2.offset
            r1 = 0
            r3.Y(r1, r0, r4)
        L11:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L18
            goto L1e
        L18:
            int r0 = r2.limit
            r1 = 100
            if (r0 == r1) goto L24
        L1e:
            int r2 = r2.limit
            r0 = 1
            r3.Y(r0, r2, r4)
        L24:
            return
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.offset
            return r0
    }

    public final int component2() {
            r0 = this;
            int r0 = r0.limit
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiPage copy(int r1, int r2) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.repository.MediaApiPage
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.repository.MediaApiPage r5 = (com.apple.android.music.mediaapi.repository.MediaApiPage) r5
            int r1 = r4.offset
            int r3 = r5.offset
            if (r1 == r3) goto L13
            return r2
        L13:
            int r4 = r4.limit
            int r5 = r5.limit
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int getLimit() {
            r0 = this;
            int r0 = r0.limit
            return r0
    }

    public final int getOffset() {
            r0 = this;
            int r0 = r0.offset
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.offset
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r1.limit
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.offset
            int r4 = r4.limit
            java.lang.String r1 = "MediaApiPage(offset="
            java.lang.String r2 = ", limit="
            java.lang.String r3 = ")"
            java.lang.String r4 = B3.b.a(r1, r0, r2, r4, r3)
            return r4
    }
}
