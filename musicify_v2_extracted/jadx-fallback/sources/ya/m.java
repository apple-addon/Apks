package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.t f85157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f85159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.Map f85160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f85161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f85162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f85163g;

    public /* synthetic */ m(ya.t r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.common.C3492t0 r3, java.util.Map r4, java.lang.String r5, int r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.f85157a = r1
            r0.f85158b = r2
            r0.f85159c = r3
            r0.f85160d = r4
            r0.f85161e = r5
            r0.f85162f = r6
            r0.f85163g = r7
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            com.airbnb.epoxy.X r1 = (com.airbnb.epoxy.X) r1
            java.lang.String r2 = "$this$accumulator"
            kotlin.jvm.internal.l.g(r1, r2)
            ya.t r6 = r0.f85157a
            boolean r2 = r6.f85184k
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.f85158b
            java.lang.String r3 = "viewCtrl"
            com.apple.android.music.common.t0 r7 = r0.f85159c
            java.util.Map r8 = r0.f85160d
            java.lang.String r9 = r0.f85161e
            if (r2 != 0) goto L30
            kotlin.jvm.internal.l.g(r7, r3)
            Va.r r3 = new Va.r
            r4 = 1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = r3.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L31e
        L30:
            int r2 = r5.getContentType()
            q8.W2 r4 = r6.f85149c
            int r10 = r0.f85162f
            r11 = 9
            r13 = 0
            r14 = 1
            if (r2 != r11) goto L151
            Xa.b r0 = r6.f85147a
            java.util.List r0 = r0.b(r5, r8)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            java.lang.String r3 = r5.getImageUrl()
            if (r3 == 0) goto L56
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.setValue(r3)
        L56:
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r5, r13, r14, r13)
            com.apple.android.music.S0 r8 = new com.apple.android.music.S0
            r8.<init>()
            java.lang.String r11 = r6.a(r5)
            r8.p(r11)
            java.lang.String r11 = r5.getArtworkBGColor()
            r8.t()
            r8.f38192M = r11
            int r11 = r5.getContentType()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r8.t()
            r8.f38202b0 = r11
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.SQUARE
            r8.t()
            r8.f38194T = r11
            r8.t()
            r8.f38207y = r2
            com.apple.android.music.model.CollectionItemView r2 = r5.toCollectionItemView(r13)
            int r2 = r4.b(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f38193Q = r2
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.a(r5)
            r8.t()
            r8.f38190H = r2
            java.lang.String r2 = r5.getUniversalCloudLibraryId()
            if (r2 == 0) goto Laa
            r2 = r14
            goto Lab
        Laa:
            r2 = 0
        Lab:
            r8.t()
            r8.f38191L = r2
            java.lang.String r2 = r6.c(r3)
            r8.t()
            r8.f38195U = r2
            java.lang.String r2 = r6.c(r3)
            android.content.Context r4 = r6.f85183j
            if (r2 == 0) goto Ld9
            int r2 = r2.length()
            if (r2 != 0) goto Lc8
            goto Ld9
        Lc8:
            java.lang.String r2 = r6.f85153g
            java.lang.String r11 = "MORE_TO_HEAR"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r11)
            if (r2 == 0) goto Ld4
            r12 = 0
            goto Ldb
        Ld4:
            int r12 = p338q8.H7.N(r4, r3)
            goto Ldb
        Ld9:
            r12 = 8
        Ldb:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            r8.t()
            r8.f38196V = r2
            java.lang.String r2 = r5.getTitle()
            r8.t()
            r8.f38197W = r2
            boolean r2 = r5.isExplicit()
            r8.t()
            r8.f38203c0 = r2
            java.lang.String r2 = p338q8.H7.O(r3)
            r8.t()
            r8.f38198X = r2
            int r2 = p338q8.H7.L(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f38199Y = r2
            java.lang.String r2 = p338q8.W2.B(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r11 = 2132019921(0x7f140ad1, float:1.967819E38)
            java.lang.String r2 = r4.getString(r11, r2)
            r8.t()
            r8.f38200Z = r2
            int r2 = p338q8.H7.K(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f38201a0 = r2
            r8.t()
            r8.f38204d0 = r0
            r8.t()
            r8.f38206x = r10
            ya.n r0 = new ya.n
            r0.<init>(r7, r5, r9, r6)
            r8.t()
            r8.f38205k = r0
            ya.o r0 = new ya.o
            r0.<init>(r6, r5)
            r8.t()
            r8.l = r0
            r1.add(r8)
            r0 = r14
            goto L31e
        L151:
            int r2 = r5.getContentType()
            if (r2 != r14) goto L295
            com.apple.android.music.download.controller.a r2 = com.apple.android.music.download.controller.a.f43025a
            r2.getClass()
            int r2 = com.apple.android.music.download.controller.a.i(r5)
            boolean r3 = r6.l
            java.lang.String r4 = ""
            if (r3 == 0) goto L16d
            ai.t r3 = p223ka.d.f62653a
            java.lang.String r3 = ka.d.a.k(r5)
            goto L17c
        L16d:
            ai.t r3 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r5.getAttributes()
            if (r3 == 0) goto L17b
            java.lang.String r3 = r3.getArtistName()
            if (r3 != 0) goto L17c
        L17b:
            r3 = r4
        L17c:
            com.apple.android.music.T0 r8 = new com.apple.android.music.T0
            r8.<init>()
            java.lang.String r11 = r6.a(r5)
            r8.p(r11)
            java.lang.String r11 = r5.getTitle()
            r8.t()
            r8.f38223y = r11
            boolean r11 = r5.isExplicit()
            r8.t()
            r8.f38218Y = r11
            boolean r11 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r5)
            r8.t()
            r8.f38219Z = r11
            r8.t()
            r8.f38210L = r3
            java.lang.String r3 = r5.getImageUrl()
            r8.t()
            r8.l = r3
            java.lang.String r3 = r5.getArtworkBGColor()
            r8.t()
            r8.f38222x = r3
            int r3 = r5.getContentType()
            r8.t()
            r8.f38211M = r3
            java.lang.Long r3 = r5.getPersistentId()
            if (r3 == 0) goto L1d0
            long r16 = r3.longValue()
            r12 = r16
            goto L1d2
        L1d0:
            r12 = 0
        L1d2:
            r8.t()
            r8.f38214U = r12
            r8.t()
            r8.f38213T = r2
            float r2 = r5.getImageAspectRatio()
            r8.t()
            r8.f38212Q = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            r8.t()
            r8.f38209H = r2
            java.util.LinkedHashSet r2 = r6.f85186n
            java.lang.String r3 = r5.getId()
            boolean r2 = p042bi.v.T(r2, r3)
            if (r2 == 0) goto L1fc
        L1fa:
            r12 = r14
            goto L208
        L1fc:
            J9.a r2 = r6.f85185m
            if (r2 == 0) goto L207
            boolean r2 = r2.f(r5)
            if (r2 != r14) goto L207
            goto L1fa
        L207:
            r12 = 0
        L208:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            r8.t()
            r8.f38217X = r2
            boolean r0 = r0.f85163g
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r8.t()
            r8.f38216W = r0
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r5.getAttributes()
            if (r0 == 0) goto L275
            java.lang.Long r0 = r0.getDurationInMillis()
            if (r0 == 0) goto L275
            long r2 = r0.longValue()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r0
            long r2 = r2 / r10
            r0 = 3600(0xe10, float:5.045E-42)
            long r10 = (long) r0
            long r12 = r2 / r10
            long r10 = r2 % r10
            r0 = 60
            r16 = 0
            long r14 = (long) r0
            long r10 = r10 / r14
            long r2 = r2 % r14
            int r0 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r0 <= 0) goto L25e
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            java.lang.Long r4 = java.lang.Long.valueOf(r10)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r4, r2}
            r2 = 3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r2 = "%d:%2d:%02d"
            java.lang.String r4 = java.lang.String.format(r2, r0)
            goto L275
        L25e:
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            r2 = 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r2 = "%d:%02d"
            java.lang.String r4 = java.lang.String.format(r2, r0)
        L275:
            r8.t()
            r8.f38215V = r4
            com.apple.android.music.player.a r0 = r6.f85152f
            boolean r0 = r0.c(r5)
            r8.t()
            r8.f38220a0 = r0
            ya.r r0 = new ya.r
            r0.<init>(r7, r5, r9, r6)
            r8.t()
            r8.f38221k = r0
            r1.add(r8)
        L292:
            r0 = 1
            goto L31e
        L295:
            int r0 = r5.getContentType()
            r2 = 37
            if (r0 != r2) goto L30b
            com.apple.android.music.C1 r0 = new com.apple.android.music.C1
            r0.<init>()
            java.lang.String r2 = r6.a(r5)
            r0.p(r2)
            java.lang.String r2 = r5.getArtworkBGColor()
            r0.t()
            r0.f37932x = r2
            int r2 = r5.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.t()
            r0.f37927Q = r2
            java.lang.String r2 = r5.getImageUrl()
            r0.t()
            r0.l = r2
            float r2 = r5.getImageAspectRatio()
            r0.t()
            r0.f37928T = r2
            com.apple.android.music.model.CollectionItemView r2 = r5.toCollectionItemView(r13)
            int r2 = r4.b(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.t()
            r0.f37933y = r2
            com.apple.android.music.i0 r2 = com.apple.android.music.EnumC3607i0.a(r5)
            r0.t()
            r0.f37924H = r2
            java.lang.String r2 = r5.getTitle()
            r0.t()
            r0.f37925L = r2
            java.lang.String r2 = r5.getSubtitle()
            r0.t()
            r0.f37926M = r2
            ya.s r2 = new ya.s
            r2.<init>(r6, r7, r5)
            r0.t()
            r0.f37931k = r2
            r1.add(r0)
            goto L292
        L30b:
            kotlin.jvm.internal.l.g(r7, r3)
            Va.r r3 = new Va.r
            r4 = 1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = r3.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L31e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
