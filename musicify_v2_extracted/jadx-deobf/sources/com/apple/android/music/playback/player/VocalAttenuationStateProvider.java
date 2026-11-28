package com.apple.android.music.playback.player;

import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.renderer.SVAudioRendererV2;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\tJ\u0019\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0010R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "playbackQueueManager", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "mimeType", "getMimeType", "()Ljava/lang/String;", "setMimeType", "(Ljava/lang/String;)V", "mode", "", "getMode", "()I", "setMode", "(I)V", "setPlaybackQueueManager", "", "connectToAudioProviders", "renderers", "", "Lcom/google/android/exoplayer2/Renderer;", "([Lcom/google/android/exoplayer2/Renderer;)V", "getState", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class VocalAttenuationStateProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String TAG = "VocalAttenuationStateProvider";
    private String mimeType;
    private int mode;
    private PlaybackQueueManager playbackQueueManager;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;", "", "<init>", "()V", "isDeviceSupported", "", "isCodecInputSupported", "mimeType", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final boolean isCodecInputSupported(String mimeType) {
            C19981l.m26525g(mimeType, "mimeType");
            return MimeTypes.AUDIO_AAC.equalsIgnoreCase(mimeType);
        }

        public final boolean isDeviceSupported() {
            return false;
        }

        private Companion() {
        }
    }

    public final void connectToAudioProviders(Renderer[] renderers) {
        C19981l.m26525g(renderers, "renderers");
        for (Renderer renderer : renderers) {
            if (renderer instanceof SVAudioRendererV2) {
                C19981l.m26523e(renderer, "null cannot be cast to non-null type com.apple.android.music.playback.renderer.SVAudioRendererV2");
                ((SVAudioRendererV2) renderer).setVocalAttenuationStateProvider(this);
            }
        }
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final int getMode() {
        return this.mode;
    }

    public final int getState() {
        PlayerMediaItem item;
        Companion companion = INSTANCE;
        if (!companion.isDeviceSupported()) {
            return 2;
        }
        String str = this.mimeType;
        if (str != null) {
            C19981l.m26522d(str);
            if (str.length() != 0) {
                String str2 = this.mimeType;
                C19981l.m26522d(str2);
                if (!companion.isCodecInputSupported(str2)) {
                    return 4;
                }
                PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
                if (playbackQueueManager == null) {
                    C19981l.m26531m("playbackQueueManager");
                    throw null;
                }
                if (playbackQueueManager == null) {
                    C19981l.m26531m("playbackQueueManager");
                    throw null;
                }
                PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
                if (itemAtIndex != null && (item = itemAtIndex.getItem()) != null) {
                    item.getTitle();
                }
                if (itemAtIndex == null || !itemAtIndex.getItem().isVocalAttenuationAllowed()) {
                    return 3;
                }
                return this.mode == 0 ? 1 : 0;
            }
        }
        return 4;
    }

    public final void setMimeType(String str) {
        this.mimeType = str;
    }

    public final void setMode(int i10) {
        this.mode = i10;
    }

    public final void setPlaybackQueueManager(PlaybackQueueManager playbackQueueManager) {
        C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
        this.playbackQueueManager = playbackQueueManager;
    }
}
