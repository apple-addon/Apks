package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4009a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.profiles.C4009a f47695a = null;

    static {
            com.apple.android.music.profiles.a r0 = new com.apple.android.music.profiles.a
            r0.<init>()
            com.apple.android.music.profiles.C4009a.f47695a = r0
            return
    }

    public static java.util.ArrayList a(java.util.ArrayList r29) {
            r0 = r29
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r0.iterator()
        Lb:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L267
            java.lang.Object r3 = r2.next()
            com.apple.android.music.mediaapi.models.EditorialElement r3 = (com.apple.android.music.mediaapi.models.EditorialElement) r3
            java.lang.String r4 = r3.getKind()
            if (r4 == 0) goto L22
            java.lang.Integer r4 = Gj.v.q(r4)
            goto L23
        L22:
            r4 = 0
        L23:
            r6 = 2
            r7 = 1
            r8 = 0
            java.lang.String r9 = "shelf-"
            java.lang.String r10 = "contents"
            if (r4 != 0) goto L2d
            goto L35
        L2d:
            int r11 = r4.intValue()
            r12 = 317(0x13d, float:4.44E-43)
            if (r11 == r12) goto L1b0
        L35:
            if (r4 != 0) goto L38
            goto L42
        L38:
            int r4 = r4.intValue()
            r11 = 316(0x13c, float:4.43E-43)
            if (r4 != r11) goto L42
            goto L1b0
        L42:
            java.util.Map r4 = r3.getRelationships()
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r4.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            goto L50
        L4f:
            r4 = 0
        L50:
            java.util.Map r10 = r3.getRelationships()
            if (r10 == 0) goto L6d
            java.lang.String r11 = "room"
            java.lang.Object r10 = r10.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
            if (r10 == 0) goto L6d
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getEntities()
            if (r10 == 0) goto L6d
            java.lang.Object r10 = p042bi.n.S(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            goto L6e
        L6d:
            r10 = 0
        L6e:
            if (r4 == 0) goto L83
            com.apple.android.music.mediaapi.models.internals.Meta r11 = r4.getMeta()
            if (r11 == 0) goto L83
            com.apple.android.music.mediaapi.models.internals.Metrics r11 = r11.getMetrics()
            if (r11 == 0) goto L83
            java.lang.String r11 = r11.getRecoId()
            r20 = r11
            goto L85
        L83:
            r20 = 0
        L85:
            if (r4 == 0) goto L93
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L93
            java.util.List r4 = p042bi.n.m0(r4)
        L91:
            r15 = r4
            goto L96
        L93:
            bi.x r4 = p042bi.x.f36258a
            goto L91
        L96:
            if (r10 == 0) goto La3
            java.lang.String r4 = r10.getNext()
            java.lang.Integer r4 = com.apple.android.music.utils.C4170q0.b(r4)
            r21 = r4
            goto La5
        La3:
            r21 = 0
        La5:
            r4 = r15
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L1ad
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto Lbd
            java.lang.String r4 = r4.getName()
            if (r4 != 0) goto Lbb
            goto Lbd
        Lbb:
            r14 = r4
            goto Lc2
        Lbd:
            java.lang.String r4 = r3.getTitle()
            goto Lbb
        Lc2:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto Ld0
            java.lang.String[] r4 = r4.getResourceTypes()
            if (r4 == 0) goto Ld0
            int r4 = r4.length
            goto Ld1
        Ld0:
            r4 = r8
        Ld1:
            if (r4 <= r7) goto Ld6
            r26 = r7
            goto Ld8
        Ld6:
            r26 = r8
        Ld8:
            java.lang.Object r4 = p042bi.v.b0(r15)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            boolean r4 = e(r3, r4)
            java.lang.String r11 = r3.getDisplayStyle()
            java.lang.String r12 = "expanded"
            boolean r24 = kotlin.jvm.internal.l.c(r11, r12)
            if (r24 == 0) goto L10c
            java.lang.Object r11 = p042bi.v.d0(r15)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto L101
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto L101
            java.lang.String r11 = r11.getStreamingRadioSubType()
            goto L102
        L101:
            r11 = 0
        L102:
            java.lang.String r13 = "Episode"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r13)
            if (r11 == 0) goto L10c
            r11 = r7
            goto L10d
        L10c:
            r11 = r8
        L10d:
            java.lang.Object r13 = p042bi.v.b0(r15)
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            boolean r13 = d(r3, r13)
            java.lang.Object r16 = p042bi.v.b0(r15)
            r7 = r16
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            boolean r7 = p300oa.g.f(r3, r7)
            java.lang.String r16 = r3.getId()
            if (r16 != 0) goto L131
            int r5 = r0.indexOf(r3)
            java.lang.String r16 = F9.c.a(r5, r9)
        L131:
            java.lang.Object r5 = p042bi.v.b0(r15)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            W8.c r5 = c(r3, r5)
            java.lang.Object r9 = p042bi.v.b0(r15)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            boolean r19 = e(r3, r9)
            if (r19 == 0) goto L149
            r6 = 4
            goto L170
        L149:
            boolean r19 = p300oa.g.d(r3, r9)
            if (r19 != 0) goto L16f
            boolean r19 = p300oa.g.f(r3, r9)
            if (r19 != 0) goto L16f
            boolean r19 = d(r3, r9)
            if (r19 == 0) goto L15c
            goto L16f
        L15c:
            boolean r9 = p300oa.g.e(r3, r9)
            if (r9 == 0) goto L164
        L162:
            r6 = 1
            goto L170
        L164:
            java.lang.String r3 = r3.getDisplayStyle()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r12)
            if (r3 == 0) goto L162
            goto L170
        L16f:
            r6 = 3
        L170:
            if (r10 == 0) goto L177
            java.lang.String r3 = r10.getHref()
            goto L178
        L177:
            r3 = 0
        L178:
            if (r10 == 0) goto L181
            java.lang.String r9 = r10.getNext()
            r19 = r9
            goto L183
        L181:
            r19 = 0
        L183:
            if (r4 != 0) goto L18f
            if (r11 != 0) goto L18f
            if (r13 != 0) goto L18f
            if (r7 == 0) goto L18c
            goto L18f
        L18c:
            r23 = r8
            goto L191
        L18f:
            r23 = 1
        L191:
            if (r4 != 0) goto L199
            if (r13 == 0) goto L196
            goto L199
        L196:
            r25 = r8
            goto L19b
        L199:
            r25 = 1
        L19b:
            com.apple.android.music.profiles.o0 r12 = new com.apple.android.music.profiles.o0
            r22 = 1
            r18 = r3
            r17 = r6
            r13 = r16
            r16 = r5
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r5 = r12
            goto L260
        L1ad:
            r5 = 0
            goto L260
        L1b0:
            java.util.Map r4 = r3.getRelationships()
            if (r4 == 0) goto L1c5
            java.lang.String r5 = "children"
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L1c5
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L1c6
        L1c5:
            r4 = 0
        L1c6:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r4 == 0) goto L215
            int r7 = r4.length
            r11 = r8
        L1cf:
            if (r11 >= r7) goto L215
            r12 = r4[r11]
            boolean r13 = r12 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r13 == 0) goto L211
            r13 = r12
            com.apple.android.music.mediaapi.models.EditorialElement r13 = (com.apple.android.music.mediaapi.models.EditorialElement) r13
            java.util.Map r14 = r13.getRelationships()
            if (r14 == 0) goto L1f7
            java.lang.Object r14 = r14.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r14 = (com.apple.android.music.mediaapi.models.internals.Relationship) r14
            if (r14 == 0) goto L1f7
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r14.getEntities()
            if (r14 == 0) goto L1f7
            java.lang.Object r14 = p042bi.n.S(r14)
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            if (r14 == 0) goto L1f7
            r13 = r14
        L1f7:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r14 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
            r15 = 0
            java.lang.String r14 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkImageUrl$default(r13, r14, r8, r6, r15)
            if (r14 != 0) goto L206
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r14 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
            java.lang.String r14 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkImageUrl$default(r13, r14, r8, r6, r15)
        L206:
            if (r14 == 0) goto L20a
            r13 = 1
            goto L20b
        L20a:
            r13 = r8
        L20b:
            if (r13 == 0) goto L212
            r5.add(r12)
            goto L212
        L211:
            r15 = 0
        L212:
            int r11 = r11 + 1
            goto L1cf
        L215:
            r15 = 0
            boolean r4 = r5.isEmpty()
            if (r4 != 0) goto L25f
            com.apple.android.music.profiles.o0 r19 = new com.apple.android.music.profiles.o0
            java.lang.String r4 = r3.getId()
            if (r4 != 0) goto L22c
            int r4 = r0.indexOf(r3)
            java.lang.String r4 = F9.c.a(r4, r9)
        L22c:
            r20 = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L23e
            java.lang.String r4 = r4.getName()
            if (r4 != 0) goto L23b
            goto L23e
        L23b:
            r21 = r4
            goto L243
        L23e:
            java.lang.String r4 = r3.getTitle()
            goto L23b
        L243:
            java.lang.Object r4 = p042bi.v.b0(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            W8.c r23 = c(r3, r4)
            r26 = 0
            r27 = 0
            r24 = 1
            r25 = 0
            r28 = 16352(0x3fe0, float:2.2914E-41)
            r22 = r5
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r5 = r19
            goto L260
        L25f:
            r5 = r15
        L260:
            if (r5 == 0) goto Lb
            r1.add(r5)
            goto Lb
        L267:
            return r1
    }

    public static com.apple.android.music.profiles.d0 b(com.apple.android.music.mediaapi.models.MediaEntity r17, p308oi.l r18) {
            r0 = r17
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BANNER_UBER
            r2 = 0
            r3 = 2
            r4 = 0
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtwork$default(r0, r1, r2, r3, r4)
            if (r1 != 0) goto L13
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtwork$default(r0, r1, r2, r3, r4)
        L13:
            boolean r5 = r0 instanceof com.apple.android.music.mediaapi.models.AppleCurator
            if (r5 == 0) goto L1b
            r5 = r0
            com.apple.android.music.mediaapi.models.AppleCurator r5 = (com.apple.android.music.mediaapi.models.AppleCurator) r5
            goto L1c
        L1b:
            r5 = r4
        L1c:
            if (r5 == 0) goto L23
            com.apple.android.music.model.Editor$BrandType r5 = r5.getAppleCuratorKind()
            goto L24
        L23:
            r5 = r4
        L24:
            r6 = 1
            if (r5 == 0) goto L2d
            com.apple.android.music.model.Editor$BrandType r7 = com.apple.android.music.model.Editor.BrandType.GENRE
            if (r5 == r7) goto L2d
            r14 = r6
            goto L2e
        L2d:
            r14 = r2
        L2e:
            if (r5 == 0) goto L35
            com.apple.android.music.model.Editor$BrandType r7 = com.apple.android.music.model.Editor.BrandType.SHOW
            if (r5 == r7) goto L35
            goto L36
        L35:
            r6 = r2
        L36:
            if (r14 == 0) goto L47
            r5 = r18
            java.lang.Object r5 = r5.invoke(r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r16 = r5
            goto L49
        L47:
            r16 = r2
        L49:
            if (r6 == 0) goto L53
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r5 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BRAND_LOGO
            java.lang.String r2 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkImageUrl$default(r0, r5, r2, r3, r4)
            r15 = r2
            goto L54
        L53:
            r15 = r4
        L54:
            com.apple.android.music.profiles.d0 r8 = new com.apple.android.music.profiles.d0
            java.lang.String r9 = r0.getId()
            java.lang.String r2 = r0.getShortName()
            if (r2 != 0) goto L64
            java.lang.String r2 = r0.getTitle()
        L64:
            r10 = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L7d
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getStandard()
            if (r0 == 0) goto L7d
            java.lang.String r0 = com.apple.android.music.utils.ExtensionsKt.c(r0)
            r11 = r0
            goto L7e
        L7d:
            r11 = r4
        L7e:
            if (r1 == 0) goto L86
            java.lang.String r0 = r1.getUrl()
            r12 = r0
            goto L87
        L86:
            r12 = r4
        L87:
            if (r1 == 0) goto L8d
            java.lang.String r4 = r1.getBgColor()
        L8d:
            r13 = r4
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            return r8
    }

    public static W8.c c(com.apple.android.music.mediaapi.models.EditorialElement r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            java.lang.String r0 = r3.getKind()
            if (r0 == 0) goto Lb
            java.lang.Integer r0 = Gj.v.q(r0)
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto Lf
            goto L17
        Lf:
            int r1 = r0.intValue()
            r2 = 316(0x13c, float:4.43E-43)
            if (r1 == r2) goto L6e
        L17:
            if (r0 != 0) goto L1a
            goto L23
        L1a:
            int r0 = r0.intValue()
            r1 = 327(0x147, float:4.58E-43)
            if (r0 != r1) goto L23
            goto L6e
        L23:
            boolean r0 = p300oa.g.e(r3, r4)
            if (r0 == 0) goto L2c
            W8.c r3 = W8.c.edgeToEdge
            return r3
        L2c:
            boolean r0 = p300oa.g.d(r3, r4)
            if (r0 != 0) goto L6b
            boolean r0 = p300oa.g.f(r3, r4)
            if (r0 != 0) goto L6b
            boolean r0 = e(r3, r4)
            if (r0 != 0) goto L6b
            boolean r0 = d(r3, r4)
            if (r0 == 0) goto L45
            goto L6b
        L45:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L68
            java.lang.String[] r3 = r3.getResourceTypes()
            if (r3 == 0) goto L68
            int r3 = r3.length
            r0 = 1
            if (r3 != r0) goto L68
            java.lang.String r3 = r4.getType()
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r4 = r4.getType()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L68
            W8.c r3 = W8.c.f24809c
            return r3
        L68:
            W8.c r3 = W8.c.f24807b
            return r3
        L6b:
            W8.c r3 = W8.c.f24804a
            return r3
        L6e:
            W8.c r3 = W8.c.f24804a
            return r3
    }

    public static boolean d(com.apple.android.music.mediaapi.models.EditorialElement r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
            java.lang.String r0 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.APPLE_CURATORS
            java.lang.String r1 = r1.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L25
            java.lang.String r0 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.CURATORS
            java.lang.String r3 = r3.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 == 0) goto L23
            goto L25
        L23:
            r0 = r2
            goto L26
        L25:
            r0 = r1
        L26:
            java.lang.String r5 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r3 = r3.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r3)
            java.lang.String r4 = r4.getDisplayStyle()
            java.lang.String r3 = "expanded"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r3)
            if (r4 == 0) goto L45
            if (r0 != 0) goto L44
            if (r5 == 0) goto L45
        L44:
            return r1
        L45:
            return r2
    }

    public static boolean e(com.apple.android.music.mediaapi.models.EditorialElement r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            java.lang.String r0 = r2.getKind()
            if (r0 == 0) goto L16
            java.lang.Integer r0 = Gj.v.q(r0)
            if (r0 != 0) goto Ld
            goto L16
        Ld:
            int r0 = r0.intValue()
            r1 = 327(0x147, float:4.58E-43)
            if (r0 != r1) goto L16
            goto L3b
        L16:
            java.lang.String r2 = r2.getKind()
            if (r2 == 0) goto L3d
            java.lang.Integer r2 = Gj.v.q(r2)
            if (r2 != 0) goto L23
            goto L3d
        L23:
            int r2 = r2.intValue()
            r0 = 326(0x146, float:4.57E-43)
            if (r2 != r0) goto L3d
            java.lang.String r2 = r3.getType()
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r3 = r3.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L3d
        L3b:
            r2 = 1
            return r2
        L3d:
            r2 = 0
            return r2
    }

    public final java.util.ArrayList f(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r5 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto L38
            java.lang.String r0 = "tabs"
            java.lang.Object r6 = r6.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L38
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto L38
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto L38
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto L38
            java.lang.String r0 = "children"
            java.lang.Object r6 = r6.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L38
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            goto L39
        L38:
            r6 = 0
        L39:
            if (r6 == 0) goto L5a
            int r0 = r6.length
            r1 = 0
        L3d:
            if (r1 >= r0) goto L5a
            r2 = r6[r1]
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r3 == 0) goto L57
            r3 = r2
            com.apple.android.music.mediaapi.models.EditorialElement r3 = (com.apple.android.music.mediaapi.models.EditorialElement) r3
            boolean r4 = r3.shouldExclude()
            if (r4 != 0) goto L57
            boolean r3 = r3.hasUnresolvedContents()
            if (r3 != 0) goto L57
            r5.add(r2)
        L57:
            int r1 = r1 + 1
            goto L3d
        L5a:
            return r5
    }
}
