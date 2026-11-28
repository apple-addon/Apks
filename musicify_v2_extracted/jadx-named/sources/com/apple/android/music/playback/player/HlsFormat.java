package com.apple.android.music.playback.player;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p170I.C2084W;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/playback/player/HlsFormat;", "", "audioGroupId", "", "codecs", "bitrate", "", "sampleRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getAudioGroupId", "()Ljava/lang/String;", "getCodecs", "getBitrate", "()I", "getSampleRate", "isDolbyCodec", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class HlsFormat {
    private final String audioGroupId;
    private final int bitrate;
    private final String codecs;
    private final int sampleRate;

    public HlsFormat() {
        this(null, null, 0, 0, 15, null);
    }

    public static /* synthetic */ HlsFormat copy$default(HlsFormat hlsFormat, String str, String str2, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = hlsFormat.audioGroupId;
        }
        if ((i12 & 2) != 0) {
            str2 = hlsFormat.codecs;
        }
        if ((i12 & 4) != 0) {
            i10 = hlsFormat.bitrate;
        }
        if ((i12 & 8) != 0) {
            i11 = hlsFormat.sampleRate;
        }
        return hlsFormat.copy(str, str2, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAudioGroupId() {
        return this.audioGroupId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCodecs() {
        return this.codecs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBitrate() {
        return this.bitrate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final HlsFormat copy(String audioGroupId, String codecs, int bitrate, int sampleRate) {
        C19981l.m26525g(audioGroupId, "audioGroupId");
        C19981l.m26525g(codecs, "codecs");
        return new HlsFormat(audioGroupId, codecs, bitrate, sampleRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HlsFormat)) {
            return false;
        }
        HlsFormat hlsFormat = (HlsFormat) other;
        return C19981l.m26521c(this.audioGroupId, hlsFormat.audioGroupId) && C19981l.m26521c(this.codecs, hlsFormat.codecs) && this.bitrate == hlsFormat.bitrate && this.sampleRate == hlsFormat.sampleRate;
    }

    public final String getAudioGroupId() {
        return this.audioGroupId;
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final String getCodecs() {
        return this.codecs;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        return Integer.hashCode(this.sampleRate) + C2084W.m3470a(this.bitrate, C2448C.m3853a(this.audioGroupId.hashCode() * 31, 31, this.codecs), 31);
    }

    public final boolean isDolbyCodec() {
        return C19981l.m26521c(this.codecs, AudioCodec.AUDIO_CODEC_EAC3_JOC) || C19981l.m26521c(this.codecs, AudioCodec.AUDIO_CODEC_EAC3) || C19981l.m26521c(this.codecs, AudioCodec.AUDIO_CODEC_AC3);
    }

    public String toString() {
        String str = this.audioGroupId;
        String str2 = this.codecs;
        int i10 = this.bitrate;
        int i11 = this.sampleRate;
        StringBuilder sbM226b = C0087m.m226b("HlsFormat(audioGroupId=", str, ", codecs=", str2, ", bitrate=");
        sbM226b.append(i10);
        sbM226b.append(", sampleRate=");
        sbM226b.append(i11);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public HlsFormat(String audioGroupId, String codecs, int i10, int i11) {
        C19981l.m26525g(audioGroupId, "audioGroupId");
        C19981l.m26525g(codecs, "codecs");
        this.audioGroupId = audioGroupId;
        this.codecs = codecs;
        this.bitrate = i10;
        this.sampleRate = i11;
    }

    public /* synthetic */ HlsFormat(String str, String str2, int i10, int i11, int i12, C19976g c19976g) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? "" : str2, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }
}
