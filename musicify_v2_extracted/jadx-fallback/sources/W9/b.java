package W9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.playback.player.fastplayback.FastPlaybackCache f24827a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Nj.J0 f24828b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.fastplayback.FastPlaybackController$loadMiniSinfsForContainer$1", f = "FastPlaybackController.kt", l = {38, 41}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f24830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f24831c;

        public a(com.apple.android.music.mediaapi.models.MediaEntity r1, kotlin.coroutines.Continuation<? super W9.b.a> r2) {
                r0 = this;
                r0.f24831c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                W9.b$a r0 = new W9.b$a
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f24831c
                r0.<init>(r1, r3)
                r0.f24830b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W9.b$a r0 = (W9.b.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                r19 = this;
                r0 = r19
                r1 = 1
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r0.f24829a
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f24831c
                r5 = 2
                if (r3 == 0) goto L27
                if (r3 == r1) goto L1d
                if (r3 != r5) goto L15
                p020ai.r.b(r20)
                goto L194
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                java.lang.Object r3 = r0.f24830b
                Nj.G r3 = (Nj.G) r3
                p020ai.r.b(r20)
                r6 = r20
                goto L42
            L27:
                p020ai.r.b(r20)
                java.lang.Object r3 = r0.f24830b
                Nj.G r3 = (Nj.G) r3
                r4.getType()
                r4.getId()
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r6 = com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.INSTANCE
                r0.f24830b = r3
                r0.f24829a = r1
                java.lang.Object r6 = r6.getMiniSinfsMetadata(r0)
                if (r6 != r2) goto L42
                goto L193
            L42:
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r6 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata) r6
                com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r7 = W9.b.f24827a
                int r8 = r6.getVersion()
                r7.checkVersion(r8)
                com.apple.android.music.mediaapi.models.internals.Attributes r8 = r4.getAttributes()
                if (r8 == 0) goto L58
                java.util.Map r8 = r8.getExtendedAssetUrls()
                goto L59
            L58:
                r8 = 0
            L59:
                java.util.Objects.toString(r8)
                java.util.Map r8 = r4.getRelationships()
                if (r8 == 0) goto L6b
                java.lang.String r10 = "tracks"
                java.lang.Object r8 = r8.get(r10)
                com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
                goto L6c
            L6b:
                r8 = 0
            L6c:
                if (r8 == 0) goto L73
                com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
                goto L74
            L73:
                r8 = 0
            L74:
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                r11 = 3
                if (r8 == 0) goto L11b
                int r12 = r8.length
                r14 = 0
            L7e:
                if (r14 >= r12) goto L11b
                r15 = r8[r14]
                boolean r16 = Nj.H.g(r3)
                if (r16 == 0) goto L115
                r16 = r1
                java.lang.String r1 = r15.getId()
                com.apple.android.music.mediaapi.models.internals.Attributes r17 = r15.getAttributes()
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r15 = r15.getLibraryAttributes()
                if (r15 == 0) goto L9d
                boolean r18 = r15.isDownloaded()
                goto L9f
            L9d:
                r18 = 0
            L9f:
                boolean r13 = r15 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r13 == 0) goto La6
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r15 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r15
                goto La7
            La6:
                r15 = 0
            La7:
                if (r15 == 0) goto Lb4
                java.lang.Integer r13 = r15.getEndPointType()
                if (r13 == 0) goto Lb4
                int r13 = r13.intValue()
                goto Lb5
            Lb4:
                r13 = r11
            Lb5:
                if (r1 == 0) goto L10e
                if (r18 != 0) goto L10e
                if (r13 != r11) goto L10e
                if (r17 == 0) goto L10e
                java.util.Map r13 = r17.getExtendedAssetUrls()
                if (r13 == 0) goto L10e
                java.util.Set r13 = r13.entrySet()
                java.util.Iterator r13 = r13.iterator()
            Lcb:
                boolean r15 = r13.hasNext()
                if (r15 == 0) goto L10e
                java.lang.Object r15 = r13.next()
                java.util.Map$Entry r15 = (java.util.Map.Entry) r15
                java.lang.Object r17 = r15.getKey()
                java.lang.Object r18 = r15.getValue()
                java.util.Objects.toString(r17)
                java.util.Objects.toString(r18)
                java.lang.Object r17 = r15.getKey()
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r17 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r17
                java.lang.String r5 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.flavorToNameString(r17)
                java.lang.Object r17 = r15.getValue()
                r9 = r17
                java.lang.String r9 = (java.lang.String) r9
                r7.addAssetUrl(r1, r5, r9)
                kotlin.Pair r5 = new kotlin.Pair
                java.lang.Object r9 = r15.getKey()
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r9 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r9
                java.lang.String r9 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.flavorToNameString(r9)
                r5.<init>(r1, r9)
                r10.add(r5)
                r5 = 2
                goto Lcb
            L10e:
                int r14 = r14 + 1
                r1 = r16
                r5 = 2
                goto L7e
            L115:
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                goto L185
            L11b:
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                java.util.Iterator r5 = r10.iterator()
                java.lang.String r8 = "iterator(...)"
                kotlin.jvm.internal.l.f(r5, r8)
            L129:
                boolean r8 = r5.hasNext()
                if (r8 == 0) goto L185
                java.lang.Object r8 = r5.next()
                java.lang.String r9 = "next(...)"
                kotlin.jvm.internal.l.f(r8, r9)
                kotlin.Pair r8 = (kotlin.Pair) r8
                boolean r9 = Nj.H.g(r3)
                if (r9 == 0) goto L185
                java.lang.Object r9 = r8.getFirst()
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r8 = r8.getSecond()
                java.lang.String r8 = (java.lang.String) r8
                long r12 = java.lang.Long.parseLong(r9)     // Catch: java.lang.NumberFormatException -> L159
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r10 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
                com.apple.android.music.playback.model.MediaAssetInfo r10 = r10.getAssetInfo(r12, r11, r8)
                if (r10 == 0) goto L159
                goto L129
            L159:
                boolean r10 = r7.isAvailable(r9, r8)
                if (r10 != 0) goto L129
                boolean r10 = r1.containsKey(r9)
                if (r10 == 0) goto L175
                java.lang.Object r9 = r1.get(r9)
                java.util.ArrayList r9 = (java.util.ArrayList) r9
                if (r9 == 0) goto L129
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r8 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.nameStringToFlavor(r8)
                r9.add(r8)
                goto L129
            L175:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r8 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.nameStringToFlavor(r8)
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] r8 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[]{r8}
                java.util.ArrayList r8 = p042bi.o.p(r8)
                r1.put(r9, r8)
                goto L129
            L185:
                com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r5 = W9.b.f24827a
                r5 = 0
                r0.f24830b = r5
                r5 = 2
                r0.f24829a = r5
                java.lang.Object r0 = W9.b.a(r3, r1, r6, r0)
                if (r0 != r2) goto L194
            L193:
                return r2
            L194:
                r4.getType()
                r4.getId()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE
            W9.b.f24827a = r0
            return
    }

    public static final java.lang.Object a(Nj.G r12, java.util.HashMap r13, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r14, p150gi.c r15) {
            boolean r0 = r15 instanceof W9.a
            if (r0 == 0) goto L13
            r0 = r15
            W9.a r0 = (W9.a) r0
            int r1 = r0.f24826f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24826f = r1
            goto L18
        L13:
            W9.a r0 = new W9.a
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f24825e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f24826f
            java.lang.String r3 = "iterator(...)"
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.util.ArrayList r12 = r0.f24824d
            java.util.Iterator r13 = r0.f24823c
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r14 = r0.f24822b
            Nj.G r2 = r0.f24821a
            p020ai.r.b(r15)     // Catch: java.lang.Exception -> L197
            goto L152
        L32:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3a:
            p020ai.r.b(r15)
            boolean r15 = r13.isEmpty()
            if (r15 == 0) goto L46
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L46:
            java.util.HashMap r15 = new java.util.HashMap     // Catch: java.lang.Exception -> L197
            r15.<init>()     // Catch: java.lang.Exception -> L197
            java.util.Set r13 = r13.entrySet()     // Catch: java.lang.Exception -> L197
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Exception -> L197
        L53:
            boolean r2 = r13.hasNext()     // Catch: java.lang.Exception -> L197
            if (r2 == 0) goto Lbc
            java.lang.Object r2 = r13.next()     // Catch: java.lang.Exception -> L197
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> L197
            boolean r5 = Nj.H.g(r12)     // Catch: java.lang.Exception -> L197
            if (r5 == 0) goto Lb9
            java.lang.Object r5 = r2.getValue()     // Catch: java.lang.Exception -> L197
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Exception -> L197
            java.util.Iterator r6 = r5.iterator()     // Catch: java.lang.Exception -> L197
            r7 = 0
        L71:
            boolean r9 = r6.hasNext()     // Catch: java.lang.Exception -> L197
            if (r9 == 0) goto L87
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Exception -> L197
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r9 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r9     // Catch: java.lang.Exception -> L197
            int r9 = r9.ordinal()     // Catch: java.lang.Exception -> L197
            r10 = 1
            long r9 = r10 << r9
            long r7 = r7 | r9
            goto L71
        L87:
            java.lang.Long r6 = new java.lang.Long     // Catch: java.lang.Exception -> L197
            r6.<init>(r7)     // Catch: java.lang.Exception -> L197
            boolean r6 = r15.containsKey(r6)     // Catch: java.lang.Exception -> L197
            if (r6 != 0) goto L9f
            java.lang.Long r6 = new java.lang.Long     // Catch: java.lang.Exception -> L197
            r6.<init>(r7)     // Catch: java.lang.Exception -> L197
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Exception -> L197
            r9.<init>()     // Catch: java.lang.Exception -> L197
            r15.put(r6, r9)     // Catch: java.lang.Exception -> L197
        L9f:
            java.lang.Long r6 = new java.lang.Long     // Catch: java.lang.Exception -> L197
            r6.<init>(r7)     // Catch: java.lang.Exception -> L197
            java.lang.Object r6 = r15.get(r6)     // Catch: java.lang.Exception -> L197
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch: java.lang.Exception -> L197
            if (r6 == 0) goto L53
            kotlin.Pair r7 = new kotlin.Pair     // Catch: java.lang.Exception -> L197
            java.lang.Object r2 = r2.getKey()     // Catch: java.lang.Exception -> L197
            r7.<init>(r2, r5)     // Catch: java.lang.Exception -> L197
            r6.add(r7)     // Catch: java.lang.Exception -> L197
            goto L53
        Lb9:
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L197
            return r12
        Lbc:
            java.util.Set r13 = r15.entrySet()     // Catch: java.lang.Exception -> L197
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Exception -> L197
        Lc4:
            boolean r15 = r13.hasNext()     // Catch: java.lang.Exception -> L197
            if (r15 == 0) goto L19b
            java.lang.Object r15 = r13.next()     // Catch: java.lang.Exception -> L197
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15     // Catch: java.lang.Exception -> L197
            java.lang.Object r2 = r15.getValue()     // Catch: java.lang.Exception -> L197
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Exception -> L197
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Exception -> L197
            if (r2 != 0) goto Lc4
            boolean r2 = Nj.H.g(r12)     // Catch: java.lang.Exception -> L197
            if (r2 == 0) goto L19b
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L197
            r2.<init>()     // Catch: java.lang.Exception -> L197
            java.lang.Object r5 = r15.getValue()     // Catch: java.lang.Exception -> L197
            java.util.ArrayList r5 = (java.util.ArrayList) r5     // Catch: java.lang.Exception -> L197
            r6 = 0
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Exception -> L197
            kotlin.Pair r5 = (kotlin.Pair) r5     // Catch: java.lang.Exception -> L197
            java.lang.Object r5 = r5.getSecond()     // Catch: java.lang.Exception -> L197
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Exception -> L197
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> L197
        Lfe:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Exception -> L197
            if (r6 == 0) goto L112
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Exception -> L197
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r6 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r6     // Catch: java.lang.Exception -> L197
            java.lang.String r6 = r6.name()     // Catch: java.lang.Exception -> L197
            r2.add(r6)     // Catch: java.lang.Exception -> L197
            goto Lfe
        L112:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L197
            r5.<init>()     // Catch: java.lang.Exception -> L197
            java.lang.Object r15 = r15.getValue()     // Catch: java.lang.Exception -> L197
            java.util.ArrayList r15 = (java.util.ArrayList) r15     // Catch: java.lang.Exception -> L197
            java.util.Iterator r15 = r15.iterator()     // Catch: java.lang.Exception -> L197
            kotlin.jvm.internal.l.f(r15, r3)     // Catch: java.lang.Exception -> L197
        L124:
            boolean r6 = r15.hasNext()     // Catch: java.lang.Exception -> L197
            if (r6 == 0) goto L13d
            java.lang.Object r6 = r15.next()     // Catch: java.lang.Exception -> L197
            java.lang.String r7 = "next(...)"
            kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Exception -> L197
            kotlin.Pair r6 = (kotlin.Pair) r6     // Catch: java.lang.Exception -> L197
            java.lang.Object r6 = r6.getFirst()     // Catch: java.lang.Exception -> L197
            r5.add(r6)     // Catch: java.lang.Exception -> L197
            goto L124
        L13d:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r15 = com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.INSTANCE     // Catch: java.lang.Exception -> L197
            r0.f24821a = r12     // Catch: java.lang.Exception -> L197
            r0.f24822b = r14     // Catch: java.lang.Exception -> L197
            r0.f24823c = r13     // Catch: java.lang.Exception -> L197
            r0.f24824d = r5     // Catch: java.lang.Exception -> L197
            r0.f24826f = r4     // Catch: java.lang.Exception -> L197
            java.lang.Object r15 = r15.getMiniSinfs(r5, r2, r14, r0)     // Catch: java.lang.Exception -> L197
            if (r15 != r1) goto L150
            return r1
        L150:
            r2 = r12
            r12 = r5
        L152:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsData r15 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsData) r15     // Catch: java.lang.Exception -> L197
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Exception -> L197
            kotlin.jvm.internal.l.f(r12, r3)     // Catch: java.lang.Exception -> L197
        L15b:
            boolean r5 = r12.hasNext()     // Catch: java.lang.Exception -> L197
            if (r5 == 0) goto L194
            java.lang.Object r5 = r12.next()     // Catch: java.lang.Exception -> L197
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L197
            java.util.Map r6 = r15.getMiniSinfsByAdamId(r5)     // Catch: java.lang.Exception -> L197
            if (r6 != 0) goto L16e
            goto L15b
        L16e:
            java.util.Set r6 = r6.entrySet()     // Catch: java.lang.Exception -> L197
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Exception -> L197
        L176:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Exception -> L197
            if (r7 == 0) goto L15b
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Exception -> L197
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch: java.lang.Exception -> L197
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r8 = W9.b.f24827a     // Catch: java.lang.Exception -> L197
            java.lang.Object r9 = r7.getKey()     // Catch: java.lang.Exception -> L197
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L197
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Exception -> L197
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L197
            r8.addMiniSinf(r5, r9, r7)     // Catch: java.lang.Exception -> L197
            goto L176
        L194:
            r12 = r2
            goto Lc4
        L197:
            r12 = move-exception
            r12.toString()
        L19b:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }

    public static void b(Nj.G r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            Nj.J0 r0 = W9.b.f24828b
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            W9.b$a r2 = new W9.b$a
            r2.<init>(r4, r1)
            r4 = 2
            Nj.J0 r3 = Nj.C1699g.c(r3, r0, r1, r2, r4)
            W9.b.f24828b = r3
            return
    }
}
