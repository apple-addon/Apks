package com.apple.android.music.playback.renderer;

import android.content.Context;
import android.os.Handler;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.player.mediasource.ProtectedSampleStream;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.MediaCodecAudioRenderer;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.source.SampleStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J.\u0010\"\u001a\u00020#2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;", "Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;", "context", "Landroid/content/Context;", "mediaCodecSelector", "Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;", "eventHandler", "Landroid/os/Handler;", "eventListener", "Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;", "decryptorWrapper", "Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;", "drmManager", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "audioCapabilities", "Lcom/google/android/exoplayer2/audio/AudioCapabilities;", "enableDelayOnAudioTrackReconfiguration", "", "audioProcessors", "", "Lcom/google/android/exoplayer2/audio/AudioProcessor;", "<init>", "(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V", "getEnableDelayOnAudioTrackReconfiguration", "()Z", "onInputFormatChanged", "", "formatHolder", "Lcom/google/android/exoplayer2/FormatHolder;", "invalidatePeriodId", "stream", "Lcom/google/android/exoplayer2/source/SampleStream;", "periodId", "", "supportsFormat", "", "drmSessionManager", "Lcom/google/android/exoplayer2/drm/DrmSessionManager;", "Lcom/google/android/exoplayer2/drm/FrameworkMediaCrypto;", "format", "Lcom/google/android/exoplayer2/Format;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SVMediaCodecAudioRenderer extends MediaCodecAudioRenderer {
    private static final String TAG = "SVMediaCodecAudioRenderer";
    private final boolean enableDelayOnAudioTrackReconfiguration;

    public /* synthetic */ SVMediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, Handler handler, AudioRendererEventListener audioRendererEventListener, DecryptoProxyWrapper decryptoProxyWrapper, DrmManager drmManager, AudioCapabilities audioCapabilities, boolean z10, AudioProcessor[] audioProcessorArr, int i10, C19976g c19976g) {
        this(context, mediaCodecSelector, handler, audioRendererEventListener, decryptoProxyWrapper, drmManager, audioCapabilities, (i10 & 128) != 0 ? false : z10, audioProcessorArr);
    }

    public final boolean getEnableDelayOnAudioTrackReconfiguration() {
        return this.enableDelayOnAudioTrackReconfiguration;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void invalidatePeriodId(SampleStream stream, long periodId) {
        C19981l.m26525g(stream, "stream");
        if (stream instanceof ProtectedSampleStream) {
            ((ProtectedSampleStream) stream).getAssetInfo().setPeriodId(periodId);
        }
    }

    @Override // com.google.android.exoplayer2.audio.MediaCodecAudioRenderer, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onInputFormatChanged(FormatHolder formatHolder) throws ExoPlaybackException {
        C19981l.m26525g(formatHolder, "formatHolder");
        super.onInputFormatChanged(formatHolder);
        SampleStream stream = getStream();
        ProtectedSampleStream protectedSampleStream = stream instanceof ProtectedSampleStream ? (ProtectedSampleStream) stream : null;
        MediaAssetInfo assetInfo = protectedSampleStream != null ? protectedSampleStream.getAssetInfo() : null;
        this.eventDispatcher.inputFormatChanged(Long.valueOf(assetInfo != null ? assetInfo.getPeriodId() : 0L), getInputFormat());
    }

    @Override // com.google.android.exoplayer2.audio.MediaCodecAudioRenderer, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, Format format) {
        if (this.enableDelayOnAudioTrackReconfiguration || format == null || !format.iTunesEncryptionScheme) {
            return super.supportsFormat(mediaCodecSelector, drmSessionManager, format);
        }
        Format.toLogString(format);
        return RendererCapabilities.create(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVMediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, Handler eventHandler, AudioRendererEventListener eventListener, DecryptoProxyWrapper decryptorWrapper, DrmManager drmManager, AudioCapabilities audioCapabilities, boolean z10, AudioProcessor... audioProcessors) {
        super(context, mediaCodecSelector, eventHandler, eventListener, drmManager, decryptorWrapper, audioCapabilities, z10, (AudioProcessor[]) Arrays.copyOf(audioProcessors, audioProcessors.length));
        C19981l.m26525g(context, "context");
        C19981l.m26525g(mediaCodecSelector, "mediaCodecSelector");
        C19981l.m26525g(eventHandler, "eventHandler");
        C19981l.m26525g(eventListener, "eventListener");
        C19981l.m26525g(decryptorWrapper, "decryptorWrapper");
        C19981l.m26525g(drmManager, "drmManager");
        C19981l.m26525g(audioCapabilities, "audioCapabilities");
        C19981l.m26525g(audioProcessors, "audioProcessors");
        this.enableDelayOnAudioTrackReconfiguration = z10;
    }
}
