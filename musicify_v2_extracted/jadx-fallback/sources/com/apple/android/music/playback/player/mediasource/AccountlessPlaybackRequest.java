package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u001b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;", "", "playbackId", "", "<init>", "(J)V", "response", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "run", "", "createRequestBody", "", "assetInfoForFlavor", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "preferredFlavors", "", "", "([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetForFlavor", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "desiredFlavorTypes", "", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountlessPlaybackRequest {
    private static final java.lang.String ACCOUNTLESS_STREAMING = null;
    private static final java.lang.String ACTION = null;
    public static final com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.Companion Companion = null;
    private static final java.lang.String GUID = null;
    private static final java.lang.String SALABLE_ADAMID = null;
    private static final java.lang.String SB_SYNC = null;
    private static final java.lang.String SUBDOWNLOAD_KEY = null;
    private static final java.lang.String TAG = null;
    private final long playbackId;
    private com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse response;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest$Companion;", "", "<init>", "()V", "TAG", "", "SB_SYNC", "GUID", "SALABLE_ADAMID", "ACTION", "ACCOUNTLESS_STREAMING", "SUBDOWNLOAD_KEY", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest$Companion r0 = new com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.Companion = r0
            java.lang.String r0 = "AccountlessPlayback"
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.TAG = r0
            java.lang.String r0 = "sbsync"
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.SB_SYNC = r0
            java.lang.String r0 = "guid"
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.GUID = r0
            java.lang.String r0 = "salableAdamId"
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.SALABLE_ADAMID = r0
            java.lang.String r0 = "action"
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.ACTION = r0
            java.lang.String r0 = "accountless-streaming"
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.ACCOUNTLESS_STREAMING = r0
            java.lang.String r0 = "subDownload"
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.SUBDOWNLOAD_KEY = r0
            return
    }

    public AccountlessPlaybackRequest(long r1) {
            r0 = this;
            r0.<init>()
            r0.playbackId = r1
            return
    }

    public static /* synthetic */ boolean a(C9.C1011d r0, java.lang.Object r1) {
            boolean r0 = createRequestBody$lambda$2(r0, r1)
            return r0
    }

    private final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset assetForFlavor(java.util.List<java.lang.String> r3) {
            r2 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r2 = r2.response
            r0 = 0
            if (r2 == 0) goto L38
            java.util.List r2 = r2.getPlaybackItemList()
            if (r2 == 0) goto L38
            java.lang.Object r2 = p042bi.v.d0(r2)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r2 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem) r2
            if (r2 != 0) goto L14
            goto L38
        L14:
            java.util.Iterator r3 = r3.iterator()
        L18:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r1 = r2.assetForFlavor(r1)
            if (r1 == 0) goto L18
            return r1
        L2b:
            java.util.List r2 = r2.getAssets()
            if (r2 == 0) goto L38
            java.lang.Object r2 = p042bi.v.d0(r2)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r2 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset) r2
            return r2
        L38:
            return r0
    }

    public static /* synthetic */ boolean b(java.util.Map.Entry r0) {
            boolean r0 = createRequestBody$lambda$1(r0)
            return r0
    }

    private final byte[] createRequestBody() throws java.io.UnsupportedEncodingException {
            r16 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            lb.b r1 = D1.v.e()
            lb.b$b r1 = r1.h()
            com.apple.android.music.foothill.impl.e r1 = r1.f64311b
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r2 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r2.getClass()
            long r5 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f
            long r2 = com.apple.android.music.foothill.javanative.ADIInterface.f43117e
            int r7 = (int) r2
            int r4 = r1.h()
            org.bytedeco.javacpp.BytePointer r14 = new org.bytedeco.javacpp.BytePointer
            r14.<init>()
            org.bytedeco.javacpp.IntPointer r15 = new org.bytedeco.javacpp.IntPointer
            r1 = 1
            int[] r1 = new int[]{r1}
            r15.<init>(r1)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r3 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            r12 = 0
            r13 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            int r1 = r3.FairPlayGenerateSubscriptionLeaseRequest(r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            H1.a.n(r1)
            int r1 = r15.get()
            long r1 = (long) r1
            byte[] r1 = Pb.e.f(r14, r1)
            r3.FairPlayDisposeStorage(r14)
            java.lang.String r2 = com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.GUID
            P8.a r3 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r3 = r3.a()
            java.lang.String r3 = r3.a()
            r0.put(r2, r3)
            java.lang.String r2 = com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.SB_SYNC
            r3 = 0
            byte[] r1 = android.util.Base64.encode(r1, r3)
            r0.put(r2, r1)
            java.lang.String r1 = com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.SALABLE_ADAMID
            r2 = r16
            long r2 = r2.playbackId
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r0.put(r1, r2)
            java.lang.String r1 = com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.ACTION
            java.lang.String r2 = com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.ACCOUNTLESS_STREAMING
            r0.put(r1, r2)
            java.util.Set r1 = r0.entrySet()
            C9.d r2 = new C9.d
            r3 = 1
            r2.<init>(r3)
            com.apple.android.music.playback.player.mediasource.a r3 = new com.apple.android.music.playback.player.mediasource.a
            r3.<init>(r2)
            r1.removeIf(r3)
            com.apple.android.music.storeapi.bplist.a r1 = new com.apple.android.music.storeapi.bplist.a
            r1.<init>()
            r1.a(r0)
            java.lang.String r0 = com.apple.android.music.storeapi.bplist.i.a(r1)
            java.lang.String r1 = "serialize(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "UTF-8"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            java.lang.String r2 = "forName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            byte[] r0 = r0.getBytes(r1)
            java.lang.String r1 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    private static final boolean createRequestBody$lambda$1(java.util.Map.Entry r1) {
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

    private static final boolean createRequestBody$lambda$2(p308oi.l r0, java.lang.Object r1) {
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final com.apple.android.music.playback.model.MediaAssetInfo assetInfoForFlavor(java.lang.String[] r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "preferredFlavors"
            kotlin.jvm.internal.l.g(r1, r2)
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.util.List r1 = p042bi.o.t(r1)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r1 = r0.assetForFlavor(r1)
            if (r1 == 0) goto Lbd
            java.util.List r2 = r1.getSinfs()
            if (r2 == 0) goto L21
            r2.size()
        L21:
            r1.getFlavor()
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            r4 = 0
            java.lang.String r6 = ""
            if (r3 == 0) goto L87
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L34
            goto L87
        L34:
            com.apple.android.music.playback.model.MediaAssetInfo r7 = new com.apple.android.music.playback.model.MediaAssetInfo
            long r8 = r0.playbackId
            com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils r0 = com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils.INSTANCE
            java.lang.String r3 = r1.getFlavor()
            if (r3 != 0) goto L41
            goto L42
        L41:
            r6 = r3
        L42:
            java.lang.String r12 = r0.flavor(r6)
            r14 = 3
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r15 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            r13 = 3
            r10 = r8
            r7.<init>(r8, r10, r12, r13, r14, r15)
            java.lang.String r0 = r1.getURL()
            r7.setDownloadUrl(r0)
            java.lang.String r0 = r1.getDownloadKey()
            r7.setDownloadKey(r0)
            java.lang.Long r0 = r1.getFileSize()
            if (r0 == 0) goto L66
            long r4 = r0.longValue()
        L66:
            r7.setFileSize(r4)
            java.lang.Object r0 = p042bi.v.b0(r2)
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf r0 = (com.apple.android.music.playback.player.kotlinlease.lease.Sinf) r0
            java.lang.Integer r1 = r0.getId()
            if (r1 == 0) goto L7a
            int r1 = r1.intValue()
            goto L7b
        L7a:
            r1 = 0
        L7b:
            byte[] r2 = r0.getSinf()
            byte[] r0 = r0.getSinf2()
            r7.addSinf(r1, r2, r0)
            return r7
        L87:
            com.apple.android.music.playback.model.MediaAssetInfo r8 = new com.apple.android.music.playback.model.MediaAssetInfo
            long r9 = r0.playbackId
            com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils r0 = com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils.INSTANCE
            java.lang.String r2 = r1.getFlavor()
            if (r2 != 0) goto L94
            goto L95
        L94:
            r6 = r2
        L95:
            java.lang.String r13 = r0.flavor(r6)
            r15 = 1
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r16 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            r14 = 3
            r11 = r9
            r8.<init>(r9, r11, r13, r14, r15, r16)
            java.lang.String r0 = r1.getURL()
            r8.setDownloadUrl(r0)
            java.lang.String r0 = r1.getDownloadKey()
            r8.setDownloadKey(r0)
            java.lang.Long r0 = r1.getFileSize()
            if (r0 == 0) goto Lb9
            long r4 = r0.longValue()
        Lb9:
            r8.setFileSize(r4)
            return r8
        Lbd:
            r0 = 0
            return r0
    }

    public final void run() {
            r3 = this;
            tb.c$a r0 = new tb.c$a
            r0.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r0.e(r1)
            java.lang.String r1 = com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.SUBDOWNLOAD_KEY
            java.lang.String r2 = "keyName"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.f76189a = r1
            java.lang.String r1 = "Content-Type"
            java.lang.String r2 = "application/x-apple-plist"
            r0.c(r1, r2)
            byte[] r1 = r3.createRequestBody()
            r0.b(r1)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r0.f76198j
            r1.streamMode()
            tb.b r0 = r0.a()
            Nj.T0 r1 = Nj.Y.f13597b
            tb.f r0 = r0.b(r1)
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponseExtensionKt.toLeasePlaybackResponse(r0)
            r3.response = r0
            if (r0 == 0) goto L41
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils r3 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.INSTANCE
            r3.importKeyBagIfPresent(r0)
            r3 = 0
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.importSubKeyBagIfPresent(r0, r3)
        L41:
            return
    }
}
