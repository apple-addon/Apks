package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002@ABs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010By\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010-2\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b6\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u00109R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010?R%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b$\u0010<¨\u0006B"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;", "Ljava/io/Serializable;", "", "kind", "title", "subtitle", "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "editorialNotes", "", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "editorialArtwork", "Lcom/apple/android/music/mediaapi/models/internals/Display;", "display", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lek/b;Ldk/e;)V", "write$Self", "getExplanation", "()Ljava/lang/String;", "getCaption", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;", "flavor", "getEditorialVideo", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;", "getEditorialArtworkBGColor", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;", "getEditorialArtworkImageUrl", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "getEditorialArtworkGradient", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "", "getEditorialArtworkTextGradient", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)[Ljava/lang/String;", "", "hasGradient", "()Z", "Ljava/lang/String;", "getKind", "getTitle", "getSubtitle", "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "getEditorialNotes", "()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "Ljava/util/Map;", "getEditorialArtwork", "()Ljava/util/Map;", "Lcom/apple/android/music/mediaapi/models/internals/Display;", "getDisplay", "()Lcom/apple/android/music/mediaapi/models/internals/Display;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class EditorialCard implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.EditorialCard.Companion Companion = null;
    public static final java.lang.String KIND_MUSIC_SUPERHERO = "musicSuperHero";
    private final com.apple.android.music.mediaapi.models.internals.Display display;
    private final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> editorialArtwork;
    private final com.apple.android.music.mediaapi.models.internals.EditorialNotes editorialNotes;
    private final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.EditorialVideo> editorialVideo;
    private final java.lang.String kind;
    private final java.lang.String subtitle;
    private final java.lang.String title;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;", "serializer", "()Lbk/c;", "", "KIND_MUSIC_SUPERHERO", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.EditorialCard> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.EditorialCard$$serializer r0 = com.apple.android.music.mediaapi.models.internals.EditorialCard$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.EditorialCard$Companion r0 = new com.apple.android.music.mediaapi.models.internals.EditorialCard$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.EditorialCard.Companion = r0
            fk.L r0 = new fk.L
            fk.o0 r2 = fk.o0.f58340a
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r3 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
            r0.<init>(r2, r3)
            fk.L r3 = new fk.L
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer.INSTANCE
            r3.<init>(r2, r4)
            r2 = 7
            bk.c[] r2 = new p044bk.c[r2]
            r4 = 0
            r2[r4] = r1
            r4 = 1
            r2[r4] = r1
            r4 = 2
            r2[r4] = r1
            r4 = 3
            r2[r4] = r1
            r4 = 4
            r2[r4] = r0
            r0 = 5
            r2[r0] = r1
            r0 = 6
            r2[r0] = r3
            com.apple.android.music.mediaapi.models.internals.EditorialCard.$childSerializers = r2
            return
    }

    public EditorialCard() {
            r10 = this;
            r8 = 127(0x7f, float:1.78E-43)
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ EditorialCard(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.EditorialNotes r6, java.util.Map r7, com.apple.android.music.mediaapi.models.internals.Display r8, java.util.Map r9, fk.k0 r10) {
            r1 = this;
            r1.<init>()
            r10 = r2 & 1
            r0 = 0
            if (r10 != 0) goto Lb
            r1.kind = r0
            goto Ld
        Lb:
            r1.kind = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.title = r0
            goto L16
        L14:
            r1.title = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.subtitle = r0
            goto L1f
        L1d:
            r1.subtitle = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.editorialNotes = r0
            goto L28
        L26:
            r1.editorialNotes = r6
        L28:
            r3 = r2 & 16
            if (r3 != 0) goto L2f
            r1.editorialArtwork = r0
            goto L31
        L2f:
            r1.editorialArtwork = r7
        L31:
            r3 = r2 & 32
            if (r3 != 0) goto L38
            r1.display = r0
            goto L3a
        L38:
            r1.display = r8
        L3a:
            r2 = r2 & 64
            if (r2 != 0) goto L41
            r1.editorialVideo = r0
            return
        L41:
            r1.editorialVideo = r9
            return
    }

    public EditorialCard(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.mediaapi.models.internals.EditorialNotes r4, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r5, com.apple.android.music.mediaapi.models.internals.Display r6, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.EditorialVideo> r7) {
            r0 = this;
            r0.<init>()
            r0.kind = r1
            r0.title = r2
            r0.subtitle = r3
            r0.editorialNotes = r4
            r0.editorialArtwork = r5
            r0.display = r6
            r0.editorialVideo = r7
            return
    }

    public /* synthetic */ EditorialCard(java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.mediaapi.models.internals.EditorialNotes r5, java.util.Map r6, com.apple.android.music.mediaapi.models.internals.Display r7, java.util.Map r8, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L6
            r2 = r0
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lb
            r3 = r0
        Lb:
            r10 = r9 & 4
            if (r10 == 0) goto L10
            r4 = r0
        L10:
            r10 = r9 & 8
            if (r10 == 0) goto L15
            r5 = r0
        L15:
            r10 = r9 & 16
            if (r10 == 0) goto L1a
            r6 = r0
        L1a:
            r10 = r9 & 32
            if (r10 == 0) goto L1f
            r7 = r0
        L1f:
            r9 = r9 & 64
            if (r9 == 0) goto L24
            r8 = r0
        L24:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.EditorialCard.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.EditorialCard r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.EditorialCard.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.kind
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.kind
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r1 = r4.title
            if (r1 == 0) goto L28
        L20:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.title
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r1 = r4.subtitle
            if (r1 == 0) goto L3b
        L33:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.subtitle
            r3 = 2
            r5.Z(r6, r3, r1, r2)
        L3b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L42
            goto L46
        L42:
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r1 = r4.editorialNotes
            if (r1 == 0) goto L4e
        L46:
            com.apple.android.music.mediaapi.models.internals.EditorialNotes$$serializer r1 = com.apple.android.music.mediaapi.models.internals.EditorialNotes$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r4.editorialNotes
            r3 = 3
            r5.Z(r6, r3, r1, r2)
        L4e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L55
            goto L59
        L55:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r4.editorialArtwork
            if (r1 == 0) goto L61
        L59:
            r1 = 4
            r2 = r0[r1]
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r3 = r4.editorialArtwork
            r5.Z(r6, r1, r2, r3)
        L61:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L68
            goto L6c
        L68:
            com.apple.android.music.mediaapi.models.internals.Display r1 = r4.display
            if (r1 == 0) goto L74
        L6c:
            com.apple.android.music.mediaapi.models.internals.Display$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Display$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Display r2 = r4.display
            r3 = 5
            r5.Z(r6, r3, r1, r2)
        L74:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L7b
            goto L7f
        L7b:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.EditorialVideo> r1 = r4.editorialVideo
            if (r1 == 0) goto L87
        L7f:
            r1 = 6
            r0 = r0[r1]
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.EditorialVideo> r4 = r4.editorialVideo
            r5.Z(r6, r1, r0, r4)
        L87:
            return
    }

    public final java.lang.String getCaption() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.editorialNotes
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getShort()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Display getDisplay() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Display r0 = r0.display
            return r0
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> getEditorialArtwork() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r0 = r0.editorialArtwork
            return r0
    }

    public final java.lang.String getEditorialArtworkBGColor(com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor r2) {
            r1 = this;
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r1.editorialArtwork
            if (r1 == 0) goto L1a
            java.lang.String r2 = r2.getTitle()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
            if (r1 == 0) goto L1a
            java.lang.String r1 = r1.getBgColor()
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.mediaapi.models.internals.Gradient getEditorialArtworkGradient(com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor r2) {
            r1 = this;
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r1.editorialArtwork
            if (r1 == 0) goto L1a
            java.lang.String r2 = r2.getTitle()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
            if (r1 == 0) goto L1a
            com.apple.android.music.mediaapi.models.internals.Gradient r1 = r1.getGradient()
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public final java.lang.String getEditorialArtworkImageUrl(com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor r2) {
            r1 = this;
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r1.editorialArtwork
            if (r1 == 0) goto L1a
            java.lang.String r2 = r2.getTitle()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
            if (r1 == 0) goto L1a
            java.lang.String r1 = r1.getUrl()
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public final java.lang.String[] getEditorialArtworkTextGradient(com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor r2) {
            r1 = this;
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r1.editorialArtwork
            if (r1 == 0) goto L1a
            java.lang.String r2 = r2.getTitle()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
            if (r1 == 0) goto L1a
            java.lang.String[] r1 = r1.getTextGradient()
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.mediaapi.models.internals.EditorialNotes getEditorialNotes() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.editorialNotes
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.EditorialVideo getEditorialVideo(com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor r2) {
            r1 = this;
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.EditorialVideo> r1 = r1.editorialVideo
            if (r1 == 0) goto L14
            java.lang.String r2 = r2.getTitle()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r1 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo) r1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.EditorialVideo> getEditorialVideo() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.EditorialVideo> r0 = r0.editorialVideo
            return r0
    }

    public final java.lang.String getExplanation() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.editorialNotes
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getTagline()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final java.lang.String getKind() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    public final java.lang.String getSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.subtitle
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final boolean hasGradient() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Display r1 = r1.display
            if (r1 == 0) goto L11
            java.lang.String[] r1 = r1.getDecorations()
            if (r1 == 0) goto L11
            java.lang.String r0 = "gradient"
            boolean r1 = p042bi.n.N(r1, r0)
            return r1
        L11:
            r1 = 0
            return r1
    }
}
