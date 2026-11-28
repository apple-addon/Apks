package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f26050k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p089e.i f26051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p338q8.W2 f26056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.room.h f26057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f26059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f26060j;

    public m0(p089e.i r3) {
            r2 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f26051a = r3
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131427358(0x7f0b001e, float:1.847633E38)
            int r0 = r0.getInteger(r1)
            r2.f26052b = r0
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r0 = r0.getInteger(r1)
            r2.f26053c = r0
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131427361(0x7f0b0021, float:1.8476336E38)
            int r0 = r0.getInteger(r1)
            r2.f26054d = r0
            r0 = 2
            r2.f26055e = r0
            q8.W2 r0 = new q8.W2
            r0.<init>()
            r2.f26056f = r0
            com.apple.android.music.room.h r0 = new com.apple.android.music.room.h
            r0.<init>()
            r2.f26057g = r0
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r0 = r0.getDimensionPixelSize(r1)
            r2.f26058h = r0
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131165485(0x7f07012d, float:1.7945188E38)
            int r0 = r0.getDimensionPixelSize(r1)
            r2.f26059i = r0
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131165486(0x7f07012e, float:1.794519E38)
            int r3 = r3.getDimensionPixelSize(r0)
            r2.f26060j = r3
            return
    }

    public static /* synthetic */ void c(X8.m0 r6, com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.room.MultiRoomEpoxyController r8, int r9, java.lang.String r10, int r11) {
            r11 = r11 & 8
            if (r11 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.b(r1, r2, r3, r4, r5)
            return
    }

    public static void h(X8.m0 r3, com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.room.MultiRoomEpoxyController r5, int r6) {
            r6 = r6 & 8
            if (r6 == 0) goto L6
            r6 = 0
            goto L7
        L6:
            r6 = 1
        L7:
            r3.getClass()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
            r1 = 0
            if (r0 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.Description r0 = r0.getDescription()
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getStandard()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r6 == 0) goto L33
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r4.getAttributes()
            if (r6 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.Description r6 = r6.getDescription()
            if (r6 == 0) goto L32
            java.lang.String r6 = r6.getStandard()
            r0 = r1
            r1 = r6
            goto L33
        L32:
            r0 = r1
        L33:
            if (r0 == 0) goto L3b
            int r6 = r0.length()
            if (r6 != 0) goto L44
        L3b:
            if (r1 == 0) goto L6a
            int r6 = r1.length()
            if (r6 != 0) goto L44
            goto L6a
        L44:
            com.apple.android.music.K0 r6 = new com.apple.android.music.K0
            r6.<init>()
            java.lang.String r2 = r4.getId()
            r6.p(r2)
            r6.t()
            r6.l = r0
            r6.t()
            r6.f38048x = r1
            r6.t()
            G4.A r0 = new G4.A
            r0.<init>(r3, r4)
            r6.t()
            r6.f38047k = r0
            r5.add(r6)
        L6a:
            return
    }

    public static com.apple.android.music.common.C3492t0 l(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.t0 r0 = new com.apple.android.music.common.t0
            r1 = 0
            r0.<init>(r2, r1)
            r0.f41771W = r3
            return r0
    }

    public final void a(com.apple.android.music.mediaapi.models.MediaEntity r23, com.apple.android.music.room.MultiRoomEpoxyController r24, int r25, java.lang.String r26, java.lang.String r27) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            boolean r5 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r5 != 0) goto L10
            goto L24c
        L10:
            java.util.Map r5 = r1.getRelationships()
            if (r5 == 0) goto L25
            java.lang.String r7 = "contents"
            java.lang.Object r5 = r5.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L25
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            goto L26
        L25:
            r5 = 0
        L26:
            if (r5 == 0) goto L39
            java.lang.Object r7 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            if (r7 == 0) goto L39
            int r7 = r7.getContentType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L3a
        L39:
            r7 = 0
        L3a:
            e.i r8 = r0.f26051a
            r9 = 2131427358(0x7f0b001e, float:1.847633E38)
            java.lang.String r10 = "Grid+ShortCopy"
            java.lang.String r11 = "Grid"
            int r12 = r0.f26053c
            if (r7 != 0) goto L48
            goto L66
        L48:
            int r13 = r7.intValue()
            r14 = 14
            if (r13 != r14) goto L66
            boolean r11 = kotlin.jvm.internal.l.c(r4, r11)
            if (r11 != 0) goto L5c
            boolean r10 = kotlin.jvm.internal.l.c(r4, r10)
            if (r10 == 0) goto Lf7
        L5c:
            android.content.res.Resources r10 = r8.getResources()
            int r12 = r10.getInteger(r9)
            goto Lf7
        L66:
            r13 = -1082579487(0xffffffffbf7925e1, float:-0.97323424)
            java.lang.String r14 = "SmallStack"
            if (r7 != 0) goto L6e
            goto La7
        L6e:
            int r15 = r7.intValue()
            r6 = 2
            if (r15 != r6) goto La7
            if (r4 == 0) goto Lf7
            int r6 = r4.hashCode()
            if (r6 == r13) goto L98
            r13 = 2228070(0x21ff66, float:3.122191E-39)
            if (r6 == r13) goto L91
            r11 = 854434316(0x32eda20c, float:2.7664122E-8)
            if (r6 == r11) goto L89
            goto Lf7
        L89:
            boolean r6 = r4.equals(r10)
            if (r6 != 0) goto L9e
            goto Lf7
        L91:
            boolean r6 = r4.equals(r11)
            if (r6 != 0) goto L9e
            goto Lf7
        L98:
            boolean r6 = r4.equals(r14)
            if (r6 == 0) goto Lf7
        L9e:
            android.content.res.Resources r6 = r8.getResources()
            int r12 = r6.getInteger(r9)
            goto Lf7
        La7:
            if (r7 != 0) goto Laa
            goto Lc0
        Laa:
            int r6 = r7.intValue()
            r9 = 9
            if (r6 != r9) goto Lc0
            if (r4 == 0) goto Lf7
            boolean r6 = r4.equals(r14)
            if (r6 != 0) goto Lf7
            java.lang.String r6 = "Default+Copy"
            r4.equals(r6)
            goto Lf7
        Lc0:
            if (r4 == 0) goto Lf7
            int r6 = r4.hashCode()
            if (r6 == r13) goto Le5
            r9 = -4463014(0xffffffffffbbe65a, float:NaN)
            if (r6 == r9) goto Ldc
            r9 = 1084009780(0x409cad34, float:4.896143)
            if (r6 == r9) goto Ld3
            goto Lf7
        Ld3:
            java.lang.String r6 = "Spotlight"
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto Lf7
            goto Lec
        Ldc:
            java.lang.String r6 = "Spotlight+ShortCopy"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto Lec
            goto Lf7
        Le5:
            boolean r6 = r4.equals(r14)
            if (r6 != 0) goto Lec
            goto Lf7
        Lec:
            android.content.res.Resources r6 = r8.getResources()
            r9 = 2131427350(0x7f0b0016, float:1.8476314E38)
            int r12 = r6.getInteger(r9)
        Lf7:
            com.apple.android.music.common.t0 r6 = l(r8, r1)
            r9 = r1
            com.apple.android.music.mediaapi.models.EditorialElement r9 = (com.apple.android.music.mediaapi.models.EditorialElement) r9
            r0.d(r9, r6, r12, r2)
            if (r5 == 0) goto L24c
            c8.a r9 = new c8.a
            r9.<init>()
            java.lang.String r10 = r1.getId()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r13 = "element:"
            r11.<init>(r13)
            r11.append(r10)
            java.lang.String r10 = ":carousel"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.p(r10)
            float r10 = (float) r12
            r9.G(r10)
            int r10 = r0.f26060j
            r9.L(r10)
            com.airbnb.epoxy.Carousel$b r16 = new com.airbnb.epoxy.Carousel$b
            android.content.res.Resources r10 = r8.getResources()
            r11 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r18 = r10.getDimensionPixelSize(r11)
            android.content.res.Resources r10 = r8.getResources()
            r11 = 2131165488(0x7f070130, float:1.7945195E38)
            int r20 = r10.getDimensionPixelSize(r11)
            int r10 = r0.f26059i
            int r11 = r0.f26058h
            r19 = r11
            r21 = r10
            r17 = r11
            r16.<init>(r17, r18, r19, r20, r21)
            r10 = r16
            r9.K(r10)
            java.lang.String r10 = r1.getId()
            r9.E(r10)
            r1.getId()
            r1.getTitle()
            X8.O r10 = new X8.O
            r10.<init>(r0, r1, r3)
            r9.H(r10)
            X8.P r10 = new X8.P
            r10.<init>(r0, r1, r3)
            r9.J(r10)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r10 = r5.length
            r11 = 0
        L179:
            if (r11 >= r10) goto L246
            r12 = r5[r11]
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r12.getAttributes()
            if (r14 == 0) goto L227
            float r14 = com.apple.android.music.collection.mediaapi.controller.b.c.e(r12, r8, r7, r4)
            java.lang.String r15 = com.apple.android.music.collection.mediaapi.controller.b.c.c(r12, r4)
            java.lang.String r1 = com.apple.android.music.collection.mediaapi.controller.b.c.f(r12, r8, r7, r4)
            com.apple.android.music.u1 r4 = new com.apple.android.music.u1
            r4.<init>()
            r16 = r5
            java.lang.String r5 = r23.getId()
            r17 = r7
            java.lang.String r7 = r12.getId()
            r18 = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r13)
            r8.append(r5)
            java.lang.String r5 = ":relationship:"
            r8.append(r5)
            r8.append(r7)
            java.lang.String r5 = r8.toString()
            r4.p(r5)
            java.lang.String r5 = r12.getArtworkBGColor()
            r4.t()
            r4.f50637U = r5
            int r5 = r12.getContentType()
            r4.t()
            r4.f50638V = r5
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.a(r12)
            r4.t()
            r4.f50639W = r5
            java.lang.String r5 = r12.getImageUrl()
            r4.t()
            r4.f50635Q = r5
            r4.t()
            r4.f50636T = r14
            java.lang.String r5 = r12.getTitle()
            r4.t()
            r4.f50641x = r5
            r4.t()
            r4.f50642y = r1
            r4.t()
            r4.f50632H = r15
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.a(r12)
            r4.t()
            r4.f50639W = r1
            boolean r1 = r12.isExplicit()
            r4.t()
            r4.f50633L = r1
            boolean r1 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r12)
            r4.t()
            r4.f50634M = r1
            X8.T r1 = new X8.T
            r5 = r27
            r1.<init>(r12, r0, r6, r5)
            r4.t()
            r4.f50640k = r1
            X8.U r1 = new X8.U
            r1.<init>(r0, r12)
            r4.t()
            r4.l = r1
            goto L233
        L227:
            r16 = r5
            r17 = r7
            r18 = r8
            r5 = r27
            r12.getTitle()
            r4 = 0
        L233:
            if (r4 == 0) goto L238
            r3.add(r4)
        L238:
            int r11 = r11 + 1
            r1 = r23
            r4 = r26
            r5 = r16
            r7 = r17
            r8 = r18
            goto L179
        L246:
            r9.F(r3)
            r2.add(r9)
        L24c:
            return
    }

    public final void b(com.apple.android.music.mediaapi.models.MediaEntity r22, com.apple.android.music.room.MultiRoomEpoxyController r23, int r24, java.lang.String r25, java.lang.String r26) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r25
            r5 = r22
            com.apple.android.music.mediaapi.models.EditorialElement r5 = (com.apple.android.music.mediaapi.models.EditorialElement) r5
            java.util.Map r6 = r5.getRelationships()
            if (r6 == 0) goto L21
            java.lang.String r8 = "contents"
            java.lang.Object r6 = r6.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L21
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            goto L22
        L21:
            r6 = 0
        L22:
            if (r6 == 0) goto L35
            java.lang.Object r8 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            if (r8 == 0) goto L35
            int r8 = r8.getContentType()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L36
        L35:
            r8 = 0
        L36:
            e.i r9 = r0.f26051a
            android.content.res.Resources r10 = r9.getResources()
            r11 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r10 = r10.getBoolean(r11)
            int r11 = r0.f26054d
            if (r8 != 0) goto L48
            goto L96
        L48:
            int r12 = r8.intValue()
            r13 = 6
            if (r12 != r13) goto L96
            if (r10 == 0) goto L10c
            if (r3 == 0) goto L10c
            int r8 = r3.hashCode()
            r10 = -1082579487(0xffffffffbf7925e1, float:-0.97323424)
            if (r8 == r10) goto L89
            r10 = -4463014(0xffffffffffbbe65a, float:NaN)
            if (r8 == r10) goto L72
            r10 = 1084009780(0x409cad34, float:4.896143)
            if (r8 == r10) goto L68
            goto L10c
        L68:
            java.lang.String r8 = "Spotlight"
            boolean r8 = r3.equals(r8)
            if (r8 != 0) goto L7c
            goto L10c
        L72:
            java.lang.String r8 = "Spotlight+ShortCopy"
            boolean r8 = r3.equals(r8)
            if (r8 != 0) goto L7c
            goto L10c
        L7c:
            android.content.res.Resources r8 = r9.getResources()
            r10 = 2131427350(0x7f0b0016, float:1.8476314E38)
            int r11 = r8.getInteger(r10)
            goto L10c
        L89:
            java.lang.String r8 = "SmallStack"
            boolean r8 = r3.equals(r8)
            if (r8 != 0) goto L93
            goto L10c
        L93:
            r11 = 1
            goto L10c
        L96:
            if (r8 != 0) goto L99
            goto La1
        L99:
            int r12 = r8.intValue()
            r13 = 11
            if (r12 == r13) goto L10c
        La1:
            if (r8 != 0) goto La4
            goto Lac
        La4:
            int r12 = r8.intValue()
            r13 = 12
            if (r12 == r13) goto L10c
        Lac:
            if (r8 != 0) goto Laf
            goto Lb8
        Laf:
            int r12 = r8.intValue()
            r13 = 33
            if (r12 != r13) goto Lb8
            goto L10c
        Lb8:
            java.lang.String r11 = "Exclusive+Copy"
            java.lang.String r12 = "Exclusive"
            int r13 = r0.f26053c
            if (r8 != 0) goto Lc1
            goto Ldd
        Lc1:
            int r14 = r8.intValue()
            r15 = 14
            if (r14 != r15) goto Ldd
            if (r10 == 0) goto Lcd
        Lcb:
            r11 = r13
            goto L10c
        Lcd:
            boolean r8 = kotlin.jvm.internal.l.c(r3, r12)
            if (r8 != 0) goto L93
            boolean r8 = kotlin.jvm.internal.l.c(r3, r11)
            if (r8 == 0) goto Lda
            goto L93
        Lda:
            int r11 = r0.f26055e
            goto L10c
        Ldd:
            if (r8 != 0) goto Le0
            goto Lf4
        Le0:
            int r10 = r8.intValue()
            r14 = 2
            if (r10 != r14) goto Lf4
            boolean r8 = kotlin.jvm.internal.l.c(r3, r12)
            if (r8 != 0) goto L93
            boolean r8 = kotlin.jvm.internal.l.c(r3, r11)
            if (r8 == 0) goto Lcb
            goto L93
        Lf4:
            if (r8 != 0) goto Lf7
            goto Lcb
        Lf7:
            int r8 = r8.intValue()
            r10 = 9
            if (r8 != r10) goto Lcb
            boolean r8 = kotlin.jvm.internal.l.c(r3, r11)
            if (r8 != 0) goto L93
            boolean r8 = kotlin.jvm.internal.l.c(r3, r12)
            if (r8 == 0) goto Lcb
            goto L93
        L10c:
            com.apple.android.music.common.t0 r8 = l(r9, r5)
            r0.d(r5, r8, r11, r1)
            if (r6 == 0) goto L27a
            c8.a r10 = new c8.a
            r10.<init>()
            java.lang.String r12 = r5.getId()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "element:"
            r13.<init>(r14)
            r13.append(r12)
            java.lang.String r12 = ":carousel"
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r10.p(r12)
            float r11 = (float) r11
            r10.G(r11)
            int r11 = r0.f26060j
            r10.L(r11)
            com.airbnb.epoxy.Carousel$b r15 = new com.airbnb.epoxy.Carousel$b
            android.content.res.Resources r11 = r9.getResources()
            r12 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r17 = r11.getDimensionPixelSize(r12)
            android.content.res.Resources r9 = r9.getResources()
            r11 = 2131165488(0x7f070130, float:1.7945195E38)
            int r19 = r9.getDimensionPixelSize(r11)
            int r9 = r0.f26059i
            int r11 = r0.f26058h
            r18 = r11
            r20 = r9
            r16 = r11
            r15.<init>(r16, r17, r18, r19, r20)
            r10.K(r15)
            java.lang.String r9 = r5.getId()
            r10.E(r9)
            r5.getId()
            r5.getTitle()
            X8.x r9 = new X8.x
            r9.<init>(r0, r5, r2)
            r10.H(r9)
            J4.T1 r9 = new J4.T1
            r9.<init>(r0, r5, r2)
            r10.J(r9)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r9 = r6.length
            r12 = 0
        L189:
            if (r12 >= r9) goto L274
            r13 = r6[r12]
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r13.getAttributes()
            if (r15 == 0) goto L259
            java.lang.String r15 = r0.j(r13, r3)
            r13.getContentType()
            com.apple.android.music.mediaapi.models.internals.Attributes r16 = r13.getAttributes()
            if (r16 == 0) goto L1a9
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r16 = r16.getEditorialNotes()
            if (r16 == 0) goto L1a9
            r16.getShort()
        L1a9:
            r16 = 1
            com.apple.android.music.v1 r4 = new com.apple.android.music.v1
            r4.<init>()
            java.lang.String r7 = r5.getId()
            java.lang.String r11 = r13.getId()
            r17 = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r14)
            r5.append(r7)
            java.lang.String r7 = ":relationship:"
            r5.append(r7)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            r4.p(r5)
            java.lang.String r5 = r13.getArtworkBGColor()
            r4.t()
            r4.f51508H = r5
            int r5 = r13.getContentType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.t()
            r4.f51514V = r5
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.a(r13)
            r4.t()
            r4.f51510M = r5
            java.lang.String r5 = r13.getImageUrl()
            r4.t()
            r4.f51525y = r5
            float r5 = r13.getImageAspectRatio()
            r4.t()
            r4.f51515W = r5
            q8.W2 r5 = r0.f26056f
            r22 = r6
            r7 = 0
            r11 = 0
            com.apple.android.music.model.CollectionItemView r6 = r13.toCollectionItemView(r7, r11)
            int r5 = r5.b(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.t()
            r4.f51509L = r5
            java.lang.String r5 = r13.getTitle()
            r4.t()
            r4.f51511Q = r5
            java.lang.String r5 = r0.k(r13, r3)
            r4.t()
            r4.f51512T = r5
            r4.t()
            r4.f51513U = r15
            boolean r5 = r13.isExplicit()
            r4.t()
            r4.f51517Y = r5
            boolean r5 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r13)
            r4.t()
            r4.f51518Z = r5
            X8.L r5 = new X8.L
            r6 = r26
            r5.<init>(r13, r0, r8, r6)
            r4.t()
            r4.f51523k = r5
            X8.M r5 = new X8.M
            r5.<init>(r0, r13)
            r4.t()
            r4.f51524x = r5
            goto L267
        L259:
            r17 = r5
            r22 = r6
            r7 = 0
            r11 = 0
            r16 = 1
            r6 = r26
            r13.getTitle()
            r4 = r7
        L267:
            if (r4 == 0) goto L26c
            r2.add(r4)
        L26c:
            int r12 = r12 + 1
            r6 = r22
            r5 = r17
            goto L189
        L274:
            r10.F(r2)
            r1.add(r10)
        L27a:
            return
    }

    public final void d(com.apple.android.music.mediaapi.models.EditorialElement r12, com.apple.android.music.common.C3492t0 r13, int r14, com.airbnb.epoxy.r r15) {
            r11 = this;
            java.util.Map r0 = r12.getRelationships()
            r1 = 0
            if (r0 == 0) goto L16
            java.lang.String r2 = "contents"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L16
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            goto L17
        L16:
            r0 = r1
        L17:
            java.util.Map r2 = r12.getRelationships()
            if (r2 == 0) goto L34
            java.lang.String r3 = "room"
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L34
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L34
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            goto L35
        L34:
            r2 = r1
        L35:
            if (r2 == 0) goto L42
            if (r0 == 0) goto L42
            int r2 = r0.length
            if (r2 != 0) goto L3d
            goto L42
        L3d:
            int r0 = r0.length
            if (r0 <= r14) goto L42
            r14 = 1
            goto L43
        L42:
            r14 = 0
        L43:
            ai.t r0 = p223ka.d.f62653a
            q8.W2 r4 = r11.f26056f
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r12.getAttributes()
            if (r0 == 0) goto L57
            com.apple.android.music.mediaapi.models.internals.Title r0 = r0.getTitle()
            if (r0 == 0) goto L57
            java.lang.String r1 = r0.getStringForDisplay()
        L57:
            r8 = r1
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r14)
            e.i r3 = r11.f26051a
            r6 = 0
            r10 = 1
            r5 = r12
            r7 = r13
            r2 = r15
            ka.d.a.a(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public final void e(com.apple.android.music.mediaapi.models.MediaEntity r18, com.apple.android.music.room.MultiRoomEpoxyController r19, java.lang.String r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = 1
            java.util.Map r5 = r1.getRelationships()
            if (r5 == 0) goto L1e
            java.lang.String r7 = "contents"
            java.lang.Object r5 = r5.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L1e
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            goto L1f
        L1e:
            r5 = 0
        L1f:
            r7 = 0
            if (r5 == 0) goto L24
            int r8 = r5.length
            goto L25
        L24:
            r8 = r7
        L25:
            if (r8 >= r4) goto L29
            goto L11c
        L29:
            e.i r8 = r0.f26051a
            com.apple.android.music.common.t0 r9 = l(r8, r1)
            com.apple.android.music.mediaapi.models.EditorialElement r1 = (com.apple.android.music.mediaapi.models.EditorialElement) r1
            int r10 = r0.f26052b
            r0.d(r1, r9, r10, r2)
            if (r5 == 0) goto L11c
            int r1 = r5.length
            r10 = r7
        L3a:
            if (r10 >= r1) goto L11c
            r11 = r5[r10]
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto L110
            java.lang.String r12 = r0.j(r11, r3)
            r0.k(r11, r3)
            r11.getContentType()
            com.apple.android.music.t1 r13 = new com.apple.android.music.t1
            r13.<init>()
            java.lang.String r14 = r11.getId()
            java.lang.String r15 = r11.getId()
            r16 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "element:"
            r4.<init>(r6)
            r4.append(r14)
            java.lang.String r6 = ":relationship:"
            r4.append(r6)
            r4.append(r15)
            java.lang.String r4 = r4.toString()
            r13.p(r4)
            java.lang.String r4 = r11.getArtworkBGColor()
            r13.t()
            r13.f50611y = r4
            int r4 = r11.getContentType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r13.t()
            r13.f50603U = r4
            com.apple.android.music.i0 r4 = com.apple.android.music.EnumC3607i0.a(r11)
            r13.t()
            r13.f50599L = r4
            java.lang.String r4 = r11.getImageUrl()
            r13.t()
            r13.f50610x = r4
            float r4 = r11.getImageAspectRatio()
            r13.t()
            r13.f50604V = r4
            android.content.res.Resources r4 = r8.getResources()
            r6 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r4 = r4.getDimension(r6)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r13.t()
            r13.f50608Z = r4
            q8.W2 r4 = r0.f26056f
            r6 = 0
            com.apple.android.music.model.CollectionItemView r14 = r11.toCollectionItemView(r6, r7)
            int r4 = r4.b(r14)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r13.t()
            r13.f50598H = r4
            java.lang.String r4 = r11.getTitle()
            r13.t()
            r13.f50600M = r4
            java.lang.String r4 = r0.k(r11, r3)
            r13.t()
            r13.f50601Q = r4
            r13.t()
            r13.f50602T = r12
            boolean r4 = r11.isExplicit()
            r13.t()
            r13.f50606X = r4
            boolean r4 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r11)
            r13.t()
            r13.f50607Y = r4
            X8.y r4 = new X8.y
            r4.<init>(r11, r0, r9)
            r13.t()
            r13.f50609k = r4
            J4.Q0 r4 = new J4.Q0
            r4.<init>(r11, r0)
            r13.t()
            r13.l = r4
            r2.add(r13)
            goto L116
        L110:
            r16 = r4
            r6 = 0
            r11.getTitle()
        L116:
            int r10 = r10 + 1
            r4 = r16
            goto L3a
        L11c:
            return
    }

    public final void f(com.apple.android.music.mediaapi.models.MediaEntity r29, com.apple.android.music.room.MultiRoomEpoxyController r30, java.lang.String r31, java.lang.String r32) {
            r28 = this;
            r1 = r28
            r0 = r29
            r7 = r30
            r8 = r31
            r9 = 1
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r2 != 0) goto Lf
            goto L344
        Lf:
            e.i r2 = r1.f26051a
            com.apple.android.music.common.t0 r3 = l(r2, r0)
            r10 = r0
            com.apple.android.music.mediaapi.models.EditorialElement r10 = (com.apple.android.music.mediaapi.models.EditorialElement) r10
            int r0 = r1.f26053c
            r1.d(r10, r3, r0, r7)
            java.util.Map r0 = r10.getRelationships()
            java.lang.String r3 = "contents"
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            android.content.res.Resources r4 = r2.getResources()
            r5 = 2131427358(0x7f0b001e, float:1.847633E38)
            int r4 = r4.getInteger(r5)
            float r4 = (float) r4
            if (r0 == 0) goto L52
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r0.getEntities()
            if (r5 == 0) goto L52
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L52
            int r5 = r5.getContentType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L53
        L52:
            r5 = 0
        L53:
            r12 = 9
            if (r5 != 0) goto L58
            goto L61
        L58:
            int r5 = r5.intValue()
            if (r5 != r12) goto L61
            r5 = 3
        L5f:
            r13 = r5
            goto L63
        L61:
            r5 = 4
            goto L5f
        L63:
            r10.getKind()
            r10.getEditorialTitle()
            if (r0 == 0) goto L6f
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r0.getEntities()
        L6f:
            java.util.Objects.toString(r0)
            java.lang.String r0 = r10.getEditorialTitle()
            com.apple.android.music.common.t0 r5 = l(r2, r10)
            java.util.Map r6 = r10.getRelationships()
            if (r6 == 0) goto L87
            java.lang.Object r3 = r6.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            goto L88
        L87:
            r3 = 0
        L88:
            if (r3 == 0) goto L344
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L344
            int r6 = r3.length
            if (r6 != 0) goto L95
            goto L344
        L95:
            c8.a r14 = new c8.a
            r14.<init>()
            java.lang.String r6 = r10.getId()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r11 = "element:"
            r15.<init>(r11)
            r15.append(r6)
            java.lang.String r6 = ":carousel"
            r15.append(r6)
            java.lang.String r6 = r15.toString()
            r14.p(r6)
            java.lang.Object r6 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto Lc5
            int r6 = r6.getContentType()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto Lc6
        Lc5:
            r6 = 0
        Lc6:
            android.content.res.Resources r15 = r2.getResources()
            r12 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r19 = r15.getDimensionPixelSize(r12)
            int r12 = r1.f26058h
            r15 = 2131165588(0x7f070194, float:1.7945397E38)
            if (r6 != 0) goto Ld9
            goto Le8
        Ld9:
            int r6 = r6.intValue()
            if (r6 != r9) goto Le8
            android.content.res.Resources r6 = r2.getResources()
            int r6 = r6.getDimensionPixelSize(r15)
            int r12 = r12 - r6
        Le8:
            r18 = r12
            android.content.res.Resources r6 = r2.getResources()
            int r6 = r6.getDimensionPixelSize(r15)
            int r12 = r1.f26060j
            int r6 = r6 + r12
            r14.L(r6)
            com.airbnb.epoxy.Carousel$b r17 = new com.airbnb.epoxy.Carousel$b
            android.content.res.Resources r2 = r2.getResources()
            r6 = 2131165488(0x7f070130, float:1.7945195E38)
            int r21 = r2.getDimensionPixelSize(r6)
            int r2 = r1.f26058h
            r22 = 0
            r20 = r2
            r17.<init>(r18, r19, r20, r21, r22)
            r2 = r17
            r14.K(r2)
            r14.D(r13)
            r14.G(r4)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            int r15 = r3.length
            r2 = 0
            r4 = 0
        L121:
            if (r2 >= r15) goto L33e
            r17 = r2
            r2 = r3[r17]
            int r18 = r4 + 1
            int r6 = r2.getContentType()
            java.lang.String r9 = ":relationship:"
            r21 = r10
            r10 = 9
            if (r6 != r10) goto L1cc
            java.lang.String r6 = r21.getId()
            r2.getTitle()
            r2.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r16 = r2.getLibraryAttributes()
            java.util.Objects.toString(r16)
            com.apple.android.music.G1 r10 = new com.apple.android.music.G1
            r10.<init>()
            r22 = r0
            java.lang.String r0 = r2.getId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            r1.append(r6)
            r1.append(r9)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r10.p(r0)
            java.lang.String r0 = r2.getTitle()
            r10.t()
            r10.f38006x = r0
            boolean r0 = r2.isExplicit()
            r10.t()
            r10.f38001H = r0
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L189
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L189
            java.lang.String r0 = r0.getShort()
            goto L18a
        L189:
            r0 = 0
        L18a:
            r10.t()
            r10.f38007y = r0
            java.lang.String r0 = r2.getImageUrl()
            r10.t()
            r10.f38003M = r0
            java.lang.String r0 = r2.getArtworkBGColor()
            r10.t()
            r10.f38004Q = r0
            int r4 = r4 % r13
            r10.t()
            r10.f38002L = r4
            X8.G r0 = new X8.G
            r1 = r28
            r4 = r3
            r3 = r22
            r0.<init>(r1, r2, r3, r4, r5)
            r27 = r4
            r4 = r0
            r0 = r27
            r10.t()
            r10.f38005k = r4
            I3.B r4 = new I3.B
            r4.<init>(r1, r2)
            r10.t()
            r10.l = r4
            r4 = r0
            r22 = r13
            r19 = 0
            goto L32b
        L1cc:
            r27 = r3
            r3 = r0
            r0 = r27
            java.lang.String r6 = r21.getId()
            r2.getTitle()
            r2.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r2.getLibraryAttributes()
            java.util.Objects.toString(r10)
            com.apple.android.music.download.controller.a r10 = com.apple.android.music.download.controller.a.f43025a
            r10.getClass()
            int r10 = com.apple.android.music.download.controller.a.i(r2)
            r22 = r13
            com.apple.android.music.s1 r13 = new com.apple.android.music.s1
            r13.<init>()
            r23 = r0
            java.lang.String r0 = r2.getId()
            r24 = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            r3.append(r6)
            r3.append(r9)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r13.p(r0)
            java.lang.String r0 = "Grid"
            boolean r0 = kotlin.jvm.internal.l.c(r8, r0)
            if (r0 != 0) goto L222
            java.lang.String r0 = "Grid+ShortCopy"
            boolean r0 = kotlin.jvm.internal.l.c(r8, r0)
            if (r0 == 0) goto L220
            goto L222
        L220:
            r0 = 0
            goto L287
        L222:
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            java.lang.String r3 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L236
            java.util.Date r3 = r3.getReleaseDate()
            goto L237
        L236:
            r3 = 0
        L237:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r2.getAttributes()
            if (r6 == 0) goto L242
            java.lang.String r6 = r6.getAlbumName()
            goto L243
        L242:
            r6 = 0
        L243:
            if (r6 == 0) goto L271
            if (r3 == 0) goto L271
            r0.setTime(r3)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L256
            java.lang.String r3 = r3.getAlbumName()
        L254:
            r6 = 1
            goto L258
        L256:
            r3 = 0
            goto L254
        L258:
            int r0 = r0.get(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            java.lang.String r3 = " • "
            r6.append(r3)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            goto L287
        L271:
            if (r3 != 0) goto L27e
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L220
            java.lang.String r0 = r0.getAlbumName()
            goto L287
        L27e:
            r6 = 1
            int r0 = r0.get(r6)
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L287:
            r13.t()
            r13.f48703H = r0
            java.lang.String r0 = r2.getTitle()
            r13.t()
            r13.f48704L = r0
            java.lang.String r0 = r1.k(r2, r8)
            r13.t()
            r13.f48706Q = r0
            boolean r0 = r2.isExplicit()
            r13.t()
            r13.f48715b0 = r0
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r2)
            r13.t()
            r13.f48714a0 = r0
            java.lang.String r0 = r2.getImageUrl()
            r13.t()
            r13.f48718x = r0
            java.lang.String r0 = r2.getArtworkBGColor()
            r13.t()
            r13.f48719y = r0
            r13.t()
            r6 = 1
            r13.f48712Y = r6
            int r0 = r2.getContentType()
            r13.t()
            r13.f48707T = r0
            java.lang.Long r0 = r2.getPersistentId()
            if (r0 == 0) goto L2de
            long r25 = r0.longValue()
        L2db:
            r0 = r25
            goto L2e1
        L2de:
            r25 = 0
            goto L2db
        L2e1:
            r13.t()
            r13.f48711X = r0
            r13.t()
            r13.f48709V = r10
            r13.t()
            r0 = 0
            r13.f48713Z = r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r13.t()
            r13.f48710W = r1
            float r1 = r2.getImageAspectRatio()
            r13.t()
            r13.f48708U = r1
            int r4 = r4 % r22
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r13.t()
            r13.f48705M = r1
            r19 = r0
            X8.H r0 = new X8.H
            r1 = r28
            r6 = r32
            r4 = r23
            r3 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.t()
            r13.f48717k = r0
            A6.c r0 = new A6.c
            r0.<init>(r1, r2)
            r13.t()
            r13.l = r0
            r10 = r13
        L32b:
            r12.add(r10)
            r20 = 1
            int r2 = r17 + 1
            r0 = r3
            r3 = r4
            r4 = r18
            r9 = r20
            r10 = r21
            r13 = r22
            goto L121
        L33e:
            r14.F(r12)
            r7.add(r14)
        L344:
            return
    }

    public final void g(com.apple.android.music.mediaapi.models.MediaEntity r24, com.apple.android.music.room.MultiRoomEpoxyController r25, int r26, java.lang.String r27) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            boolean r6 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r6 != 0) goto L10
            goto L1bf
        L10:
            r6 = r1
            com.apple.android.music.mediaapi.models.EditorialElement r6 = (com.apple.android.music.mediaapi.models.EditorialElement) r6
            java.util.Map r7 = r6.getRelationships()
            if (r7 == 0) goto L28
            java.lang.String r9 = "contents"
            java.lang.Object r7 = r7.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            if (r7 == 0) goto L28
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            goto L29
        L28:
            r7 = 0
        L29:
            if (r7 == 0) goto L3c
            java.lang.Object r9 = p042bi.n.S(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto L3c
            int r9 = r9.getContentType()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L3d
        L3c:
            r9 = 0
        L3d:
            e.i r10 = r0.f26051a
            r11 = 2131427350(0x7f0b0016, float:1.8476314E38)
            if (r9 != 0) goto L45
            goto L5f
        L45:
            int r12 = r9.intValue()
            r13 = 6
            if (r12 != r13) goto L5f
            java.lang.String r12 = "SmallStack"
            boolean r12 = r4.equals(r12)
            if (r12 == 0) goto L56
            r11 = 1
            goto L67
        L56:
            android.content.res.Resources r12 = r10.getResources()
            int r11 = r12.getInteger(r11)
            goto L67
        L5f:
            android.content.res.Resources r12 = r10.getResources()
            int r11 = r12.getInteger(r11)
        L67:
            com.apple.android.music.common.t0 r12 = l(r10, r1)
            r0.d(r6, r12, r11, r2)
            if (r7 == 0) goto L1bf
            c8.a r13 = new c8.a
            r13.<init>()
            java.lang.String r14 = r6.getId()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r16 = 1
            java.lang.String r5 = "element:"
            r15.<init>(r5)
            r15.append(r14)
            java.lang.String r14 = ":carousel"
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            r13.p(r14)
            float r11 = (float) r11
            r13.G(r11)
            int r11 = r0.f26060j
            r13.L(r11)
            com.airbnb.epoxy.Carousel$b r17 = new com.airbnb.epoxy.Carousel$b
            android.content.res.Resources r11 = r10.getResources()
            r14 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r19 = r11.getDimensionPixelSize(r14)
            android.content.res.Resources r11 = r10.getResources()
            r14 = 2131165488(0x7f070130, float:1.7945195E38)
            int r21 = r11.getDimensionPixelSize(r14)
            int r11 = r0.f26059i
            int r14 = r0.f26058h
            r20 = r14
            r22 = r11
            r18 = r14
            r17.<init>(r18, r19, r20, r21, r22)
            r11 = r17
            r13.K(r11)
            java.lang.String r11 = r6.getId()
            r13.E(r11)
            r6.getId()
            r6.getTitle()
            X8.V r11 = new X8.V
            r11.<init>(r0, r1, r3)
            r13.H(r11)
            X8.W r11 = new X8.W
            r11.<init>(r0, r1, r3)
            r13.J(r11)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r3 = r7.length
            r11 = 0
        Le8:
            if (r11 >= r3) goto L1b9
            r14 = r7[r11]
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r14.getAttributes()
            if (r15 == 0) goto L19a
            float r15 = com.apple.android.music.collection.mediaapi.controller.b.c.e(r14, r10, r9, r4)
            java.lang.String r8 = com.apple.android.music.collection.mediaapi.controller.b.c.c(r14, r4)
            r18 = r3
            java.lang.String r3 = com.apple.android.music.collection.mediaapi.controller.b.c.f(r14, r10, r9, r4)
            com.apple.android.music.x1 r4 = new com.apple.android.music.x1
            r4.<init>()
            r19 = r6
            java.lang.String r6 = r19.getId()
            r20 = r7
            java.lang.String r7 = r14.getId()
            r21 = r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r5)
            r9.append(r6)
            java.lang.String r6 = ":relationship:"
            r9.append(r6)
            r9.append(r7)
            java.lang.String r6 = r9.toString()
            r4.p(r6)
            java.lang.String r6 = r14.getArtworkBGColor()
            r4.t()
            r4.f51698y = r6
            int r6 = r14.getContentType()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.t()
            r4.f51692T = r6
            com.apple.android.music.i0 r6 = com.apple.android.music.EnumC3607i0.a(r14)
            r4.t()
            r4.f51688H = r6
            java.lang.String r6 = r14.getImageUrl()
            r4.t()
            r4.f51697x = r6
            r4.t()
            r4.f51693U = r15
            java.lang.String r6 = r14.getTitle()
            r4.t()
            r4.f51689L = r6
            r4.t()
            r4.f51690M = r3
            r4.t()
            r4.f51691Q = r8
            com.apple.android.music.i0 r3 = com.apple.android.music.EnumC3607i0.a(r14)
            r4.t()
            r4.f51688H = r3
            boolean r3 = r14.isExplicit()
            r4.t()
            r4.f51694V = r3
            boolean r3 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r14)
            r4.t()
            r4.f51695W = r3
            X8.Z r3 = new X8.Z
            r3.<init>(r14, r0, r12)
            r4.t()
            r4.f51696k = r3
            X8.a0 r3 = new X8.a0
            r3.<init>(r0, r14)
            r4.t()
            r4.l = r3
            goto L1a6
        L19a:
            r18 = r3
            r19 = r6
            r20 = r7
            r21 = r9
            r14.getTitle()
            r4 = 0
        L1a6:
            if (r4 == 0) goto L1ab
            r1.add(r4)
        L1ab:
            int r11 = r11 + 1
            r4 = r27
            r3 = r18
            r6 = r19
            r7 = r20
            r9 = r21
            goto Le8
        L1b9:
            r13.F(r1)
            r2.add(r13)
        L1bf:
            return
    }

    public final void i(com.apple.android.music.mediaapi.models.MediaEntity r20, com.apple.android.music.room.MultiRoomEpoxyController r21, java.lang.String r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            java.util.Map r4 = r1.getRelationships()
            if (r4 == 0) goto L1d
            java.lang.String r6 = "contents"
            java.lang.Object r4 = r4.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L1d
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L1e
        L1d:
            r4 = 0
        L1e:
            if (r4 == 0) goto L31
            java.lang.Object r6 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto L31
            int r6 = r6.getContentType()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L32
        L31:
            r6 = 0
        L32:
            e.i r7 = r0.f26051a
            if (r6 != 0) goto L37
            goto L4a
        L37:
            int r6 = r6.intValue()
            r8 = 4
            if (r6 != r8) goto L4a
            android.content.res.Resources r6 = r7.getResources()
            r8 = 2131427358(0x7f0b001e, float:1.847633E38)
            int r6 = r6.getInteger(r8)
            goto L4c
        L4a:
            int r6 = r0.f26053c
        L4c:
            com.apple.android.music.common.t0 r8 = l(r7, r1)
            r9 = r1
            com.apple.android.music.mediaapi.models.EditorialElement r9 = (com.apple.android.music.mediaapi.models.EditorialElement) r9
            r0.d(r9, r8, r6, r2)
            if (r4 == 0) goto L15d
            X8.l0 r9 = new X8.l0
            r9.<init>(r0)
            java.lang.String r10 = r1.getId()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "element:"
            r11.<init>(r12)
            r11.append(r10)
            java.lang.String r10 = ":carousel"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.p(r10)
            float r6 = (float) r6
            r9.G(r6)
            int r6 = r0.f26060j
            r9.L(r6)
            com.airbnb.epoxy.Carousel$b r13 = new com.airbnb.epoxy.Carousel$b
            android.content.res.Resources r6 = r7.getResources()
            r10 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r15 = r6.getDimensionPixelSize(r10)
            android.content.res.Resources r6 = r7.getResources()
            r7 = 2131165488(0x7f070130, float:1.7945195E38)
            int r17 = r6.getDimensionPixelSize(r7)
            int r6 = r0.f26059i
            int r14 = r0.f26058h
            r16 = r14
            r18 = r6
            r13.<init>(r14, r15, r16, r17, r18)
            r9.K(r13)
            java.lang.String r6 = r1.getId()
            r9.E(r6)
            E1.M r6 = new E1.M
            r7 = 6
            r6.<init>(r7)
            r9.H(r6)
            C3.b r6 = new C3.b
            r7 = 8
            r6.<init>(r7)
            r9.J(r6)
            r1.getId()
            r1.getTitle()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r7 = r4.length
            r10 = 0
        Lcd:
            if (r10 >= r7) goto L157
            r11 = r4[r10]
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r11.getAttributes()
            if (r13 == 0) goto L146
            java.lang.String r13 = com.apple.android.music.collection.mediaapi.controller.b.c.c(r11, r3)
            java.lang.String r14 = r0.k(r11, r3)
            com.apple.android.music.F1 r15 = new com.apple.android.music.F1
            r15.<init>()
            java.lang.String r5 = r1.getId()
            java.lang.String r1 = r11.getId()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r12)
            r3.append(r5)
            java.lang.String r5 = ":relationship:"
            r3.append(r5)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r15.p(r1)
            java.lang.String r1 = r11.getImageUrl()
            r15.t()
            r15.f37988Q = r1
            float r1 = r11.getImageAspectRatio()
            r15.t()
            r15.f37990x = r1
            java.lang.String r1 = r11.getTitle()
            r15.t()
            r15.f37991y = r1
            int r1 = r11.getContentType()
            r15.t()
            r15.f37987M = r1
            r15.t()
            r15.f37985H = r14
            r15.t()
            r15.f37986L = r13
            X8.j0 r1 = new X8.j0
            r1.<init>(r11, r0, r8)
            r15.t()
            r15.f37989k = r1
            X8.k0 r1 = new X8.k0
            r1.<init>(r0, r11)
            r15.t()
            r15.l = r1
            goto L14a
        L146:
            r11.getTitle()
            r15 = 0
        L14a:
            if (r15 == 0) goto L14f
            r6.add(r15)
        L14f:
            int r10 = r10 + 1
            r1 = r20
            r3 = r22
            goto Lcd
        L157:
            r9.F(r6)
            r2.add(r9)
        L15d:
            return
    }

    public final java.lang.String j(com.apple.android.music.mediaapi.models.MediaEntity r7, java.lang.String r8) {
            r6 = this;
            e.i r6 = r6.f26051a
            android.content.res.Resources r6 = r6.getResources()
            r0 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r6 = r6.getBoolean(r0)
            java.lang.String r0 = "Default+ShortCopy"
            java.lang.String r1 = "Exclusive+ShortCopy"
            java.lang.String r2 = "Default+Copy"
            java.lang.String r3 = "Spotlight+ShortCopy"
            java.lang.String r4 = "Grid+ShortCopy"
            if (r6 == 0) goto L72
            int r6 = r7.getContentType()
            r5 = 9
            if (r6 != r5) goto L23
            goto Le5
        L23:
            if (r8 == 0) goto Le5
            int r6 = r8.hashCode()
            switch(r6) {
                case -1921703161: goto L4d;
                case -1691647196: goto L46;
                case -535407425: goto L3e;
                case -4463014: goto L36;
                case 854434316: goto L2e;
                default: goto L2c;
            }
        L2c:
            goto Le5
        L2e:
            boolean r6 = r8.equals(r4)
            if (r6 != 0) goto L55
            goto Le5
        L36:
            boolean r6 = r8.equals(r3)
            if (r6 != 0) goto L55
            goto Le5
        L3e:
            boolean r6 = r8.equals(r2)
            if (r6 != 0) goto L55
            goto Le5
        L46:
            boolean r6 = r8.equals(r1)
            if (r6 == 0) goto Le5
            goto L55
        L4d:
            boolean r6 = r8.equals(r0)
            if (r6 != 0) goto L55
            goto Le5
        L55:
            int r6 = r7.getContentType()
            r8 = 6
            if (r6 != r8) goto L6d
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
            if (r6 == 0) goto Le5
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r6 = r6.getEditorialNotes()
            if (r6 == 0) goto Le5
            java.lang.String r6 = r6.getShort()
            return r6
        L6d:
            java.lang.String r6 = r7.getShortName()
            return r6
        L72:
            boolean r6 = kotlin.jvm.internal.l.c(r8, r4)
            if (r6 == 0) goto L87
            int r6 = r7.getContentType()
            r5 = 3
            if (r6 == r5) goto Le5
            int r6 = r7.getContentType()
            r5 = 5
            if (r6 != r5) goto L87
            goto Le5
        L87:
            java.lang.String r6 = "Exclusive+Copy"
            boolean r6 = kotlin.jvm.internal.l.c(r8, r6)
            if (r6 == 0) goto La7
            int r6 = r7.getContentType()
            r5 = 2
            if (r6 != r5) goto La7
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
            if (r6 == 0) goto Le5
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r6 = r6.getEditorialNotes()
            if (r6 == 0) goto Le5
            java.lang.String r6 = r6.getShort()
            return r6
        La7:
            if (r8 == 0) goto Le5
            int r6 = r8.hashCode()
            switch(r6) {
                case -1921703161: goto Lcd;
                case -1691647196: goto Lc6;
                case -535407425: goto Lbf;
                case -4463014: goto Lb8;
                case 854434316: goto Lb1;
                default: goto Lb0;
            }
        Lb0:
            goto Le5
        Lb1:
            boolean r6 = r8.equals(r4)
            if (r6 != 0) goto Ld4
            goto Le5
        Lb8:
            boolean r6 = r8.equals(r3)
            if (r6 != 0) goto Ld4
            goto Le5
        Lbf:
            boolean r6 = r8.equals(r2)
            if (r6 != 0) goto Ld4
            goto Le5
        Lc6:
            boolean r6 = r8.equals(r1)
            if (r6 == 0) goto Le5
            goto Ld4
        Lcd:
            boolean r6 = r8.equals(r0)
            if (r6 != 0) goto Ld4
            goto Le5
        Ld4:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
            if (r6 == 0) goto Le5
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r6 = r6.getEditorialNotes()
            if (r6 == 0) goto Le5
            java.lang.String r6 = r6.getShort()
            return r6
        Le5:
            r6 = 0
            return r6
    }

    public final java.lang.String k(com.apple.android.music.mediaapi.models.MediaEntity r17, java.lang.String r18) {
            r16 = this;
            r0 = r16
            r1 = r18
            e.i r0 = r0.f26051a
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r2 = r2.getBoolean(r3)
            java.lang.String r3 = "Grid+ShortCopy"
            java.lang.String r4 = "Default"
            java.lang.String r5 = "SmallStack"
            java.lang.String r6 = "Exclusive"
            r7 = 42
            r8 = 14
            r9 = 9
            r10 = 4
            r11 = 3
            r12 = 2
            java.lang.String r13 = "Grid"
            r14 = 1
            r15 = 0
            if (r2 == 0) goto La0
            int r0 = r17.getContentType()
            if (r0 == r14) goto L9b
            if (r0 == r12) goto L9b
            if (r0 == r11) goto L9b
            if (r0 == r10) goto L77
            if (r0 == r9) goto L66
            if (r0 == r8) goto L9b
            if (r0 == r7) goto L9b
            if (r1 == 0) goto L65
            int r0 = r1.hashCode()
            switch(r0) {
                case -1085510111: goto L59;
                case -1082579487: goto L52;
                case -604381570: goto L4b;
                case 2228070: goto L44;
                default: goto L43;
            }
        L43:
            goto L60
        L44:
            boolean r0 = r1.equals(r13)
            if (r0 != 0) goto L65
            goto L60
        L4b:
            boolean r0 = r1.equals(r6)
            if (r0 != 0) goto L65
            goto L60
        L52:
            boolean r0 = r1.equals(r5)
            if (r0 != 0) goto L65
            goto L60
        L59:
            boolean r0 = r1.equals(r4)
            if (r0 == 0) goto L60
            goto L65
        L60:
            java.lang.String r0 = r17.getSubtitle()
            return r0
        L65:
            return r15
        L66:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r17.getAttributes()
            if (r0 == 0) goto L130
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L130
            java.lang.String r0 = r0.getShort()
            return r0
        L77:
            boolean r0 = kotlin.jvm.internal.l.c(r1, r13)
            if (r0 == 0) goto L7f
            goto L130
        L7f:
            boolean r0 = kotlin.jvm.internal.l.c(r1, r3)
            if (r0 == 0) goto L96
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r17.getAttributes()
            if (r0 == 0) goto L130
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L130
            java.lang.String r0 = r0.getShort()
            return r0
        L96:
            java.lang.String r0 = r17.getSubtitle()
            return r0
        L9b:
            java.lang.String r0 = r17.getSubtitle()
            return r0
        La0:
            int r2 = r17.getContentType()
            if (r2 == r9) goto L111
            r3 = 27
            if (r2 == r3) goto Lee
            r9 = 33
            if (r2 == r9) goto Lf1
            if (r2 == r7) goto Lee
            if (r1 == 0) goto Ld5
            int r0 = r1.hashCode()
            switch(r0) {
                case -1085510111: goto Lcf;
                case -1082579487: goto Lc8;
                case -604381570: goto Lc1;
                case 2228070: goto Lba;
                default: goto Lb9;
            }
        Lb9:
            goto Le9
        Lba:
            boolean r0 = r1.equals(r13)
            if (r0 != 0) goto Ld5
            goto Le9
        Lc1:
            boolean r0 = r1.equals(r6)
            if (r0 != 0) goto Ld5
            goto Le9
        Lc8:
            boolean r0 = r1.equals(r5)
            if (r0 != 0) goto Ld5
            goto Le9
        Lcf:
            boolean r0 = r1.equals(r4)
            if (r0 == 0) goto Le9
        Ld5:
            int r0 = r17.getContentType()
            if (r0 == r14) goto Le9
            if (r0 == r12) goto Le9
            if (r0 == r11) goto Le9
            if (r0 == r10) goto Le9
            r1 = 5
            if (r0 == r1) goto Le9
            if (r0 == r8) goto Le9
            if (r0 == r3) goto Le9
            goto L130
        Le9:
            java.lang.String r0 = r17.getSubtitle()
            return r0
        Lee:
            r4 = r17
            goto L106
        Lf1:
            boolean r2 = kotlin.jvm.internal.l.c(r1, r13)
            if (r2 != 0) goto L130
            int r2 = r17.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4 = r17
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.b.c.f(r4, r0, r2, r1)
            return r0
        L106:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
            if (r0 == 0) goto L130
            java.lang.String r0 = r0.getArtistName()
            return r0
        L111:
            r4 = r17
            boolean r0 = kotlin.jvm.internal.l.c(r1, r3)
            if (r0 != 0) goto L130
            boolean r0 = kotlin.jvm.internal.l.c(r1, r13)
            if (r0 != 0) goto L130
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
            if (r0 == 0) goto L130
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L130
            java.lang.String r0 = r0.getShort()
            return r0
        L130:
            return r15
    }
}
