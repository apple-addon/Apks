package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\"#B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u0006$"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork;", "Ljava/io/Serializable;", "", "url", "", "width", "height", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "getHeight", "setHeight", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class HighlightReelArtwork implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork.Companion Companion = null;
    public static final java.lang.String DESKTOP_FLAVOR = "desktopFlavor";
    public static final java.lang.String MOBILE_FLAVOR = "mobileFlavor";
    private java.lang.Integer height;
    private java.lang.String url;
    private java.lang.Integer width;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork;", "serializer", "()Lbk/c;", "", "DESKTOP_FLAVOR", "Ljava/lang/String;", "MOBILE_FLAVOR", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork$$serializer r0 = com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork$Companion r0 = new com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork.Companion = r0
            return
    }

    public HighlightReelArtwork() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ HighlightReelArtwork(int r2, java.lang.String r3, java.lang.Integer r4, java.lang.Integer r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = r2 & 1
            r0 = 0
            if (r6 != 0) goto Lb
            r1.url = r0
            goto Ld
        Lb:
            r1.url = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.width = r0
            goto L16
        L14:
            r1.width = r4
        L16:
            r2 = r2 & 4
            if (r2 != 0) goto L1d
            r1.height = r0
            return
        L1d:
            r1.height = r5
            return
    }

    public HighlightReelArtwork(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3) {
            r0 = this;
            r0.<init>()
            r0.url = r1
            r0.width = r2
            r0.height = r3
            return
    }

    public /* synthetic */ HighlightReelArtwork(java.lang.String r2, java.lang.Integer r3, java.lang.Integer r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.url
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.url
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.Integer r0 = r3.width
            if (r0 == 0) goto L26
        L1e:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.width
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.Integer r0 = r3.height
            if (r0 == 0) goto L39
        L31:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r3 = r3.height
            r1 = 2
            r4.Z(r5, r1, r0, r3)
        L39:
            return
    }

    public final java.lang.Integer getHeight() {
            r0 = this;
            java.lang.Integer r0 = r0.height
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

    public final void setHeight(java.lang.Integer r1) {
            r0 = this;
            r0.height = r1
            return
    }

    public final void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public final void setWidth(java.lang.Integer r1) {
            r0 = this;
            r0.width = r1
            return
    }
}
