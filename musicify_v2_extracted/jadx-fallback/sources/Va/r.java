package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f23654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23658f;

    public /* synthetic */ r(int r1, java.io.Serializable r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r0 = this;
            r0.f23653a = r1
            r0.f23654b = r2
            r0.f23655c = r3
            r0.f23656d = r4
            r0.f23657e = r5
            r0.f23658f = r6
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            java.lang.Object r1 = r0.f23658f
            java.lang.Object r2 = r0.f23657e
            java.lang.Object r3 = r0.f23656d
            java.lang.Object r4 = r0.f23655c
            java.io.Serializable r5 = r0.f23654b
            int r0 = r0.f23653a
            switch(r0) {
                case 0: goto L312;
                default: goto L11;
            }
        L11:
            r0 = r17
            com.airbnb.epoxy.X r0 = (com.airbnb.epoxy.X) r0
            java.lang.String r6 = "$this$accumulator"
            kotlin.jvm.internal.l.g(r0, r6)
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            r7 = 0
            if (r6 == 0) goto L28
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            boolean r6 = r6.r()
            goto L29
        L28:
            r6 = r7
        L29:
            r10 = r5
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            int r5 = r10.getContentType()
            r9 = r4
            ya.k r9 = (ya.k) r9
            r11 = r3
            com.apple.android.music.common.t0 r11 = (com.apple.android.music.common.C3492t0) r11
            r3 = 6
            r8 = 0
            if (r5 != r3) goto Lc6
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r3 = com.apple.android.music.utils.f1.j(r3)
            if (r3 != 0) goto Lc6
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
            if (r1 == 0) goto Lc2
            com.apple.android.music.R0 r1 = new com.apple.android.music.R0
            r1.<init>()
            java.lang.String r2 = r9.a(r10)
            r1.p(r2)
            java.lang.String r2 = r10.getArtworkBGColor()
            r1.t()
            r1.f38173L = r2
            int r2 = r10.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.t()
            r1.f38172H = r2
            java.lang.String r2 = r10.getImageUrl()
            r1.t()
            r1.l = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r1.t()
            r1.f38176T = r2
            float r2 = r10.getImageAspectRatio()
            r1.t()
            r1.f38179y = r2
            q8.W2 r2 = r9.f85149c
            com.apple.android.music.model.CollectionItemView r3 = r10.toCollectionItemView(r8)
            int r2 = r2.b(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.t()
            r1.f38174M = r2
            java.lang.String r2 = r10.getTitle()
            r1.t()
            r1.f38178x = r2
            boolean r2 = r10.isExplicit()
            r1.t()
            r1.f38175Q = r2
            ya.a r2 = new ya.a
            r2.<init>()
            r1.f37599h = r2
            ya.d r2 = new ya.d
            r2.<init>(r9, r11, r10)
            r1.t()
            r1.f38177k = r2
            r0.add(r1)
        Lc2:
            r16 = 1
            goto L30b
        Lc6:
            boolean r3 = C9.G.j(r10)
            java.util.Map r2 = (java.util.Map) r2
            r12 = r1
            java.lang.String r12 = (java.lang.String) r12
            if (r3 != 0) goto L227
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
            if (r1 == 0) goto Lc2
            Xa.b r1 = r9.f85147a
            java.util.List r1 = r1.b(r10, r2)
            boolean r2 = r10 instanceof com.apple.android.music.mediaapi.models.Album
            if (r2 == 0) goto Lf8
            boolean r2 = r9.f85154h
            if (r2 == 0) goto Lf8
            ai.t r2 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r10.getAttributes()
            if (r2 == 0) goto Lf2
            java.util.Date r2 = r2.getReleaseDate()
            goto Lf3
        Lf2:
            r2 = r8
        Lf3:
            java.lang.String r2 = ka.d.a.f(r2)
            goto L129
        Lf8:
            boolean r2 = r10 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r2 == 0) goto L10c
            r2 = r10
            com.apple.android.music.mediaapi.models.Concert r2 = (com.apple.android.music.mediaapi.models.Concert) r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getVenue()
            if (r2 == 0) goto L10a
            java.lang.String r2 = r2.getTitle()
            goto L129
        L10a:
            r2 = r8
            goto L129
        L10c:
            boolean r2 = r10 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r2 == 0) goto L125
            r2 = r10
            com.apple.android.music.mediaapi.models.RadioStation r2 = (com.apple.android.music.mediaapi.models.RadioStation) r2
            java.lang.String r2 = r2.getSubtitle()
            if (r2 != 0) goto L129
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            r2 = 2132019290(0x7f14085a, float:1.967691E38)
            java.lang.String r3 = "getString(...)"
            java.lang.String r2 = J3.r.e(r2, r3)
            goto L129
        L125:
            java.lang.String r2 = r10.getSubtitle()
        L129:
            boolean r3 = r10 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r3 == 0) goto L131
            r5 = r10
            com.apple.android.music.mediaapi.models.Concert r5 = (com.apple.android.music.mediaapi.models.Concert) r5
            goto L132
        L131:
            r5 = r8
        L132:
            if (r5 == 0) goto L139
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r5.getArtist()
            goto L13a
        L139:
            r6 = r8
        L13a:
            if (r5 == 0) goto L141
            java.time.LocalDateTime r13 = r5.getStartLocalDateTime()
            goto L142
        L141:
            r13 = r8
        L142:
            if (r13 == 0) goto L157
            java.time.Month r14 = r13.getMonth()
            if (r14 == 0) goto L157
            java.time.format.TextStyle r15 = java.time.format.TextStyle.SHORT_STANDALONE
            r16 = 1
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.lang.String r4 = r14.getDisplayName(r15, r4)
            goto L15a
        L157:
            r16 = 1
            r4 = r8
        L15a:
            if (r13 == 0) goto L169
            int r13 = r13.getDayOfMonth()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.String r13 = r13.toString()
            goto L16a
        L169:
            r13 = r8
        L16a:
            com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r5 = com.apple.android.music.collection.mediaapi.controller.b.c.b(r14, r5, r7)
            if (r3 == 0) goto L17f
            if (r6 == 0) goto L17d
            java.lang.String r14 = r6.getImageUrl()
            goto L183
        L17d:
            r14 = r8
            goto L183
        L17f:
            java.lang.String r14 = r10.getImageUrl()
        L183:
            if (r3 == 0) goto L18e
            if (r6 == 0) goto L18c
            java.lang.String r3 = r6.getTitle()
            goto L192
        L18c:
            r3 = r8
            goto L192
        L18e:
            java.lang.String r3 = r10.getTitle()
        L192:
            com.apple.android.music.v1 r6 = new com.apple.android.music.v1
            r6.<init>()
            java.lang.String r15 = r9.a(r10)
            r6.p(r15)
            java.lang.String r15 = r10.getArtworkBGColor()
            r6.t()
            r6.f51508H = r15
            int r15 = r10.getContentType()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r6.t()
            r6.f51514V = r15
            r6.t()
            r6.f51525y = r14
            float r14 = r10.getImageAspectRatio()
            r6.t()
            r6.f51515W = r14
            q8.W2 r14 = r9.f85149c
            com.apple.android.music.model.CollectionItemView r8 = r10.toCollectionItemView(r8)
            int r8 = r14.b(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.t()
            r6.f51509L = r8
            com.apple.android.music.i0 r8 = com.apple.android.music.EnumC3607i0.a(r10)
            r6.t()
            r6.f51510M = r8
            r6.t()
            r6.f51511Q = r3
            boolean r3 = r10.isExplicit()
            r6.t()
            r6.f51517Y = r3
            boolean r3 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r6.t()
            r6.f51518Z = r3
            r6.t()
            r6.f51512T = r2
            r6.t()
            r6.f51513U = r5
            r6.t()
            r6.f51520b0 = r13
            r6.t()
            r6.f51519a0 = r4
            r6.t()
            r6.f51516X = r1
            ya.e r1 = new ya.e
            r1.<init>(r9, r11, r10, r12)
            r6.t()
            r6.f51523k = r1
            ya.f r1 = new ya.f
            r1.<init>(r9, r10)
            r6.t()
            r6.f51524x = r1
            r0.add(r6)
            goto L30b
        L227:
            r16 = 1
            if (r6 == 0) goto L309
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
            if (r1 == 0) goto L30b
            Xa.b r1 = r9.f85147a
            java.util.List r1 = r1.b(r10, r2)
            androidx.lifecycle.MutableLiveData r13 = new androidx.lifecycle.MutableLiveData
            r13.<init>()
            java.lang.String r2 = r10.getImageUrl()
            if (r2 == 0) goto L249
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r13.setValue(r2)
        L249:
            boolean r2 = r10 instanceof com.apple.android.music.mediaapi.models.Album
            if (r2 == 0) goto L264
            boolean r2 = r9.f85154h
            if (r2 == 0) goto L264
            ai.t r2 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r10.getAttributes()
            if (r2 == 0) goto L25e
            java.util.Date r2 = r2.getReleaseDate()
            goto L25f
        L25e:
            r2 = r8
        L25f:
            java.lang.String r2 = ka.d.a.f(r2)
            goto L268
        L264:
            java.lang.String r2 = r10.getSubtitle()
        L268:
            com.apple.android.music.w1 r3 = new com.apple.android.music.w1
            r3.<init>()
            java.lang.String r4 = r9.a(r10)
            r3.p(r4)
            java.lang.String r4 = r10.getArtworkBGColor()
            r3.t()
            r3.f51559M = r4
            int r4 = r10.getContentType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.t()
            r3.f51564W = r4
            r3.t()
            r3.f51571y = r13
            float r4 = r10.getImageAspectRatio()
            r3.t()
            r3.f51565X = r4
            q8.W2 r4 = r9.f85149c
            com.apple.android.music.model.CollectionItemView r5 = r10.toCollectionItemView(r8)
            int r4 = r4.b(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.t()
            r3.f51560Q = r4
            com.apple.android.music.i0 r4 = com.apple.android.music.EnumC3607i0.a(r10)
            r3.t()
            r3.f51561T = r4
            java.lang.String r4 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.a(r10)
            r3.t()
            r3.f51557H = r4
            java.lang.String r4 = r10.getUniversalCloudLibraryId()
            if (r4 == 0) goto L2c6
            r4 = r16
            goto L2c7
        L2c6:
            r4 = r7
        L2c7:
            r3.t()
            r3.f51558L = r4
            java.lang.String r4 = r10.getTitle()
            r3.t()
            r3.f51562U = r4
            boolean r4 = r10.isExplicit()
            r3.t()
            r3.f51567Z = r4
            boolean r4 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r3.t()
            r3.f51566Y = r4
            r3.t()
            r3.f51563V = r2
            r3.t()
            r3.f51568a0 = r1
            ya.i r8 = new ya.i
            r8.<init>(r9, r10, r11, r12, r13)
            r3.t()
            r3.f51569k = r8
            ya.j r1 = new ya.j
            r1.<init>(r9, r10)
            r3.t()
            r3.f51570x = r1
            r0.add(r3)
            goto L30b
        L309:
            r7 = r16
        L30b:
            r0 = r7 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L312:
            r6 = r2
            V0.v r6 = (V0.AbstractC2555v) r6
            V0.v r1 = (V0.AbstractC2555v) r1
            r7 = r17
            X0.c r7 = (X0.c) r7
            java.lang.String r0 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = r5
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r2 = r0.getFirst()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r5 = 1036831949(0x3dcccccd, float:0.1)
            float r2 = r2 * r5
            X0.a$b r5 = r7.E1()
            X0.b r5 = r5.f25374a
            r13 = 0
            r5.a(r2, r13)
            r10 = 0
            r11 = 14
            r12 = 62
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r7
            r7 = 0
            r8 = 0
            X0.e.M1(r5, r6, r7, r8, r10, r11, r12)     // Catch: java.lang.Throwable -> L3a7
            r7 = r5
            X0.a$b r5 = r7.E1()
            X0.b r5 = r5.f25374a
            float r2 = -r2
            r5.a(r2, r15)
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r2 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            float r2 = r2 * r0
            X0.a$b r0 = r7.E1()
            X0.b r0 = r0.f25374a
            r0.a(r2, r13)
            r12 = 0
            r13 = 14
            r14 = 62
            r9 = 0
            r10 = 0
            r8 = r1
            X0.e.M1(r7, r8, r9, r10, r12, r13, r14)     // Catch: java.lang.Throwable -> L39b
            X0.a$b r0 = r7.E1()
            X0.b r0 = r0.f25374a
            float r1 = -r2
            r0.a(r1, r15)
            r12 = 0
            r13 = 0
            r8 = r4
            V0.v r8 = (V0.AbstractC2555v) r8
            r9 = 0
            r10 = 0
            r14 = 126(0x7e, float:1.77E-43)
            X0.e.M1(r7, r8, r9, r10, r12, r13, r14)
            r13 = 14
            r8 = r3
            V0.v r8 = (V0.AbstractC2555v) r8
            r14 = 62
            X0.e.M1(r7, r8, r9, r10, r12, r13, r14)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L39b:
            r0 = move-exception
            X0.a$b r1 = r7.E1()
            X0.b r1 = r1.f25374a
            float r2 = -r2
            r1.a(r2, r15)
            throw r0
        L3a7:
            r0 = move-exception
            r7 = r5
            X0.a$b r1 = r7.E1()
            X0.b r1 = r1.f25374a
            float r2 = -r2
            r1.a(r2, r15)
            throw r0
    }
}
