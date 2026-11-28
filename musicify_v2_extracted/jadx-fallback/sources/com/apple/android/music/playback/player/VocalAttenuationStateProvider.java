package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\tJ\u0019\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0010R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "playbackQueueManager", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "mimeType", "getMimeType", "()Ljava/lang/String;", "setMimeType", "(Ljava/lang/String;)V", "mode", "", "getMode", "()I", "setMode", "(I)V", "setPlaybackQueueManager", "", "connectToAudioProviders", "renderers", "", "Lcom/google/android/exoplayer2/Renderer;", "([Lcom/google/android/exoplayer2/Renderer;)V", "getState", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VocalAttenuationStateProvider {
    public static final com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion Companion = null;
    private final java.lang.String TAG;
    private java.lang.String mimeType;
    private int mode;
    private com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;", "", "<init>", "()V", "isDeviceSupported", "", "isCodecInputSupported", "mimeType", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final boolean isCodecInputSupported(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "mimeType"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "audio/mp4a-latm"
                boolean r0 = r0.equalsIgnoreCase(r1)
                return r0
        }

        public final boolean isDeviceSupported() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion r0 = new com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion = r0
            return
    }

    public VocalAttenuationStateProvider() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "VocalAttenuationStateProvider"
            r1.TAG = r0
            return
    }

    public final void connectToAudioProviders(com.google.android.exoplayer2.Renderer[] r5) {
            r4 = this;
            java.lang.String r0 = "renderers"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            r2 = r5[r1]
            boolean r3 = r2 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r3 == 0) goto L19
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.playback.renderer.SVAudioRendererV2"
            kotlin.jvm.internal.l.e(r2, r3)
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r2 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r2
            r2.setVocalAttenuationStateProvider(r4)
        L19:
            int r1 = r1 + 1
            goto L7
        L1c:
            return
    }

    public final java.lang.String getMimeType() {
            r0 = this;
            java.lang.String r0 = r0.mimeType
            return r0
    }

    public final int getMode() {
            r0 = this;
            int r0 = r0.mode
            return r0
    }

    public final int getState() {
            r3 = this;
            com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion r0 = com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion
            boolean r1 = r0.isDeviceSupported()
            if (r1 != 0) goto La
            r3 = 2
            return r3
        La:
            java.lang.String r1 = r3.mimeType
            r2 = 4
            if (r1 == 0) goto L60
            kotlin.jvm.internal.l.d(r1)
            int r1 = r1.length()
            if (r1 != 0) goto L19
            goto L60
        L19:
            java.lang.String r1 = r3.mimeType
            kotlin.jvm.internal.l.d(r1)
            boolean r0 = r0.isCodecInputSupported(r1)
            if (r0 != 0) goto L25
            return r2
        L25:
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r3.playbackQueueManager
            r1 = 0
            java.lang.String r2 = "playbackQueueManager"
            if (r0 == 0) goto L5c
            if (r0 == 0) goto L58
            int r1 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            if (r0 == 0) goto L41
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.getItem()
            if (r1 == 0) goto L41
            r1.getTitle()
        L41:
            if (r0 == 0) goto L56
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            boolean r0 = r0.isVocalAttenuationAllowed()
            if (r0 != 0) goto L4e
            goto L56
        L4e:
            int r3 = r3.mode
            if (r3 != 0) goto L54
            r3 = 1
            return r3
        L54:
            r3 = 0
            return r3
        L56:
            r3 = 3
            return r3
        L58:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L5c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L60:
            return r2
    }

    public final void setMimeType(java.lang.String r1) {
            r0 = this;
            r0.mimeType = r1
            return
    }

    public final void setMode(int r1) {
            r0 = this;
            r0.mode = r1
            return
    }

    public final void setPlaybackQueueManager(com.apple.android.music.playback.queue.PlaybackQueueManager r2) {
            r1 = this;
            java.lang.String r0 = "playbackQueueManager"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.playbackQueueManager = r2
            return
    }
}
