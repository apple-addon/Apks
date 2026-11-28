package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002('BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nBO\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR0\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "Ljava/io/Serializable;", "", "title", "ctaTitle", "url", "", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork;", "artwork", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getCtaTitle", "setCtaTitle", "getUrl", "setUrl", "Ljava/util/Map;", "getArtwork", "()Ljava/util/Map;", "setArtwork", "(Ljava/util/Map;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class HighlightReel implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.HighlightReel.Companion Companion = null;
    private java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> artwork;
    private java.lang.String ctaTitle;
    private java.lang.String title;
    private java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.HighlightReel> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer r0 = com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.HighlightReel$Companion r0 = new com.apple.android.music.mediaapi.models.internals.HighlightReel$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.HighlightReel.Companion = r0
            fk.L r0 = new fk.L
            fk.o0 r2 = fk.o0.f58340a
            com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork$$serializer r3 = com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork$$serializer.INSTANCE
            r0.<init>(r2, r3)
            r2 = 4
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r3 = 2
            r2[r3] = r1
            r1 = 3
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.internals.HighlightReel.$childSerializers = r2
            return
    }

    public HighlightReel() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ HighlightReel(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.util.Map r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.title = r0
            goto Ld
        Lb:
            r1.title = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.ctaTitle = r0
            goto L16
        L14:
            r1.ctaTitle = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.url = r0
            goto L1f
        L1d:
            r1.url = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.artwork = r0
            return
        L26:
            r1.artwork = r6
            return
    }

    public HighlightReel(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> r4) {
            r0 = this;
            r0.<init>()
            r0.title = r1
            r0.ctaTitle = r2
            r0.url = r3
            r0.artwork = r4
            return
    }

    public /* synthetic */ HighlightReel(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.Map r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.HighlightReel.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.HighlightReel r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.HighlightReel.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.title
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.title
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r1 = r4.ctaTitle
            if (r1 == 0) goto L28
        L20:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.ctaTitle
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
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> r1 = r4.artwork
            if (r1 == 0) goto L4e
        L46:
            r1 = 3
            r0 = r0[r1]
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> r4 = r4.artwork
            r5.Z(r6, r1, r0, r4)
        L4e:
            return
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> getArtwork() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> r0 = r0.artwork
            return r0
    }

    public final java.lang.String getCtaTitle() {
            r0 = this;
            java.lang.String r0 = r0.ctaTitle
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final void setArtwork(java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> r1) {
            r0 = this;
            r0.artwork = r1
            return
    }

    public final void setCtaTitle(java.lang.String r1) {
            r0 = this;
            r0.ctaTitle = r1
            return
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    public final void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }
}
