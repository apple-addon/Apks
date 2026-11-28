package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J=\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010+R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010+¨\u00061"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;", "", "<init>", "()V", "", "bagKey", "requestParameters", "Ltb/c;", "createRequestOperation", "(Ljava/lang/String;Ljava/lang/String;)Ltb/c;", "operation", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "run", "(Ltb/c;)Ltb/f;", "", "accountId", "params", "", "createRequestBody", "(JLjava/lang/String;Ljava/lang/String;)[B", "queryString", "", "parseQueryParams", "(Ljava/lang/String;)Ljava/util/Map;", "playbackId", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "purchaseResponse", "", "preferredFlavors", "", "endpointType", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfoForFlavor", "(JLcom/apple/android/music/playback/player/mediasource/PurchaseResponse;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "requestDownloadableAsset", "(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "requestPlaybackAsset", "(JLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetFlavor", "flavor", "(Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "GUID", "KB_SYNC", "SB_SYNC", "SUBDOWNLOAD_KEY", "PLAYBACK_PARAMS", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseAssetUtils {
    private static final java.lang.String GUID = "guid";
    public static final com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils INSTANCE = null;
    private static final java.lang.String KB_SYNC = "kbsync";
    private static final java.lang.String PLAYBACK_PARAMS = "lightweight=1&playback=1";
    private static final java.lang.String SB_SYNC = "sbsync";
    private static final java.lang.String SUBDOWNLOAD_KEY = "subDownload";
    private static final java.lang.String TAG = "PurchaseAssetUtils";

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "<anonymous>", "(LNj/G;)Ltb/f;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1", f = "PurchaseAssetUtils.kt", l = {199}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response>>, java.lang.Object> {
        final /* synthetic */ p400tb.c $operation;
        int label;

        public AnonymousClass1(p400tb.c r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils.AnonymousClass1> r2) {
                r0 = this;
                r0.$operation = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1 r1 = new com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1
                tb.c r0 = r0.$operation
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response>> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1 r0 = (com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response>> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                tb.c r4 = r3.$operation
                r3.label = r2
                r4.getClass()
                java.lang.Object r3 = p400tb.c.a(r4, r3)
                if (r3 != r0) goto L26
                return r0
            L26:
                return r3
        }
    }

    static {
            com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils r0 = new com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils
            r0.<init>()
            com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils.INSTANCE = r0
            return
    }

    private PurchaseAssetUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ boolean a(java.util.Map.Entry r0) {
            boolean r0 = createRequestBody$lambda$0(r0)
            return r0
    }

    private final com.apple.android.music.playback.model.MediaAssetInfo assetInfoForFlavor(long r15, com.apple.android.music.playback.player.mediasource.PurchaseResponse r17, java.lang.String[] r18, int r19) {
            r14 = this;
            r0 = r18
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.util.List r0 = p042bi.o.t(r0)
            r1 = r17
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r0 = r1.assetForFlavor(r0)
            if (r0 == 0) goto Le5
            r0.flavor()
            java.lang.String r1 = r0.flavor()
            java.lang.String r2 = "HLS"
            r3 = 1
            boolean r1 = Gj.w.y(r1, r2, r3)
            if (r1 == 0) goto L53
            com.apple.android.music.playback.model.MediaAssetInfo r4 = new com.apple.android.music.playback.model.MediaAssetInfo
            long r7 = r0.itemId()
            java.lang.String r9 = r0.flavor()
            r11 = 7
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r12 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH
            r5 = r15
            r10 = r19
            r4.<init>(r5, r7, r9, r10, r11, r12)
            java.lang.String r14 = r0.hlsKeyCertUrl()
            r4.setKeyCertUrl(r14)
            java.lang.String r14 = r0.hlsKeyServerUrl()
            r4.setKeyServerUrl(r14)
            java.lang.String r14 = r0.url()
            r4.setDownloadUrl(r14)
            java.lang.String r14 = r0.hlsKeyServerProtocolType()
            r4.setKeyServerProtocolType(r14)
            return r4
        L53:
            java.lang.Long[] r1 = r0.sinfIdentifiers()
            int r2 = r1.length
            r4 = 0
            if (r2 != 0) goto L5c
            goto L5d
        L5c:
            r3 = r4
        L5d:
            if (r3 != 0) goto Lbb
            com.apple.android.music.playback.model.MediaAssetInfo r5 = new com.apple.android.music.playback.model.MediaAssetInfo
            java.lang.String r2 = r0.flavor()
            java.lang.String r10 = r14.flavor(r2)
            r12 = 1
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r13 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            r8 = r15
            r6 = r15
            r11 = r19
            r5.<init>(r6, r8, r10, r11, r12, r13)
            java.lang.String r14 = r0.url()
            r5.setDownloadUrl(r14)
            java.lang.String r14 = r0.downloadKey()
            r5.setDownloadKey(r14)
            long r2 = r0.fileSize()
            r5.setFileSize(r2)
            int r14 = r1.length
            r2 = r4
        L8a:
            if (r2 >= r14) goto Lba
            r3 = r1[r2]
            long r6 = r3.longValue()
            byte[] r3 = r0.dpInfoById(r6)
            byte[] r8 = r0.sinfById(r6)
            if (r3 == 0) goto La8
            int r9 = r3.length
            if (r9 <= 0) goto La8
            int r6 = (int) r6
            r5.addDpInfo(r6, r3)
            r3 = 2
            r5.setProtectionType(r3)
            goto Lb7
        La8:
            if (r8 == 0) goto Lb7
            int r3 = r8.length
            if (r3 <= 0) goto Lb7
            int r3 = (int) r6
            byte[] r6 = new byte[r4]
            r5.addSinf(r3, r8, r6)
            r3 = 6
            r5.setProtectionType(r3)
        Lb7:
            int r2 = r2 + 1
            goto L8a
        Lba:
            return r5
        Lbb:
            com.apple.android.music.playback.model.MediaAssetInfo r5 = new com.apple.android.music.playback.model.MediaAssetInfo
            java.lang.String r1 = r0.flavor()
            java.lang.String r10 = r14.flavor(r1)
            r12 = 1
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r13 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            r8 = r15
            r6 = r15
            r11 = r19
            r5.<init>(r6, r8, r10, r11, r12, r13)
            java.lang.String r14 = r0.url()
            r5.setDownloadUrl(r14)
            java.lang.String r14 = r0.downloadKey()
            r5.setDownloadKey(r14)
            long r0 = r0.fileSize()
            r5.setFileSize(r0)
            return r5
        Le5:
            r14 = 0
            return r14
    }

    public static /* synthetic */ boolean b(Cc.a r0, java.lang.Object r1) {
            boolean r0 = createRequestBody$lambda$1(r0, r1)
            return r0
    }

    private final byte[] createRequestBody(long r6, java.lang.String r8, java.lang.String r9) throws java.io.UnsupportedEncodingException {
            r5 = this;
            lb.b r0 = D1.v.e()
            lb.b$b r0 = r0.h()
            com.apple.android.music.foothill.impl.e r0 = r0.f64311b
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r1.getClass()
            long r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43121i
            int r1 = (int) r1
            byte[] r0 = r0.g(r1, r6)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "subDownload"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r2)
            if (r9 == 0) goto L50
            lb.b r9 = D1.v.e()
            lb.b$b r9 = r9.h()
            com.apple.android.music.foothill.impl.a r9 = r9.f64312c
            long r2 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f
            S8.a r9 = r9.a(r2)
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            com.apple.android.music.foothill.impl.e r2 = r2.f64311b
            long r3 = com.apple.android.music.foothill.javanative.ADIInterface.f43114b
            int r3 = (int) r3
            byte[] r9 = r9.f19182a
            byte[] r6 = r2.j(r6, r9, r3)
            r7 = 2
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r7)
            java.lang.String r7 = "sbsync"
            r1.put(r7, r6)
        L50:
            P8.a r6 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r6 = r6.a()
            java.lang.String r6 = r6.a()
            java.lang.String r7 = "guid"
            r1.put(r7, r6)
            r6 = 0
            byte[] r6 = android.util.Base64.encode(r0, r6)
            java.lang.String r7 = "kbsync"
            r1.put(r7, r6)
            java.util.Set r6 = r1.entrySet()
            Cc.a r7 = new Cc.a
            r9 = 8
            r7.<init>(r9)
            com.apple.android.music.playback.player.mediasource.e r9 = new com.apple.android.music.playback.player.mediasource.e
            r9.<init>(r7)
            r6.removeIf(r9)
            if (r8 == 0) goto L87
            java.util.Map r5 = r5.parseQueryParams(r8)
            r1.putAll(r5)
        L87:
            com.apple.android.music.storeapi.bplist.a r5 = new com.apple.android.music.storeapi.bplist.a
            r5.<init>()
            r5.a(r1)
            java.lang.String r5 = com.apple.android.music.storeapi.bplist.i.a(r5)
            java.lang.String r6 = "serialize(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.String r6 = "UTF-8"
            java.nio.charset.Charset r6 = java.nio.charset.Charset.forName(r6)
            java.lang.String r7 = "forName(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            byte[] r5 = r5.getBytes(r6)
            java.lang.String r6 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            return r5
    }

    private static final boolean createRequestBody$lambda$0(java.util.Map.Entry r1) {
            java.lang.String r0 = "entry"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r1.getValue()
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L17
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L17
            r1 = 1
            return r1
        L17:
            r1 = 0
            return r1
    }

    private static final boolean createRequestBody$lambda$1(p308oi.l r0, java.lang.Object r1) {
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final p400tb.c createRequestOperation(java.lang.String r6, java.lang.String r7) throws java.io.IOException {
            r5 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()
            if (r0 == 0) goto L3b
            long r0 = r0.getDsid()
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r3 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r3)
            java.lang.String r3 = "keyName"
            kotlin.jvm.internal.l.g(r6, r3)
            r2.f76189a = r6
            java.lang.String r3 = "Content-Type"
            java.lang.String r4 = "application/x-apple-plist"
            r2.c(r3, r4)
            byte[] r5 = r5.createRequestBody(r0, r7, r6)
            r2.b(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = r2.f76198j
            r5.streamMode()
            tb.b r5 = r2.a()
            return r5
        L3b:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r6 = "Cannot retrieve active account"
            r5.<init>(r6)
            throw r5
    }

    private final java.util.Map<java.lang.String, java.lang.String> parseQueryParams(java.lang.String r9) {
            r8 = this;
            java.lang.String r8 = "UTF-8"
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            if (r9 == 0) goto L9e
            int r1 = r9.length()
            if (r1 != 0) goto L11
            goto L9e
        L11:
            java.lang.String r1 = "?"
            r2 = 0
            boolean r1 = Gj.w.E(r9, r1, r2)
            r3 = 1
            if (r1 == 0) goto L24
            java.lang.String r9 = r9.substring(r3)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r9, r1)
        L24:
            Gj.n r1 = new Gj.n
            java.lang.String r4 = "&"
            r1.<init>(r4)
            java.util.List r9 = r1.h(r2, r9)
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L5c
            int r1 = r9.size()
            java.util.ListIterator r1 = r9.listIterator(r1)
        L3d:
            boolean r4 = r1.hasPrevious()
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r1.previous()
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.length()
            if (r4 != 0) goto L50
            goto L3d
        L50:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            int r1 = r1.nextIndex()
            int r1 = r1 + r3
            java.util.List r9 = p042bi.v.G0(r9, r1)
            goto L5e
        L5c:
            bi.x r9 = p042bi.x.f36258a
        L5e:
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.String[] r1 = new java.lang.String[r2]
            java.lang.Object[] r9 = r9.toArray(r1)
            java.lang.String[] r9 = (java.lang.String[]) r9
            int r1 = r9.length
            r4 = r2
        L6a:
            if (r4 >= r1) goto L9e
            r5 = r9[r4]
            Gj.n r6 = new Gj.n
            java.lang.String r7 = "="
            r6.<init>(r7)
            r7 = 2
            java.util.List r5 = r6.h(r7, r5)
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.String[] r6 = new java.lang.String[r2]
            java.lang.Object[] r5 = r5.toArray(r6)
            java.lang.String[] r5 = (java.lang.String[]) r5
            int r6 = r5.length
            if (r6 != r7) goto L9b
            r6 = r5[r2]     // Catch: java.io.UnsupportedEncodingException -> L97
            java.lang.String r6 = java.net.URLDecoder.decode(r6, r8)     // Catch: java.io.UnsupportedEncodingException -> L97
            r5 = r5[r3]     // Catch: java.io.UnsupportedEncodingException -> L97
            java.lang.String r5 = java.net.URLDecoder.decode(r5, r8)     // Catch: java.io.UnsupportedEncodingException -> L97
            r0.put(r6, r5)     // Catch: java.io.UnsupportedEncodingException -> L97
            goto L9b
        L97:
            r5 = move-exception
            r5.printStackTrace()
        L9b:
            int r4 = r4 + 1
            goto L6a
        L9e:
            return r0
    }

    private final p400tb.f<com.apple.android.music.storeapi.modelprivate.Response> run(p400tb.c r3) {
            r2 = this;
            Nj.T0 r2 = Nj.Y.f13597b     // Catch: java.lang.Exception -> L12 p400tb.g -> L14 java.io.IOException -> L16
            com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1 r0 = new com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1     // Catch: java.lang.Exception -> L12 p400tb.g -> L14 java.io.IOException -> L16
            r1 = 0
            r0.<init>(r3, r1)     // Catch: java.lang.Exception -> L12 p400tb.g -> L14 java.io.IOException -> L16
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)     // Catch: java.lang.Exception -> L12 p400tb.g -> L14 java.io.IOException -> L16
            tb.f r2 = (p400tb.f) r2     // Catch: java.lang.Exception -> L12 p400tb.g -> L14 java.io.IOException -> L16
            H1.n.i(r2)     // Catch: java.lang.Exception -> L12 p400tb.g -> L14 java.io.IOException -> L16
            return r2
        L12:
            r2 = move-exception
            goto L18
        L14:
            r2 = move-exception
            goto L20
        L16:
            r2 = move-exception
            goto L21
        L18:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r0 = "Failed to execute purchase request"
            r3.<init>(r0, r2)
            throw r3
        L20:
            throw r2
        L21:
            throw r2
    }

    public final java.lang.String flavor(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "assetFlavor"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isValidAssetFlavor(r1)
            if (r0 == 0) goto Lc
            return r1
        Lc:
            java.lang.String r0 = "HQ"
            return r0
    }

    public final com.apple.android.music.playback.player.mediasource.PurchaseResponse requestDownloadableAsset(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "bagKey"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "requestParameters"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            tb.c r5 = r4.createRequestOperation(r5, r6)     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            tb.f r4 = r4.run(r5)     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r4.f76211b     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            java.util.Map r4 = r4.bodyAsMap()     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            r5 = 0
            if (r4 == 0) goto L28
            java.lang.String r6 = "subKeyBag"
            java.lang.Object r6 = r4.get(r6)     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            goto L29
        L24:
            r4 = move-exception
            goto L4d
        L26:
            r4 = move-exception
            goto L63
        L28:
            r6 = r5
        L29:
            boolean r2 = r6 instanceof byte[]     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            if (r2 == 0) goto L30
            r5 = r6
            byte[] r5 = (byte[]) r5     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
        L30:
            if (r5 != 0) goto L35
            r5 = 0
            byte[] r5 = new byte[r5]     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
        L35:
            int r6 = r5.length     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            if (r6 != 0) goto L39
            goto L46
        L39:
            lb.b r6 = D1.v.e()     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            lb.b$b r6 = r6.h()     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            com.apple.android.music.foothill.impl.e r6 = r6.f64311b     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            r6.e(r5)     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
        L46:
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$Companion r5 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.Companion     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            com.apple.android.music.playback.player.mediasource.PurchaseResponse r4 = r5.fromProtocolDictionary(r4)     // Catch: java.io.IOException -> L24 p361rb.a -> L26 p400tb.g -> L79
            return r4
        L4d:
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$Companion r5 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.Companion
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r6 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r2 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.PLATFORM
            java.lang.String r4 = r4.getMessage()
            if (r4 != 0) goto L5b
            java.lang.String r4 = "I/O error"
        L5b:
            r6.<init>(r2, r4, r0)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse r4 = r5.fromError(r6)
            return r4
        L63:
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$Companion r5 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.Companion
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r6 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r2 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.PLATFORM
            java.lang.String r4 = r4.getMessage()
            if (r4 != 0) goto L71
            java.lang.String r4 = "Network unavailable"
        L71:
            r6.<init>(r2, r4, r0)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse r4 = r5.fromError(r6)
            return r4
        L79:
            r4 = move-exception
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$Companion r5 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.Companion
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition r6 = new com.apple.android.music.playback.player.mediasource.PurchaseResponse$StoreErrorCondition
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r0 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.PLATFORM
            java.lang.String r1 = r4.getMessage()
            int r4 = r4.f76212a
            long r2 = (long) r4
            r6.<init>(r0, r1, r2)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse r4 = r5.fromError(r6)
            return r4
    }

    public final com.apple.android.music.playback.model.MediaAssetInfo requestPlaybackAsset(long r7, java.lang.String r9, java.lang.String r10, java.lang.String[] r11, int r12) {
            r6 = this;
            java.lang.String r0 = "bagKey"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "requestParameters"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "preferredFlavors"
            kotlin.jvm.internal.l.g(r11, r0)
            int r0 = r10.length()
            if (r0 <= 0) goto L1c
            java.lang.String r0 = "&lightweight=1&playback=1"
            java.lang.String r10 = r10.concat(r0)
            goto L1e
        L1c:
            java.lang.String r10 = "lightweight=1&playback=1"
        L1e:
            tb.c r9 = r6.createRequestOperation(r9, r10)
            tb.f r9 = r6.run(r9)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$Companion r10 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.Companion
            B extends com.apple.android.music.storeapi.modelprivate.Response r9 = r9.f76211b
            java.util.Map r9 = r9.bodyAsMap()
            com.apple.android.music.playback.player.mediasource.PurchaseResponse r3 = r10.fromProtocolDictionary(r9)
            r0 = r6
            r1 = r7
            r4 = r11
            r5 = r12
            com.apple.android.music.playback.model.MediaAssetInfo r6 = r0.assetInfoForFlavor(r1, r3, r4, r5)
            return r6
    }
}
