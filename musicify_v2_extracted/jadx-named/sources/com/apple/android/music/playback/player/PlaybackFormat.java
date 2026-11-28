package com.apple.android.music.playback.player;

import com.apple.android.music.playback.util.MediaPlayerUtil;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.Format;
import java.io.Serializable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p170I.C2084W;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0002%&BE\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0003J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003JS\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/playback/player/PlaybackFormat;", "Ljava/io/Serializable;", "bitDepth", "", "bitRate", "sampleRate", "codecMimeType", "", "codecs", "channelCount", "audioGroupId", "<init>", "(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getBitDepth", "()I", "getSampleRate", "getCodecMimeType", "()Ljava/lang/String;", "getCodecs", "getChannelCount", "getAudioGroupId", "getBitRate", "getChannelConfig", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "Builder", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlaybackFormat implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "PlaybackFormat";
    private static final Pattern audioGroupIdBitratePattern;
    private static final long serialVersionUID = 1;
    private final String audioGroupId;
    private final int bitDepth;
    private final int bitRate;
    private final int channelCount;
    private final String codecMimeType;
    private final String codecs;
    private final int sampleRate;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\tJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;", "", "<init>", "()V", "bitDepth", "", "bitRate", "sampleRate", "codecMimeType", "", "codecs", "channelCount", "audioGroupId", "build", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Builder {
        private String audioGroupId;
        private int bitDepth;
        private int bitRate;
        private int channelCount;
        private String codecMimeType = "";
        private String codecs;
        private int sampleRate;

        public final Builder audioGroupId(String audioGroupId) {
            this.audioGroupId = audioGroupId;
            return this;
        }

        public final Builder bitDepth(int bitDepth) {
            this.bitDepth = bitDepth;
            return this;
        }

        public final Builder bitRate(int bitRate) {
            this.bitRate = bitRate;
            return this;
        }

        public final PlaybackFormat build() {
            return new PlaybackFormat(this.bitDepth, this.bitRate, this.sampleRate, this.codecMimeType, this.codecs, this.channelCount, this.audioGroupId, null);
        }

        public final Builder channelCount(int channelCount) {
            this.channelCount = channelCount;
            return this;
        }

        public final Builder codecMimeType(String codecMimeType) {
            C19981l.m26525g(codecMimeType, "codecMimeType");
            this.codecMimeType = codecMimeType;
            return this;
        }

        public final Builder codecs(String codecs) {
            this.codecs = codecs;
            return this;
        }

        public final Builder sampleRate(int sampleRate) {
            this.sampleRate = sampleRate;
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;", "", "<init>", "()V", "serialVersionUID", "", "TAG", "", "audioGroupIdBitratePattern", "Ljava/util/regex/Pattern;", "fromFormat", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "format", "Lcom/google/android/exoplayer2/Format;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final PlaybackFormat fromFormat(Format format) {
            String str = format != null ? format.sampleMimeType : null;
            if (format == null || str == null) {
                return null;
            }
            Builder builderSampleRate = new Builder().bitDepth(format.bitDepth).sampleRate(format.sampleRate);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            return builderSampleRate.codecMimeType(C1732w.m2970B(lowerCase, "audio/", "")).codecs(format.codecs).bitRate(format.bitrate).channelCount(format.channelCount).audioGroupId(MediaPlayerUtil.getAudioGroupIdFromFormat(format)).build();
        }

        private Companion() {
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("([0-9]+)$");
        C19981l.m26524f(patternCompile, "compile(...)");
        audioGroupIdBitratePattern = patternCompile;
    }

    public /* synthetic */ PlaybackFormat(int i10, int i11, int i12, String str, String str2, int i13, String str3, C19976g c19976g) {
        this(i10, i11, i12, str, str2, i13, str3);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final int getBitRate() {
        return this.bitRate;
    }

    public static /* synthetic */ PlaybackFormat copy$default(PlaybackFormat playbackFormat, int i10, int i11, int i12, String str, String str2, int i13, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = playbackFormat.bitDepth;
        }
        if ((i14 & 2) != 0) {
            i11 = playbackFormat.bitRate;
        }
        if ((i14 & 4) != 0) {
            i12 = playbackFormat.sampleRate;
        }
        if ((i14 & 8) != 0) {
            str = playbackFormat.codecMimeType;
        }
        if ((i14 & 16) != 0) {
            str2 = playbackFormat.codecs;
        }
        if ((i14 & 32) != 0) {
            i13 = playbackFormat.channelCount;
        }
        if ((i14 & 64) != 0) {
            str3 = playbackFormat.audioGroupId;
        }
        int i15 = i13;
        String str4 = str3;
        String str5 = str2;
        int i16 = i12;
        return playbackFormat.copy(i10, i11, i16, str, str5, i15, str4);
    }

    public static final PlaybackFormat fromFormat(Format format) {
        return INSTANCE.fromFormat(format);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBitDepth() {
        return this.bitDepth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSampleRate() {
        return this.sampleRate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCodecMimeType() {
        return this.codecMimeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCodecs() {
        return this.codecs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getChannelCount() {
        return this.channelCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAudioGroupId() {
        return this.audioGroupId;
    }

    public final PlaybackFormat copy(int bitDepth, int bitRate, int sampleRate, String codecMimeType, String codecs, int channelCount, String audioGroupId) {
        C19981l.m26525g(codecMimeType, "codecMimeType");
        return new PlaybackFormat(bitDepth, bitRate, sampleRate, codecMimeType, codecs, channelCount, audioGroupId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackFormat)) {
            return false;
        }
        PlaybackFormat playbackFormat = (PlaybackFormat) other;
        return this.bitDepth == playbackFormat.bitDepth && this.bitRate == playbackFormat.bitRate && this.sampleRate == playbackFormat.sampleRate && C19981l.m26521c(this.codecMimeType, playbackFormat.codecMimeType) && C19981l.m26521c(this.codecs, playbackFormat.codecs) && this.channelCount == playbackFormat.channelCount && C19981l.m26521c(this.audioGroupId, playbackFormat.audioGroupId);
    }

    public final String getAudioGroupId() {
        return this.audioGroupId;
    }

    public final int getBitDepth() {
        return this.bitDepth;
    }

    public final int getBitRate() {
        String str;
        if (C1708A.m2849F(this.codecMimeType, AudioCodec.AUDIO_CODEC_ALAC, false) || (str = this.audioGroupId) == null) {
            return this.bitRate;
        }
        Matcher matcher = audioGroupIdBitratePattern.matcher(str);
        if (!matcher.find()) {
            return this.bitRate;
        }
        String strGroup = matcher.group(0);
        if (strGroup == null) {
            return this.bitRate;
        }
        if (C1708A.m2849F(this.codecMimeType, "eac3", false) && strGroup.length() > 0) {
            strGroup = strGroup.substring(1);
            C19981l.m26524f(strGroup, "substring(...)");
        }
        try {
            return Integer.parseInt(strGroup) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        } catch (NumberFormatException unused) {
            return this.bitRate;
        }
    }

    public final String getChannelConfig() {
        String str = this.codecMimeType;
        int iHashCode = str.hashCode();
        if (iHashCode == -1293439939) {
            return !str.equals("eac3-joc") ? "stereo" : "ATMOS";
        }
        if (iHashCode != 96337) {
            return (iHashCode == 3105228 && str.equals("eac3")) ? "7.1" : "stereo";
        }
        return !str.equals("ac3") ? "stereo" : "5.1";
    }

    public final int getChannelCount() {
        return this.channelCount;
    }

    public final String getCodecMimeType() {
        return this.codecMimeType;
    }

    public final String getCodecs() {
        return this.codecs;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        int iM3853a = C2448C.m3853a(C2084W.m3470a(this.sampleRate, C2084W.m3470a(this.bitRate, Integer.hashCode(this.bitDepth) * 31, 31), 31), 31, this.codecMimeType);
        String str = this.codecs;
        int iM3470a = C2084W.m3470a(this.channelCount, (iM3853a + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.audioGroupId;
        return iM3470a + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        int i10 = this.bitDepth;
        int i11 = this.bitRate;
        int i12 = this.sampleRate;
        String str = this.codecMimeType;
        String str2 = this.codecs;
        int i13 = this.channelCount;
        String str3 = this.audioGroupId;
        StringBuilder sbM31d = C0004e.m31d("PlaybackFormat(bitDepth=", i10, ", bitRate=", i11, ", sampleRate=");
        sbM31d.append(i12);
        sbM31d.append(", codecMimeType=");
        sbM31d.append(str);
        sbM31d.append(", codecs=");
        C2446B.m3850e(sbM31d, str2, ", channelCount=", i13, ", audioGroupId=");
        return C2446B.m3847a(sbM31d, str3, ")");
    }

    private PlaybackFormat(int i10, int i11, int i12, String str, String str2, int i13, String str3) {
        this.bitDepth = i10;
        this.bitRate = i11;
        this.sampleRate = i12;
        this.codecMimeType = str;
        this.codecs = str2;
        this.channelCount = i13;
        this.audioGroupId = str3;
    }
}
