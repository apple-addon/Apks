package p242la;

/* JADX INFO: renamed from: la.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C5377t1 extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64180a;

    public C5377t1(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f64180a = r1
            return
    }

    @Override // Zb.f, Zb.g
    public final void a(O0.i r28, int r29, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r30, W8.d r31, boolean r32, java.lang.String r33, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r34, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r35, boolean r36, p506z0.InterfaceC6988n r37, int r38) {
            r27 = this;
            r2 = r29
            r6 = r30
            r7 = r31
            r8 = r34
            r9 = r35
            r11 = r37
            java.lang.String r0 = "modifier"
            r12 = r28
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "gridType"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 994151879(0x3b418dc7, float:0.0029533969)
            r11.P(r0)
            java.lang.Object r0 = r6.get(r2)
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            z0.E1 r0 = p312p1.C5675o0.l
            java.lang.Object r0 = r11.y(r0)
            r13 = r0
            d1.a r13 = (p069d1.a) r13
            java.lang.String r14 = r1.getType()
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.CONCERTS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r14, r0)
            if (r0 == 0) goto L5d
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r0 == 0) goto L5b
            r0 = r1
            com.apple.android.music.mediaapi.models.Concert r0 = (com.apple.android.music.mediaapi.models.Concert) r0
            java.time.LocalDateTime r0 = r0.getStartLocalDateTime()
            if (r0 == 0) goto L5b
            goto L5d
        L5b:
            r0 = 0
            goto L5e
        L5d:
            r0 = 1
        L5e:
            r3 = 1657161583(0x62c6476f, float:1.8288013E21)
            r11.P(r3)
            if (r0 == 0) goto L7c
            r0 = r38 & 112(0x70, float:1.57E-43)
            int r3 = r38 >> 9
            r3 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            int r3 = r38 >> 18
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r5 = r0 | r3
            r0 = r27
            r3 = r33
            r4 = r11
            r0.f(r1, r2, r3, r4, r5)
            goto L7e
        L7c:
            r0 = r27
        L7e:
            r11.J()
            java.lang.String r3 = r1.getArtworkBGColor()
            r18 = 0
            if (r3 == 0) goto L99
            int r3 = com.apple.android.music.utils.F.o(r3)
            long r3 = F3.m.c(r3)
            V0.y r5 = new V0.y
            r5.<init>(r3)
            r19 = r5
            goto L9b
        L99:
            r19 = r18
        L9b:
            r3 = 1657186093(0x62c6a72d, float:1.8322508E21)
            r11.P(r3)
            java.lang.Object r3 = r11.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto Lad
            Q.l r3 = H4.b.b(r11)
        Lad:
            r16 = r3
            Q.k r16 = (Q.k) r16
            r11.J()
            r3 = 1657179971(0x62c68f43, float:1.8313892E21)
            r11.P(r3)
            boolean r3 = r11.C(r13)
            r20 = 29360128(0x1c00000, float:7.052966E-38)
            r5 = r38 & r20
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 ^ r21
            r22 = 1
            r10 = 8388608(0x800000, float:1.1754944E-38)
            if (r5 <= r10) goto Ld2
            boolean r17 = r11.O(r9)
            if (r17 != 0) goto Ld6
        Ld2:
            r15 = r38 & r21
            if (r15 != r10) goto Ld9
        Ld6:
            r15 = r22
            goto Lda
        Ld9:
            r15 = 0
        Lda:
            r3 = r3 | r15
            r15 = r38 & 112(0x70, float:1.57E-43)
            r15 = r15 ^ 48
            r10 = 32
            if (r15 <= r10) goto Le9
            boolean r23 = r11.e(r2)
            if (r23 != 0) goto Lec
        Le9:
            r23 = r1
            goto Lef
        Lec:
            r23 = r1
            goto Lf3
        Lef:
            r1 = r38 & 48
            if (r1 != r10) goto Lf6
        Lf3:
            r1 = r22
            goto Lf7
        Lf6:
            r1 = 0
        Lf7:
            r1 = r1 | r3
            boolean r3 = r11.C(r6)
            r1 = r1 | r3
            java.lang.Object r3 = r11.A()
            if (r1 != 0) goto L105
            if (r3 != r4) goto L10d
        L105:
            Ua.E r3 = new Ua.E
            r3.<init>(r13, r9, r2, r6)
            r11.t(r3)
        L10d:
            r13 = r3
            oi.a r13 = (p308oi.a) r13
            r11.J()
            r1 = 1657173830(0x62c67746, float:1.830525E21)
            r11.P(r1)
            boolean r1 = r11.O(r14)
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r38 & r3
            r24 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 ^ r24
            r10 = 1048576(0x100000, float:1.469368E-39)
            if (r3 <= r10) goto L12f
            boolean r3 = r11.O(r8)
            if (r3 != 0) goto L133
        L12f:
            r3 = r38 & r24
            if (r3 != r10) goto L136
        L133:
            r3 = r22
            goto L137
        L136:
            r3 = 0
        L137:
            r1 = r1 | r3
            r3 = 32
            if (r15 <= r3) goto L142
            boolean r10 = r11.e(r2)
            if (r10 != 0) goto L146
        L142:
            r10 = r38 & 48
            if (r10 != r3) goto L149
        L146:
            r3 = r22
            goto L14a
        L149:
            r3 = 0
        L14a:
            r1 = r1 | r3
            boolean r3 = r11.C(r6)
            r1 = r1 | r3
            r3 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r38 & r3
            r10 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r3 ^ r10
            r25 = r10
            r10 = 536870912(0x20000000, float:1.0842022E-19)
            if (r3 <= r10) goto L163
            boolean r3 = r11.O(r0)
            if (r3 != 0) goto L167
        L163:
            r3 = r38 & r25
            if (r3 != r10) goto L16a
        L167:
            r3 = r22
            goto L16b
        L16a:
            r3 = 0
        L16b:
            r1 = r1 | r3
            java.lang.Object r3 = r11.A()
            if (r1 != 0) goto L17d
            if (r3 != r4) goto L175
            goto L17d
        L175:
            r0 = r3
            r8 = r4
            r10 = r5
            r3 = r6
            r1 = r14
            r6 = r23
            goto L191
        L17d:
            la.o1 r0 = new la.o1
            r3 = r2
            r10 = r5
            r2 = r8
            r1 = r14
            r5 = r27
            r8 = r4
            r4 = r6
            r6 = r23
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r3
            r3 = r4
            r11.t(r0)
        L191:
            oi.a r0 = (p308oi.a) r0
            r11.J()
            r4 = r15
            r15 = r13
            r13 = 0
            r14 = 0
            r5 = 0
            r17 = 444(0x1bc, float:6.22E-43)
            r26 = r16
            r16 = r0
            r0 = r4
            r4 = r11
            r11 = r12
            r12 = r26
            O0.i r12 = K.U.d(r11, r12, r13, r14, r15, r16, r17)
            com.apple.android.music.mediaapi.models.Type r11 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r11 = r11.getType()
            boolean r11 = kotlin.jvm.internal.l.c(r1, r11)
            if (r11 == 0) goto L2ab
            r1 = -166654341(0xfffffffff6110e7b, float:-7.355242E32)
            r4.P(r1)
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r4.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r7 = r6.getId()
            java.lang.Long r11 = r6.getPersistentId()
            r13 = 1657193715(0x62c6c4f3, float:1.8333235E21)
            r4.P(r13)
            boolean r7 = r4.O(r7)
            boolean r11 = r4.O(r11)
            r7 = r7 | r11
            java.lang.Object r11 = r4.A()
            if (r7 != 0) goto L1e3
            if (r11 != r8) goto L1fb
        L1e3:
            gc.d r7 = p144gc.d.d()
            r7.getClass()
            boolean r1 = p144gc.d.c(r1)
            r1 = r1 ^ 1
            boolean r1 = p338q8.G0.F(r6, r1)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r1)
            r4.t(r11)
        L1fb:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r14 = r11.booleanValue()
            r4.J()
            java.lang.String r1 = r6.getTitle()
            ai.t r7 = p223ka.d.f62653a
            java.lang.String r7 = ka.d.a.k(r6)
            r11 = r7
            java.lang.String r7 = r6.getImageUrl()
            r13 = r12
            boolean r12 = r6.isFavorite()
            r15 = r13
            boolean r13 = r6.isExplicit()
            java.lang.String r16 = r6.getId()
            r17 = r15
            int r15 = com.apple.android.music.utils.C4170q0.c(r6)
            r27 = r1
            Sb.W4 r1 = new Sb.W4
            r28 = r7
            r7 = 6
            Sb.i5 r7 = p423ue.a.l(r6, r5, r4, r5, r7)
            int r6 = r6.getContentType()
            r1.<init>(r7, r6)
            r6 = 1657221339(0x62c730db, float:1.8372112E21)
            r4.P(r6)
            r6 = 8388608(0x800000, float:1.1754944E-38)
            if (r10 <= r6) goto L249
            boolean r7 = r4.O(r9)
            if (r7 != 0) goto L24d
        L249:
            r7 = r38 & r21
            if (r7 != r6) goto L252
        L24d:
            r6 = r22
        L24f:
            r7 = 32
            goto L254
        L252:
            r6 = r5
            goto L24f
        L254:
            if (r0 <= r7) goto L25c
            boolean r0 = r4.e(r2)
            if (r0 != 0) goto L260
        L25c:
            r0 = r38 & 48
            if (r0 != r7) goto L262
        L260:
            r5 = r22
        L262:
            r0 = r6 | r5
            boolean r5 = r4.C(r3)
            r0 = r0 | r5
            java.lang.Object r5 = r4.A()
            if (r0 != 0) goto L271
            if (r5 != r8) goto L27b
        L271:
            Zb.d r5 = new Zb.d
            r0 = r22
            r5.<init>(r9, r2, r3, r0)
            r4.t(r5)
        L27b:
            oi.a r5 = (p308oi.a) r5
            r4.J()
            int r0 = r38 >> 9
            r20 = r0 & 112(0x70, float:1.57E-43)
            r10 = 0
            r8 = r19
            r19 = 0
            r0 = r17
            r17 = r1
            r1 = 0
            r2 = r16
            r16 = r5
            r5 = 0
            r6 = 0
            r9 = 0
            r21 = 263778(0x40662, float:3.69632E-40)
            r3 = r27
            r7 = r28
            r18 = r4
            r4 = r11
            r11 = r32
            Vb.J0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r11 = r18
            r11.J()
            goto L572
        L2ab:
            r11 = r4
            r13 = r12
            r4 = r19
            com.apple.android.music.mediaapi.models.Type r12 = com.apple.android.music.mediaapi.models.Type.MOVIES
            java.lang.String r12 = r12.getType()
            boolean r12 = kotlin.jvm.internal.l.c(r1, r12)
            if (r12 != 0) goto L2c7
            com.apple.android.music.mediaapi.models.Type r12 = com.apple.android.music.mediaapi.models.Type.UPLOADED_VIDEOS
            java.lang.String r12 = r12.getType()
            boolean r12 = kotlin.jvm.internal.l.c(r1, r12)
            if (r12 == 0) goto L2cc
        L2c7:
            r23 = r6
            r0 = r13
            goto L53c
        L2cc:
            com.apple.android.music.mediaapi.models.Type r12 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
            java.lang.String r12 = r12.getType()
            boolean r12 = kotlin.jvm.internal.l.c(r1, r12)
            r14 = 2
            if (r12 == 0) goto L31d
            r0 = -164593213(0xfffffffff63081c3, float:-8.949962E32)
            r11.P(r0)
            ai.t r0 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L2eb
            java.util.Date r18 = r0.getReleaseDate()
        L2eb:
            java.lang.String r2 = ka.d.a.f(r18)
            java.lang.String r1 = r6.getTitle()
            java.lang.String r3 = r6.getImageUrl()
            float r5 = r6.getImageAspectRatio()
            int r10 = com.apple.android.music.utils.C4170q0.c(r6)
            r23 = r6
            j7.a r6 = p199j7.a.SPECIFIC_RECTANGLE
            if (r2 != 0) goto L307
            r7 = r14
            goto L308
        L307:
            r7 = 1
        L308:
            boolean r8 = r23.isExplicit()
            boolean r9 = r23.isFavorite()
            r0 = r13
            r13 = 16
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            p242la.O1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r11.J()
            goto L572
        L31d:
            r23 = r6
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r6 = r6.getType()
            boolean r6 = kotlin.jvm.internal.l.c(r1, r6)
            r12 = 2147483646(0x7ffffffe, float:NaN)
            if (r6 == 0) goto L406
            r1 = -163741581(0xfffffffff63d8073, float:-9.6088805E32)
            r11.P(r1)
            java.util.Set<java.lang.String> r1 = p242la.C5380u1.f64187a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            z0.E1 r6 = Rb.n.f17019o
            java.lang.Object r6 = r11.y(r6)
            Rb.A r6 = (Rb.A) r6
            java.lang.String r6 = r6.f16963a
            boolean r1 = p042bi.v.T(r1, r6)
            if (r1 == 0) goto L3e2
            r1 = -163687641(0xfffffffff63e5327, float:-9.6506146E32)
            r11.P(r1)
            java.lang.String r1 = r23.getSubtitle()
            java.lang.String r6 = r23.getTitle()
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r23.getAttributes()
            if (r7 == 0) goto L366
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r7 = r7.getEditorialNotes()
            if (r7 == 0) goto L366
            java.lang.String r18 = r7.getShort()
        L366:
            r17 = r5
            r5 = r4
            java.lang.String r4 = r23.getImageUrl()
            r7 = r6
            float r6 = r23.getImageAspectRatio()
            int r12 = com.apple.android.music.utils.C4170q0.c(r23)
            r14 = r7
            j7.a r7 = p199j7.a.SPECIFIC_RECTANGLE
            boolean r15 = r23.isExplicit()
            r27 = r1
            r1 = 1657317923(0x62c8aa23, float:1.8508042E21)
            r11.P(r1)
            r1 = 8388608(0x800000, float:1.1754944E-38)
            if (r10 <= r1) goto L38f
            boolean r10 = r11.O(r9)
            if (r10 != 0) goto L393
        L38f:
            r10 = r38 & r21
            if (r10 != r1) goto L397
        L393:
            r1 = 1
        L394:
            r10 = 32
            goto L39a
        L397:
            r1 = r17
            goto L394
        L39a:
            if (r0 <= r10) goto L3a2
            boolean r0 = r11.e(r2)
            if (r0 != 0) goto L3a6
        L3a2:
            r0 = r38 & 48
            if (r0 != r10) goto L3a8
        L3a6:
            r17 = 1
        L3a8:
            r0 = r1 | r17
            boolean r1 = r11.C(r3)
            r0 = r0 | r1
            java.lang.Object r1 = r11.A()
            if (r0 != 0) goto L3b7
            if (r1 != r8) goto L3c0
        L3b7:
            Zb.e r1 = new Zb.e
            r0 = 1
            r1.<init>(r9, r2, r3, r0)
            r11.t(r1)
        L3c0:
            oi.a r1 = (p308oi.a) r1
            r11.J()
            int r0 = r38 << 12
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r0 = r0 & r2
            r0 = r0 | r21
            r2 = r13
            r13 = r0
            r0 = r2
            r8 = r32
            r10 = r12
            r2 = r14
            r9 = r15
            r3 = r18
            r12 = r11
            r11 = r1
            r1 = r27
            Vb.C0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r11 = r12
            r11.J()
            goto L401
        L3e2:
            r0 = -162599386(0xfffffffff64eee26, float:-1.0492611E33)
            r11.P(r0)
            r11 = r38 & r12
            r0 = r27
            r1 = r28
            r5 = r32
            r6 = r33
            r10 = r37
            r4 = r7
            r8 = r9
            r7 = r34
            r9 = r36
            super.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r11 = r10
            r11.J()
        L401:
            r11.J()
            goto L572
        L406:
            r5 = r27
            r8 = r4
            r4 = r7
            r0 = 1
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r2 = r2.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L519
            r1 = -161975945(0xfffffffff6587177, float:-1.0974975E33)
            r11.P(r1)
            java.lang.String r1 = r23.getTitle()
            java.lang.String r6 = r23.getImageUrl()
            float r9 = r23.getImageAspectRatio()
            r2 = r9
            int r9 = com.apple.android.music.utils.C4170q0.c(r23)
            r3 = r8
            boolean r8 = r23.isExplicit()
            boolean r10 = r23.isFavorite()
            z0.E1 r7 = Rb.n.f17019o
            java.lang.Object r7 = r11.y(r7)
            Rb.A r7 = (Rb.A) r7
            boolean r5 = r5.f64180a
            if (r5 == 0) goto L475
            W8.d r12 = W8.d.Swiping
            if (r4 == r12) goto L475
            r0 = -161546316(0xfffffffff65effb4, float:-1.13073846E33)
            r11.P(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r23.getAttributes()
            if (r0 == 0) goto L45d
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L45d
            java.lang.String r18 = r0.getShort()
        L45d:
            r4 = r3
            r3 = r6
            j7.a r6 = p199j7.a.SPECIFIC_RECTANGLE
            int r0 = r38 << 9
            r0 = r0 & r20
            r12 = r0 | r24
            r7 = r32
            r5 = r2
            r0 = r13
            r2 = r18
            Vb.C2596y.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r11.J()
            goto L515
        L475:
            r4 = r9
            r9 = r2
            r2 = r4
            r4 = r3
            r3 = r6
            r6 = -160860658(0xfffffffff669760e, float:-1.1837887E33)
            r11.P(r6)
            java.lang.String r6 = "ESSENTIALS"
            if (r5 != 0) goto L49d
            java.lang.String r12 = r7.f16963a
            boolean r12 = kotlin.jvm.internal.l.c(r12, r6)
            if (r12 == 0) goto L49d
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r23.getAttributes()
            if (r12 == 0) goto L4d3
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r12 = r12.getEditorialNotes()
            if (r12 == 0) goto L4d3
            java.lang.String r18 = r12.getShort()
            goto L4d3
        L49d:
            java.lang.String r12 = r7.f16963a
            java.lang.String r15 = "MORE_TO_HEAR"
            boolean r12 = kotlin.jvm.internal.l.c(r12, r15)
            if (r12 == 0) goto L4b8
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r23.getAttributes()
            if (r12 == 0) goto L4d3
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r12 = r12.getEditorialNotes()
            if (r12 == 0) goto L4d3
            java.lang.String r18 = r12.getStandard()
            goto L4d3
        L4b8:
            boolean r12 = p242la.C5380u1.a(r7)
            if (r12 == 0) goto L4cf
            ai.t r12 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r23.getAttributes()
            if (r12 == 0) goto L4ca
            java.util.Date r18 = r12.getReleaseDate()
        L4ca:
            java.lang.String r18 = ka.d.a.f(r18)
            goto L4d3
        L4cf:
            java.lang.String r18 = r23.getSubtitle()
        L4d3:
            if (r5 != 0) goto L4de
            java.lang.String r5 = r7.f16963a
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L4de
            goto L4df
        L4de:
            r14 = r0
        L4df:
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r11.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35694G
            z1.X r17 = r0.d(r11)
            Vb.I r15 = Vb.J.a(r11)
            r16 = 0
            r20 = 0
            r6 = r3
            r3 = r1
            r1 = 0
            r0 = r13
            r13 = r2
            r2 = 0
            r5 = 0
            r7 = 0
            r12 = r10
            r10 = 0
            r11 = r8
            r8 = r4
            r4 = r18
            r18 = r14
            r14 = 0
            r21 = 0
            r22 = 83110(0x144a6, float:1.16462E-40)
            r19 = r37
            Vb.x0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r11 = r19
            r11.J()
        L515:
            r11.J()
            goto L572
        L519:
            r0 = -159996874(0xfffffffff676a436, float:-1.2506207E33)
            r11.P(r0)
            r0 = r38 & r12
            r1 = r28
            r2 = r29
            r3 = r30
            r6 = r33
            r7 = r34
            r8 = r35
            r9 = r36
            r10 = r11
            r11 = r0
            r0 = r5
            r5 = r32
            super.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r11 = r10
            r11.J()
            goto L572
        L53c:
            r1 = -165239842(0xfffffffff626a3de, float:-8.449657E32)
            r11.P(r1)
            java.lang.String r1 = r23.getTitle()
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r23.getAttributes()
            if (r2 == 0) goto L550
            java.lang.Long r18 = r2.getDurationInMilliseconds()
        L550:
            java.lang.String r2 = p242la.B1.f(r18)
            java.lang.String r3 = r23.getImageUrl()
            int r10 = com.apple.android.music.utils.C4170q0.c(r23)
            j7.a r6 = p199j7.a.SPECIFIC_RECTANGLE
            boolean r8 = r23.isExplicit()
            boolean r9 = r23.isFavorite()
            r7 = 0
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = 0
            r13 = 336(0x150, float:4.71E-43)
            p242la.O1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r37.J()
        L572:
            r37.J()
            return
    }

    @Override // Zb.f
    public final boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Zb.f
    public final boolean e() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void f(com.apple.android.music.mediaapi.models.MediaEntity r19, int r20, java.lang.String r21, p506z0.InterfaceC6988n r22, int r23) {
            r18 = this;
            r3 = r20
            r4 = r21
            r5 = r23
            r0 = -470116552(0xffffffffe3fa9738, float:-9.245165E21)
            r1 = r22
            z0.q r9 = r1.i(r0)
            r0 = r5 & 6
            r2 = r19
            if (r0 != 0) goto L20
            boolean r0 = r9.C(r2)
            if (r0 == 0) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 2
        L1e:
            r0 = r0 | r5
            goto L21
        L20:
            r0 = r5
        L21:
            r1 = r5 & 48
            r6 = 32
            if (r1 != 0) goto L32
            boolean r1 = r9.e(r3)
            if (r1 == 0) goto L2f
            r1 = r6
            goto L31
        L2f:
            r1 = 16
        L31:
            r0 = r0 | r1
        L32:
            r1 = r5 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L42
            boolean r1 = r9.O(r4)
            if (r1 == 0) goto L3f
            r1 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r1 = 128(0x80, float:1.8E-43)
        L41:
            r0 = r0 | r1
        L42:
            r1 = r5 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L55
            r1 = r18
            boolean r8 = r9.O(r1)
            if (r8 == 0) goto L51
            r8 = 2048(0x800, float:2.87E-42)
            goto L53
        L51:
            r8 = 1024(0x400, float:1.435E-42)
        L53:
            r0 = r0 | r8
            goto L57
        L55:
            r1 = r18
        L57:
            r8 = r0 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r8 != r10) goto L6a
            boolean r8 = r9.j()
            if (r8 != 0) goto L64
            goto L6a
        L64:
            r9.I()
            r7 = r9
            goto L164
        L6a:
            z0.E1 r8 = Rb.n.f17014i
            java.lang.Object r8 = r9.y(r8)
            N8.q r8 = (N8.q) r8
            N8.d r8 = r8.getMetricImpressionLogger()
            java.lang.String r1 = r2.getId()
            if (r1 != 0) goto L8c
            z0.S0 r6 = r9.a0()
            if (r6 == 0) goto L17b
            la.p1 r0 = new la.p1
            r1 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
            return
        L8c:
            int r2 = r19.getContentType()
            java.lang.String r5 = r19.getKind()
            java.lang.String r10 = r19.getTitle()
            java.lang.String r11 = Zb.f.c(r19)
            if (r4 == 0) goto La3
            java.lang.String r12 = r1.concat(r4)
            goto La4
        La3:
            r12 = r1
        La4:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r14 = new kotlin.Pair
            r14.<init>(r13, r4)
            r13 = -180070670(0xfffffffff54456f2, float:-2.4889005E32)
            r9.P(r13)
            r13 = r0 & 112(0x70, float:1.57E-43)
            r15 = 0
            r16 = 1
            if (r13 != r6) goto Lbd
            r17 = r16
            goto Lbf
        Lbd:
            r17 = r15
        Lbf:
            java.lang.Object r7 = r9.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r17 != 0) goto Lc9
            if (r7 != r6) goto Ld1
        Lc9:
            la.q1 r7 = new la.q1
            r7.<init>(r3)
            r9.t(r7)
        Ld1:
            r17 = r7
            oi.a r17 = (p308oi.a) r17
            r9.Y(r15)
            r7 = -180068234(0xfffffffff5446076, float:-2.4893717E32)
            r9.P(r7)
            boolean r7 = r9.O(r1)
            r15 = 32
            if (r13 != r15) goto Le9
            r13 = r16
            goto Lea
        Le9:
            r13 = 0
        Lea:
            r7 = r7 | r13
            boolean r13 = r9.O(r11)
            r7 = r7 | r13
            boolean r13 = r9.e(r2)
            r7 = r7 | r13
            boolean r13 = r9.O(r5)
            r7 = r7 | r13
            boolean r13 = r9.O(r10)
            r7 = r7 | r13
            r0 = r0 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r0 != r13) goto L106
            goto L108
        L106:
            r16 = 0
        L108:
            r0 = r7 | r16
            boolean r7 = r9.C(r8)
            r0 = r0 | r7
            java.lang.Object r7 = r9.A()
            if (r0 != 0) goto L11c
            if (r7 != r6) goto L118
            goto L11c
        L118:
            r2 = r1
            r10 = r6
            r1 = r8
            goto L12e
        L11c:
            la.r1 r0 = new la.r1
            r7 = r10
            r10 = r6
            r6 = r7
            r7 = r4
            r4 = r2
            r2 = r3
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r2 = r1
            r1 = r8
            r9.t(r0)
            r7 = r0
        L12e:
            r5 = r7
            oi.a r5 = (p308oi.a) r5
            r0 = 0
            r9.Y(r0)
            r0 = -180050094(0xfffffffff544a752, float:-2.4928805E32)
            r9.P(r0)
            boolean r0 = r9.C(r1)
            boolean r3 = r9.O(r12)
            r0 = r0 | r3
            java.lang.Object r3 = r9.A()
            if (r0 != 0) goto L14c
            if (r3 != r10) goto L154
        L14c:
            Vb.V r3 = new Vb.V
            r3.<init>(r1, r12)
            r9.t(r3)
        L154:
            r6 = r3
            oi.a r6 = (p308oi.a) r6
            r0 = 0
            r9.Y(r0)
            r8 = 0
            r7 = r9
            r9 = 0
            r3 = r14
            r4 = r17
            G.b.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L164:
            z0.S0 r6 = r7.a0()
            if (r6 == 0) goto L17b
            la.s1 r0 = new la.s1
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r23
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L17b:
            return
    }
}
