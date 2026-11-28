package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f63515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p242la.C5319a f63516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f63519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.b f63520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.b.a f63522h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f63523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p242la.m2 f63524k;
    public final /* synthetic */ java.lang.String l;

    public E(p268mh.C5525w r1, p242la.C5319a r2, p242la.C5328d r3, com.apple.android.music.mediaapi.models.MediaEntity r4, p268mh.C5525w r5, com.apple.android.music.collection.mediaapi.controller.b r6, java.lang.String r7, com.apple.android.music.collection.mediaapi.controller.b.a r8, com.apple.android.music.profiles2.ArtistViewModel r9, p242la.m2 r10, java.lang.String r11) {
            r0 = this;
            r0.<init>()
            r0.f63515a = r1
            r0.f63516b = r2
            r0.f63517c = r3
            r0.f63518d = r4
            r0.f63519e = r5
            r0.f63520f = r6
            r0.f63521g = r7
            r0.f63522h = r8
            r0.f63523j = r9
            r0.f63524k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r17 = this;
            r0 = r17
            r6 = r18
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r1 = r19
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r6.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r6.I()
            goto L3b5
        L1f:
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r1, r2)
            O0.e r4 = O0.c.a.f14339a
            r5 = 0
            m1.a0 r7 = S.C2076l.d(r4, r5)
            long r8 = r6.m()
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r6.q()
            O0.i r3 = O0.h.c(r3, r6)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r6.k()
            r12 = 0
            if (r11 == 0) goto L3bc
            r6.G()
            boolean r11 = r6.g()
            if (r11 == 0) goto L59
            r6.H(r10)
            goto L5c
        L59:
            r6.r()
        L5c:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r11, r6)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r7, r6)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r8)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r13, r6)
            O0.i r1 = S.C2062f1.e(r1, r2)
            O0.i r1 = S.C2062f1.c(r1, r2)
            mh.w r14 = r0.f63515a
            r2 = 6
            r3 = 0
            O0.i r1 = Gj.f.k(r1, r14, r3, r2)
            la.a r2 = r0.f63516b
            int r2 = r2.f65117b
            long r2 = F3.m.c(r2)
            V0.a0$a r15 = V0.a0.f23213a
            O0.i r1 = K.C1565w.b(r1, r2, r15)
            m1.a0 r2 = S.C2076l.d(r4, r5)
            long r3 = r6.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r6.q()
            O0.i r1 = O0.h.c(r1, r6)
            z0.c r15 = r6.k()
            if (r15 == 0) goto L3b8
            r6.G()
            boolean r15 = r6.g()
            if (r15 == 0) goto Lbe
            r6.H(r10)
            goto Lc1
        Lbe:
            r6.r()
        Lc1:
            p506z0.H1.c(r2, r11, r6)
            p506z0.H1.c(r4, r7, r6)
            F9.k.e(r3, r6, r9, r6, r8)
            p506z0.H1.c(r1, r13, r6)
            com.apple.android.music.collection.mediaapi.controller.b r7 = r0.f63520f
            r7.getClass()
            java.lang.String r1 = "item"
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r0.f63518d
            kotlin.jvm.internal.l.g(r8, r1)
            boolean r1 = r7.q()
            boolean r2 = r7.f38575f
            if (r1 == 0) goto L109
            if (r2 == 0) goto Le6
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9
            goto Le8
        Le6:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1
        Le8:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r1 = r8.getEditorialVideo(r1)
            if (r1 == 0) goto Lf3
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getPreviewFrame()
            goto Lf4
        Lf3:
            r1 = r12
        Lf4:
            if (r1 == 0) goto L109
            if (r2 == 0) goto Lfb
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9
            goto Lfd
        Lfb:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1
        Lfd:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r1 = r8.getEditorialVideo(r1)
            if (r1 == 0) goto L109
            java.lang.String r1 = r1.getHlsVideoUrl()
            r9 = r1
            goto L10a
        L109:
            r9 = r12
        L10a:
            r13 = 1
            java.lang.String r1 = r0.f63521g
            if (r1 == 0) goto L115
            boolean r1 = Gj.A.Q(r1)
            if (r1 == 0) goto L11e
        L115:
            if (r9 == 0) goto L120
            boolean r1 = Gj.A.Q(r9)
            if (r1 == 0) goto L11e
            goto L120
        L11e:
            r1 = r13
            goto L121
        L120:
            r1 = r5
        L121:
            com.apple.android.music.collection.mediaapi.controller.b$a r3 = r0.f63522h
            if (r3 == 0) goto L12d
            if (r2 == 0) goto L12b
            boolean r2 = r3.f38577b
            if (r2 == 0) goto L12d
        L12b:
            r10 = r13
            goto L12e
        L12d:
            r10 = r5
        L12e:
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r2 = r6.y(r2)
            bc.l r2 = (p036bc.l) r2
            boolean r2 = r2.f35819d
            r4 = 1327352689(0x4f1dcb71, float:2.6473556E9)
            r6.P(r4)
            if (r1 == 0) goto L144
            if (r2 == 0) goto L197
            if (r10 != 0) goto L197
        L144:
            if (r3 == 0) goto L149
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r3.f38576a
            goto L14a
        L149:
            r2 = r12
        L14a:
            if (r1 == 0) goto L166
            if (r2 == 0) goto L166
            r1 = -1801352440(0xffffffff94a18b08, float:-1.6311684E-26)
            r6.P(r1)
            java.lang.String r4 = r2.getBgColor()
            java.lang.String r5 = r2.getUrl()
            r3 = 0
            r1 = 0
            r2 = 1
            p221k8.C5226t.a(r1, r2, r3, r4, r5, r6)
            r6.J()
            goto L197
        L166:
            r1 = -1801062063(0xffffffff94a5f951, float:-1.675908E-26)
            r6.P(r1)
            la.e0 r1 = p242la.C5332e0.f63924a
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = p242la.C5335f0.s(r8, r1)
            if (r1 == 0) goto L17b
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto L17c
        L17b:
            r1 = r12
        L17c:
            if (r1 == 0) goto L184
            java.lang.String r2 = r1.getArtworkBGColor()
            r4 = r2
            goto L185
        L184:
            r4 = r12
        L185:
            if (r1 == 0) goto L18d
            java.lang.String r1 = r1.getImageUrl()
            r5 = r1
            goto L18e
        L18d:
            r5 = r12
        L18e:
            r3 = 0
            r1 = 0
            r2 = 1
            p221k8.C5226t.a(r1, r2, r3, r4, r5, r6)
            r6.J()
        L197:
            r6.J()
            java.util.Map r1 = r8.getViews()
            if (r1 == 0) goto L1af
            java.lang.String r2 = "canvas"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L1af
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            goto L1b0
        L1af:
            r1 = r12
        L1b0:
            r2 = 1327404215(0x4f1e94b7, float:2.6605463E9)
            r6.P(r2)
            boolean r1 = r6.O(r1)
            java.lang.Object r2 = r6.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L1c4
            if (r2 != r15) goto L274
        L1c4:
            com.apple.android.music.collection.mediaapi.controller.b$b r1 = com.apple.android.music.collection.mediaapi.controller.b.t(r8)
            if (r1 != 0) goto L1cd
            r2 = r12
            goto L271
        L1cd:
            com.apple.android.music.mediaapi.models.Concert r2 = r1.f38580b
            if (r2 == 0) goto L1e8
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r2.getVenue()
            if (r3 == 0) goto L1e8
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L1e8
            com.apple.android.music.mediaapi.models.internals.StructuredAddress r3 = r3.getStructuredAddress()
            if (r3 == 0) goto L1e8
            java.lang.String r3 = r3.getCity()
            goto L1e9
        L1e8:
            r3 = r12
        L1e9:
            android.content.Context r4 = r7.f38570a
            java.lang.String r5 = r1.f38581c
            if (r5 == 0) goto L265
            int r1 = r1.f38579a
            if (r1 != 0) goto L1f5
            goto L265
        L1f5:
            if (r1 != r13) goto L259
            if (r2 == 0) goto L259
            if (r3 == 0) goto L259
            java.time.ZoneId r5 = r2.getZoneId()
            if (r5 == 0) goto L223
            java.time.LocalDateTime r2 = r2.getStartLocalDateTime()
            if (r2 == 0) goto L223
            java.time.ZonedDateTime r2 = r2.atZone(r5)
            if (r2 == 0) goto L223
            java.time.Instant r2 = r2.toInstant()
            if (r2 == 0) goto L223
            java.util.Date r2 = java.util.Date.from(r2)
            java.lang.String r11 = "from(...)"
            kotlin.jvm.internal.l.f(r2, r11)
            com.apple.android.music.utils.J$a r11 = com.apple.android.music.utils.J.a.MONTH_AND_DAY
            java.lang.String r2 = com.apple.android.music.utils.J.s(r4, r2, r11, r5)
            goto L224
        L223:
            r2 = r12
        L224:
            java.lang.String r5 = " • "
            if (r2 == 0) goto L22e
            java.lang.String r1 = J3.C1334e.a(r2, r5, r3)
        L22c:
            r2 = r1
            goto L271
        L22e:
            android.content.res.Resources r2 = r4.getResources()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r11 = 2131886093(0x7f12000d, float:1.9406755E38)
            java.lang.String r1 = r2.getQuantityString(r11, r1, r4)
            java.lang.String r2 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r5)
            r2.append(r3)
            java.lang.String r1 = r2.toString()
            goto L22c
        L259:
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2132018035(0x7f140373, float:1.9674365E38)
            java.lang.String r1 = r1.getString(r2)
            goto L22c
        L265:
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2132020102(0x7f140b86, float:1.9678558E38)
            java.lang.String r1 = r1.getString(r2)
            goto L22c
        L271:
            r6.t(r2)
        L274:
            java.lang.String r2 = (java.lang.String) r2
            r6.J()
            la.m2 r3 = r0.f63524k
            r1 = r7
            r7 = r2
            r2 = r8
            mh.w r8 = r0.f63519e
            com.apple.android.music.profiles2.ArtistViewModel r4 = r0.f63523j
            java.lang.String r5 = r0.l
            la.d r0 = r0.f63517c
            r11 = 0
            r16 = r9
            r9 = r0
            r0 = r4
            r4 = r10
            r10 = r6
            r6 = r16
            p242la.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r6 = r10
            r6.u()
            r0 = -2137530814(0xffffffff8097de42, float:-1.3946891E-38)
            r6.P(r0)
            com.apple.android.music.profiles2.ArtistFragment$a r0 = r9.f63904n
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3af
            r0 = -2137524888(0xffffffff8097f568, float:-1.3955195E-38)
            r6.P(r0)
            java.lang.Object r0 = r6.A()
            if (r0 != r15) goto L2bd
            z0.C0 r0 = C4.f.h(r12)
            r6.t(r0)
        L2bd:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r6.J()
            java.lang.String r1 = r2.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            r3 = -2137509889(0xffffffff80982fff, float:-1.3976213E-38)
            r6.P(r3)
            boolean r1 = r6.O(r1)
            boolean r2 = r6.O(r2)
            r1 = r1 | r2
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L2e1
            if (r2 != r15) goto L2ed
        L2e1:
            com.apple.android.music.profiles2.ArtistFragment$b r1 = r9.f63905o
            java.lang.Object r1 = r1.invoke()
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
            r6.t(r2)
        L2ed:
            java.lang.String r2 = (java.lang.String) r2
            r6.J()
            z0.E1 r1 = Rb.n.f17007b
            z0.P0 r1 = r1.b(r14)
            la.C r3 = new la.C
            r3.<init>(r9, r2, r0)
            r2 = -1054966996(0xffffffffc11e7b2c, float:-9.905071)
            H0.h r2 = H0.i.c(r2, r13, r3, r6)
            r3 = 56
            p506z0.F.a(r1, r2, r6, r3)
            r1 = -2137470989(0xffffffff8098c7f3, float:-1.4030724E-38)
            r6.P(r1)
            java.lang.Object r1 = r6.A()
            if (r1 != r15) goto L320
            com.apple.android.music.profiles2.ArtistFragment$c r1 = r9.f63907q
            java.lang.Object r1 = r1.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r6.t(r1)
        L320:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r6.J()
            r2 = -2137467678(0xffffffff8098d4e2, float:-1.4035363E-38)
            r6.P(r2)
            java.lang.Object r2 = r6.A()
            if (r2 != r15) goto L33e
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r2)
            r6.t(r2)
        L33e:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r6.J()
            java.lang.Object r0 = r0.getValue()
            U0.d r0 = (U0.d) r0
            if (r1 == 0) goto L3af
            java.lang.Object r1 = r2.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L3af
            if (r0 == 0) goto L3af
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r3 = -2137448185(0xffffffff80992107, float:-1.4062679E-38)
            r6.P(r3)
            boolean r3 = r6.O(r9)
            java.lang.Object r4 = r6.A()
            if (r3 != 0) goto L36d
            if (r4 != r15) goto L375
        L36d:
            la.D r4 = new la.D
            r4.<init>(r9, r12)
            r6.t(r4)
        L375:
            oi.p r4 = (p308oi.p) r4
            r6.J()
            p506z0.V.g(r1, r4, r6)
            r1 = -2137441545(0xffffffff80993af7, float:-1.4071984E-38)
            r6.P(r1)
            boolean r1 = r6.O(r9)
            java.lang.Object r3 = r6.A()
            if (r1 != 0) goto L38f
            if (r3 != r15) goto L398
        L38f:
            b9.d r3 = new b9.d
            r1 = 3
            r3.<init>(r9, r1, r2)
            r6.t(r3)
        L398:
            r1 = r3
            oi.a r1 = (p308oi.a) r1
            r6.J()
            r2 = 2132020015(0x7f140b2f, float:1.9678381E38)
            java.lang.String r3 = O1.q.s(r6, r2)
            r4 = 0
            r5 = r6
            r6 = 0
            r7 = 16
            r2 = r8
            p220k7.i.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r6 = r5
        L3af:
            r6.J()
            r6.u()
        L3b5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3b8:
            Nj.K.g()
            throw r12
        L3bc:
            Nj.K.g()
            throw r12
    }
}
