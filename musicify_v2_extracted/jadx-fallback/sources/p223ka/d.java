package p223ka;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p020ai.t f62653a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p020ai.t f62654b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(com.airbnb.epoxy.r r4, android.content.Context r5, p338q8.W2 r6, com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.mediaapi.models.MediaEntity r8, com.apple.android.music.common.S0 r9, java.lang.String r10, java.lang.Boolean r11, boolean r12) {
                java.lang.String r0 = "epoxyCtrl"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "ctx"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "defaultBindingComponent"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "headerItem"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "viewCtrl"
                kotlin.jvm.internal.l.g(r9, r0)
                r0 = 0
                java.lang.String r1 = ":title"
                java.lang.String r2 = "recommendation:"
                if (r8 == 0) goto Ld6
                com.apple.android.music.S r10 = new com.apple.android.music.S
                r10.<init>()
                java.lang.String r11 = r7.getId()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>(r2)
                r3.append(r11)
                r3.append(r1)
                java.lang.String r11 = r3.toString()
                r10.p(r11)
                java.lang.String r11 = r8.getImageUrl()
                r10.t()
                r10.l = r11
                java.lang.String r11 = r8.getArtworkBGColor()
                r10.t()
                r10.f38188x = r11
                r11 = 0
                com.apple.android.music.model.CollectionItemView r11 = r8.toCollectionItemView(r0, r11)
                int r6 = r6.b(r11)
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r10.t()
                r10.f38189y = r6
                int r6 = r8.getContentType()
                r11 = 6
                if (r6 != r11) goto L69
                com.apple.android.music.i0 r6 = com.apple.android.music.EnumC3607i0.CIRCLE
                goto L6b
            L69:
                com.apple.android.music.i0 r6 = com.apple.android.music.EnumC3607i0.SQUARE
            L6b:
                r10.t()
                r10.f38180H = r6
                float r6 = r8.getImageAspectRatio()
                r10.t()
                r10.f38181L = r6
                int r6 = r8.getContentType()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r10.t()
                r10.f38182M = r6
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
                if (r6 == 0) goto L97
                com.apple.android.music.mediaapi.models.internals.Title r6 = r6.getTitleWithoutName()
                if (r6 == 0) goto L97
                java.lang.String r6 = r6.getStringForDisplay()
                goto L98
            L97:
                r6 = r0
            L98:
                r10.t()
                r10.f38184T = r6
                ai.t r6 = p223ka.d.f62653a
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r8.getAttributes()
                if (r6 == 0) goto La9
                java.lang.String r0 = r6.getName()
            La9:
                android.text.SpannableString r5 = j(r5, r0)
                r10.t()
                r10.f38183Q = r5
                r5 = r12 ^ 1
                r10.t()
                r10.f38185U = r5
                com.apple.android.music.common.F r5 = new com.apple.android.music.common.F
                r5.<init>(r7, r9, r8)
                r10.t()
                com.airbnb.epoxy.q0 r6 = new com.airbnb.epoxy.q0
                r6.<init>(r5)
                r10.f38186V = r6
                J4.J0 r5 = new J4.J0
                r5.<init>(r8, r7)
                r10.t()
                r10.f38187k = r5
                r4.add(r10)
                return
            Ld6:
                com.apple.android.music.F0 r6 = new com.apple.android.music.F0
                r6.<init>()
                java.lang.String r8 = r7.getId()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>(r2)
                r3.append(r8)
                r3.append(r1)
                java.lang.String r8 = r3.toString()
                r6.p(r8)
                java.lang.Boolean r8 = java.lang.Boolean.TRUE
                boolean r1 = kotlin.jvm.internal.l.c(r11, r8)
                if (r1 == 0) goto L100
                ai.t r1 = p223ka.d.f62653a
                android.text.SpannableString r5 = j(r5, r10)
                goto L109
            L100:
                android.text.SpannableString r5 = new android.text.SpannableString
                if (r10 != 0) goto L106
                java.lang.String r10 = " "
            L106:
                r5.<init>(r10)
            L109:
                r10 = r12 ^ 1
                r6.N(r10)
                r6.O(r5)
                java.lang.String r5 = r7.getSubtitle()
                r6.t()
                r6.f37974H = r5
                boolean r5 = kotlin.jvm.internal.l.c(r11, r8)
                if (r5 == 0) goto L126
                ka.a r5 = new ka.a
                r5.<init>(r9, r7)
                goto L127
            L126:
                r5 = r0
            L127:
                r6.t()
                if (r5 != 0) goto L12f
                r6.f37981W = r0
                goto L136
            L12f:
                com.airbnb.epoxy.q0 r8 = new com.airbnb.epoxy.q0
                r8.<init>(r5)
                r6.f37981W = r8
            L136:
                J4.H r5 = new J4.H
                r5.<init>(r11, r7)
                r6.t()
                r6.f37982k = r5
                r4.add(r6)
                return
        }

        public static com.apple.android.music.mediaapi.models.internals.Artwork b(com.apple.android.music.mediaapi.models.MediaEntity r4, java.lang.String r5) {
                com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
                r1 = 0
                if (r0 == 0) goto L21
                java.util.Map r2 = r0.getEditorialArtwork()
                if (r2 == 0) goto L21
                boolean r2 = r2.containsKey(r5)
                r3 = 1
                if (r2 != r3) goto L21
                java.util.Map r2 = r0.getEditorialArtwork()
                if (r2 == 0) goto L21
                java.lang.Object r5 = r2.get(r5)
                com.apple.android.music.mediaapi.models.internals.Artwork r5 = (com.apple.android.music.mediaapi.models.internals.Artwork) r5
                goto L22
            L21:
                r5 = r1
            L22:
                if (r5 != 0) goto L38
                int r4 = r4.getContentType()
                r2 = 6
                if (r4 == r2) goto L38
                if (r0 == 0) goto L31
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = r0.getArtwork()
            L31:
                if (r1 == 0) goto L38
                com.apple.android.music.mediaapi.models.internals.Artwork r4 = r0.getArtwork()
                return r4
            L38:
                return r5
        }

        public static com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor c(android.content.Context r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                java.lang.String r0 = "mediaEntity"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r1 = com.apple.android.music.utils.f1.j(r1)
                if (r1 == 0) goto Le
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9
                goto L10
            Le:
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1
            L10:
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
                if (r2 == 0) goto L28
                java.util.Map r2 = r2.getEditorialVideo()
                if (r2 == 0) goto L28
                java.lang.String r0 = r1.getTitle()
                boolean r2 = r2.containsKey(r0)
                r0 = 1
                if (r2 != r0) goto L28
                return r1
            L28:
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_SINGULAR_16X9
                return r1
        }

        public static java.lang.String d(android.content.Context r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                if (r2 == 0) goto L28
                boolean r0 = p202ja.C5143u0.c()
                if (r0 == 0) goto L21
                ai.t r0 = p223ka.d.f62653a
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = c(r1, r2)
                com.apple.android.music.mediaapi.models.internals.EditorialVideo r0 = r2.getEditorialVideo(r0)
                if (r0 == 0) goto L1c
                java.lang.String r0 = r0.getPreviewFrameArtworkBGColor()
                if (r0 != 0) goto L1b
                goto L1c
            L1b:
                return r0
            L1c:
                java.lang.String r1 = h(r1, r2)
                return r1
            L21:
                ai.t r0 = p223ka.d.f62653a
                java.lang.String r1 = h(r1, r2)
                return r1
            L28:
                r1 = 0
                return r1
        }

        public static java.lang.String e(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                java.lang.String r0 = "ctx"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "entity"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto L4f
                java.util.Date r3 = r3.getReleaseDate()
                if (r3 == 0) goto L4f
                java.util.Date r0 = new java.util.Date
                r0.<init>()
                boolean r0 = r3.before(r0)
                r1 = 2
                if (r0 == 0) goto L31
                com.apple.android.music.utils.i r2 = com.apple.android.music.utils.C4153i.f51285a
                java.util.Locale r2 = java.util.Locale.getDefault()
                java.text.DateFormat r2 = java.text.DateFormat.getDateInstance(r1, r2)
                java.lang.String r2 = r2.format(r3)
                return r2
            L31:
                android.content.res.Resources r2 = r2.getResources()
                com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
                java.util.Locale r0 = java.util.Locale.getDefault()
                java.text.DateFormat r0 = java.text.DateFormat.getDateInstance(r1, r0)
                java.lang.String r3 = r0.format(r3)
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                r0 = 2132019222(0x7f140816, float:1.9676773E38)
                java.lang.String r2 = r2.getString(r0, r3)
                return r2
            L4f:
                r2 = 0
                return r2
        }

        public static java.lang.String f(java.util.Date r2) {
                if (r2 == 0) goto L29
                ai.t r0 = p223ka.d.f62654b
                java.lang.Object r0 = r0.getValue()
                java.lang.String r1 = "getValue(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.time.format.DateTimeFormatter r0 = (java.time.format.DateTimeFormatter) r0
                java.time.Instant r2 = r2.toInstant()
                java.time.ZoneId r1 = java.time.ZoneId.systemDefault()
                java.time.ZonedDateTime r2 = r2.atZone(r1)
                java.time.LocalDate r2 = r2.toLocalDate()
                java.lang.String r2 = r0.format(r2)
                java.lang.String r0 = "format(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
            L29:
                r2 = 0
                return r2
        }

        public static java.lang.String g(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                java.lang.String r0 = "mediaEntity"
                kotlin.jvm.internal.l.g(r3, r0)
                boolean r2 = com.apple.android.music.utils.f1.j(r2)
                r0 = 0
                if (r2 == 0) goto L3b
                java.lang.String r2 = "centeredFullscreenBackground"
                com.apple.android.music.mediaapi.models.internals.Artwork r2 = b(r3, r2)
                if (r2 == 0) goto L19
                java.lang.String r2 = r2.getUrl()
                goto L1a
            L19:
                r2 = r0
            L1a:
                j7.a r1 = p199j7.a.EDITORIAL_OVERRIDE
                java.lang.String r2 = p179i7.e.j(r2, r1)
                if (r2 != 0) goto L38
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
                if (r2 == 0) goto L32
                com.apple.android.music.mediaapi.models.internals.Artwork r2 = r2.getHero()
                if (r2 == 0) goto L32
                java.lang.String r0 = r2.getUrl()
            L32:
                j7.a r2 = p199j7.a.f60236vc
                java.lang.String r2 = p179i7.e.j(r0, r2)
            L38:
                ai.t r3 = p223ka.d.f62653a
                return r2
            L3b:
                java.lang.String r2 = "vipSquare"
                com.apple.android.music.mediaapi.models.internals.Artwork r2 = b(r3, r2)
                if (r2 == 0) goto L48
                java.lang.String r2 = r2.getUrl()
                goto L49
            L48:
                r2 = r0
            L49:
                if (r2 != 0) goto L5c
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
                if (r2 == 0) goto L5b
                com.apple.android.music.mediaapi.models.internals.Artwork r2 = r2.getHero()
                if (r2 == 0) goto L5b
                java.lang.String r0 = r2.getUrl()
            L5b:
                r2 = r0
            L5c:
                j7.a r3 = p199j7.a.SPECIFIC_RECTANGLE
                java.lang.String r2 = p179i7.e.j(r2, r3)
                ai.t r3 = p223ka.d.f62653a
                return r2
        }

        public static java.lang.String h(android.content.Context r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                java.lang.String r0 = "mediaEntity"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r1 = com.apple.android.music.utils.f1.j(r1)
                r0 = 0
                if (r1 == 0) goto L30
                java.lang.String r1 = "centeredFullscreenBackground"
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = b(r2, r1)
                if (r1 == 0) goto L19
                java.lang.String r1 = r1.getBgColor()
                goto L1a
            L19:
                r1 = r0
            L1a:
                if (r1 != 0) goto L2d
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
                if (r1 == 0) goto L2c
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getHero()
                if (r1 == 0) goto L2c
                java.lang.String r0 = r1.getBgColor()
            L2c:
                r1 = r0
            L2d:
                ai.t r2 = p223ka.d.f62653a
                return r1
            L30:
                java.lang.String r1 = "vipSquare"
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = b(r2, r1)
                if (r1 == 0) goto L3d
                java.lang.String r1 = r1.getBgColor()
                goto L3e
            L3d:
                r1 = r0
            L3e:
                if (r1 != 0) goto L51
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
                if (r1 == 0) goto L50
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getHero()
                if (r1 == 0) goto L50
                java.lang.String r0 = r1.getBgColor()
            L50:
                r1 = r0
            L51:
                ai.t r2 = p223ka.d.f62653a
                return r1
        }

        public static java.lang.String i(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                java.lang.String r0 = "ctx"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Album
                if (r0 == 0) goto L2f
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto L1a
                java.lang.Integer r3 = r3.getTrackCount()
                if (r3 == 0) goto L1a
                int r3 = r3.intValue()
                goto L1b
            L1a:
                r3 = 0
            L1b:
                android.content.res.Resources r2 = r2.getResources()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                r1 = 2131886128(0x7f120030, float:1.9406826E38)
                java.lang.String r2 = r2.getQuantityString(r1, r3, r0)
                return r2
            L2f:
                r2 = 0
                return r2
        }

        public static android.text.SpannableString j(android.content.Context r4, java.lang.String r5) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r4, r0)
                r0 = 2131231985(0x7f0804f1, float:1.8080066E38)
                android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)
                if (r4 == 0) goto L1a
                int r0 = r4.getIntrinsicWidth()
                int r1 = r4.getIntrinsicHeight()
                r2 = 0
                r4.setBounds(r2, r2, r0, r1)
            L1a:
                if (r5 != 0) goto L24
                android.text.SpannableString r4 = new android.text.SpannableString
                java.lang.String r5 = " "
                r4.<init>(r5)
                return r4
            L24:
                if (r4 == 0) goto L44
                int r0 = r5.length()
                int r1 = r0 + 2
                android.text.SpannableString r2 = new android.text.SpannableString
                java.lang.String r3 = "  "
                java.lang.String r5 = r5.concat(r3)
                r2.<init>(r5)
                android.text.style.ImageSpan r5 = new android.text.style.ImageSpan
                r3 = 1
                r5.<init>(r4, r3)
                int r0 = r0 + r3
                r4 = 18
                r2.setSpan(r5, r0, r1, r4)
                return r2
            L44:
                android.text.SpannableString r4 = new android.text.SpannableString
                r4.<init>(r5)
                return r4
        }

        public static java.lang.String k(com.apple.android.music.mediaapi.models.MediaEntity r3) {
                java.lang.String r0 = "entity"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.mediaapi.models.internals.Attributes r0 = r3.getAttributes()
                if (r0 == 0) goto L11
                java.lang.String r0 = r0.getAlbumName()
                if (r0 != 0) goto L13
            L11:
                java.lang.String r0 = ""
            L13:
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto L46
                java.util.Date r3 = r3.getReleaseDate()
                if (r3 == 0) goto L46
                ai.t r1 = p223ka.d.f62653a
                java.lang.Object r1 = r1.getValue()
                java.lang.String r2 = "getValue(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.time.format.DateTimeFormatter r1 = (java.time.format.DateTimeFormatter) r1
                java.time.Instant r3 = r3.toInstant()
                java.time.ZoneId r2 = java.time.ZoneId.systemDefault()
                java.time.ZonedDateTime r3 = r3.atZone(r2)
                java.time.LocalDate r3 = r3.toLocalDate()
                java.lang.String r3 = r1.format(r3)
                java.lang.String r1 = "format(...)"
                kotlin.jvm.internal.l.f(r3, r1)
                goto L47
            L46:
                r3 = 0
            L47:
                int r1 = r0.length()
                if (r1 != 0) goto L4e
                return r3
            L4e:
                if (r3 != 0) goto L51
                return r0
            L51:
                java.lang.String r1 = " • "
                java.lang.String r3 = J3.C1334e.a(r0, r1, r3)
                return r3
        }
    }

    static {
            Sa.l r0 = new Sa.l
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            p223ka.d.f62653a = r0
            Sa.m r0 = new Sa.m
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            p223ka.d.f62654b = r0
            return
    }
}
