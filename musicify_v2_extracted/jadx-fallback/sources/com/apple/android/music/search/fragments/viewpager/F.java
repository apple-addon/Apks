package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f48879a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static android.text.Spanned a(android.content.Context r3, java.lang.String r4) {
                if (r4 == 0) goto L6f
                boolean r0 = Gj.A.Q(r4)
                if (r0 == 0) goto L9
                goto L6f
            L9:
                r0 = 2132019428(0x7f1408e4, float:1.967719E38)
                java.lang.String r0 = r3.getString(r0)
                java.lang.String r1 = "getString(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                android.content.res.Resources r3 = r3.getResources()
                r1 = 2131099919(0x7f06010f, float:1.7812205E38)
                int r3 = r3.getColor(r1)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                r1 = 1
                java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
                java.lang.String r1 = "%X"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r1 = 2
                java.lang.String r3 = r3.substring(r1)
                java.lang.String r1 = "substring(...)"
                kotlin.jvm.internal.l.f(r3, r1)
                java.lang.String r1 = "<font color=\"#"
                java.lang.String r2 = "\">"
                java.lang.String r3 = F9.j.c(r1, r3, r2)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r0)
                java.lang.String r0 = " \""
                r1.append(r0)
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                java.lang.String r0 = "<mark>"
                java.lang.String r3 = Gj.w.B(r4, r0, r3)
                java.lang.String r4 = "</mark>"
                java.lang.String r0 = "</font>"
                java.lang.String r3 = Gj.w.B(r3, r4, r0)
                com.apple.android.music.utils.i r4 = com.apple.android.music.utils.C4153i.f51285a
                r4 = 0
                android.text.Spanned r3 = android.text.Html.fromHtml(r3, r4)
                return r3
            L6f:
                r3 = 0
                return r3
        }

        public static java.lang.String b(com.apple.android.music.mediaapi.models.MediaEntity r2) {
                r0 = 0
                if (r2 == 0) goto L8
                java.lang.String r1 = r2.getShortName()
                goto L9
            L8:
                r1 = r0
            L9:
                if (r1 == 0) goto L19
                int r1 = r1.length()
                if (r1 != 0) goto L12
                goto L19
            L12:
                if (r2 == 0) goto L50
                java.lang.String r2 = r2.getShortName()
                return r2
            L19:
                if (r2 == 0) goto L2c
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
                if (r1 == 0) goto L2c
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r1 = r1.getEditorialNotes()
                if (r1 == 0) goto L2c
                java.lang.String r1 = r1.getName()
                goto L2d
            L2c:
                r1 = r0
            L2d:
                if (r1 == 0) goto L49
                boolean r1 = Gj.A.Q(r1)
                if (r1 == 0) goto L36
                goto L49
            L36:
                if (r2 == 0) goto L50
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
                if (r2 == 0) goto L50
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
                if (r2 == 0) goto L50
                java.lang.String r2 = r2.getName()
                return r2
            L49:
                if (r2 == 0) goto L50
                java.lang.String r2 = r2.getTitle()
                return r2
            L50:
                return r0
        }

        public static java.lang.String c(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                if (r3 == 0) goto Ld
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto Ld
                java.lang.String r3 = r3.getArtistName()
                goto Le
            Ld:
                r3 = 0
            Le:
                r0 = 2132017547(0x7f14018b, float:1.9673375E38)
                if (r3 == 0) goto L2d
                int r1 = r3.length()
                if (r1 != 0) goto L1a
                goto L2d
            L1a:
                java.lang.String r0 = r2.getString(r0)
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r2 = r2.getString(r0, r3)
                kotlin.jvm.internal.l.d(r2)
                return r2
            L2d:
                java.lang.String r2 = r2.getString(r0)
                kotlin.jvm.internal.l.d(r2)
                return r2
        }

        public static java.lang.String d(android.content.Context r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
                r0 = 0
                if (r5 == 0) goto Le
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
                if (r1 == 0) goto Le
                java.lang.String r1 = r1.getKind()
                goto Lf
            Le:
                r1 = r0
            Lf:
                java.lang.String r2 = "Show"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                java.lang.String r2 = "getString(...)"
                if (r1 == 0) goto L24
                r5 = 2132020038(0x7f140b46, float:1.9678428E38)
                java.lang.String r4 = r4.getString(r5)
                kotlin.jvm.internal.l.f(r4, r2)
                return r4
            L24:
                if (r5 == 0) goto L31
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
                if (r1 == 0) goto L31
                java.lang.String r1 = r1.getKind()
                goto L32
            L31:
                r1 = r0
            L32:
                java.lang.String r3 = "Genre"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 == 0) goto L45
                r5 = 2132020031(0x7f140b3f, float:1.9678414E38)
                java.lang.String r4 = r4.getString(r5)
                kotlin.jvm.internal.l.f(r4, r2)
                return r4
            L45:
                if (r5 == 0) goto L51
                com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
                if (r5 == 0) goto L51
                java.lang.String r0 = r5.getKind()
            L51:
                java.lang.String r5 = "Curator"
                boolean r5 = kotlin.jvm.internal.l.c(r0, r5)
                r0 = 2132020033(0x7f140b41, float:1.9678418E38)
                if (r5 == 0) goto L64
                java.lang.String r4 = r4.getString(r0)
                kotlin.jvm.internal.l.f(r4, r2)
                return r4
            L64:
                java.lang.String r4 = r4.getString(r0)
                kotlin.jvm.internal.l.f(r4, r2)
                return r4
        }

        public static java.lang.String e(android.content.Context r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
                r0 = 0
                if (r4 == 0) goto Le
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
                if (r1 == 0) goto Le
                java.lang.String r1 = r1.getArtistName()
                goto Lf
            Le:
                r1 = r0
            Lf:
                r2 = 2132020041(0x7f140b49, float:1.9678434E38)
                if (r1 == 0) goto L3a
                boolean r1 = Gj.A.Q(r1)
                if (r1 == 0) goto L1b
                goto L3a
            L1b:
                java.lang.String r1 = r3.getString(r2)
                if (r4 == 0) goto L2b
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
                if (r4 == 0) goto L2b
                java.lang.String r0 = r4.getArtistName()
            L2b:
                java.lang.Object[] r4 = new java.lang.Object[]{r1, r0}
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r3 = r3.getString(r0, r4)
                kotlin.jvm.internal.l.d(r3)
                return r3
            L3a:
                java.lang.String r3 = r3.getString(r2)
                kotlin.jvm.internal.l.d(r3)
                return r3
        }

        public static java.lang.String f(android.content.Context r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
                if (r4 == 0) goto Ld
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
                if (r4 == 0) goto Ld
                java.util.Date r4 = r4.getReleaseDate()
                goto Le
            Ld:
                r4 = 0
            Le:
                r0 = 2132018947(0x7f140703, float:1.9676215E38)
                if (r4 == 0) goto L3b
                java.util.Calendar r1 = java.util.Calendar.getInstance()
                java.lang.String r2 = "getInstance(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r1.setTime(r4)
                java.lang.String r4 = r3.getString(r0)
                r0 = 1
                int r0 = r1.get(r0)
                java.lang.String r0 = java.lang.String.valueOf(r0)
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r3 = r3.getString(r0, r4)
                kotlin.jvm.internal.l.d(r3)
                return r3
            L3b:
                java.lang.String r3 = r3.getString(r0)
                kotlin.jvm.internal.l.d(r3)
                return r3
        }

        public static java.lang.String g(android.content.Context r6, com.apple.android.music.mediaapi.models.MediaEntity r7) {
                r0 = 0
                if (r7 == 0) goto Le
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto Le
                java.lang.String r1 = r1.getPlaylistType()
                goto Lf
            Le:
                r1 = r0
            Lf:
                java.lang.String r2 = "user-shared"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                r2 = 2132019250(0x7f140832, float:1.967683E38)
                r3 = 2132019182(0x7f1407ee, float:1.9676692E38)
                if (r1 == 0) goto Lbf
                if (r7 == 0) goto L2a
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L2a
                java.lang.String r1 = r1.getCuratorSocialHandle()
                goto L2b
            L2a:
                r1 = r0
            L2b:
                if (r1 == 0) goto L8d
                int r1 = r1.length()
                if (r1 != 0) goto L34
                goto L8d
            L34:
                if (r7 == 0) goto L41
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L41
                java.lang.String r1 = r1.getCuratorName()
                goto L42
            L41:
                r1 = r0
            L42:
                if (r1 == 0) goto L8d
                int r1 = r1.length()
                if (r1 != 0) goto L4b
                goto L8d
            L4b:
                java.lang.String r1 = r6.getString(r3)
                java.lang.String r3 = "getString(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                if (r7 == 0) goto L61
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r7.getAttributes()
                if (r4 == 0) goto L61
                java.lang.String r4 = r4.getCuratorSocialHandle()
                goto L62
            L61:
                r4 = r0
            L62:
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                r5 = 2132019864(0x7f140a98, float:1.9678075E38)
                java.lang.String r4 = r6.getString(r5, r4)
                kotlin.jvm.internal.l.f(r4, r3)
                if (r7 == 0) goto L7c
                com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
                if (r7 == 0) goto L7c
                java.lang.String r0 = r7.getCuratorName()
            L7c:
                java.lang.String r7 = "("
                java.lang.String r3 = ")"
                java.lang.String r7 = I3.C1283d.d(r4, r7, r0, r3)
                java.lang.Object[] r7 = new java.lang.Object[]{r1, r7}
                java.lang.String r6 = r6.getString(r2, r7)
                return r6
            L8d:
                if (r7 == 0) goto L9a
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
                if (r6 == 0) goto L9a
                java.lang.String r6 = r6.getCuratorSocialHandle()
                goto L9b
            L9a:
                r6 = r0
            L9b:
                if (r6 == 0) goto Lb1
                int r6 = r6.length()
                if (r6 != 0) goto La4
                goto Lb1
            La4:
                if (r7 == 0) goto Lbe
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
                if (r6 == 0) goto Lbe
                java.lang.String r6 = r6.getCuratorSocialHandle()
                return r6
            Lb1:
                if (r7 == 0) goto Lbe
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
                if (r6 == 0) goto Lbe
                java.lang.String r6 = r6.getCuratorName()
                return r6
            Lbe:
                return r0
            Lbf:
                if (r7 == 0) goto Lcc
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto Lcc
                java.lang.String r1 = r1.getCuratorName()
                goto Lcd
            Lcc:
                r1 = r0
            Lcd:
                if (r1 == 0) goto Lf2
                boolean r1 = Gj.A.Q(r1)
                if (r1 == 0) goto Ld6
                goto Lf2
            Ld6:
                java.lang.String r1 = r6.getString(r3)
                if (r7 == 0) goto Le6
                com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
                if (r7 == 0) goto Le6
                java.lang.String r0 = r7.getCuratorName()
            Le6:
                java.lang.Object[] r7 = new java.lang.Object[]{r1, r0}
                java.lang.String r6 = r6.getString(r2, r7)
                kotlin.jvm.internal.l.d(r6)
                return r6
            Lf2:
                java.lang.String r6 = r6.getString(r3)
                kotlin.jvm.internal.l.d(r6)
                return r6
        }

        public static java.lang.String h(android.content.Context r5, com.apple.android.music.mediaapi.models.MediaEntity r6) {
                if (r6 == 0) goto Ld
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
                if (r6 == 0) goto Ld
                java.lang.String r6 = r6.getEpisodeCount()
                goto Le
            Ld:
                r6 = 0
            Le:
                java.lang.String r0 = "getString(...)"
                r1 = 2132020042(0x7f140b4a, float:1.9678436E38)
                if (r6 == 0) goto L46
                int r2 = r6.length()
                if (r2 != 0) goto L1c
                goto L46
            L1c:
                int r6 = java.lang.Integer.parseInt(r6)
                java.lang.String r1 = r5.getString(r1)
                android.content.res.Resources r2 = r5.getResources()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                r4 = 2131886124(0x7f12002c, float:1.9406818E38)
                java.lang.String r6 = r2.getQuantityString(r4, r6, r3)
                java.lang.Object[] r6 = new java.lang.Object[]{r1, r6}
                r1 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r5 = r5.getString(r1, r6)
                kotlin.jvm.internal.l.f(r5, r0)
                return r5
            L46:
                java.lang.String r5 = r5.getString(r1)
                kotlin.jvm.internal.l.f(r5, r0)
                return r5
        }

        public static java.lang.String i(android.content.Context r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
                r0 = 0
                if (r4 == 0) goto Le
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
                if (r1 == 0) goto Le
                java.lang.String r1 = r1.getHandle()
                goto Lf
            Le:
                r1 = r0
            Lf:
                r2 = 2132020036(0x7f140b44, float:1.9678424E38)
                if (r1 == 0) goto L39
                int r1 = r1.length()
                if (r1 != 0) goto L1b
                goto L39
            L1b:
                java.lang.String r1 = r3.getString(r2)
                java.lang.String r2 = "getString(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                if (r4 == 0) goto L2a
                java.lang.String r0 = r4.getSubtitle()
            L2a:
                java.lang.Object[] r4 = new java.lang.Object[]{r1, r0}
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r3 = r3.getString(r0, r4)
                kotlin.jvm.internal.l.d(r3)
                return r3
            L39:
                java.lang.String r3 = r3.getString(r2)
                kotlin.jvm.internal.l.d(r3)
                return r3
        }

        public static java.lang.String j(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                if (r3 == 0) goto Ld
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto Ld
                java.lang.String r3 = r3.getArtistName()
                goto Le
            Ld:
                r3 = 0
            Le:
                r0 = 2132019891(0x7f140ab3, float:1.967813E38)
                if (r3 == 0) goto L2d
                int r1 = r3.length()
                if (r1 != 0) goto L1a
                goto L2d
            L1a:
                java.lang.String r0 = r2.getString(r0)
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r2 = r2.getString(r0, r3)
                kotlin.jvm.internal.l.d(r2)
                return r2
            L2d:
                java.lang.String r2 = r2.getString(r0)
                kotlin.jvm.internal.l.d(r2)
                return r2
        }

        public static java.lang.String k(android.content.Context r6, com.apple.android.music.mediaapi.models.MediaEntity r7) {
                r0 = 0
                if (r7 == 0) goto Le
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto Le
                java.lang.String r1 = r1.getStreamingRadioSubType()
                goto Lf
            Le:
                r1 = r0
            Lf:
                java.lang.String r2 = "Episode"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L2c
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L29
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r1 = r1.getEditorialNotes()
                if (r1 == 0) goto L29
                java.lang.String r1 = r1.getStandard()
                goto Lad
            L29:
                r1 = r0
                goto Lad
            L2c:
                if (r7 == 0) goto L39
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L39
                java.lang.String r1 = r1.getArtistName()
                goto L3a
            L39:
                r1 = r0
            L3a:
                if (r1 == 0) goto L7d
                boolean r1 = Gj.A.Q(r1)
                if (r1 == 0) goto L43
                goto L7d
            L43:
                if (r7 == 0) goto L50
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L50
                java.lang.String r1 = r1.getStationProviderName()
                goto L51
            L50:
                r1 = r0
            L51:
                if (r1 == 0) goto L7d
                boolean r1 = Gj.A.Q(r1)
                if (r1 == 0) goto L5a
                goto L7d
            L5a:
                if (r7 == 0) goto L67
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L67
                java.lang.String r1 = r1.getArtistName()
                goto L68
            L67:
                r1 = r0
            L68:
                if (r7 == 0) goto L75
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r7.getAttributes()
                if (r3 == 0) goto L75
                java.lang.String r3 = r3.getStationProviderName()
                goto L76
            L75:
                r3 = r0
            L76:
                java.lang.String r4 = "/"
                java.lang.String r1 = J3.C1334e.a(r1, r4, r3)
                goto Lad
            L7d:
                if (r7 == 0) goto L8a
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L8a
                java.lang.String r1 = r1.getStationProviderName()
                goto L8b
            L8a:
                r1 = r0
            L8b:
                if (r1 == 0) goto La1
                boolean r1 = Gj.A.Q(r1)
                if (r1 == 0) goto L94
                goto La1
            L94:
                if (r7 == 0) goto L29
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L29
                java.lang.String r1 = r1.getStationProviderName()
                goto Lad
            La1:
                if (r7 == 0) goto L29
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
                if (r1 == 0) goto L29
                java.lang.String r1 = r1.getArtistName()
            Lad:
                r3 = 2132019920(0x7f140ad0, float:1.9678189E38)
                r4 = 2132020037(0x7f140b45, float:1.9678426E38)
                if (r1 == 0) goto Lf1
                boolean r5 = Gj.A.Q(r1)
                if (r5 == 0) goto Lbc
                goto Lf1
            Lbc:
                if (r7 == 0) goto Lc8
                com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
                if (r7 == 0) goto Lc8
                java.lang.String r0 = r7.getStreamingRadioSubType()
            Lc8:
                boolean r7 = kotlin.jvm.internal.l.c(r0, r2)
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                if (r7 == 0) goto Le1
                java.lang.String r7 = r6.getString(r4)
                java.lang.Object[] r7 = new java.lang.Object[]{r7, r1}
                java.lang.String r6 = r6.getString(r0, r7)
                kotlin.jvm.internal.l.d(r6)
                return r6
            Le1:
                java.lang.String r7 = r6.getString(r3)
                java.lang.Object[] r7 = new java.lang.Object[]{r7, r1}
                java.lang.String r6 = r6.getString(r0, r7)
                kotlin.jvm.internal.l.d(r6)
                return r6
            Lf1:
                if (r7 == 0) goto Lfd
                com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
                if (r7 == 0) goto Lfd
                java.lang.String r0 = r7.getStreamingRadioSubType()
            Lfd:
                boolean r7 = kotlin.jvm.internal.l.c(r0, r2)
                if (r7 == 0) goto L10b
                java.lang.String r6 = r6.getString(r4)
                kotlin.jvm.internal.l.d(r6)
                return r6
            L10b:
                java.lang.String r6 = r6.getString(r3)
                kotlin.jvm.internal.l.d(r6)
                return r6
        }

        public static java.lang.String l(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                if (r3 == 0) goto Ld
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto Ld
                java.lang.String r3 = r3.getArtistName()
                goto Le
            Ld:
                r3 = 0
            Le:
                r0 = 2132020173(0x7f140bcd, float:1.9678702E38)
                if (r3 == 0) goto L2d
                int r1 = r3.length()
                if (r1 != 0) goto L1a
                goto L2d
            L1a:
                java.lang.String r0 = r2.getString(r0)
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r2 = r2.getString(r0, r3)
                kotlin.jvm.internal.l.d(r2)
                return r2
            L2d:
                java.lang.String r2 = r2.getString(r0)
                kotlin.jvm.internal.l.d(r2)
                return r2
        }

        public static java.lang.String m(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                if (r3 == 0) goto Ld
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto Ld
                java.lang.String r3 = r3.getArtistName()
                goto Le
            Ld:
                r3 = 0
            Le:
                r0 = 2132020034(0x7f140b42, float:1.967842E38)
                if (r3 == 0) goto L2d
                int r1 = r3.length()
                if (r1 != 0) goto L1a
                goto L2d
            L1a:
                java.lang.String r0 = r2.getString(r0)
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
                r0 = 2132019250(0x7f140832, float:1.967683E38)
                java.lang.String r2 = r2.getString(r0, r3)
                kotlin.jvm.internal.l.d(r2)
                return r2
            L2d:
                java.lang.String r2 = r2.getString(r0)
                kotlin.jvm.internal.l.d(r2)
                return r2
        }

        public static void n(com.apple.android.music.mediaapi.models.MediaEntity r8, int r9) {
                r0 = 0
                if (r8 == 0) goto Le
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r8.getLibraryAttributes()
                if (r1 == 0) goto Le
                boolean r1 = r1.getInMyLibrary()
                goto Lf
            Le:
                r1 = r0
            Lf:
                if (r8 == 0) goto L1b
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r8.getLibraryAttributes()
                if (r2 == 0) goto L1b
                boolean r0 = r2.isDownloaded()
            L1b:
                r2 = 4
                r3 = 3
                r4 = 1
                r5 = 0
                if (r9 == r4) goto Ld7
                r7 = 2
                if (r9 == r7) goto Lbd
                if (r9 == r3) goto La3
                if (r9 == r2) goto L89
                r7 = 26
                if (r9 == r7) goto L6e
                r7 = 27
                if (r9 == r7) goto L53
                r7 = 30
                if (r9 == r7) goto L38
                r9 = 0
                goto Lf0
            L38:
                if (r8 == 0) goto L40
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
                if (r9 != 0) goto Lf0
            L40:
                com.apple.android.music.mediaapi.models.internals.MovieLibraryAttributes r9 = new com.apple.android.music.mediaapi.models.internals.MovieLibraryAttributes
                if (r8 == 0) goto L4e
                java.lang.Long r7 = r8.getPersistentId()
                if (r7 == 0) goto L4e
                long r5 = r7.longValue()
            L4e:
                r9.<init>(r5)
                goto Lf0
            L53:
                if (r8 == 0) goto L5b
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
                if (r9 != 0) goto Lf0
            L5b:
                com.apple.android.music.mediaapi.models.internals.TVEpisodeLibraryAttributes r9 = new com.apple.android.music.mediaapi.models.internals.TVEpisodeLibraryAttributes
                if (r8 == 0) goto L69
                java.lang.Long r7 = r8.getPersistentId()
                if (r7 == 0) goto L69
                long r5 = r7.longValue()
            L69:
                r9.<init>(r5)
                goto Lf0
            L6e:
                if (r8 == 0) goto L76
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
                if (r9 != 0) goto Lf0
            L76:
                com.apple.android.music.mediaapi.models.internals.TvSeasonLibraryAttributes r9 = new com.apple.android.music.mediaapi.models.internals.TvSeasonLibraryAttributes
                if (r8 == 0) goto L84
                java.lang.Long r7 = r8.getPersistentId()
                if (r7 == 0) goto L84
                long r5 = r7.longValue()
            L84:
                r9.<init>(r5)
                goto Lf0
            L89:
                if (r8 == 0) goto L91
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
                if (r9 != 0) goto Lf0
            L91:
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r9 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r8 == 0) goto L9f
                java.lang.Long r7 = r8.getPersistentId()
                if (r7 == 0) goto L9f
                long r5 = r7.longValue()
            L9f:
                r9.<init>(r5)
                goto Lf0
            La3:
                if (r8 == 0) goto Lab
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
                if (r9 != 0) goto Lf0
            Lab:
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r9 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r8 == 0) goto Lb9
                java.lang.Long r7 = r8.getPersistentId()
                if (r7 == 0) goto Lb9
                long r5 = r7.longValue()
            Lb9:
                r9.<init>(r5)
                goto Lf0
            Lbd:
                if (r8 == 0) goto Lc5
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
                if (r9 != 0) goto Lf0
            Lc5:
                com.apple.android.music.mediaapi.models.internals.MusicVideoLibraryAttributes r9 = new com.apple.android.music.mediaapi.models.internals.MusicVideoLibraryAttributes
                if (r8 == 0) goto Ld3
                java.lang.Long r7 = r8.getPersistentId()
                if (r7 == 0) goto Ld3
                long r5 = r7.longValue()
            Ld3:
                r9.<init>(r5)
                goto Lf0
            Ld7:
                if (r8 == 0) goto Ldf
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
                if (r9 != 0) goto Lf0
            Ldf:
                com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes r9 = new com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes
                if (r8 == 0) goto Led
                java.lang.Long r7 = r8.getPersistentId()
                if (r7 == 0) goto Led
                long r5 = r7.longValue()
            Led:
                r9.<init>(r5)
            Lf0:
                if (r1 == 0) goto L101
                if (r9 == 0) goto Lf7
                r9.setDownloaded(r0)
            Lf7:
                if (r9 == 0) goto L10b
                if (r0 != 0) goto Lfc
                goto Lfd
            Lfc:
                r2 = r3
            Lfd:
                r9.setActionButtonState(r2)
                goto L10b
            L101:
                if (r9 == 0) goto L106
                r9.setActionButtonState(r4)
            L106:
                if (r9 == 0) goto L10b
                r9.setInMyLibrary(r4)
            L10b:
                if (r8 == 0) goto L110
                r8.setLibraryAttributes(r9)
            L110:
                return
        }
    }
}
