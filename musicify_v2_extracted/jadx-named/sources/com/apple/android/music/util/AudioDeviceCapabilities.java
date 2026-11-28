package com.apple.android.music.util;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import androidx.annotation.Keep;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/util/AudioDeviceCapabilities;", "", "<init>", "()V", "Lcom/google/android/exoplayer2/audio/AudioCapabilities;", "audioCapabilities", "", "isDolbyAtmosAvailable", "(Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioDeviceCapabilities {

    /* JADX INFO: renamed from: a */
    public static final AudioDeviceCapabilities f52433a = new AudioDeviceCapabilities();

    /* JADX INFO: renamed from: a */
    public static final boolean m19267a(Integer num, AudioCapability audioCapability) {
        C19981l.m26525g(audioCapability, "audioCapability");
        if (audioCapability.getValue() != AudioCapability.DolbyAtmos.getValue() || isDolbyAtmosAvailable(null)) {
            if (audioCapability.getValue() == AudioCapability.Surround.getValue()) {
                boolean zM19268b = m19268b(MimeTypes.AUDIO_E_AC3, null);
                if (!m19268b(MimeTypes.AUDIO_AC3, null) || !zM19268b) {
                    return false;
                }
            }
            if (num != null && num.intValue() != 0 && (num.intValue() & audioCapability.getValue()) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m19268b(String str, AudioCapabilities audioCapabilities) {
        int encoding = MimeTypes.getEncoding(str);
        f52433a.getClass();
        MediaCodecList mediaCodecList = new MediaCodecList(1);
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 2);
        C19981l.m26524f(mediaFormatCreateAudioFormat, "createAudioFormat(...)");
        if (mediaCodecList.findDecoderForFormat(mediaFormatCreateAudioFormat) == null) {
            if (audioCapabilities != null && !audioCapabilities.supportsEncoding(encoding)) {
                return false;
            }
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(encoding).setChannelMask(12).setSampleRate(AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS).build();
            C19981l.m26524f(audioFormatBuild, "build(...)");
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
            C19981l.m26524f(audioAttributesBuild, "build(...)");
            if (!AudioTrack.isDirectPlaybackSupported(audioFormatBuild, audioAttributesBuild)) {
                return false;
            }
        }
        return true;
    }

    @Keep
    public static final boolean isDolbyAtmosAvailable() {
        return isDolbyAtmosAvailable(null);
    }

    @Keep
    public static final boolean isDolbyAtmosAvailable(AudioCapabilities audioCapabilities) {
        return m19268b(MimeTypes.AUDIO_E_AC3_JOC, audioCapabilities);
    }
}
