package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B1\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\rJ\u0006\u0010\u0017\u001a\u00020\u0004J\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003J\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\bJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0011\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0#¢\u0006\u0002\u0010$J\b\u0010%\u001a\u0004\u0018\u00010&J\u0010\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\bJ\b\u0010)\u001a\u0004\u0018\u00010&J\u0010\u0010*\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\bJ\b\u0010+\u001a\u0004\u0018\u00010&J\u0010\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\bJ\u0006\u0010-\u001a\u00020\u0004J#\u0010.\u001a\u0004\u0018\u00010\u00012\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040#\"\u00020\u0004H\u0002¢\u0006\u0002\u00100J\u0012\u00101\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u00103\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010\u0001H\u0002R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "", "dictionary", "", "", "<init>", "(Ljava/util/Map;)V", "itemId", "", "hlsManifest", "hlsKeyServerUrl", "hlsKeyCertUrl", "hlsKeyServerProtocolType", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "_itemId", "_hlsUrl", "_hlsKeyServerUrl", "_hlsKeyCertUrl", "_hlsKeyServerProtocolType", "_flavor", "_sinfs", "", "Lcom/apple/android/music/playback/player/mediasource/FairPlaySinf;", "artworkURL", "getDictionary", "downloadKey", "fileSize", "flavor", "hashStrings", "isHighDefinition", "", "numberOfBytesToHash", "parseSinfs", "sinfs", "sinfIdentifiers", "", "()[Ljava/lang/Long;", "sinf", "", "sinfById", "identifier", "sinf2", "sinf2ById", "dpInfo", "dpInfoById", "url", "firstValueForKeys", "keys", "([Ljava/lang/String;)Ljava/lang/Object;", "longValueForAny", "value", "boolValueForAny", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseAsset {
    private final java.lang.String _flavor;
    private final java.lang.String _hlsKeyCertUrl;
    private final java.lang.String _hlsKeyServerProtocolType;
    private final java.lang.String _hlsKeyServerUrl;
    private final java.lang.String _hlsUrl;
    private final long _itemId;
    private final java.util.List<com.apple.android.music.playback.player.mediasource.FairPlaySinf> _sinfs;
    private final java.util.Map<java.lang.String, java.lang.Object> dictionary;

    public PurchaseAsset(long r2, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            r1 = this;
            java.lang.String r0 = "hlsManifest"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "hlsKeyServerUrl"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "hlsKeyCertUrl"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "hlsKeyServerProtocolType"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r0 = 0
            r1.dictionary = r0
            r1._itemId = r2
            r1._hlsUrl = r4
            r1._hlsKeyServerUrl = r5
            r1._hlsKeyCertUrl = r6
            r1._hlsKeyServerProtocolType = r7
            java.lang.String r2 = "HLS"
            r1._flavor = r2
            bi.x r2 = p042bi.x.f36258a
            r1._sinfs = r2
            return
    }

    public PurchaseAsset(java.util.Map<java.lang.String, ? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.String r0 = "dictionary"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.dictionary = r3
            r0 = 0
            r2._itemId = r0
            java.lang.String r3 = ""
            r2._hlsUrl = r3
            r2._hlsKeyServerUrl = r3
            r2._hlsKeyCertUrl = r3
            r2._hlsKeyServerProtocolType = r3
            r2._flavor = r3
            java.util.List r3 = r2.parseSinfs()
            r2._sinfs = r3
            return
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

    private final java.lang.Object firstValueForKeys(java.lang.String... r8) {
            r7 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r7.dictionary
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r2 = "asset-info"
            java.lang.Object r0 = r0.get(r2)
            boolean r2 = r0 instanceof java.util.Map
            if (r2 == 0) goto L13
            java.util.Map r0 = (java.util.Map) r0
            goto L14
        L13:
            r0 = r1
        L14:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.dictionary
            java.lang.String r3 = "metadata"
            java.lang.Object r2 = r2.get(r3)
            boolean r3 = r2 instanceof java.util.Map
            if (r3 == 0) goto L23
            java.util.Map r2 = (java.util.Map) r2
            goto L24
        L23:
            r2 = r1
        L24:
            int r3 = r8.length
            r4 = 0
        L26:
            if (r4 >= r3) goto L48
            r5 = r8[r4]
            java.util.Map<java.lang.String, java.lang.Object> r6 = r7.dictionary
            java.lang.Object r6 = r6.get(r5)
            if (r6 == 0) goto L33
            return r6
        L33:
            if (r0 == 0) goto L3c
            java.lang.Object r6 = r0.get(r5)
            if (r6 == 0) goto L3c
            return r6
        L3c:
            if (r2 == 0) goto L45
            java.lang.Object r5 = r2.get(r5)
            if (r5 == 0) goto L45
            return r5
        L45:
            int r4 = r4 + 1
            goto L26
        L48:
            return r1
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

    public final java.lang.String artworkURL() {
            r1 = this;
            java.lang.String r0 = "artworkURL"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r1 = r1.firstValueForKeys(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L11
            java.lang.String r1 = (java.lang.String) r1
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 != 0) goto L16
            java.lang.String r1 = ""
        L16:
            return r1
    }

    public final java.lang.String downloadKey() {
            r2 = this;
            java.lang.String r0 = r2._flavor
            int r0 = r0.length()
            java.lang.String r1 = ""
            if (r0 != 0) goto L20
            java.lang.String r0 = "downloadKey"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r2 = r2.firstValueForKeys(r0)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L1b
            java.lang.String r2 = (java.lang.String) r2
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 != 0) goto L1f
            return r1
        L1f:
            return r2
        L20:
            return r1
    }

    public final byte[] dpInfo() {
            r0 = this;
            java.util.List r0 = r0.sinfs()
            java.lang.Object r0 = p042bi.v.d0(r0)
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r0 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r0
            if (r0 == 0) goto L11
            byte[] r0 = r0.dpInfoData()
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final byte[] dpInfoById(long r5) {
            r4 = this;
            java.util.List r4 = r4.sinfs()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        La:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L21
            java.lang.Object r0 = r4.next()
            r2 = r0
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r2 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r2
            long r2 = r2.identifier()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto La
            goto L22
        L21:
            r0 = r1
        L22:
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r0 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r0
            if (r0 == 0) goto L2b
            byte[] r4 = r0.dpInfoData()
            return r4
        L2b:
            return r1
    }

    public final long fileSize() {
            r2 = this;
            java.lang.String r0 = r2._flavor
            int r0 = r0.length()
            if (r0 != 0) goto L17
            java.lang.String r0 = "file-size"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            long r0 = r2.longValueForAny(r0)
            return r0
        L17:
            r0 = -1
            return r0
    }

    public final java.lang.String flavor() {
            r1 = this;
            java.lang.String r0 = r1._flavor
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            java.lang.String r0 = "flavor"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r1 = r1.firstValueForKeys(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L19
            java.lang.String r1 = (java.lang.String) r1
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r1 != 0) goto L1e
            java.lang.String r1 = ""
        L1e:
            return r1
        L1f:
            java.lang.String r1 = r1._flavor
            return r1
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getDictionary() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.dictionary
            return r0
    }

    public final java.util.List<java.lang.String> hashStrings() {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "chunks"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.Object r1 = r4.firstValueForKeys(r1)
            boolean r2 = r1 instanceof java.util.Map
            r3 = 0
            if (r2 == 0) goto L17
            java.util.Map r1 = (java.util.Map) r1
            goto L18
        L17:
            r1 = r3
        L18:
            if (r1 != 0) goto L2c
            java.lang.String r1 = "md5"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.Object r4 = r4.firstValueForKeys(r1)
            boolean r1 = r4 instanceof java.lang.String
            if (r1 == 0) goto L53
            r0.add(r4)
            return r0
        L2c:
            java.lang.String r4 = "hashes"
            java.lang.Object r4 = r1.get(r4)
            boolean r1 = r4 instanceof java.util.List
            if (r1 == 0) goto L39
            r3 = r4
            java.util.List r3 = (java.util.List) r3
        L39:
            if (r3 == 0) goto L53
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r4 = r3.iterator()
        L41:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r4.next()
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L41
            r0.add(r1)
            goto L41
        L53:
            return r0
    }

    public final java.lang.String hlsKeyCertUrl() {
            r0 = this;
            java.lang.String r0 = r0._hlsKeyCertUrl
            return r0
    }

    public final java.lang.String hlsKeyServerProtocolType() {
            r0 = this;
            java.lang.String r0 = r0._hlsKeyServerProtocolType
            return r0
    }

    public final java.lang.String hlsKeyServerUrl() {
            r0 = this;
            java.lang.String r0 = r0._hlsKeyServerUrl
            return r0
    }

    public final boolean isHighDefinition() {
            r1 = this;
            java.lang.String r0 = "high-definition"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r1.firstValueForKeys(r0)
            boolean r1 = r1.boolValueForAny(r0)
            return r1
    }

    public final long itemId() {
            r2 = this;
            long r0 = r2._itemId
            return r0
    }

    public final long numberOfBytesToHash() {
            r2 = this;
            java.lang.String r0 = "chunks"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r0 = r2.firstValueForKeys(r0)
            boolean r1 = r0 instanceof java.util.Map
            if (r1 == 0) goto L11
            java.util.Map r0 = (java.util.Map) r0
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1f
            java.lang.String r1 = "chunkSize"
            java.lang.Object r0 = r0.get(r1)
            long r0 = r2.longValueForAny(r0)
            return r0
        L1f:
            long r0 = r2.fileSize()
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.mediasource.FairPlaySinf> parseSinfs() {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "sinfs"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.Object r4 = r4.firstValueForKeys(r1)
            boolean r1 = r4 instanceof java.util.List
            r2 = 0
            if (r1 == 0) goto L17
            java.util.List r4 = (java.util.List) r4
            goto L18
        L17:
            r4 = r2
        L18:
            if (r4 == 0) goto L3f
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L20:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r4.next()
            boolean r3 = r1 instanceof java.util.Map
            if (r3 == 0) goto L20
            if (r1 == 0) goto L33
            java.util.Map r1 = (java.util.Map) r1
            goto L34
        L33:
            r1 = r2
        L34:
            if (r1 == 0) goto L20
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r3 = new com.apple.android.music.playback.player.mediasource.FairPlaySinf
            r3.<init>(r1)
            r0.add(r3)
            goto L20
        L3f:
            return r0
    }

    public final byte[] sinf() {
            r0 = this;
            java.util.List r0 = r0.sinfs()
            java.lang.Object r0 = p042bi.v.d0(r0)
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r0 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r0
            if (r0 == 0) goto L11
            byte[] r0 = r0.sinfData()
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final byte[] sinf2() {
            r0 = this;
            java.util.List r0 = r0.sinfs()
            java.lang.Object r0 = p042bi.v.d0(r0)
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r0 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r0
            if (r0 == 0) goto L11
            byte[] r0 = r0.sinf2Data()
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final byte[] sinf2ById(long r5) {
            r4 = this;
            java.util.List r4 = r4.sinfs()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        La:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L21
            java.lang.Object r0 = r4.next()
            r2 = r0
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r2 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r2
            long r2 = r2.identifier()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto La
            goto L22
        L21:
            r0 = r1
        L22:
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r0 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r0
            if (r0 == 0) goto L2b
            byte[] r4 = r0.sinf2Data()
            return r4
        L2b:
            return r1
    }

    public final byte[] sinfById(long r5) {
            r4 = this;
            java.util.List r4 = r4.sinfs()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        La:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L21
            java.lang.Object r0 = r4.next()
            r2 = r0
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r2 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r2
            long r2 = r2.identifier()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto La
            goto L22
        L21:
            r0 = r1
        L22:
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r0 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r0
            if (r0 == 0) goto L2b
            byte[] r4 = r0.sinfData()
            return r4
        L2b:
            return r1
    }

    public final java.lang.Long[] sinfIdentifiers() {
            r3 = this;
            java.util.List r3 = r3.sinfs()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r3.next()
            com.apple.android.music.playback.player.mediasource.FairPlaySinf r1 = (com.apple.android.music.playback.player.mediasource.FairPlaySinf) r1
            long r1 = r1.identifier()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.add(r1)
            goto L15
        L2d:
            r3 = 0
            java.lang.Long[] r3 = new java.lang.Long[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            java.lang.Long[] r3 = (java.lang.Long[]) r3
            return r3
    }

    public final java.util.List<com.apple.android.music.playback.player.mediasource.FairPlaySinf> sinfs() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.mediasource.FairPlaySinf> r0 = r0._sinfs
            return r0
    }

    public final java.lang.String url() {
            r1 = this;
            java.lang.String r0 = r1._flavor
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            java.lang.String r0 = "URL"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.Object r1 = r1.firstValueForKeys(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L19
            java.lang.String r1 = (java.lang.String) r1
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r1 != 0) goto L1e
            java.lang.String r1 = ""
        L1e:
            return r1
        L1f:
            java.lang.String r1 = r1._hlsUrl
            return r1
    }
}
