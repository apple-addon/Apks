package Zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Zb.g {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.lockupfactory.MixedContentLockupFactory$Lockup$2$1", f = "MixedContentLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f28310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f28311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Zb.n f28312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f28313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f28314e;

        public a(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, Zb.n r3, int r4, N8.d r5, kotlin.coroutines.Continuation<? super Zb.n.a> r6) {
                r0 = this;
                r0.f28310a = r1
                r0.f28311b = r2
                r0.f28312c = r3
                r0.f28313d = r4
                r0.f28314e = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                Zb.n$a r0 = new Zb.n$a
                int r4 = r7.f28313d
                N8.d r5 = r7.f28314e
                java.lang.String r1 = r7.f28310a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f28311b
                Zb.n r3 = r7.f28312c
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Zb.n$a r0 = (Zb.n.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f28311b
                java.lang.String r0 = r15.getId()
                Zb.n r1 = r14.f28312c
                r1.getClass()
                boolean r1 = r15 instanceof com.apple.android.music.mediaapi.models.LinkMediaEntity
                if (r1 == 0) goto L18
                java.lang.String r1 = "link"
            L16:
                r2 = r1
                goto L1b
            L18:
                java.lang.String r1 = "ShelfItem"
                goto L16
            L1b:
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                java.lang.String r5 = r15.getTitle()
                r11 = 0
                r12 = 0
                int r1 = r14.f28313d
                java.lang.String r6 = r14.f28310a
                r8 = 0
                r9 = 0
                N8.d r10 = r14.f28314e
                r13 = 6656(0x1a00, float:9.327E-42)
                r7 = r6
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    @Override // Zb.g
    public final void a(O0.i r34, int r35, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r36, W8.d r37, boolean r38, java.lang.String r39, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r40, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r41, boolean r42, p506z0.InterfaceC6988n r43, int r44) {
            r33 = this;
            r5 = r33
            r4 = r35
            r3 = r36
            r2 = r40
            r9 = r41
            r10 = r43
            java.lang.String r0 = "modifier"
            r6 = r34
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "gridType"
            r1 = r37
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -444150287(0xffffffffe586cdf1, float:-7.957451E22)
            r10.P(r0)
            java.lang.Object r0 = r3.get(r4)
            r19 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r19 = (com.apple.android.music.mediaapi.models.MediaEntity) r19
            z0.E1 r0 = p312p1.C5675o0.l
            java.lang.Object r0 = r10.y(r0)
            d1.a r0 = (p069d1.a) r0
            java.lang.String r1 = r19.getType()
            java.lang.String r7 = r19.getArtworkBGColor()
            if (r7 == 0) goto L58
            int r7 = com.apple.android.music.utils.F.o(r7)
            long r11 = F3.m.c(r7)
            V0.y r7 = new V0.y
            r7.<init>(r11)
            r11 = r7
            goto L59
        L58:
            r11 = 0
        L59:
            r7 = -1931897904(0xffffffff8cd993d0, float:-3.3523105E-31)
            r10.P(r7)
            java.lang.Object r7 = r10.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r12) goto L6b
            Q.l r7 = H4.b.b(r10)
        L6b:
            Q.k r7 = (Q.k) r7
            r10.J()
            r13 = -1931904026(0xffffffff8cd97be6, float:-3.3508712E-31)
            r10.P(r13)
            boolean r13 = r10.C(r0)
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r15 = r44 & r14
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r15 = r15 ^ r16
            r8 = 8388608(0x800000, float:1.1754944E-38)
            r23 = 1
            r24 = 0
            if (r15 <= r8) goto L90
            boolean r17 = r10.O(r9)
            if (r17 != 0) goto L93
        L90:
            r17 = r14
            goto L96
        L93:
            r17 = r14
            goto L9a
        L96:
            r14 = r44 & r16
            if (r14 != r8) goto L9d
        L9a:
            r14 = r23
            goto L9f
        L9d:
            r14 = r24
        L9f:
            r13 = r13 | r14
            r14 = r44 & 112(0x70, float:1.57E-43)
            r14 = r14 ^ 48
            r18 = r13
            r13 = 32
            if (r14 <= r13) goto Lb0
            boolean r20 = r10.e(r4)
            if (r20 != 0) goto Lb4
        Lb0:
            r8 = r44 & 48
            if (r8 != r13) goto Lb7
        Lb4:
            r8 = r23
            goto Lb9
        Lb7:
            r8 = r24
        Lb9:
            r8 = r18 | r8
            boolean r18 = r10.C(r3)
            r8 = r8 | r18
            java.lang.Object r13 = r10.A()
            if (r8 != 0) goto Lc9
            if (r13 != r12) goto Ld1
        Lc9:
            Zb.h r13 = new Zb.h
            r13.<init>(r0, r9, r4, r3)
            r10.t(r13)
        Ld1:
            oi.a r13 = (p308oi.a) r13
            r10.J()
            r0 = -1931910167(0xffffffff8cd963e9, float:-3.3494275E-31)
            r10.P(r0)
            boolean r0 = r10.O(r1)
            r8 = 3670016(0x380000, float:5.142788E-39)
            r21 = r44 & r8
            r22 = 1572864(0x180000, float:2.204052E-39)
            r25 = r8
            r8 = r21 ^ r22
            r21 = r0
            r0 = 1048576(0x100000, float:1.469368E-39)
            if (r8 <= r0) goto Lf6
            boolean r8 = r10.O(r2)
            if (r8 != 0) goto Lfa
        Lf6:
            r8 = r44 & r22
            if (r8 != r0) goto Lfd
        Lfa:
            r0 = r23
            goto Lff
        Lfd:
            r0 = r24
        Lff:
            r0 = r21 | r0
            r8 = 32
            if (r14 <= r8) goto L10f
            boolean r18 = r10.e(r4)
            if (r18 != 0) goto L10c
            goto L10f
        L10c:
            r21 = r0
            goto L115
        L10f:
            r21 = r0
            r0 = r44 & 48
            if (r0 != r8) goto L118
        L115:
            r0 = r23
            goto L11a
        L118:
            r0 = r24
        L11a:
            r0 = r21 | r0
            boolean r8 = r10.C(r3)
            r0 = r0 | r8
            r8 = 1879048192(0x70000000, float:1.5845633E29)
            r21 = r44 & r8
            r26 = 805306368(0x30000000, float:4.656613E-10)
            r22 = r8
            r8 = r21 ^ r26
            r27 = r13
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            if (r8 <= r13) goto L137
            boolean r28 = r10.O(r5)
            if (r28 != 0) goto L13a
        L137:
            r28 = r0
            goto L13d
        L13a:
            r28 = r0
            goto L141
        L13d:
            r0 = r44 & r26
            if (r0 != r13) goto L144
        L141:
            r0 = r23
            goto L146
        L144:
            r0 = r24
        L146:
            r0 = r28 | r0
            java.lang.Object r13 = r10.A()
            if (r0 != 0) goto L154
            if (r13 != r12) goto L151
            goto L154
        L151:
            r0 = r13
            r13 = r4
            goto L162
        L154:
            Zb.i r0 = new Zb.i
            r32 = r4
            r4 = r3
            r3 = r32
            r0.<init>(r1, r2, r3, r4, r5)
            r13 = r3
            r10.t(r0)
        L162:
            oi.a r0 = (p308oi.a) r0
            r10.J()
            r3 = 0
            r4 = 0
            r2 = r7
            r7 = 444(0x1bc, float:6.22E-43)
            r1 = r6
            r5 = r27
            r6 = r0
            r0 = r36
            O0.i r1 = K.U.d(r1, r2, r3, r4, r5, r6, r7)
            r2 = r0
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L188:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L19c
            java.lang.Object r4 = r2.next()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.String r4 = r4.getType()
            r3.add(r4)
            goto L188
        L19c:
            java.util.Set r2 = p042bi.v.R0(r3)
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r4 = r3.getType()
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto L1bb
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r4 = r4.getType()
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto L1bb
            r4 = r23
            goto L1bd
        L1bb:
            r4 = r24
        L1bd:
            java.lang.String r5 = r3.getType()
            boolean r5 = r2.contains(r5)
            if (r5 == 0) goto L1d6
            com.apple.android.music.mediaapi.models.Type r5 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r5 = r5.getType()
            boolean r5 = r2.contains(r5)
            if (r5 == 0) goto L1d6
            r5 = r23
            goto L1d8
        L1d6:
            r5 = r24
        L1d8:
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.CURATORS
            java.lang.String r6 = r6.getType()
            boolean r6 = r2.contains(r6)
            if (r6 == 0) goto L1f3
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.APPLE_CURATORS
            java.lang.String r6 = r6.getType()
            boolean r6 = r2.contains(r6)
            if (r6 == 0) goto L1f3
            r6 = r23
            goto L1f5
        L1f3:
            r6 = r24
        L1f5:
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r7 = r7.getType()
            boolean r7 = r2.contains(r7)
            if (r7 == 0) goto L210
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.APPLE_CURATORS
            java.lang.String r7 = r7.getType()
            boolean r7 = r2.contains(r7)
            if (r7 == 0) goto L210
            r7 = r23
            goto L212
        L210:
            r7 = r24
        L212:
            com.apple.android.music.mediaapi.models.Type r27 = com.apple.android.music.mediaapi.models.Type.UPLOADED_VIDEOS
            r34 = r1
            java.lang.String r1 = r27.getType()
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L22f
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r1 = r1.getType()
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L22f
            r1 = r23
            goto L231
        L22f:
            r1 = r24
        L231:
            if (r4 != 0) goto L241
            if (r5 == 0) goto L236
            goto L241
        L236:
            r0 = r34
            r31 = r8
            r4 = r11
            r29 = r12
            r30 = r14
            goto L360
        L241:
            if (r42 == 0) goto L236
            r1 = 241569015(0xe660cf7, float:2.8355931E-30)
            r10.P(r1)
            java.lang.String r1 = r19.getType()
            java.lang.String r2 = r3.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L287
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r19.getAttributes()
            if (r2 == 0) goto L262
            java.lang.String r2 = r2.getStreamingRadioSubType()
            goto L263
        L262:
            r2 = 0
        L263:
            java.lang.String r3 = "Episode"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L282
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r19.getAttributes()
            if (r2 == 0) goto L27d
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
            if (r2 == 0) goto L27d
            java.lang.String r2 = r2.getName()
            if (r2 != 0) goto L28b
        L27d:
            java.lang.String r2 = r19.getTitle()
            goto L28b
        L282:
            java.lang.String r2 = r19.getTitle()
            goto L28b
        L287:
            java.lang.String r2 = r19.getTitle()
        L28b:
            if (r1 == 0) goto L2ba
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r19.getAttributes()
            if (r3 == 0) goto L29e
            java.lang.Boolean r3 = r3.isLive()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            goto L2a0
        L29e:
            r3 = r24
        L2a0:
            if (r3 == 0) goto L2a7
            java.lang.String r3 = r19.getSubtitle()
            goto L2be
        L2a7:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r19.getAttributes()
            if (r3 == 0) goto L2b8
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r3 = r3.getEditorialNotes()
            if (r3 == 0) goto L2b8
            java.lang.String r3 = r3.getShort()
            goto L2be
        L2b8:
            r3 = 0
            goto L2be
        L2ba:
            java.lang.String r3 = r19.getSubtitle()
        L2be:
            if (r1 == 0) goto L2d1
            java.lang.String r1 = r19.getSubtitle()
            if (r1 == 0) goto L2d1
            java.lang.String r4 = p300oa.g.b(r19)
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L2d1
            goto L2d2
        L2d1:
            r1 = 0
        L2d2:
            java.lang.String r4 = r19.getImageUrl()
            int r5 = com.apple.android.music.utils.C4170q0.c(r19)
            boolean r6 = r19.isExplicit()
            r7 = -1931842978(0xffffffff8cda6a5e, float:-3.3652236E-31)
            r10.P(r7)
            r7 = 8388608(0x800000, float:1.1754944E-38)
            if (r15 <= r7) goto L2ee
            boolean r15 = r10.O(r9)
            if (r15 != 0) goto L2f2
        L2ee:
            r15 = r44 & r16
            if (r15 != r7) goto L2f7
        L2f2:
            r15 = r23
        L2f4:
            r7 = 32
            goto L2fa
        L2f7:
            r15 = r24
            goto L2f4
        L2fa:
            if (r14 <= r7) goto L306
            boolean r16 = r10.e(r13)
            if (r16 != 0) goto L303
            goto L306
        L303:
            r37 = r1
            goto L30c
        L306:
            r37 = r1
            r1 = r44 & 48
            if (r1 != r7) goto L30f
        L30c:
            r1 = r23
            goto L311
        L30f:
            r1 = r24
        L311:
            r1 = r1 | r15
            boolean r15 = r10.C(r0)
            r1 = r1 | r15
            java.lang.Object r15 = r10.A()
            if (r1 != 0) goto L31f
            if (r15 != r12) goto L327
        L31f:
            Zb.j r15 = new Zb.j
            r15.<init>(r13, r0, r9)
            r10.t(r15)
        L327:
            oi.a r15 = (p308oi.a) r15
            r10.J()
            int r0 = r44 << 15
            r16 = r0 & r22
            r0 = r8
            r8 = 0
            r13 = 0
            r1 = r2
            r2 = r3
            r3 = 0
            r9 = r14
            r14 = r6
            r6 = 0
            r18 = r7
            r7 = 0
            r17 = 3072(0xc00, float:4.305E-42)
            r20 = r18
            r18 = 456(0x1c8, float:6.39E-43)
            r29 = r10
            r10 = r5
            r5 = r11
            r11 = r15
            r15 = r29
            r31 = r0
            r30 = r9
            r29 = r12
            r0 = r34
            r12 = r37
            r9 = r38
            Vb.D.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r10 = r15
            r10.J()
        L35c:
            r34 = r19
            goto L420
        L360:
            if (r6 == 0) goto L38e
            if (r42 != 0) goto L38e
            r1 = 242606895(0xe75e32f, float:3.0307966E-30)
            r10.P(r1)
            java.lang.String r2 = r19.getTitle()
            java.lang.String r3 = r19.getImageUrl()
            int r7 = com.apple.android.music.utils.C4170q0.c(r19)
            boolean r8 = r19.isFavorite()
            r12 = 0
            r14 = 0
            r1 = 0
            r5 = 0
            r6 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = 7778(0x1e62, float:1.09E-41)
            r13 = r43
            Vb.C2564b.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r10 = r13
            r10.J()
            goto L35c
        L38e:
            if (r7 != 0) goto L392
            if (r1 == 0) goto L397
        L392:
            r12 = r44
            r5 = r19
            goto L3d5
        L397:
            r1 = 243647410(0xe85c3b2, float:3.297548E-30)
            r10.P(r1)
            java.lang.Object r1 = p042bi.v.d0(r36)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 != 0) goto L3a8
            r6 = r19
            goto L3a9
        L3a8:
            r6 = r1
        L3a9:
            r12 = r44
            r1 = r12 & 1008(0x3f0, float:1.413E-42)
            int r2 = r12 >> 6
            r2 = r2 & r25
            r1 = r1 | r2
            int r2 = r12 << 9
            r2 = r2 & r17
            r1 = r1 | r2
            int r2 = r12 << 3
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r3
            r1 = r1 | r2
            r11 = r1 | r21
            r2 = r35
            r3 = r36
            r8 = r38
            r7 = r42
            r1 = r0
            r5 = r19
            r0 = r33
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10.J()
            r34 = r5
            goto L420
        L3d5:
            r1 = 243078033(0xe7d1391, float:3.1194079E-30)
            r10.P(r1)
            java.lang.String r3 = r5.getTitle()
            r8 = r4
            java.lang.String r4 = r5.getSubtitle()
            java.lang.String r6 = r5.getImageUrl()
            int r13 = com.apple.android.music.utils.C4170q0.c(r5)
            boolean r11 = r5.isExplicit()
            boolean r12 = r5.isFavorite()
            r18 = 0
            r20 = 805306368(0x30000000, float:4.656613E-10)
            r1 = 0
            r2 = 0
            r7 = r5
            r5 = 0
            r9 = r7
            r7 = 0
            r14 = r9
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r15 = r14
            r14 = 0
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r19 = r17
            r17 = 0
            r21 = 0
            r22 = 509094(0x7c4a6, float:7.13393E-40)
            r34 = r19
            r19 = r43
            Vb.x0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r10 = r19
            r10.J()
        L420:
            z0.E1 r0 = Rb.n.f17014i
            java.lang.Object r0 = r10.y(r0)
            N8.q r0 = (N8.q) r0
            N8.d r5 = r0.getMetricImpressionLogger()
            java.lang.String r7 = r34.getId()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r35)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r42)
            r0 = -1931778860(0xffffffff8cdb64d4, float:-3.3802976E-31)
            r10.P(r0)
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r44 & r0
            r1 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 ^ r1
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r0 <= r2) goto L452
            r0 = r39
            boolean r3 = r10.O(r0)
            if (r3 != 0) goto L458
            goto L454
        L452:
            r0 = r39
        L454:
            r1 = r44 & r1
            if (r1 != r2) goto L45d
        L458:
            r1 = r23
        L45a:
            r14 = r34
            goto L460
        L45d:
            r1 = r24
            goto L45a
        L460:
            boolean r2 = r10.C(r14)
            r1 = r1 | r2
            r2 = r31
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            if (r2 <= r3) goto L474
            r2 = r33
            boolean r4 = r10.O(r2)
            if (r4 != 0) goto L47a
            goto L476
        L474:
            r2 = r33
        L476:
            r4 = r44 & r26
            if (r4 != r3) goto L47d
        L47a:
            r3 = r23
            goto L47f
        L47d:
            r3 = r24
        L47f:
            r1 = r1 | r3
            r3 = r30
            r4 = 32
            r13 = r35
            if (r3 <= r4) goto L48e
            boolean r3 = r10.e(r13)
            if (r3 != 0) goto L495
        L48e:
            r3 = r44 & 48
            if (r3 != r4) goto L493
            goto L495
        L493:
            r23 = r24
        L495:
            r1 = r1 | r23
            boolean r3 = r10.C(r5)
            r1 = r1 | r3
            java.lang.Object r3 = r10.A()
            if (r1 != 0) goto L4a6
            r1 = r29
            if (r3 != r1) goto L4b5
        L4a6:
            Zb.n$a r0 = new Zb.n$a
            r6 = 0
            r1 = r39
            r3 = r2
            r4 = r13
            r2 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10.t(r0)
            r3 = r0
        L4b5:
            oi.p r3 = (p308oi.p) r3
            r10.J()
            p506z0.V.e(r7, r8, r9, r3, r10)
            r10.J()
            return
    }

    public final void b(O0.i r36, int r37, java.util.List r38, V0.C2558y r39, com.apple.android.music.mediaapi.models.MediaEntity r40, com.apple.android.music.mediaapi.models.MediaEntity r41, boolean r42, boolean r43, p308oi.p r44, p506z0.InterfaceC6988n r45, int r46) {
            r35 = this;
            r3 = r37
            r4 = r38
            r6 = r40
            r8 = r42
            r10 = r44
            r11 = r46
            r0 = 560933474(0x216f2a62, float:8.1032443E-19)
            r1 = r45
            z0.q r0 = r1.i(r0)
            r1 = r11 & 6
            r12 = r36
            if (r1 != 0) goto L26
            boolean r1 = r0.O(r12)
            if (r1 == 0) goto L23
            r1 = 4
            goto L24
        L23:
            r1 = 2
        L24:
            r1 = r1 | r11
            goto L27
        L26:
            r1 = r11
        L27:
            r2 = r11 & 48
            if (r2 != 0) goto L37
            boolean r2 = r0.e(r3)
            if (r2 == 0) goto L34
            r2 = 32
            goto L36
        L34:
            r2 = 16
        L36:
            r1 = r1 | r2
        L37:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L47
            boolean r2 = r0.C(r4)
            if (r2 == 0) goto L44
            r2 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r2 = 128(0x80, float:1.8E-43)
        L46:
            r1 = r1 | r2
        L47:
            r2 = r11 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L5a
            r2 = r39
            boolean r7 = r0.O(r2)
            if (r7 == 0) goto L56
            r7 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r7 = 1024(0x400, float:1.435E-42)
        L58:
            r1 = r1 | r7
            goto L5c
        L5a:
            r2 = r39
        L5c:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L6c
            boolean r7 = r0.C(r6)
            if (r7 == 0) goto L69
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r7 = 8192(0x2000, float:1.148E-41)
        L6b:
            r1 = r1 | r7
        L6c:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r11
            if (r7 != 0) goto L80
            r7 = r41
            boolean r9 = r0.C(r7)
            if (r9 == 0) goto L7c
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L7e
        L7c:
            r9 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r1 = r1 | r9
            goto L82
        L80:
            r7 = r41
        L82:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r11
            if (r9 != 0) goto L93
            boolean r9 = r0.c(r8)
            if (r9 == 0) goto L90
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto L92
        L90:
            r9 = 524288(0x80000, float:7.34684E-40)
        L92:
            r1 = r1 | r9
        L93:
            r9 = 12582912(0xc00000, float:1.7632415E-38)
            r9 = r9 & r11
            if (r9 != 0) goto La7
            r9 = r43
            boolean r13 = r0.c(r9)
            if (r13 == 0) goto La3
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto La5
        La3:
            r13 = 4194304(0x400000, float:5.877472E-39)
        La5:
            r1 = r1 | r13
            goto La9
        La7:
            r9 = r43
        La9:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 & r11
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            if (r13 != 0) goto Lbb
            boolean r13 = r0.C(r10)
            if (r13 == 0) goto Lb8
            r13 = r14
            goto Lba
        Lb8:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        Lba:
            r1 = r1 | r13
        Lbb:
            r13 = 38347923(0x2492493, float:1.4777644E-37)
            r13 = r13 & r1
            r15 = 38347922(0x2492492, float:1.4777643E-37)
            if (r13 != r15) goto Ld0
            boolean r13 = r0.j()
            if (r13 != 0) goto Lcb
            goto Ld0
        Lcb:
            r0.I()
            goto L4d5
        Ld0:
            java.lang.String r13 = r7.getType()
            com.apple.android.music.mediaapi.models.Type r15 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r15 = r15.getType()
            boolean r15 = kotlin.jvm.internal.l.c(r13, r15)
            r5 = 0
            r16 = 1879048192(0x70000000, float:1.5845633E29)
            r17 = 458752(0x70000, float:6.42848E-40)
            if (r15 == 0) goto L16b
            r13 = -1298991441(0xffffffffb292f6af, float:-1.7108816E-8)
            r0.P(r13)
            if (r8 == 0) goto L12b
            r13 = -1298960906(0xffffffffb2936df6, float:-1.7163057E-8)
            r0.P(r13)
            java.lang.String r13 = r6.getTitle()
            r15 = r16
            java.lang.String r16 = r6.getImageUrl()
            a0.g r19 = p003a0.h.f28635a
            boolean r22 = r6.isFavorite()
            int r23 = com.apple.android.music.utils.C4170q0.c(r6)
            r14 = r1 & 14
            int r1 = r1 << 6
            r17 = r1 & r17
            r14 = r14 | r17
            r1 = r1 & r15
            r26 = r14 | r1
            r20 = 0
            r24 = 1
            r14 = 0
            r15 = 0
            r18 = 0
            r27 = 384(0x180, float:5.38E-43)
            r28 = 332(0x14c, float:4.65E-43)
            r25 = r0
            r17 = r2
            r21 = r9
            Vb.L.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r0.Y(r5)
            goto L166
        L12b:
            r2 = -1298397016(0xffffffffb29c08a8, float:-1.8164727E-8)
            r0.P(r2)
            java.lang.String r14 = r6.getTitle()
            java.lang.String r15 = r6.getImageUrl()
            int r19 = com.apple.android.music.utils.C4170q0.c(r6)
            boolean r20 = r6.isFavorite()
            r2 = r1 & 14
            int r1 = r1 << 3
            r9 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r9
            r26 = r2 | r1
            r23 = 0
            r24 = 0
            r13 = 0
            r17 = 0
            r18 = 0
            r21 = 0
            r22 = 0
            r27 = 7778(0x1e62, float:1.09E-41)
            r12 = r36
            r16 = r39
            r25 = r0
            Vb.C2564b.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r0.Y(r5)
        L166:
            r0.Y(r5)
            goto L4d5
        L16b:
            r15 = r16
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r13, r2)
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r16 = 1
            if (r2 == 0) goto L220
            r2 = -1297917725(0xffffffffb2a358e3, float:-1.9016118E-8)
            r0.P(r2)
            java.lang.String r15 = r6.getTitle()
            r2 = r16
            java.lang.String r16 = r6.getSubtitle()
            java.lang.String r19 = r6.getImageUrl()
            boolean r24 = r6.isFavorite()
            boolean r25 = r6.isExplicit()
            java.lang.String r13 = r6.getId()
            gc.d r17 = p144gc.d.d()
            r18 = r2
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r2 = r0.y(r2)
            android.content.Context r2 = (android.content.Context) r2
            r17.getClass()
            boolean r2 = p144gc.d.c(r2)
            r2 = r2 ^ 1
            boolean r26 = p338q8.G0.F(r6, r2)
            int r27 = com.apple.android.music.utils.C4170q0.c(r6)
            r2 = 789438826(0x2f0de16a, float:1.2903958E-10)
            r0.P(r2)
            r2 = r1 & r12
            if (r2 != r14) goto L1cb
            r2 = r18
            goto L1cc
        L1cb:
            r2 = r5
        L1cc:
            r14 = r1 & 112(0x70, float:1.57E-43)
            r20 = r12
            r12 = 32
            if (r14 != r12) goto L1d5
            goto L1d7
        L1d5:
            r18 = r5
        L1d7:
            r2 = r2 | r18
            boolean r12 = r0.C(r4)
            r2 = r2 | r12
            java.lang.Object r12 = r0.A()
            if (r2 != 0) goto L1e6
            if (r12 != r9) goto L1ee
        L1e6:
            Zb.k r12 = new Zb.k
            r12.<init>(r3, r4, r10)
            r0.t(r12)
        L1ee:
            r28 = r12
            oi.a r28 = (p308oi.a) r28
            r0.Y(r5)
            r2 = r1 & 14
            int r9 = r1 << 15
            r9 = r9 & r20
            r31 = r2 | r9
            int r1 = r1 >> 18
            r32 = r1 & 112(0x70, float:1.57E-43)
            r22 = 0
            r29 = 0
            r14 = r13
            r13 = 0
            r17 = 0
            r18 = 0
            r21 = 0
            r33 = 394850(0x60662, float:5.53303E-40)
            r12 = r36
            r20 = r39
            r23 = r43
            r30 = r0
            Vb.J0.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r0.Y(r5)
            goto L4d5
        L220:
            r20 = r12
            r18 = r16
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r12 = r2.getType()
            boolean r12 = kotlin.jvm.internal.l.c(r13, r12)
            if (r12 == 0) goto L3d4
            r12 = -1296926779(0xffffffffb2b277c5, float:-2.0776392E-8)
            r0.P(r12)
            if (r8 == 0) goto L340
            r13 = -1296903374(0xffffffffb2b2d332, float:-2.0817968E-8)
            r0.P(r13)
            java.lang.String r13 = r6.getType()
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r13, r2)
            if (r2 == 0) goto L27d
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r6.getAttributes()
            if (r13 == 0) goto L257
            java.lang.String r13 = r13.getStreamingRadioSubType()
            goto L258
        L257:
            r13 = 0
        L258:
            java.lang.String r12 = "Episode"
            boolean r12 = kotlin.jvm.internal.l.c(r13, r12)
            if (r12 == 0) goto L277
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r6.getAttributes()
            if (r12 == 0) goto L272
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r12 = r12.getEditorialNotes()
            if (r12 == 0) goto L272
            java.lang.String r12 = r12.getName()
            if (r12 != 0) goto L27b
        L272:
            java.lang.String r12 = r6.getTitle()
            goto L27b
        L277:
            java.lang.String r12 = r6.getTitle()
        L27b:
            r13 = r12
            goto L282
        L27d:
            java.lang.String r12 = r6.getTitle()
            goto L27b
        L282:
            if (r2 == 0) goto L2b4
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r6.getAttributes()
            if (r12 == 0) goto L297
            java.lang.Boolean r12 = r12.isLive()
            r19 = r15
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            boolean r12 = kotlin.jvm.internal.l.c(r12, r15)
            goto L29a
        L297:
            r19 = r15
            r12 = r5
        L29a:
            if (r12 == 0) goto L2a1
            java.lang.String r12 = r6.getSubtitle()
            goto L2ba
        L2a1:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r6.getAttributes()
            if (r12 == 0) goto L2b2
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r12 = r12.getEditorialNotes()
            if (r12 == 0) goto L2b2
            java.lang.String r12 = r12.getShort()
            goto L2ba
        L2b2:
            r12 = 0
            goto L2ba
        L2b4:
            r19 = r15
            java.lang.String r12 = r6.getSubtitle()
        L2ba:
            if (r2 == 0) goto L2d4
            java.lang.String r2 = r6.getSubtitle()
            if (r2 == 0) goto L2cf
            java.lang.String r15 = p300oa.g.b(r6)
            boolean r15 = r2.equals(r15)
            if (r15 != 0) goto L2cf
            r16 = r2
            goto L2d1
        L2cf:
            r16 = 0
        L2d1:
            r24 = r16
            goto L2d6
        L2d4:
            r24 = 0
        L2d6:
            java.lang.String r16 = r6.getImageUrl()
            int r22 = com.apple.android.music.utils.C4170q0.c(r6)
            boolean r26 = r6.isExplicit()
            r2 = 789476786(0x2f0e75b2, float:1.2956639E-10)
            r0.P(r2)
            r2 = r1 & r20
            if (r2 != r14) goto L2ef
            r2 = r18
            goto L2f0
        L2ef:
            r2 = r5
        L2f0:
            r14 = r1 & 112(0x70, float:1.57E-43)
            r15 = 32
            if (r14 != r15) goto L2f7
            goto L2f9
        L2f7:
            r18 = r5
        L2f9:
            r2 = r2 | r18
            boolean r14 = r0.C(r4)
            r2 = r2 | r14
            java.lang.Object r14 = r0.A()
            if (r2 != 0) goto L308
            if (r14 != r9) goto L310
        L308:
            Zb.l r14 = new Zb.l
            r14.<init>(r3, r4, r10)
            r0.t(r14)
        L310:
            r23 = r14
            oi.a r23 = (p308oi.a) r23
            r0.Y(r5)
            r2 = r1 & 14
            int r1 = r1 << 6
            r9 = r1 & r17
            r2 = r2 | r9
            r1 = r1 & r19
            r28 = r2 | r1
            r20 = 0
            r25 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r29 = 3072(0xc00, float:4.305E-42)
            r30 = 456(0x1c8, float:6.39E-43)
            r17 = r39
            r21 = r43
            r27 = r0
            r14 = r12
            r12 = r36
            Vb.D.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r0.Y(r5)
            goto L3cf
        L340:
            r2 = -1295867230(0xffffffffb2c2a2a2, float:-2.265853E-8)
            r0.P(r2)
            java.lang.String r15 = r6.getTitle()
            r2 = -233105471(0xfffffffff21b17c1, float:-3.0719292E30)
            r0.P(r2)
            java.lang.String r2 = r6.getSubtitle()
            if (r2 != 0) goto L38b
            r2 = 1922064422(0x72906026, float:5.719306E30)
            r0.P(r2)
            boolean r2 = r6 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r2 == 0) goto L364
            r2 = r6
            com.apple.android.music.mediaapi.models.RadioStation r2 = (com.apple.android.music.mediaapi.models.RadioStation) r2
            goto L365
        L364:
            r2 = 0
        L365:
            if (r2 == 0) goto L372
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L372
            java.lang.String r2 = r2.getStreamingRadioSubType()
            goto L373
        L372:
            r2 = 0
        L373:
            if (r2 == 0) goto L37e
            int r2 = r2.length()
            if (r2 != 0) goto L37c
            goto L37e
        L37c:
            r12 = 0
            goto L385
        L37e:
            r2 = 2132019290(0x7f14085a, float:1.967691E38)
            java.lang.String r12 = O1.q.s(r0, r2)
        L385:
            r0.Y(r5)
            r16 = r12
            goto L38d
        L38b:
            r16 = r2
        L38d:
            r0.Y(r5)
            java.lang.String r18 = r6.getImageUrl()
            float r21 = r6.getImageAspectRatio()
            int r25 = com.apple.android.music.utils.C4170q0.c(r6)
            boolean r23 = r6.isExplicit()
            boolean r24 = r6.isFavorite()
            r2 = r1 & 14
            int r1 = r1 << 15
            r1 = r1 & r20
            r32 = r2 | r1
            r29 = 0
            r30 = 0
            r13 = 0
            r14 = 0
            r17 = 0
            r19 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 509094(0x7c4a6, float:7.13393E-40)
            r12 = r36
            r20 = r39
            r31 = r0
            Vb.x0.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r0.Y(r5)
        L3cf:
            r0.Y(r5)
            goto L4d5
        L3d4:
            r19 = r15
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.APPLE_CURATORS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r13, r2)
            if (r2 != 0) goto L43e
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.CURATORS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r13, r2)
            if (r2 == 0) goto L3ef
            goto L43e
        L3ef:
            r2 = -1293876844(0xffffffffb2e10194, float:-2.6194165E-8)
            r0.P(r2)
            java.lang.String r15 = r6.getTitle()
            java.lang.String r16 = r6.getSubtitle()
            java.lang.String r18 = r6.getImageUrl()
            float r21 = r6.getImageAspectRatio()
            int r25 = com.apple.android.music.utils.C4170q0.c(r6)
            boolean r23 = r6.isExplicit()
            boolean r24 = r6.isFavorite()
            r2 = r1 & 14
            int r1 = r1 << 15
            r1 = r1 & r20
            r32 = r2 | r1
            r29 = 0
            r30 = 0
            r13 = 0
            r14 = 0
            r17 = 0
            r19 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 509094(0x7c4a6, float:7.13393E-40)
            r12 = r36
            r20 = r39
            r31 = r0
            Vb.x0.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r0.Y(r5)
            goto L4d5
        L43e:
            r2 = -1295116565(0xffffffffb2ce16eb, float:-2.3991978E-8)
            r0.P(r2)
            if (r8 == 0) goto L485
            r2 = -1295092106(0xffffffffb2ce7676, float:-2.4035426E-8)
            r0.P(r2)
            java.lang.String r13 = r6.getTitle()
            java.lang.String r16 = r6.getImageUrl()
            r15 = r19
            a0.g r19 = p003a0.h.f28635a
            boolean r22 = r6.isFavorite()
            int r23 = com.apple.android.music.utils.C4170q0.c(r6)
            r2 = r1 & 14
            int r1 = r1 << 6
            r9 = r1 & r17
            r2 = r2 | r9
            r1 = r1 & r15
            r26 = r2 | r1
            r20 = 0
            r24 = 1
            r14 = 0
            r15 = 0
            r18 = 0
            r27 = 384(0x180, float:5.38E-43)
            r28 = 332(0x14c, float:4.65E-43)
            r12 = r36
            r17 = r39
            r21 = r43
            r25 = r0
            Vb.L.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r0.Y(r5)
            goto L4d2
        L485:
            r2 = -1294522140(0xffffffffb2d728e4, float:-2.5047889E-8)
            r0.P(r2)
            java.lang.String r15 = r6.getTitle()
            java.lang.String r16 = r6.getSubtitle()
            java.lang.String r18 = r6.getImageUrl()
            float r21 = r6.getImageAspectRatio()
            int r25 = com.apple.android.music.utils.C4170q0.c(r6)
            boolean r23 = r6.isExplicit()
            boolean r24 = r6.isFavorite()
            r2 = r1 & 14
            int r1 = r1 << 15
            r1 = r1 & r20
            r32 = r2 | r1
            r29 = 0
            r30 = 0
            r13 = 0
            r14 = 0
            r17 = 0
            r19 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 509094(0x7c4a6, float:7.13393E-40)
            r12 = r36
            r20 = r39
            r31 = r0
            Vb.x0.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r0.Y(r5)
        L4d2:
            r0.Y(r5)
        L4d5:
            z0.S0 r12 = r0.a0()
            if (r12 == 0) goto L4ea
            Zb.m r0 = new Zb.m
            r1 = r35
            r2 = r36
            r5 = r39
            r9 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L4ea:
            return
    }
}
