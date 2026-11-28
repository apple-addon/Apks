package B3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Qd.a, Re.Q {
    public static final void c(Wi.v r12, p112f1.c r13, O.D0 r14, p112f1.b r15, O.C1759k0 r16, long r17) {
            r0 = r16
            r0.getClass()
            long r1 = r13.f57478c
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r4 = r13.f57478c
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r2 = (int) r4
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r4 = 0
            r5 = 1
            boolean r8 = r13.f57479d
            boolean r9 = r13.f57483h
            if (r9 != 0) goto L28
            if (r8 == 0) goto L28
            r10 = r5
            goto L29
        L28:
            r10 = r4
        L29:
            java.util.ArrayList r11 = r0.f14071b
            if (r10 == 0) goto L32
            r0.f14070a = r4
            r11.clear()
        L32:
            boolean r10 = d(r13)
            if (r10 != 0) goto Lb1
            if (r9 != 0) goto L3e
            if (r8 == 0) goto L3e
            goto Lb1
        L3e:
            int r1 = r11.size()
            r2 = 3
            if (r1 != r2) goto L4f
            int r1 = r0.f14070a
            int r8 = r1 + 1
            r0.f14070a = r8
            r11.set(r1, r13)
            goto L52
        L4f:
            r11.add(r13)
        L52:
            int r1 = r0.f14070a
            if (r1 != r2) goto L58
            r0.f14070a = r4
        L58:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            int r1 = r11.size()
            r2 = r4
        L66:
            if (r2 >= r1) goto L80
            java.lang.Object r8 = r11.get(r2)
            f1.c r8 = (p112f1.c) r8
            long r8 = r8.f57478c
            long r8 = r8 >> r3
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r0.add(r8)
            int r2 = r2 + 1
            goto L66
        L80:
            double r0 = p042bi.v.R(r0)
            float r1 = (float) r0
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r11.size()
            r0.<init>(r2)
            int r2 = r11.size()
        L92:
            if (r4 >= r2) goto Lac
            java.lang.Object r8 = r11.get(r4)
            f1.c r8 = (p112f1.c) r8
            long r8 = r8.f57478c
            long r8 = r8 & r6
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r0.add(r8)
            int r4 = r4 + 1
            goto L92
        Lac:
            double r8 = p042bi.v.R(r0)
            float r2 = (float) r8
        Lb1:
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r2
            long r0 = r0 << r3
            long r8 = r8 & r6
            long r0 = r0 | r8
            if (r14 != 0) goto Lc3
        Lc0:
            r2 = r17
            goto Lf8
        Lc3:
            int r2 = r15.f57475a
            if (r2 != r5) goto Lce
            long r0 = r0 >> r3
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            goto Ld7
        Lce:
            r4 = 2
            if (r2 != r4) goto Lc0
            long r0 = r0 & r6
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
        Ld7:
            O.D0 r1 = O.D0.Horizontal
            r2 = 0
            if (r14 != r1) goto Leb
            int r14 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r14
            int r14 = java.lang.Float.floatToRawIntBits(r2)
            long r4 = (long) r14
            long r0 = r0 << r3
        Le7:
            long r2 = r4 & r6
            long r0 = r0 | r2
            goto Lc0
        Leb:
            int r14 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r14
            int r14 = java.lang.Float.floatToRawIntBits(r0)
            long r4 = (long) r14
            long r0 = r1 << r3
            goto Le7
        Lf8:
            long r0 = U0.c.f(r0, r2)
            java.lang.Object r12 = r12.f25150c
            j1.b r12 = (p193j1.b) r12
            long r13 = r13.f57477b
            r12.a(r13, r0)
            return
    }

    public static final boolean d(p112f1.c r1) {
            boolean r0 = r1.f57483h
            if (r0 == 0) goto La
            boolean r1 = r1.f57479d
            if (r1 != 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static final void e(java.util.AbstractCollection r0, java.lang.Object r1) {
            if (r1 == 0) goto L5
            r0.add(r1)
        L5:
            return
    }

    public static void f(android.text.SpannableStringBuilder r6, java.lang.Object r7, int r8, int r9) {
            java.lang.Class r0 = r7.getClass()
            java.lang.Object[] r0 = r6.getSpans(r8, r9, r0)
            int r1 = r0.length
            r2 = 0
        La:
            r3 = 33
            if (r2 >= r1) goto L28
            r4 = r0[r2]
            int r5 = r6.getSpanStart(r4)
            if (r5 != r8) goto L25
            int r5 = r6.getSpanEnd(r4)
            if (r5 != r9) goto L25
            int r5 = r6.getSpanFlags(r4)
            if (r5 != r3) goto L25
            r6.removeSpan(r4)
        L25:
            int r2 = r2 + 1
            goto La
        L28:
            r6.setSpan(r7, r8, r9, r3)
            return
    }

    public static final java.lang.Object g(p522zh.m r2, p150gi.c r3) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            Di.s r3 = new Di.s
            r1 = 2
            r3.<init>(r0, r1)
            r2.b(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static final java.util.List h(java.util.ArrayList r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.size()
            if (r0 == 0) goto L1b
            r1 = 1
            if (r0 == r1) goto L12
            r2.trimToSize()
            return r2
        L12:
            java.lang.Object r2 = p042bi.v.b0(r2)
            java.util.List r2 = Bd.c.l(r2)
            return r2
        L1b:
            bi.x r2 = p042bi.x.f36258a
            return r2
    }

    public static com.apple.android.music.model.BaseContentItem i(com.apple.android.music.model.CollectionItemView r11) {
            com.apple.android.music.model.ArtistCollectionItem r0 = new com.apple.android.music.model.ArtistCollectionItem
            r0.<init>()
            int r1 = r11.getContentType()
            r2 = 1
            r3 = 2
            r4 = 0
            r5 = 0
            if (r1 == r2) goto Lc8
            int r1 = r11.getContentType()
            if (r1 == r3) goto Lc8
            int r1 = r11.getContentType()
            r2 = 42
            if (r1 == r2) goto Lc8
            int r1 = r11.getContentType()
            r2 = 14
            if (r1 == r2) goto Lc8
            int r1 = r11.getContentType()
            r2 = 30
            if (r1 != r2) goto L30
            goto Lc8
        L30:
            int r1 = r11.getContentType()
            r2 = 3
            if (r1 != r2) goto L47
            com.apple.android.music.model.AlbumCollectionItem r11 = (com.apple.android.music.model.AlbumCollectionItem) r11
            java.lang.String r1 = r11.getArtistId()
            java.lang.String r2 = r11.getArtistName()
            long r7 = r11.getArtistPersistentId()
            goto Ldd
        L47:
            int r1 = r11.getContentType()
            r2 = 4
            if (r1 != r2) goto Lc4
            com.apple.android.music.model.PlaylistCollectionItem r11 = (com.apple.android.music.model.PlaylistCollectionItem) r11
            java.lang.String r1 = r11.getArtistId()
            java.lang.String r2 = r11.getWorkArtistName()
            long r7 = r11.getArtistPersistentId()
            if (r1 != 0) goto La5
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 != 0) goto La5
            java.lang.String r1 = r11.getCuratorId()
            java.lang.String r2 = r11.getCuratorUrl()
            java.lang.String r3 = r11.getCuratorName()
            java.lang.String r9 = r11.getPlaylistCuratorType()
            if (r1 == 0) goto L8b
            java.lang.String r10 = com.apple.android.music.model.PlaylistCollectionItem.EXTERNAL
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L8b
            com.apple.android.music.model.Curator r11 = new com.apple.android.music.model.Curator
            r11.<init>()
            r11.setId(r1)
            r11.setUrl(r2)
            r11.setTitle(r3)
            return r11
        L8b:
            if (r1 == 0) goto La4
            java.lang.String r10 = com.apple.android.music.model.PlaylistCollectionItem.EDITORIAL
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto La4
            com.apple.android.music.model.Editor r11 = new com.apple.android.music.model.Editor
            r11.<init>()
            r11.setId(r1)
            r11.setUrl(r2)
            r11.setTitle(r3)
            return r11
        La4:
            r2 = r3
        La5:
            if (r1 != 0) goto Ldd
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 != 0) goto Ldd
            com.apple.android.music.model.SocialProfile r0 = new com.apple.android.music.model.SocialProfile
            r0.<init>()
            java.lang.String r1 = r11.getSocialProfileId()
            java.lang.String r11 = r11.getCuratorName()
            r0.setId(r1)
            r0.setTitle(r11)
            if (r1 != 0) goto Lc3
            if (r3 != 0) goto Lc3
            goto Le3
        Lc3:
            return r0
        Lc4:
            r1 = r4
            r2 = r1
            r7 = r5
            goto Ldd
        Lc8:
            com.apple.android.music.model.BasePlaybackItem r11 = (com.apple.android.music.model.BasePlaybackItem) r11
            int r1 = r11.getPlaybackEndpointType()
            if (r1 != r3) goto Ld1
            goto Le3
        Ld1:
            java.lang.String r1 = r11.getArtistId()
            long r7 = r11.getArtistPersistentId()
            java.lang.String r2 = r11.getArtistName()
        Ldd:
            if (r1 != 0) goto Le4
            int r11 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r11 != 0) goto Le4
        Le3:
            return r4
        Le4:
            r0.setId(r1)
            r0.setPersistentId(r7)
            r0.setArtistName(r2)
            return r0
    }

    public static final Ki.C1634g j(java.lang.annotation.Annotation[] r5, p087dj.c r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r5.length
            r1 = 0
        Lc:
            r2 = 0
            if (r1 >= r0) goto L2b
            r3 = r5[r1]
            vi.d r4 = p287ni.a.f(r3)
            java.lang.Class r4 = p287ni.a.h(r4)
            dj.b r4 = Ki.C1633f.a(r4)
            dj.c r4 = r4.a()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 == 0) goto L28
            goto L2c
        L28:
            int r1 = r1 + 1
            goto Lc
        L2b:
            r3 = r2
        L2c:
            if (r3 == 0) goto L34
            Ki.g r5 = new Ki.g
            r5.<init>(r3)
            return r5
        L34:
            return r2
    }

    public static final java.util.ArrayList k(java.lang.annotation.Annotation[] r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.length
            r0.<init>(r1)
            int r1 = r5.length
            r2 = 0
        Ld:
            if (r2 >= r1) goto L1c
            r3 = r5[r2]
            Ki.g r4 = new Ki.g
            r4.<init>(r3)
            r0.add(r4)
            int r2 = r2 + 1
            goto Ld
        L1c:
            return r0
    }

    public static final java.lang.String l(p506z0.InterfaceC6988n r1, int r2) {
            z0.T r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            r1.y(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r1.y(r0)
            android.content.Context r1 = (android.content.Context) r1
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r1 = r1.getString(r2)
            return r1
    }

    public static final boolean m(p506z0.InterfaceC6988n r1) {
            z0.T r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r1 = r1.y(r0)
            android.content.res.Configuration r1 = (android.content.res.Configuration) r1
            int r1 = r1.uiMode
            r1 = r1 & 48
            r0 = 32
            if (r1 != r0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public static final void n(java.lang.String r3) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No valid saved state was found for the key '"
            java.lang.String r2 = "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public static final long o(p112f1.c r5, O.D0 r6, p112f1.b r7) {
            if (r6 != 0) goto L5
            long r5 = r5.f57478c
            return r5
        L5:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r2 = 32
            r3 = 1
            int r7 = r7.f57475a
            if (r7 != r3) goto L1a
            long r3 = r5.f57478c
            long r3 = r3 >> r2
            int r5 = (int) r3
            float r5 = java.lang.Float.intBitsToFloat(r5)
            goto L25
        L1a:
            r3 = 2
            if (r7 != r3) goto L45
            long r3 = r5.f57478c
            long r3 = r3 & r0
            int r5 = (int) r3
            float r5 = java.lang.Float.intBitsToFloat(r5)
        L25:
            O.D0 r7 = O.D0.Horizontal
            r3 = 0
            if (r6 != r7) goto L38
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r5 = (long) r5
            int r7 = java.lang.Float.floatToRawIntBits(r3)
            long r3 = (long) r7
            long r5 = r5 << r2
        L35:
            long r0 = r0 & r3
            long r5 = r5 | r0
            return r5
        L38:
            int r6 = java.lang.Float.floatToRawIntBits(r3)
            long r6 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r3 = (long) r5
            long r5 = r6 << r2
            goto L35
        L45:
            long r5 = r5.f57478c
            return r5
    }

    public static final long p(p112f1.c r5, O.D0 r6, p112f1.b r7) {
            long r0 = r5.f57482g
            if (r6 != 0) goto L5
            return r0
        L5:
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            r4 = 1
            int r7 = r7.f57475a
            if (r7 != r4) goto L18
            long r0 = r0 >> r5
            int r7 = (int) r0
            float r7 = java.lang.Float.intBitsToFloat(r7)
            goto L21
        L18:
            r4 = 2
            if (r7 != r4) goto L44
            long r0 = r0 & r2
            int r7 = (int) r0
            float r7 = java.lang.Float.intBitsToFloat(r7)
        L21:
            O.D0 r0 = O.D0.Horizontal
            r1 = 0
            if (r6 != r0) goto L35
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            long r5 = r6 << r5
            long r0 = r0 & r2
            long r5 = r5 | r0
            return r5
        L35:
            int r6 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            long r0 = r0 << r5
            long r5 = r6 & r2
            long r5 = r5 | r0
            return r5
        L44:
            return r0
    }

    public static p087dj.f q(p087dj.f r6, java.lang.String r7, java.lang.String r8, int r9) {
            r0 = r9 & 4
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r9 = r9 & 8
            r3 = 0
            if (r9 == 0) goto Lf
            r8 = r3
        Lf:
            boolean r9 = r6.f56906b
            if (r9 == 0) goto L15
            goto Lf1
        L15:
            java.lang.String r9 = r6.g()
            boolean r4 = Gj.w.E(r9, r7, r1)
            if (r4 != 0) goto L21
            goto Lf1
        L21:
            int r4 = r9.length()
            int r5 = r7.length()
            if (r4 != r5) goto L2d
            goto Lf1
        L2d:
            int r4 = r7.length()
            char r4 = r9.charAt(r4)
            r5 = 97
            if (r5 > r4) goto L3f
            r5 = 123(0x7b, float:1.72E-43)
            if (r4 >= r5) goto L3f
            goto Lf1
        L3f:
            if (r8 == 0) goto L4e
            java.lang.String r6 = Gj.A.V(r9, r7)
            java.lang.String r6 = r8.concat(r6)
            dj.f r6 = p087dj.f.o(r6)
            return r6
        L4e:
            if (r0 != 0) goto L51
            return r6
        L51:
            java.lang.String r6 = Gj.A.V(r9, r7)
            int r7 = r6.length()
            if (r7 != 0) goto L5d
            goto Leb
        L5d:
            boolean r7 = Bj.a.j(r1, r6)
            if (r7 != 0) goto L65
            goto Leb
        L65:
            int r7 = r6.length()
            java.lang.String r8 = "substring(...)"
            if (r7 == r2) goto Lbe
            boolean r7 = Bj.a.j(r2, r6)
            if (r7 != 0) goto L74
            goto Lbe
        L74:
            ui.f r7 = Gj.A.J(r6)
            java.util.Iterator r7 = r7.iterator()
        L7c:
            r9 = r7
            ui.e r9 = (p425ui.e) r9
            boolean r9 = r9.f76981c
            if (r9 == 0) goto L98
            r9 = r7
            bi.D r9 = (p042bi.D) r9
            java.lang.Object r9 = r9.next()
            r0 = r9
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            boolean r0 = Bj.a.j(r0, r6)
            if (r0 != 0) goto L7c
            goto L99
        L98:
            r9 = r3
        L99:
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto Lb9
            int r7 = r9.intValue()
            int r7 = r7 - r2
            java.lang.String r9 = r6.substring(r1, r7)
            kotlin.jvm.internal.l.f(r9, r8)
            java.lang.String r9 = Bj.a.o(r9)
            java.lang.String r6 = r6.substring(r7)
            kotlin.jvm.internal.l.f(r6, r8)
            java.lang.String r6 = r9.concat(r6)
            goto Leb
        Lb9:
            java.lang.String r6 = Bj.a.o(r6)
            goto Leb
        Lbe:
            int r7 = r6.length()
            if (r7 != 0) goto Lc5
            goto Leb
        Lc5:
            char r7 = r6.charAt(r1)
            r9 = 65
            if (r9 > r7) goto Leb
            r9 = 91
            if (r7 >= r9) goto Leb
            char r7 = java.lang.Character.toLowerCase(r7)
            java.lang.String r6 = r6.substring(r2)
            kotlin.jvm.internal.l.f(r6, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
        Leb:
            boolean r7 = p087dj.f.p(r6)
            if (r7 != 0) goto Lf2
        Lf1:
            return r3
        Lf2:
            dj.f r6 = p087dj.f.o(r6)
            return r6
    }

    public static com.google.android.gms.internal.measurement.InterfaceC4671q r(com.google.android.gms.internal.measurement.InterfaceC4636l r2, com.google.android.gms.internal.measurement.C4684s r3, com.google.android.gms.internal.measurement.C4646m2 r4, java.util.ArrayList r5) {
            java.lang.String r3 = r3.f53873a
            boolean r0 = r2.q(r3)
            if (r0 == 0) goto L23
            com.google.android.gms.internal.measurement.q r2 = r2.n(r3)
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            if (r0 == 0) goto L17
            com.google.android.gms.internal.measurement.m r2 = (com.google.android.gms.internal.measurement.AbstractC4643m) r2
            com.google.android.gms.internal.measurement.q r2 = r2.a(r4, r5)
            return r2
        L17:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = " is not a function"
            java.lang.String r3 = A.c.d(r3, r4)
            r2.<init>(r3)
            throw r2
        L23:
            java.lang.String r0 = "hasOwnProperty"
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L4c
            r3 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r3, r0, r5)
            r3 = 0
            java.lang.Object r3 = r5.get(r3)
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r5 = r4.f53817b
            com.google.android.gms.internal.measurement.q r3 = r5.a(r4, r3)
            java.lang.String r3 = r3.e()
            boolean r2 = r2.q(r3)
            if (r2 == 0) goto L49
            com.google.android.gms.internal.measurement.h r2 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53845C
            return r2
        L49:
            com.google.android.gms.internal.measurement.h r2 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53846D
            return r2
        L4c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Object has no function "
            java.lang.String r3 = A.b.e(r4, r3)
            r2.<init>(r3)
            throw r2
    }

    public static java.lang.Object s(android.os.Bundle r3, java.lang.String r4, java.lang.Class r5, java.lang.Object r6) {
            java.lang.Object r3 = r3.get(r4)
            if (r3 != 0) goto L7
            return r6
        L7:
            java.lang.Class r6 = r3.getClass()
            boolean r6 = r5.isAssignableFrom(r6)
            if (r6 == 0) goto L12
            return r3
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.String r0 = "Invalid conditional user property field type. '"
            java.lang.String r1 = "' expected ["
            java.lang.String r2 = "] but was ["
            java.lang.StringBuilder r4 = A6.m.b(r0, r4, r1, r5, r2)
            java.lang.String r5 = "]"
            java.lang.String r3 = J3.B.a(r4, r3, r5)
            r6.<init>(r3)
            throw r6
    }

    public static void t(android.os.Bundle r4, java.lang.Object r5) {
            boolean r0 = r5 instanceof java.lang.Double
            java.lang.String r1 = "value"
            if (r0 == 0) goto L10
            java.lang.Double r5 = (java.lang.Double) r5
            double r2 = r5.doubleValue()
            r4.putDouble(r1, r2)
            return
        L10:
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto L1e
            java.lang.Long r5 = (java.lang.Long) r5
            long r2 = r5.longValue()
            r4.putLong(r1, r2)
            return
        L1e:
            java.lang.String r5 = r5.toString()
            r4.putString(r1, r5)
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.I()
            return r0
    }

    @Override // Qd.a
    public long b() {
            r2 = this;
            long r0 = java.lang.System.currentTimeMillis()
            return r0
    }
}
