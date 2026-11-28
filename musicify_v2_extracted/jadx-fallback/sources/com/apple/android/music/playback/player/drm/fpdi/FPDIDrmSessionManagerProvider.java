package com.apple.android.music.playback.player.drm.fpdi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;", "Landroidx/media3/exoplayer/drm/d;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "certManager", "Lkotlin/Function1;", "", "", "callback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;Loi/l;)V", "Lz3/w;", "mediaItem", "Landroidx/media3/exoplayer/drm/k;", "get", "(Lz3/w;)Landroidx/media3/exoplayer/drm/k;", "Lz3/w$e;", "drmConfiguration", "createManager", "(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;", "Landroid/content/Context;", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "Loi/l;", "Lz3/w;", "Landroidx/media3/exoplayer/drm/u;", "provisioningDelegate$delegate", "Lai/k;", "getProvisioningDelegate", "()Landroidx/media3/exoplayer/drm/u;", "provisioningDelegate", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FPDIDrmSessionManagerProvider extends androidx.media3.exoplayer.drm.d {
    public static final com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider.Companion Companion = null;
    private static final int MIN_LOADABLE_RETRY_COUNT = 1;
    private static final java.lang.String TAG = "FPDISessionMgrProvider";
    private p308oi.l<? super byte[], kotlin.Unit> callback;
    private final com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager certManager;
    private final android.content.Context context;
    private p509z3.C7059w mediaItem;
    private final p020ai.k provisioningDelegate$delegate;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$Companion;", "", "<init>", "()V", "TAG", "", "MIN_LOADABLE_RETRY_COUNT", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider$Companion r0 = new com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider.Companion = r0
            return
    }

    public FPDIDrmSessionManagerProvider(android.content.Context r2, com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager r3, p308oi.l<? super byte[], kotlin.Unit> r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "certManager"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.context = r2
            r1.certManager = r3
            r1.callback = r4
            Qa.b r2 = new Qa.b
            r3 = 3
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.provisioningDelegate$delegate = r2
            return
    }

    public static /* synthetic */ androidx.media3.exoplayer.drm.u a() {
            androidx.media3.exoplayer.drm.u r0 = provisioningDelegate_delegate$lambda$0()
            return r0
    }

    public static final /* synthetic */ p308oi.l access$getCallback$p(com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider r0) {
            oi.l<? super byte[], kotlin.Unit> r0 = r0.callback
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager access$getCertManager$p(com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider r0) {
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager r0 = r0.certManager
            return r0
    }

    public static final /* synthetic */ p509z3.C7059w access$getMediaItem$p(com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider r0) {
            z3.w r0 = r0.mediaItem
            return r0
    }

    public static final /* synthetic */ androidx.media3.exoplayer.drm.u access$getProvisioningDelegate(com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider r0) {
            androidx.media3.exoplayer.drm.u r0 = r0.getProvisioningDelegate()
            return r0
    }

    private final androidx.media3.exoplayer.drm.u getProvisioningDelegate() {
            r0 = this;
            ai.k r0 = r0.provisioningDelegate$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.media3.exoplayer.drm.u r0 = (androidx.media3.exoplayer.drm.u) r0
            return r0
    }

    private static final androidx.media3.exoplayer.drm.u provisioningDelegate_delegate$lambda$0() {
            androidx.media3.exoplayer.drm.u r0 = new androidx.media3.exoplayer.drm.u
            F3.p$a r1 = new F3.p$a
            r1.<init>()
            r2 = 0
            r3 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.d
    public androidx.media3.exoplayer.drm.k createManager(p509z3.C7059w.e r10) {
            r9 = this;
            java.lang.String r0 = "drmConfiguration"
            kotlin.jvm.internal.l.g(r10, r0)
            android.os.Bundle r0 = r10.b()
            r0.toString()
            com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1 r3 = new com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1
            r3.<init>(r9)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            int r9 = p509z3.C7048k.f86764a
            r9 = 0
            int[] r6 = new int[r9]
            V3.h r8 = new V3.h
            r9 = 1
            r8.<init>(r9)
            java.util.UUID r2 = r10.f87043a
            r2.getClass()
            androidx.media3.exoplayer.drm.b r1 = new androidx.media3.exoplayer.drm.b
            boolean r5 = r10.f87046d
            boolean r7 = r10.f87047e
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            byte[] r9 = r10.f87050h
            if (r9 == 0) goto L39
            int r10 = r9.length
            byte[] r9 = java.util.Arrays.copyOf(r9, r10)
            goto L3a
        L39:
            r9 = 0
        L3a:
            java.util.ArrayList r10 = r1.f31891m
            boolean r10 = r10.isEmpty()
            F3.m.y(r10)
            r1.f31900v = r9
            return r1
    }

    @Override // androidx.media3.exoplayer.drm.d, androidx.media3.exoplayer.drm.l
    public androidx.media3.exoplayer.drm.k get(p509z3.C7059w r2) {
            r1 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.mediaItem = r2
            androidx.media3.exoplayer.drm.k r1 = super.get(r2)
            java.lang.String r2 = "get(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }
}
