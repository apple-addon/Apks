package O9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f14875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<com.apple.android.music.mediaapi.models.MediaEntity, java.lang.Boolean, kotlin.Unit> f14876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Zb.g f14877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Zb.g f14878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f14879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f14880f;

    public o(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, p308oi.p<? super com.apple.android.music.mediaapi.models.MediaEntity, ? super java.lang.Boolean, kotlin.Unit> r2, Zb.g r3, Zb.g r4, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r5, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.f14875a = r1
            r0.f14876b = r2
            r0.f14877c = r3
            r0.f14878d = r4
            r0.f14879e = r5
            r0.f14880f = r6
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r26, java.lang.Integer r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r25 = this;
            r0 = r25
            r1 = r26
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r27
            java.lang.Number r2 = (java.lang.Number) r2
            int r7 = r2.intValue()
            r12 = r28
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$items"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 48
            r3 = 32
            if (r1 != 0) goto L30
            boolean r1 = r12.e(r7)
            if (r1 == 0) goto L2d
            r1 = r3
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r2 = r2 | r1
        L30:
            r1 = r2 & 145(0x91, float:2.03E-43)
            r4 = 144(0x90, float:2.02E-43)
            if (r1 != r4) goto L42
            boolean r1 = r12.j()
            if (r1 != 0) goto L3d
            goto L42
        L3d:
            r12.I()
            goto L398
        L42:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r0.f14875a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L4f:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L61
            java.lang.Object r5 = r1.next()
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r6 == 0) goto L4f
            r4.add(r5)
            goto L4f
        L61:
            java.lang.Object r1 = r4.get(r7)
            r4 = r1
            com.apple.android.music.mediaapi.models.EditorialElement r4 = (com.apple.android.music.mediaapi.models.EditorialElement) r4
            java.lang.String r1 = r4.getKind()
            if (r1 == 0) goto L77
            int r1 = java.lang.Integer.parseInt(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L78
        L77:
            r1 = 0
        L78:
            z0.E1 r6 = Rb.n.f17014i
            java.lang.Object r6 = r12.y(r6)
            N8.q r6 = (N8.q) r6
            N8.d r16 = r6.getMetricImpressionLogger()
            java.lang.String r17 = r4.getId()
            kotlin.jvm.internal.F r6 = new kotlin.jvm.internal.F
            r6.<init>()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            O0.i$a r9 = O0.i.a.f14365a
            r10 = 1
            r11 = 0
            if (r1 != 0) goto L9d
        L95:
            r3 = r8
            r14 = r9
            r5 = r11
            r13 = r12
            r26 = 0
            goto L201
        L9d:
            int r13 = r1.intValue()
            r14 = 391(0x187, float:5.48E-43)
            if (r13 != r14) goto L95
            r1 = 522630935(0x1f26b717, float:3.5303316E-20)
            r12.P(r1)
            com.apple.android.music.mediaapi.models.Link[] r1 = r4.getLinks()
            if (r1 == 0) goto Lb6
            java.util.List r1 = p042bi.n.m0(r1)
            goto Lb7
        Lb6:
            r1 = 0
        Lb7:
            r13 = r1
            java.util.Collection r13 = (java.util.Collection) r13
            if (r13 == 0) goto Lc2
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto Lc6
        Lc2:
            r14 = r9
            r13 = r12
            goto L1fb
        Lc6:
            java.lang.String r13 = r4.getTitle()
            r14 = 709600593(0x2a4ba551, float:1.8087378E-13)
            r12.P(r14)
            if (r13 == 0) goto Lfe
            z0.E1 r14 = Rb.n.f17008c
            java.lang.Object r14 = r12.y(r14)
            bc.l r14 = (p036bc.l) r14
            float r14 = r14.f35817b
            r15 = 0
            r26 = 0
            r5 = 2
            O0.i r5 = S.O0.h(r9, r14, r15, r5)
            r14 = 24576(0x6000, float:3.4438E-41)
            r15 = 44
            r18 = r10
            r10 = 0
            r19 = r11
            r11 = 0
            r20 = r9
            r9 = r13
            r13 = r12
            r12 = 0
            r24 = r8
            r18 = r20
            r8 = r5
            r5 = r19
            Sb.Z3.a(r8, r9, r10, r11, r12, r13, r14, r15)
            goto L106
        Lfe:
            r24 = r8
            r18 = r9
            r5 = r11
            r13 = r12
            r26 = 0
        L106:
            r13.J()
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r13.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            r20 = 0
            r23 = 14
            r21 = 0
            r22 = 0
            r19 = r8
            O0.i r8 = S.O0.j(r18, r19, r20, r21, r22, r23)
            r14 = r18
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r10 = O0.c.a.f14350m
            S.z r9 = S.C2099x.a(r9, r10, r13, r5)
            long r10 = r13.m()
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r13.q()
            O0.i r8 = O0.h.c(r8, r13)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r15 = r13.k()
            if (r15 == 0) goto L1f7
            r13.G()
            boolean r15 = r13.g()
            if (r15 == 0) goto L155
            r13.H(r12)
            goto L158
        L155:
            r13.r()
        L158:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r12, r13)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r9, r13)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r9, r13)
            r8 = -678115255(0xffffffffd794c849, float:-3.2717588E14)
            r13.P(r8)
            r8 = r1
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r15 = r8.iterator()
            r11 = r5
        L183:
            boolean r8 = r15.hasNext()
            if (r8 == 0) goto L1f0
            java.lang.Object r8 = r15.next()
            int r18 = r11 + 1
            if (r11 < 0) goto L1ec
            com.apple.android.music.mediaapi.models.Link r8 = (com.apple.android.music.mediaapi.models.Link) r8
            java.lang.String r8 = r8.getLabel()
            java.lang.String r9 = java.lang.String.valueOf(r8)
            if (r11 <= 0) goto L19f
            r10 = 1
            goto L1a0
        L19f:
            r10 = r5
        L1a0:
            r8 = 911439053(0x365374cd, float:3.1509437E-6)
            r13.P(r8)
            r8 = r2 & 112(0x70, float:1.57E-43)
            if (r8 != r3) goto L1ac
            r8 = 1
            goto L1ad
        L1ac:
            r8 = r5
        L1ad:
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r12 = r0.f14879e
            boolean r19 = r13.O(r12)
            r8 = r8 | r19
            boolean r19 = r13.e(r11)
            r8 = r8 | r19
            boolean r19 = r13.C(r1)
            r8 = r8 | r19
            java.lang.Object r3 = r13.A()
            if (r8 != 0) goto L1cc
            r8 = r24
            if (r3 != r8) goto L1d6
            goto L1ce
        L1cc:
            r8 = r24
        L1ce:
            O9.i r3 = new O9.i
            r3.<init>(r12, r11, r1, r7)
            r13.t(r3)
        L1d6:
            r11 = r3
            oi.a r11 = (p308oi.a) r11
            r13.J()
            r24 = r8
            r8 = 0
            r12 = r13
            r13 = 0
            r3 = r24
            Vb.G.a(r8, r9, r10, r11, r12, r13)
            r13 = r12
            r11 = r18
            r3 = 32
            goto L183
        L1ec:
            p042bi.o.z()
            throw r26
        L1f0:
            r13.J()
            r13.u()
            goto L1fb
        L1f7:
            Nj.K.g()
            throw r26
        L1fb:
            r13.J()
            r5 = r6
            goto L372
        L201:
            r2 = 524315320(0x1f406ab8, float:4.0745857E-20)
            r13.P(r2)
            java.lang.String r2 = "contents"
            if (r1 != 0) goto L20c
            goto L214
        L20c:
            int r8 = r1.intValue()
            r9 = 385(0x181, float:5.4E-43)
            if (r8 == r9) goto L230
        L214:
            if (r1 != 0) goto L217
            goto L220
        L217:
            int r1 = r1.intValue()
            r8 = 316(0x13c, float:4.43E-43)
            if (r1 != r8) goto L220
            goto L230
        L220:
            java.util.Map r1 = r4.getRelationships()
            if (r1 == 0) goto L22d
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            goto L23e
        L22d:
            r1 = r26
            goto L23e
        L230:
            java.util.Map r1 = r4.getRelationships()
            if (r1 == 0) goto L22d
            java.lang.String r8 = "children"
            java.lang.Object r1 = r1.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
        L23e:
            if (r1 == 0) goto L245
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r1.getEntities()
            goto L247
        L245:
            r8 = r26
        L247:
            if (r8 == 0) goto L2a1
            int r9 = r8.length
            if (r9 != 0) goto L24d
            goto L2a1
        L24d:
            java.lang.Object r9 = p042bi.n.S(r8)
            boolean r9 = r9 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r9 != 0) goto L25a
            java.util.List r2 = p042bi.n.m0(r8)
            goto L2a3
        L25a:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r10 = r8.length
            r11 = r5
        L261:
            if (r11 >= r10) goto L29f
            r12 = r8[r11]
            java.util.Map r15 = r12.getRelationships()
            if (r15 == 0) goto L280
            java.lang.Object r15 = r15.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = (com.apple.android.music.mediaapi.models.internals.Relationship) r15
            if (r15 == 0) goto L280
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = r15.getEntities()
            if (r15 == 0) goto L280
            java.lang.Object r15 = p042bi.n.S(r15)
            com.apple.android.music.mediaapi.models.MediaEntity r15 = (com.apple.android.music.mediaapi.models.MediaEntity) r15
            goto L282
        L280:
            r15 = r26
        L282:
            if (r15 != 0) goto L299
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r12.getAttributes()
            if (r15 == 0) goto L29c
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r12.getAttributes()
            if (r15 == 0) goto L295
            com.apple.android.music.mediaapi.models.Link r15 = r15.getLink()
            goto L297
        L295:
            r15 = r26
        L297:
            if (r15 == 0) goto L29c
        L299:
            r9.add(r12)
        L29c:
            int r11 = r11 + 1
            goto L261
        L29f:
            r2 = r9
            goto L2a3
        L2a1:
            r2 = r26
        L2a3:
            if (r1 == 0) goto L2b6
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r1.getMeta()
            if (r1 == 0) goto L2b6
            com.apple.android.music.mediaapi.models.internals.Metrics r1 = r1.getMetrics()
            if (r1 == 0) goto L2b6
            java.lang.String r1 = r1.getRecoId()
            goto L2b8
        L2b6:
            r1 = r26
        L2b8:
            r6.f62969a = r1
            java.lang.String r1 = r4.getDisplayStyle()
            java.lang.String r8 = "expanded"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r8)
            java.util.Map r8 = r4.getRelationships()
            if (r8 == 0) goto L2e1
            java.lang.String r9 = "room"
            java.lang.Object r8 = r8.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto L2e1
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            if (r8 == 0) goto L2e1
            java.lang.Object r8 = p042bi.n.S(r8)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            goto L2e3
        L2e1:
            r8 = r26
        L2e3:
            r9 = 709673554(0x2a4cc252, float:1.8186258E-13)
            r13.P(r9)
            if (r8 == 0) goto L319
            r9 = 709674810(0x2a4cc73a, float:1.818796E-13)
            r13.P(r9)
            oi.p<com.apple.android.music.mediaapi.models.MediaEntity, java.lang.Boolean, kotlin.Unit> r9 = r0.f14876b
            boolean r10 = r13.O(r9)
            boolean r11 = r13.C(r8)
            r10 = r10 | r11
            boolean r11 = r13.c(r1)
            r10 = r10 | r11
            java.lang.Object r11 = r13.A()
            if (r10 != 0) goto L309
            if (r11 != r3) goto L311
        L309:
            O9.j r11 = new O9.j
            r11.<init>(r9, r8, r1)
            r13.t(r11)
        L311:
            r3 = r11
            oi.a r3 = (p308oi.a) r3
            r13.J()
            r8 = r3
            goto L31b
        L319:
            r8 = r26
        L31b:
            r13.J()
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L329
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L32b
        L329:
            r5 = r6
            goto L36f
        L32b:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r4.getAttributes()
            if (r3 == 0) goto L33a
            java.lang.String[] r3 = r3.getResourceTypes()
            if (r3 == 0) goto L33a
            int r11 = r3.length
        L338:
            r3 = 1
            goto L33c
        L33a:
            r11 = r5
            goto L338
        L33c:
            if (r11 <= r3) goto L340
            r10 = r3
            goto L341
        L340:
            r10 = r5
        L341:
            if (r10 == 0) goto L346
            Zb.g r5 = r0.f14877c
            goto L348
        L346:
            Zb.g r5 = r0.f14878d
        L348:
            z0.E1 r9 = Rb.n.f17013h
            z0.P0 r12 = r9.b(r5)
            r18 = r3
            O9.m r3 = new O9.m
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r9 = r0.f14879e
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r11 = r0.f14880f
            r5 = r2
            r10 = r7
            r0 = r18
            r7 = r6
            r6 = r4
            r4 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r4 = r6
            r5 = r7
            r7 = r10
            r1 = -1460211627(0xffffffffa8f6f055, float:-2.7415714E-14)
            H0.h r0 = H0.i.c(r1, r0, r3, r13)
            r1 = 56
            p506z0.F.a(r12, r0, r13, r1)
        L36f:
            r13.J()
        L372:
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r13.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35823h
            O0.i r0 = S.C2062f1.f(r14, r0)
            E1.M.c(r0, r13)
            if (r16 == 0) goto L398
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            T r1 = r5.f62969a
            O9.n r3 = new O9.n
            r9 = 0
            r8 = r16
            r6 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9)
            p506z0.V.e(r6, r0, r1, r3, r13)
        L398:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
