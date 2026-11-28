package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\tJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\tJ\r\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u000bJ\u001b\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\tJ\r\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u001b¢\u0006\u0004\b \u0010\u001dJ\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\tJ\r\u0010\"\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010\u000bJ\r\u0010#\u001a\u00020\u0003¢\u0006\u0004\b#\u0010\u000bJ\r\u0010$\u001a\u00020\u0003¢\u0006\u0004\b$\u0010\u000bJ\r\u0010%\u001a\u00020\u0003¢\u0006\u0004\b%\u0010\u000bJ\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\tJ\r\u0010'\u001a\u00020\u0003¢\u0006\u0004\b'\u0010\u000bJ\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\tJ\r\u0010)\u001a\u00020\u0003¢\u0006\u0004\b)\u0010\u000bJ\r\u0010*\u001a\u00020\u0003¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\u0003¢\u0006\u0004\b+\u0010\u000bJ\r\u0010,\u001a\u00020\u0003¢\u0006\u0004\b,\u0010\u000bJ\r\u0010-\u001a\u00020\u0003¢\u0006\u0004\b-\u0010\u000bJ\r\u0010.\u001a\u00020\u0003¢\u0006\u0004\b.\u0010\u000bJ\r\u0010/\u001a\u00020\u0003¢\u0006\u0004\b/\u0010\u000bJ)\u00104\u001a\u0002022\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002H\u0002¢\u0006\u0004\b6\u0010\u0018J%\u00109\u001a\u0004\u0018\u00010\u00012\u0012\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000307\"\u00020\u0003H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0003H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u001b2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bA\u0010BR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010C¨\u0006D"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;", "", "", "", "_dictionary", "<init>", "(Ljava/util/Map;)V", "", "artistIdentifier", "()J", "artistName", "()Ljava/lang/String;", "flavor", "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "assetForFlavor", "(Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "", "assets", "()Ljava/util/List;", "cloudIdentifier", "collectionIdentifier", "collectionName", "copyright", "dictionary", "()Ljava/util/Map;", "genreIdentifier", "genreName", "", "isAutomaticDownload", "()Z", "isExplicitContent", "isRedownload", "isRental", "itemIdentifier", "kind", "longDescription", "longSeasonDescription", "networkName", "preOrderIdentifier", "redownloadActionParameters", "seasonNumber", "seriesName", "shortDescription", "sortArtistName", "sortCollectionName", "sortTitle", "transactionIdentifier", "title", "Lkotlin/Function2;", "", "", "block", "enumerateAssets", "(Loi/p;)V", "firstAssetDictionary", "", "keys", "firstValueForKeys", "([Ljava/lang/String;)Ljava/lang/Object;", "key", "stringValueForKey", "(Ljava/lang/String;)Ljava/lang/String;", "value", "longValueForAny", "(Ljava/lang/Object;)J", "boolValueForAny", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseItem {
    private final java.util.Map<java.lang.String, java.lang.Object> _dictionary;

    public PurchaseItem(java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "_dictionary"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1._dictionary = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.String r0, kotlin.jvm.internal.F r1, com.apple.android.music.playback.player.mediasource.PurchaseAsset r2, boolean[] r3) {
            kotlin.Unit r0 = assetForFlavor$lambda$0(r0, r1, r2, r3)
            return r0
    }

    private static final kotlin.Unit assetForFlavor$lambda$0(java.lang.String r1, kotlin.jvm.internal.F r2, com.apple.android.music.playback.player.mediasource.PurchaseAsset r3, boolean[] r4) {
            java.lang.String r0 = "asset"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "stop"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = r3.flavor()
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L1a
            r2.f62969a = r3
            r1 = 0
            r2 = 1
            r4[r1] = r2
        L1a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit assets$lambda$1(java.util.List r1, com.apple.android.music.playback.player.mediasource.PurchaseAsset r2, boolean[] r3) {
            java.lang.String r0 = "asset"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.add(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ kotlin.Unit b(java.util.ArrayList r0, com.apple.android.music.playback.player.mediasource.PurchaseAsset r1, boolean[] r2) {
            kotlin.Unit r0 = assets$lambda$1(r0, r1, r2)
            return r0
    }

    private final boolean boolValueForAny(java.lang.Object r4) {
            r3 = this;
            boolean r3 = r4 instanceof java.lang.Boolean
            if (r3 == 0) goto Lb
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            return r3
        Lb:
            boolean r3 = r4 instanceof java.lang.Number
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L1b
            java.lang.Number r4 = (java.lang.Number) r4
            int r3 = r4.intValue()
            if (r3 == 0) goto L1a
            return r1
        L1a:
            return r0
        L1b:
            boolean r3 = r4 instanceof java.lang.String
            if (r3 == 0) goto L35
            r3 = r4
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r2 = "true"
            boolean r3 = Gj.w.y(r3, r2, r1)
            if (r3 != 0) goto L34
            java.lang.String r3 = "1"
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 == 0) goto L33
            goto L34
        L33:
            return r0
        L34:
            return r1
        L35:
            return r0
    }

    private final void enumerateAssets(p308oi.p<? super com.apple.android.music.playback.player.mediasource.PurchaseAsset, ? super boolean[], kotlin.Unit> r13) {
            r12 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = "assets"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.Object r2 = r12.firstValueForKeys(r2)
            boolean r3 = r2 instanceof java.util.List
            r4 = 0
            if (r3 == 0) goto L14
            java.util.List r2 = (java.util.List) r2
            goto L15
        L14:
            r2 = r4
        L15:
            if (r2 == 0) goto L42
            boolean[] r3 = new boolean[r0]
            r3[r1] = r1
            java.util.Iterator r2 = r2.iterator()
        L1f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L50
            java.lang.Object r5 = r2.next()
            boolean r6 = r3[r1]
            if (r6 != 0) goto L50
            boolean r6 = r5 instanceof java.util.Map
            if (r6 == 0) goto L1f
            if (r5 == 0) goto L36
            java.util.Map r5 = (java.util.Map) r5
            goto L37
        L36:
            r5 = r4
        L37:
            if (r5 == 0) goto L1f
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r6 = new com.apple.android.music.playback.player.mediasource.PurchaseAsset
            r6.<init>(r5)
            r13.invoke(r6, r3)
            goto L1f
        L42:
            boolean[] r2 = new boolean[r0]
            r2[r1] = r1
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r3 = new com.apple.android.music.playback.player.mediasource.PurchaseAsset
            java.util.Map<java.lang.String, java.lang.Object> r5 = r12._dictionary
            r3.<init>(r5)
            r13.invoke(r3, r2)
        L50:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r12._dictionary
            java.lang.String r3 = "hls-playlist-url"
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto Lbd
            boolean[] r0 = new boolean[r0]
            r0[r1] = r1
            long r6 = r12.itemIdentifier()
            java.util.Map<java.lang.String, java.lang.Object> r1 = r12._dictionary
            java.lang.Object r1 = r1.get(r3)
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L6f
            java.lang.String r1 = (java.lang.String) r1
            goto L70
        L6f:
            r1 = r4
        L70:
            java.lang.String r2 = ""
            if (r1 != 0) goto L76
            r8 = r2
            goto L77
        L76:
            r8 = r1
        L77:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r12._dictionary
            java.lang.String r3 = "hls-key-cert-url"
            java.lang.Object r1 = r1.get(r3)
            boolean r3 = r1 instanceof java.lang.String
            if (r3 == 0) goto L86
            java.lang.String r1 = (java.lang.String) r1
            goto L87
        L86:
            r1 = r4
        L87:
            if (r1 != 0) goto L8b
            r10 = r2
            goto L8c
        L8b:
            r10 = r1
        L8c:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r12._dictionary
            java.lang.String r3 = "hls-key-server-url"
            java.lang.Object r1 = r1.get(r3)
            boolean r3 = r1 instanceof java.lang.String
            if (r3 == 0) goto L9b
            java.lang.String r1 = (java.lang.String) r1
            goto L9c
        L9b:
            r1 = r4
        L9c:
            if (r1 != 0) goto La0
            r9 = r2
            goto La1
        La0:
            r9 = r1
        La1:
            java.util.Map<java.lang.String, java.lang.Object> r12 = r12._dictionary
            java.lang.String r1 = "key-server-protocol-type"
            java.lang.Object r12 = r12.get(r1)
            boolean r1 = r12 instanceof java.lang.String
            if (r1 == 0) goto Lb0
            r4 = r12
            java.lang.String r4 = (java.lang.String) r4
        Lb0:
            if (r4 != 0) goto Lb4
            r11 = r2
            goto Lb5
        Lb4:
            r11 = r4
        Lb5:
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r5 = new com.apple.android.music.playback.player.mediasource.PurchaseAsset
            r5.<init>(r6, r8, r9, r10, r11)
            r13.invoke(r5, r0)
        Lbd:
            return
    }

    private final java.util.Map<java.lang.String, java.lang.Object> firstAssetDictionary() {
            r3 = this;
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3._dictionary
            java.lang.String r0 = "assets"
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L10
            java.util.List r3 = (java.util.List) r3
            goto L11
        L10:
            r3 = r1
        L11:
            if (r3 == 0) goto L3c
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3c
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L28
            java.util.Map r3 = (java.util.Map) r3
            goto L29
        L28:
            r3 = r1
        L29:
            if (r3 == 0) goto L3c
            java.lang.String r0 = "metadata"
            java.lang.Object r0 = r3.get(r0)
            boolean r2 = r0 instanceof java.util.Map
            if (r2 == 0) goto L38
            r1 = r0
            java.util.Map r1 = (java.util.Map) r1
        L38:
            if (r1 == 0) goto L3b
            return r1
        L3b:
            return r3
        L3c:
            return r1
    }

    private final java.lang.Object firstValueForKeys(java.lang.String... r8) {
            r7 = this;
            java.util.Map r0 = r7.firstAssetDictionary()
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7._dictionary
            java.lang.String r2 = "metadata"
            java.lang.Object r1 = r1.get(r2)
            boolean r2 = r1 instanceof java.util.Map
            r3 = 0
            if (r2 == 0) goto L14
            java.util.Map r1 = (java.util.Map) r1
            goto L15
        L14:
            r1 = r3
        L15:
            int r2 = r8.length
            r4 = 0
        L17:
            if (r4 >= r2) goto L39
            r5 = r8[r4]
            java.util.Map<java.lang.String, java.lang.Object> r6 = r7._dictionary
            java.lang.Object r6 = r6.get(r5)
            if (r6 == 0) goto L24
            return r6
        L24:
            if (r1 == 0) goto L2d
            java.lang.Object r6 = r1.get(r5)
            if (r6 == 0) goto L2d
            return r6
        L2d:
            if (r0 == 0) goto L36
            java.lang.Object r5 = r0.get(r5)
            if (r5 == 0) goto L36
            return r5
        L36:
            int r4 = r4 + 1
            goto L17
        L39:
            return r3
    }

    private final long longValueForAny(java.lang.Object r3) {
            r2 = this;
            boolean r2 = r3 instanceof java.lang.Long
            if (r2 == 0) goto Lb
            java.lang.Number r3 = (java.lang.Number) r3
            long r2 = r3.longValue()
            return r2
        Lb:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 == 0) goto L17
            java.lang.Number r3 = (java.lang.Number) r3
            int r2 = r3.intValue()
            long r2 = (long) r2
            return r2
        L17:
            boolean r2 = r3 instanceof java.lang.String
            r0 = 0
            if (r2 == 0) goto L2b
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Long r2 = Gj.v.r(r3)
            if (r2 == 0) goto L2a
            long r2 = r2.longValue()
            return r2
        L2a:
            return r0
        L2b:
            boolean r2 = r3 instanceof java.lang.Number
            if (r2 == 0) goto L36
            java.lang.Number r3 = (java.lang.Number) r3
            long r2 = r3.longValue()
            return r2
        L36:
            return r0
    }

    private final java.lang.String stringValueForKey(java.lang.String r4) {
            r3 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3._dictionary
            java.lang.Object r0 = r0.get(r4)
            boolean r1 = r0 instanceof java.lang.String
            r2 = 0
            if (r1 == 0) goto Le
            java.lang.String r0 = (java.lang.String) r0
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 == 0) goto L12
            return r0
        L12:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3._dictionary
            java.lang.String r1 = "metadata"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.util.Map
            if (r1 == 0) goto L21
            java.util.Map r0 = (java.util.Map) r0
            goto L22
        L21:
            r0 = r2
        L22:
            if (r0 == 0) goto L33
            java.lang.Object r0 = r0.get(r4)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L2f
            java.lang.String r0 = (java.lang.String) r0
            goto L30
        L2f:
            r0 = r2
        L30:
            if (r0 == 0) goto L33
            return r0
        L33:
            java.util.Map r3 = r3.firstAssetDictionary()
            if (r3 == 0) goto L47
            java.lang.Object r3 = r3.get(r4)
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L44
            r2 = r3
            java.lang.String r2 = (java.lang.String) r2
        L44:
            if (r2 == 0) goto L47
            return r2
        L47:
            java.lang.String r3 = ""
            return r3
    }

    public final long artistIdentifier() {
            r2 = this;
            java.lang.String r0 = "artistId"
            java.lang.String r1 = "artist-id"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            long r0 = r2.longValueForAny(r0)
            return r0
    }

    public final java.lang.String artistName() {
            r2 = this;
            java.lang.String r0 = "artistName"
            java.lang.String r1 = "artist-name"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.Object r2 = r2.firstValueForKeys(r0)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L13
            java.lang.String r2 = (java.lang.String) r2
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 != 0) goto L18
            java.lang.String r2 = ""
        L18:
            return r2
    }

    public final com.apple.android.music.playback.player.mediasource.PurchaseAsset assetForFlavor(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r3, r0)
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            com.apple.android.music.playback.player.mediasource.f r1 = new com.apple.android.music.playback.player.mediasource.f
            r1.<init>(r3, r0)
            r2.enumerateAssets(r1)
            T r2 = r0.f62969a
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r2 = (com.apple.android.music.playback.player.mediasource.PurchaseAsset) r2
            return r2
    }

    public final java.util.List<com.apple.android.music.playback.player.mediasource.PurchaseAsset> assets() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            V.j r1 = new V.j
            r2 = 1
            r1.<init>(r0, r2)
            r3.enumerateAssets(r1)
            return r0
    }

    public final long cloudIdentifier() {
            r2 = this;
            java.lang.String r0 = "cloud-id"
            java.lang.String r1 = "sagaId"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            long r0 = r2.longValueForAny(r0)
            return r0
    }

    public final long collectionIdentifier() {
            r2 = this;
            java.lang.String r0 = "playlistId"
            java.lang.String r1 = "collection-id"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            long r0 = r2.longValueForAny(r0)
            return r0
    }

    public final java.lang.String collectionName() {
            r2 = this;
            java.lang.String r0 = "playlistName"
            java.lang.String r1 = "collection-name"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.Object r2 = r2.firstValueForKeys(r0)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L13
            java.lang.String r2 = (java.lang.String) r2
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 != 0) goto L18
            java.lang.String r2 = ""
        L18:
            return r2
    }

    public final java.lang.String copyright() {
            r1 = this;
            java.lang.String r0 = "copyright"
            java.lang.String r1 = r1.stringValueForKey(r0)
            return r1
    }

    public final java.util.Map<java.lang.String, java.lang.Object> dictionary() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0._dictionary
            return r0
    }

    public final long genreIdentifier() {
            r2 = this;
            java.lang.String r0 = "genreId"
            java.lang.String r1 = "genre-id"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            long r0 = r2.longValueForAny(r0)
            return r0
    }

    public final java.lang.String genreName() {
            r3 = this;
            java.lang.String r0 = "genreName"
            java.lang.String r1 = "genre-name"
            java.lang.String r2 = "genre"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            java.lang.Object r3 = r3.firstValueForKeys(r0)
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L15
            java.lang.String r3 = (java.lang.String) r3
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L1a
            java.lang.String r3 = ""
        L1a:
            return r3
    }

    public final boolean isAutomaticDownload() {
            r1 = this;
            java.lang.String r0 = "is-auto-download"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r1.firstValueForKeys(r0)
            boolean r1 = r1.boolValueForAny(r0)
            return r1
    }

    public final boolean isExplicitContent() {
            r1 = this;
            java.lang.String r0 = "explicit"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r1.firstValueForKeys(r0)
            boolean r1 = r1.boolValueForAny(r0)
            return r1
    }

    public final boolean isRedownload() {
            r1 = this;
            java.lang.String r0 = "is-redownload"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r1.firstValueForKeys(r0)
            boolean r1 = r1.boolValueForAny(r0)
            return r1
    }

    public final boolean isRental() {
            r1 = this;
            java.lang.String r0 = "isRental"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r1.firstValueForKeys(r0)
            boolean r1 = r1.boolValueForAny(r0)
            return r1
    }

    public final long itemIdentifier() {
            r3 = this;
            java.lang.String r0 = "item-id"
            java.lang.String r1 = "songId"
            java.lang.String r2 = "itemId"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            java.lang.Object r0 = r3.firstValueForKeys(r0)
            long r0 = r3.longValueForAny(r0)
            return r0
    }

    public final java.lang.String kind() {
            r1 = this;
            java.lang.String r0 = "kind"
            java.lang.String r1 = r1.stringValueForKey(r0)
            return r1
    }

    public final java.lang.String longDescription() {
            r2 = this;
            java.lang.String r0 = "longDescription"
            java.lang.String r1 = "long-description"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.Object r2 = r2.firstValueForKeys(r0)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L13
            java.lang.String r2 = (java.lang.String) r2
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 != 0) goto L18
            java.lang.String r2 = ""
        L18:
            return r2
    }

    public final java.lang.String longSeasonDescription() {
            r1 = this;
            java.lang.String r0 = "longSeasonDescription"
            java.lang.String r1 = r1.stringValueForKey(r0)
            return r1
    }

    public final java.lang.String networkName() {
            r1 = this;
            java.lang.String r0 = "network-name"
            java.lang.String r1 = r1.stringValueForKey(r0)
            return r1
    }

    public final long preOrderIdentifier() {
            r2 = this;
            java.lang.String r0 = "preorder-id"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            long r0 = r2.longValueForAny(r0)
            return r0
    }

    public final java.lang.String redownloadActionParameters() {
            r4 = this;
            java.lang.String r0 = "action-params"
            java.lang.String r1 = "redownload-params"
            java.lang.String r2 = "buy-params-256"
            java.lang.String r3 = "buyParams"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            java.lang.Object r4 = r4.firstValueForKeys(r0)
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L17
            java.lang.String r4 = (java.lang.String) r4
            goto L18
        L17:
            r4 = 0
        L18:
            if (r4 != 0) goto L1c
            java.lang.String r4 = ""
        L1c:
            return r4
    }

    public final long seasonNumber() {
            r2 = this;
            java.lang.String r0 = "season-number"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            long r0 = r2.longValueForAny(r0)
            return r0
    }

    public final java.lang.String seriesName() {
            r1 = this;
            java.lang.String r0 = "show-name"
            java.lang.String r1 = r1.stringValueForKey(r0)
            return r1
    }

    public final java.lang.String shortDescription() {
            r1 = this;
            java.lang.String r0 = "description"
            java.lang.String r1 = r1.stringValueForKey(r0)
            return r1
    }

    public final java.lang.String sortArtistName() {
            r2 = this;
            java.lang.String r0 = "sort-artist"
            java.lang.String r0 = r2.stringValueForKey(r0)
            int r1 = r0.length()
            if (r1 != 0) goto L11
            java.lang.String r2 = r2.artistName()
            return r2
        L11:
            return r0
    }

    public final java.lang.String sortCollectionName() {
            r2 = this;
            java.lang.String r0 = "sort-album"
            java.lang.String r0 = r2.stringValueForKey(r0)
            int r1 = r0.length()
            if (r1 != 0) goto L11
            java.lang.String r2 = r2.collectionName()
            return r2
        L11:
            return r0
    }

    public final java.lang.String sortTitle() {
            r2 = this;
            java.lang.String r0 = "sort-title"
            java.lang.String r0 = r2.stringValueForKey(r0)
            int r1 = r0.length()
            if (r1 != 0) goto L11
            java.lang.String r2 = r2.title()
            return r2
        L11:
            return r0
    }

    public final java.lang.String title() {
            r3 = this;
            java.lang.String r0 = "title"
            java.lang.String r1 = "itemName"
            java.lang.String r2 = "unmodified-title"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            java.lang.Object r3 = r3.firstValueForKeys(r0)
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L15
            java.lang.String r3 = (java.lang.String) r3
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L1a
            java.lang.String r3 = ""
        L1a:
            return r3
    }

    public final java.lang.String transactionIdentifier() {
            r1 = this;
            java.lang.String r0 = "download-id"
            java.lang.String r1 = r1.stringValueForKey(r0)
            return r1
    }
}
