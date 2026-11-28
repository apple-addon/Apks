package F8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<z8.f.e, p514z8.e> f4049a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4050a = null;

        static {
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode[] r0 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.ITUNES_STORE_ERROR     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.PLATFORM     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                F8.b.a.f4050a = r0
                return
        }
    }

    public b() {
            r4 = this;
            z8.f$e r0 = z8.f.e.ARTWORK
            z8.e r1 = new z8.e
            r2 = 6
            r1.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            z8.f$e r0 = z8.f.e.ASSET
            z8.b r1 = new z8.b
            r1.<init>()
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            r4.<init>()
            r4.f4049a = r0
            return
    }

    public static final java.lang.Object a(F8.b r27, com.apple.android.music.download.controller.DownloadService r28, H8.b r29, p379s8.a r30, p418u8.c r31, p150gi.c r32) {
            r0 = r27
            r1 = r29
            r2 = r32
            r3 = 1
            boolean r4 = r2 instanceof F8.d
            if (r4 == 0) goto L1a
            r4 = r2
            F8.d r4 = (F8.d) r4
            int r5 = r4.f4075y
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1a
            int r5 = r5 - r6
            r4.f4075y = r5
            goto L1f
        L1a:
            F8.d r4 = new F8.d
            r4.<init>(r0, r2)
        L1f:
            java.lang.Object r2 = r4.l
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f4075y
            r7 = 0
            java.lang.String r10 = "HLS"
            switch(r6) {
                case 0: goto Le8;
                case 1: goto Lc6;
                case 2: goto Lad;
                case 3: goto L86;
                case 4: goto L64;
                case 5: goto L4a;
                case 6: goto L33;
                default: goto L2b;
            }
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L33:
            java.lang.Object r0 = r4.f4068e
            z8.a r0 = (p514z8.a) r0
            java.lang.Object r1 = r4.f4067d
            u8.b r1 = (p418u8.b) r1
            java.lang.Object r5 = r4.f4066c
            B8.e r5 = (B8.e) r5
            java.lang.Object r6 = r4.f4065b
            H8.b r6 = (H8.b) r6
            F8.b r4 = r4.f4064a
            p020ai.r.b(r2)
            goto L600
        L4a:
            java.lang.Object r0 = r4.f4068e
            z8.a r0 = (p514z8.a) r0
            java.lang.Object r1 = r4.f4067d
            u8.b r1 = (p418u8.b) r1
            java.lang.Object r6 = r4.f4066c
            B8.e r6 = (B8.e) r6
            java.lang.Object r10 = r4.f4065b
            H8.b r10 = (H8.b) r10
            F8.b r11 = r4.f4064a
            p020ai.r.b(r2)
            r3 = r5
            r5 = r6
            r6 = r10
            goto L5bb
        L64:
            java.lang.Object r0 = r4.f4071h
            F8.k r0 = (F8.k) r0
            java.lang.Object r1 = r4.f4070g
            java.lang.String r1 = (java.lang.String) r1
            z8.a r6 = r4.f4069f
            java.lang.Object r11 = r4.f4068e
            z8.a r11 = (p514z8.a) r11
            java.lang.Object r12 = r4.f4067d
            u8.b r12 = (p418u8.b) r12
            java.lang.Object r13 = r4.f4066c
            B8.e r13 = (B8.e) r13
            java.lang.Object r14 = r4.f4065b
            H8.b r14 = (H8.b) r14
            F8.b r15 = r4.f4064a
            p020ai.r.b(r2)
            r3 = r5
            goto L4f7
        L86:
            java.lang.String r0 = r4.f4073k
            java.lang.String r1 = r4.f4072j
            java.lang.Object r6 = r4.f4071h
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r11 = r4.f4070g
            java.lang.String r11 = (java.lang.String) r11
            z8.a r12 = r4.f4069f
            java.lang.Object r13 = r4.f4068e
            u8.b r13 = (p418u8.b) r13
            java.lang.Object r14 = r4.f4067d
            B8.e r14 = (B8.e) r14
            java.lang.Object r15 = r4.f4066c
            H8.b r15 = (H8.b) r15
            java.lang.Object r9 = r4.f4065b
            android.content.Context r9 = (android.content.Context) r9
            F8.b r8 = r4.f4064a
            p020ai.r.b(r2)
        La9:
            r17 = r11
            goto L1f0
        Lad:
            z8.a r0 = r4.f4069f
            java.lang.Object r1 = r4.f4068e
            u8.b r1 = (p418u8.b) r1
            java.lang.Object r6 = r4.f4067d
            B8.e r6 = (B8.e) r6
            java.lang.Object r8 = r4.f4066c
            H8.b r8 = (H8.b) r8
            java.lang.Object r9 = r4.f4065b
            android.content.Context r9 = (android.content.Context) r9
            F8.b r11 = r4.f4064a
            p020ai.r.b(r2)
            goto L162
        Lc6:
            java.lang.Object r0 = r4.f4070g
            java.io.File r0 = (java.io.File) r0
            z8.a r1 = r4.f4069f
            java.lang.Object r6 = r4.f4068e
            u8.b r6 = (p418u8.b) r6
            java.lang.Object r8 = r4.f4067d
            B8.e r8 = (B8.e) r8
            java.lang.Object r9 = r4.f4066c
            H8.b r9 = (H8.b) r9
            java.lang.Object r11 = r4.f4065b
            android.content.Context r11 = (android.content.Context) r11
            F8.b r12 = r4.f4064a
            p020ai.r.b(r2)
            r26 = r2
            r2 = r1
            r1 = r9
            r9 = r26
            goto L123
        Le8:
            p020ai.r.b(r2)
            z8.a r2 = new z8.a
            r2.<init>()
            long r8 = r1.f6179a
            java.io.File r6 = com.apple.android.music.download.a.b(r28)
            ja.J r8 = p202ja.J.f60481a
            r4.f4064a = r0
            r9 = r28
            r4.f4065b = r9
            r4.f4066c = r1
            r11 = r30
            r4.f4067d = r11
            r12 = r31
            r4.f4068e = r12
            r4.f4069f = r2
            r4.f4070g = r6
            r4.f4075y = r3
            java.lang.Enum r8 = r8.b(r4)
            if (r8 != r5) goto L117
        L114:
            r3 = r5
            goto L5fe
        L117:
            r26 = r12
            r12 = r0
            r0 = r6
            r6 = r26
            r26 = r9
            r9 = r8
            r8 = r11
            r11 = r26
        L123:
            com.apple.android.music.download.g r9 = (com.apple.android.music.download.g) r9
            java.util.Objects.toString(r0)
            if (r0 != 0) goto L16f
            com.apple.android.music.download.g r13 = com.apple.android.music.download.g.SDCARD
            if (r9 != r13) goto L16f
            boolean r9 = p379s8.j.h()
            if (r9 != 0) goto L16f
            r4.f4064a = r12
            r4.f4065b = r11
            r4.f4066c = r1
            r4.f4067d = r8
            r4.f4068e = r6
            r4.f4069f = r2
            r4.f4070g = r7
            r0 = 2
            r4.f4075y = r0
            r12.getClass()
            Nj.C0 r9 = Nj.C0.f13560a
            F8.g r13 = new F8.g
            r13.<init>(r0, r7)
            java.lang.Object r0 = Nj.C1699g.f(r9, r13, r4)
            if (r0 != r5) goto L156
            goto L158
        L156:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L158:
            if (r0 != r5) goto L15b
            goto L114
        L15b:
            r0 = r8
            r8 = r1
            r1 = r6
            r6 = r0
            r0 = r2
            r9 = r11
            r11 = r12
        L162:
            java.io.File r2 = com.apple.android.music.download.a.b(r9)
            r12 = r6
            r6 = r1
            r1 = r8
            r8 = r12
            r12 = r0
            r0 = r2
            r17 = r11
            goto L173
        L16f:
            r9 = r11
            r17 = r12
            r12 = r2
        L173:
            if (r0 != 0) goto L185
            F8.a r0 = new F8.a
            java.lang.String r1 = "fetchAssetData AssetDirectory is null or empty this should not be happening"
            r0.<init>(r1)
            r8.a(r0)
            F8.h r0 = F8.h.STORE_ERROR
            r12.a(r0)
            return r12
        L185:
            java.lang.String r11 = r0.getPath()
            int r0 = r1.f6181c
            if (r0 != r3) goto L1a1
            java.lang.String r0 = r1.getDownloadParams()
            if (r0 == 0) goto L1a1
            int r0 = r0.length()
            if (r0 != 0) goto L19a
            goto L1a1
        L19a:
            java.lang.String r0 = r1.getDownloadParams()
            r20 = r0
            goto L1a3
        L1a1:
            r20 = r7
        L1a3:
            r17.getClass()
            boolean r0 = c(r1)
            if (r0 == 0) goto L1b1
            java.lang.String r0 = "V"
        L1ae:
            r19 = r0
            goto L1b4
        L1b1:
            java.lang.String r0 = "S"
            goto L1ae
        L1b4:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            F8.e r16 = new F8.e
            r21 = 0
            r18 = r1
            r16.<init>(r17, r18, r19, r20, r21)
            r13 = r16
            r2 = r17
            r4.f4064a = r2
            r4.f4065b = r9
            r4.f4066c = r1
            r4.f4067d = r8
            r4.f4068e = r6
            r4.f4069f = r12
            r4.f4070g = r11
            java.lang.String r14 = ""
            r4.f4071h = r14
            r4.f4072j = r14
            r4.f4073k = r14
            r15 = 3
            r4.f4075y = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r13, r4)
            if (r0 != r5) goto L1e6
            goto L114
        L1e6:
            r15 = r1
            r13 = r6
            r1 = r14
            r6 = r1
            r14 = r8
            r8 = r2
            r2 = r0
            r0 = r6
            goto La9
        L1f0:
            com.apple.android.music.playback.player.mediasource.PurchaseResponse r2 = (com.apple.android.music.playback.player.mediasource.PurchaseResponse) r2
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r11 = r2.error()
            r22 = r7
            java.lang.String r7 = " playbackId: "
            java.lang.String r3 = "DownloadFactoryImpl"
            if (r11 == 0) goto L2da
            r27 = r0
            F8.a r0 = new F8.a
            r28 = r1
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = r11.getCode()
            r24 = r5
            r29 = r6
            long r5 = r11.getExtErrorCode()
            r30 = r2
            java.lang.String r2 = r11.getDescription()
            r31 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r25 = r4
            java.lang.String r4 = "storeErrCode: "
            r11.<init>(r4)
            r11.append(r1)
            java.lang.String r1 = " extErrCode: "
            r11.append(r1)
            r11.append(r5)
            java.lang.String r1 = " msg: "
            java.lang.String r2 = J3.B.a(r11, r1, r2)
            r0.<init>(r2)
            r14.a(r0)
            boolean r0 = r30.cancelsPurchaseBatch()
            if (r0 == 0) goto L253
            F8.h r0 = F8.h.CANCEL_BATCH
            r12.a(r0)
            long r0 = r15.f6179a
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r31.getCode()
            r31.getExtErrorCode()
            r31.getDescription()
            java.util.Objects.toString(r0)
            return r12
        L253:
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r31.getCode()
            int[] r2 = F8.b.a.f4050a
            int r0 = r0.ordinal()
            r0 = r2[r0]
            r2 = 1
            if (r0 == r2) goto L2a1
            r2 = 2
            if (r0 == r2) goto L27d
            long r0 = r15.f6179a
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r31.getCode()
            r31.getExtErrorCode()
            r31.getDescription()
            java.util.Objects.toString(r0)
            F8.h r0 = F8.h.RETRY_ITEM
            r12.a(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L48a
        L27d:
            r31.getExtErrorCode()
            long r0 = r15.f6179a
            r31.getDescription()
            r8.getClass()
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.f(r9)
            if (r0 == 0) goto L298
            F8.h r0 = F8.h.RETRY_ITEM
            goto L29a
        L298:
            F8.h r0 = F8.h.IGNORE
        L29a:
            r12.a(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L48a
        L2a1:
            F8.h r0 = F8.h.STORE_ERROR
            r12.a(r0)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = r31.getCode()
            r12.f87259n = r0
            long r4 = r15.f6179a
            java.lang.String r0 = r31.getDescription()
            java.lang.String r2 = "fetchAssetData() iTunes STORE ERROR item persistentId: "
            java.lang.StringBuilder r2 = H.C1151a.g(r4, r2, r7)
            long r4 = r15.f6180b
            r2.append(r4)
            java.lang.String r4 = " name: "
            r2.append(r4)
            java.lang.String r4 = r15.f6183e
            r2.append(r4)
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            int r0 = android.util.Log.e(r3, r0)
            Nj.K.c(r0)
            goto L48a
        L2da:
            r27 = r0
            r28 = r1
            r30 = r2
            r25 = r4
            r24 = r5
            r29 = r6
            java.util.List r0 = r30.items()
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L46d
            java.lang.Object r0 = p042bi.v.d0(r0)
            com.apple.android.music.playback.player.mediasource.PurchaseItem r0 = (com.apple.android.music.playback.player.mediasource.PurchaseItem) r0
            if (r0 == 0) goto L300
            java.util.List r0 = r0.assets()
            goto L302
        L300:
            r0 = r22
        L302:
            if (r0 == 0) goto L309
            int r2 = r0.size()
            goto L30a
        L309:
            r2 = 0
        L30a:
            java.util.Map<z8.f$e, z8.e> r3 = r8.f4049a
            z8.f$e r4 = z8.f.e.ASSET
            java.lang.Object r3 = r3.get(r4)
            boolean r4 = r3 instanceof p514z8.b
            if (r4 == 0) goto L319
            z8.b r3 = (p514z8.b) r3
            goto L31b
        L319:
            r3 = r22
        L31b:
            java.lang.String[] r4 = p514z8.c.f87265b
            if (r3 == 0) goto L323
            java.lang.String[] r5 = r3.f87263e
            if (r5 != 0) goto L324
        L323:
            r5 = r4
        L324:
            if (r3 == 0) goto L329
            java.lang.String[] r3 = r3.f87262d
            goto L32b
        L329:
            java.lang.String[] r3 = p514z8.c.f87266c
        L32b:
            boolean r6 = c(r15)
            if (r6 == 0) goto L332
            r5 = r3
        L332:
            int r3 = r5.length
            r6 = 0
        L334:
            if (r6 >= r3) goto L394
            r7 = r5[r6]
            r11 = 0
        L339:
            if (r11 >= r2) goto L389
            if (r0 == 0) goto L348
            java.lang.Object r16 = r0.get(r11)
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r16 = (com.apple.android.music.playback.player.mediasource.PurchaseAsset) r16
            r1 = r16
        L345:
            r30 = 0
            goto L34b
        L348:
            r1 = r22
            goto L345
        L34b:
            r16 = r3
            if (r1 == 0) goto L37f
            java.lang.String r3 = r1.flavor()
            r31 = r4
            r4 = 1
            boolean r3 = Gj.w.y(r7, r3, r4)
            if (r3 == 0) goto L37c
            d(r12, r1)
            java.lang.String r3 = r1.flavor()
            r12.f87257k = r3
            long r3 = r1.itemId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r12.f87248b = r3
            java.lang.String r6 = r1.hlsKeyServerProtocolType()
            java.lang.String r3 = r1.hlsKeyServerUrl()
            java.lang.String r1 = r1.hlsKeyCertUrl()
            goto L39e
        L37c:
            r23 = 1
            goto L382
        L37f:
            r31 = r4
            goto L37c
        L382:
            int r11 = r11 + 1
            r4 = r31
            r3 = r16
            goto L339
        L389:
            r16 = r3
            r31 = r4
            r30 = 0
            r23 = 1
            int r6 = r6 + 1
            goto L334
        L394:
            r31 = r4
            r30 = 0
            r1 = r27
            r3 = r28
            r6 = r29
        L39e:
            r4 = r31[r30]
            r5 = r30
        L3a2:
            if (r5 >= r2) goto L3e2
            if (r0 == 0) goto L3ad
            java.lang.Object r7 = r0.get(r5)
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r7 = (com.apple.android.music.playback.player.mediasource.PurchaseAsset) r7
            goto L3af
        L3ad:
            r7 = r22
        L3af:
            if (r7 == 0) goto L3da
            java.lang.String r11 = r7.flavor()
            r30 = r0
            r0 = 1
            boolean r11 = Gj.w.y(r4, r11, r0)
            if (r11 == 0) goto L3d7
            z8.a r0 = new z8.a
            r0.<init>()
            d(r0, r7)
            java.lang.String r2 = r7.flavor()
            r0.f87257k = r2
            long r4 = r7.itemId()
            java.lang.String r2 = java.lang.String.valueOf(r4)
            r0.f87248b = r2
            goto L3e6
        L3d7:
            r23 = 1
            goto L3dd
        L3da:
            r30 = r0
            goto L3d7
        L3dd:
            int r5 = r5 + 1
            r0 = r30
            goto L3a2
        L3e2:
            r30 = r0
            r0 = r22
        L3e6:
            java.lang.String r2 = r12.f87257k
            boolean r2 = kotlin.jvm.internal.l.c(r2, r10)
            if (r2 != 0) goto L408
            java.lang.String r2 = r12.f87253g
            if (r2 != 0) goto L408
            if (r30 == 0) goto L3fb
            java.lang.Object r2 = p042bi.v.d0(r30)
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r2 = (com.apple.android.music.playback.player.mediasource.PurchaseAsset) r2
            goto L3fd
        L3fb:
            r2 = r22
        L3fd:
            if (r2 == 0) goto L408
            d(r12, r2)
            java.lang.String r2 = r2.flavor()
            r12.f87257k = r2
        L408:
            if (r13 == 0) goto L411
            u8.a$a r2 = p418u8.a.EnumC0835a.NETWORK
            u8.a r2 = r13.a(r2)
            goto L413
        L411:
            r2 = r22
        L413:
            u8.e r2 = (p418u8.e) r2
            kotlin.jvm.internal.F r4 = new kotlin.jvm.internal.F
            r4.<init>()
            gc.d r5 = p144gc.d.d()
            r5.getClass()
            mb.a r5 = p262mb.a.f()
            mb.b r5 = (p262mb.b) r5
            java.lang.String r5 = r5.d(r9)
            r4.f62969a = r5
            java.lang.String r7 = "wifi"
            boolean r5 = r5.equalsIgnoreCase(r7)
            java.lang.String r7 = "element"
            if (r5 == 0) goto L43f
            T r4 = r4.f62969a
            kotlin.jvm.internal.l.f(r4, r7)
            java.lang.String r4 = (java.lang.String) r4
            goto L460
        L43f:
            ec.b r5 = p102ec.b.INSTANCE
            boolean r9 = r5.p()
            if (r9 == 0) goto L459
            zh.i r5 = r5.q()
            F8.f r9 = new F8.f
            r9.<init>(r4)
            Fh.a$j r11 = Fh.a.f4432e
            Hh.i r5 = r5.j(r9, r11)
            Eh.b.a(r5)
        L459:
            T r4 = r4.f62969a
            kotlin.jvm.internal.l.f(r4, r7)
            java.lang.String r4 = (java.lang.String) r4
        L460:
            if (r2 != 0) goto L46c
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r19 = r1
            r18 = r3
            r20 = r6
            r6 = r0
            goto L492
        L46c:
            throw r22
        L46d:
            long r0 = r15.f6179a
            java.lang.String r2 = "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: "
            java.lang.StringBuilder r0 = H.C1151a.g(r0, r2, r7)
            long r1 = r15.f6180b
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r0 = android.util.Log.e(r3, r0)
            Nj.K.c(r0)
        L48a:
            r19 = r27
            r18 = r28
            r20 = r29
            r6 = r22
        L492:
            r8.getClass()
            boolean r0 = c(r15)
            long r1 = r15.f6180b
            if (r0 == 0) goto L4b0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r3 = ".m4v"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r12.f87255i = r0
        L4b0:
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r12.f87247a = r0
            java.lang.String r0 = r12.f87257k
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L53d
            F8.k r16 = new F8.k
            kotlin.jvm.internal.l.d(r17)
            r21 = r12
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r1 = r17
            r11 = r21
            r4 = r25
            r4.f4064a = r8
            r4.f4065b = r15
            r4.f4066c = r14
            r4.f4067d = r13
            r4.f4068e = r11
            r4.f4069f = r6
            r4.f4070g = r1
            r4.f4071h = r0
            r2 = r22
            r4.f4072j = r2
            r4.f4073k = r2
            r2 = 4
            r4.f4075y = r2
            java.lang.Object r2 = r0.k(r4)
            r3 = r24
            if (r2 != r3) goto L4f3
            goto L5fe
        L4f3:
            r12 = r13
            r13 = r14
            r14 = r15
            r15 = r8
        L4f7:
            F8.h r0 = r0.f4101g
            if (r0 == 0) goto L537
            F8.h r2 = F8.h.RETRY_DIFFERENT_FLAVOR
            java.lang.String r5 = "fetchAssetData set Asset Data failed: "
            if (r0 != r2) goto L521
            if (r6 == 0) goto L50b
            long r7 = r14.f6179a
            r8 = r15
            r15 = r14
            r14 = r13
            r13 = r12
            r12 = r6
            goto L544
        L50b:
            F8.a r1 = new F8.a
            java.lang.String r0 = r0.name()
            java.lang.String r0 = A.b.e(r5, r0)
            r1.<init>(r0)
            r13.a(r1)
            F8.h r0 = F8.h.STORE_ERROR
            r11.a(r0)
            return r11
        L521:
            F8.a r1 = new F8.a
            java.lang.String r2 = r0.name()
            java.lang.String r2 = A.b.e(r5, r2)
            r1.<init>(r2)
            r13.a(r1)
            r11.getClass()
            r11.f87258m = r0
            return r11
        L537:
            r8 = r15
            r15 = r14
            r14 = r13
            r13 = r12
            r12 = r11
            goto L544
        L53d:
            r11 = r12
            r1 = r17
            r3 = r24
            r4 = r25
        L544:
            java.lang.String r0 = r12.f87257k
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L595
            r12.f87256j = r1
            int r0 = r15.f6181c
            java.lang.String r1 = "_HQ.m4a"
            long r5 = r15.f6180b
            r2 = 1
            if (r0 == r2) goto L580
            r2 = 2
            if (r0 == r2) goto L56e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = "_HQ.m4p"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.f87255i = r0
            goto L591
        L56e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.f87255i = r0
            goto L591
        L580:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.f87255i = r0
        L591:
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            r12.l = r0
        L595:
            ja.J r0 = p202ja.J.f60481a
            r4.f4064a = r8
            r4.f4065b = r15
            r4.f4066c = r14
            r4.f4067d = r13
            r4.f4068e = r12
            r2 = 0
            r4.f4069f = r2
            r4.f4070g = r2
            r4.f4071h = r2
            r4.f4072j = r2
            r4.f4073k = r2
            r1 = 5
            r4.f4075y = r1
            java.lang.Enum r2 = r0.b(r4)
            if (r2 != r3) goto L5b6
            goto L5fe
        L5b6:
            r11 = r8
            r0 = r12
            r1 = r13
            r5 = r14
            r6 = r15
        L5bb:
            com.apple.android.music.download.g r2 = (com.apple.android.music.download.g) r2
            java.util.Objects.toString(r2)
            long r7 = r0.f87254h
            r11.getClass()
            boolean r7 = b(r1, r7)
            if (r7 != 0) goto L671
            java.util.Objects.toString(r2)
            p379s8.j.h()
            com.apple.android.music.download.g r8 = com.apple.android.music.download.g.SDCARD
            if (r2 != r8) goto L609
            boolean r2 = p379s8.j.h()
            if (r2 != 0) goto L609
            r4.f4064a = r11
            r4.f4065b = r6
            r4.f4066c = r5
            r4.f4067d = r1
            r4.f4068e = r0
            r2 = 6
            r4.f4075y = r2
            Nj.C0 r2 = Nj.C0.f13560a
            F8.g r7 = new F8.g
            r8 = 0
            r9 = 2
            r7.<init>(r9, r8)
            java.lang.Object r2 = Nj.C1699g.f(r2, r7, r4)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r4) goto L5fa
            goto L5fc
        L5fa:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L5fc:
            if (r2 != r3) goto L5ff
        L5fe:
            return r3
        L5ff:
            r4 = r11
        L600:
            long r2 = r0.f87254h
            r4.getClass()
            boolean r7 = b(r1, r2)
        L609:
            if (r7 != 0) goto L671
            r2 = 0
            r0.f87253g = r2
            F8.h r3 = F8.h.FREE_SPACE_CONSTRAINT_ERROR
            r0.a(r3)
            if (r1 == 0) goto L61c
            u8.a$a r3 = p418u8.a.EnumC0835a.FREE_STORAGE
            u8.a r1 = r1.a(r3)
            goto L61d
        L61c:
            r1 = r2
        L61d:
            u8.d r1 = (p418u8.d) r1
            if (r1 == 0) goto L62f
            y8.b r1 = r1.f76502b
            if (r1 == 0) goto L62f
            long r1 = r1.a()
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r1)
            goto L630
        L62f:
            r7 = r2
        L630:
            long r1 = r6.f6179a
            F8.a r1 = new F8.a
            long r2 = r0.f87254h
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "DOWNLOAD FREE SPACE CONSTRAINT ERROR id: "
            r4.<init>(r8)
            long r8 = r6.f6180b
            r4.append(r8)
            java.lang.String r8 = " endpoint: "
            r4.append(r8)
            int r8 = r6.f6181c
            r4.append(r8)
            java.lang.String r8 = " type: "
            r4.append(r8)
            int r6 = r6.f6182d
            r4.append(r6)
            java.lang.String r6 = " size: "
            r4.append(r6)
            r4.append(r2)
            java.lang.String r2 = " freeSpace: "
            r4.append(r2)
            r4.append(r7)
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            r5.a(r1)
            return r0
        L671:
            int r1 = r6.f6181c
            r2 = 1
            if (r1 == r2) goto L680
            r9 = 2
            if (r1 == r9) goto L67d
            r15 = 3
            r0.f87249c = r15
            return r0
        L67d:
            r0.f87249c = r9
            return r0
        L680:
            r0.f87249c = r2
            return r0
    }

    public static boolean b(p418u8.b r2, long r3) {
            if (r2 == 0) goto L9
            u8.a$a r0 = p418u8.a.EnumC0835a.FREE_STORAGE
            u8.a r2 = r2.a(r0)
            goto La
        L9:
            r2 = 0
        La:
            u8.d r2 = (p418u8.d) r2
            if (r2 == 0) goto L23
            y8.b r2 = r2.f76502b
            if (r2 == 0) goto L17
            long r0 = r2.a()
            goto L1c
        L17:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L1c:
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 <= 0) goto L21
            goto L23
        L21:
            r2 = 0
            return r2
        L23:
            r2 = 1
            return r2
    }

    public static boolean c(H8.b r1) {
            int r1 = r1.f6182d
            r0 = 2
            if (r1 == r0) goto L10
            r0 = 30
            if (r1 == r0) goto L10
            r0 = 27
            if (r1 != r0) goto Le
            goto L10
        Le:
            r1 = 0
            return r1
        L10:
            r1 = 1
            return r1
    }

    public static void d(p514z8.a r8, com.apple.android.music.playback.player.mediasource.PurchaseAsset r9) {
            java.lang.String r0 = r9.flavor()
            java.lang.String r1 = "HLS"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L13
            java.lang.String r9 = r9.url()
            r8.f87260o = r9
            return
        L13:
            long r0 = r9.fileSize()
            r8.f87254h = r0
            r9.downloadKey()
            java.lang.String r0 = r9.url()
            r8.f87253g = r0
            java.lang.Long[] r0 = r9.sinfIdentifiers()
            int r1 = r0.length
            r2 = 0
        L28:
            if (r2 >= r1) goto L6f
            r3 = r0[r2]
            long r3 = r3.longValue()
            byte[] r5 = r9.sinfById(r3)
            if (r5 == 0) goto L44
            int r6 = r5.length
            if (r6 != 0) goto L3a
            goto L44
        L3a:
            java.util.LinkedHashMap r6 = r8.f87250d
            int r7 = (int) r3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.put(r7, r5)
        L44:
            byte[] r5 = r9.sinf2ById(r3)
            if (r5 == 0) goto L58
            int r6 = r5.length
            if (r6 != 0) goto L4e
            goto L58
        L4e:
            java.util.LinkedHashMap r6 = r8.f87251e
            int r7 = (int) r3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.put(r7, r5)
        L58:
            byte[] r5 = r9.dpInfoById(r3)
            if (r5 == 0) goto L6c
            int r6 = r5.length
            if (r6 != 0) goto L62
            goto L6c
        L62:
            java.util.LinkedHashMap r6 = r8.f87252f
            int r3 = (int) r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6.put(r3, r5)
        L6c:
            int r2 = r2 + 1
            goto L28
        L6f:
            java.util.List r8 = r9.hashStrings()
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L82
            java.lang.Object r8 = p042bi.v.d0(r8)
            java.lang.String r8 = (java.lang.String) r8
        L82:
            return
    }
}
