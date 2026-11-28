package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J4\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0019¨\u0006+"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "", "", "durationInMilliseconds", "", "url", "flavor", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getDurationInMilliseconds", "Ljava/lang/String;", "getUrl", "getFlavor", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ClipAsset {
    public static final com.apple.android.music.mediaapi.models.internals.ClipAsset.Companion Companion = null;
    private final java.lang.Integer durationInMilliseconds;
    private final java.lang.String flavor;
    private final java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ClipAsset$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.ClipAsset> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.ClipAsset$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ClipAsset$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.ClipAsset$Companion r0 = new com.apple.android.music.mediaapi.models.internals.ClipAsset$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.ClipAsset.Companion = r0
            return
    }

    public /* synthetic */ ClipAsset(int r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, fk.k0 r6) {
            r1 = this;
            r6 = r2 & 6
            r0 = 6
            if (r0 != r6) goto L1b
            r1.<init>()
            r2 = r2 & 1
            if (r2 != 0) goto L14
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.durationInMilliseconds = r2
            goto L16
        L14:
            r1.durationInMilliseconds = r3
        L16:
            r1.url = r4
            r1.flavor = r5
            return
        L1b:
            com.apple.android.music.mediaapi.models.internals.ClipAsset$$serializer r1 = com.apple.android.music.mediaapi.models.internals.ClipAsset$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public ClipAsset(java.lang.Integer r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.durationInMilliseconds = r1
            r0.url = r2
            r0.flavor = r3
            return
    }

    public /* synthetic */ ClipAsset(java.lang.Integer r1, java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r4 = r4 & 1
            if (r4 == 0) goto L9
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L9:
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.ClipAsset copy$default(com.apple.android.music.mediaapi.models.internals.ClipAsset r0, java.lang.Integer r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.Integer r1 = r0.durationInMilliseconds
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.url
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.flavor
        L12:
            com.apple.android.music.mediaapi.models.internals.ClipAsset r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.ClipAsset r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto L12
        L7:
            java.lang.Integer r0 = r3.durationInMilliseconds
            if (r0 != 0) goto Lc
            goto L12
        Lc:
            int r0 = r0.intValue()
            if (r0 == 0) goto L1a
        L12:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.durationInMilliseconds
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L1a:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.url
            r2 = 1
            r4.Z(r5, r2, r0, r1)
            java.lang.String r3 = r3.flavor
            r1 = 2
            r4.Z(r5, r1, r0, r3)
            return
    }

    public final java.lang.Integer component1() {
            r0 = this;
            java.lang.Integer r0 = r0.durationInMilliseconds
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.flavor
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.ClipAsset copy(java.lang.Integer r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ClipAsset r0 = new com.apple.android.music.mediaapi.models.internals.ClipAsset
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.ClipAsset
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.ClipAsset r5 = (com.apple.android.music.mediaapi.models.internals.ClipAsset) r5
            java.lang.Integer r1 = r4.durationInMilliseconds
            java.lang.Integer r3 = r5.durationInMilliseconds
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.flavor
            java.lang.String r5 = r5.flavor
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final java.lang.Integer getDurationInMilliseconds() {
            r0 = this;
            java.lang.Integer r0 = r0.durationInMilliseconds
            return r0
    }

    public final java.lang.String getFlavor() {
            r0 = this;
            java.lang.String r0 = r0.flavor
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.Integer r0 = r3.durationInMilliseconds
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.url
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.flavor
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r3.hashCode()
        L23:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.Integer r0 = r4.durationInMilliseconds
            java.lang.String r1 = r4.url
            java.lang.String r4 = r4.flavor
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ClipAsset(durationInMilliseconds="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", url="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", flavor="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.B.a(r2, r4, r0)
            return r4
    }
}
