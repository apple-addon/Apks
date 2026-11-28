package com.apple.android.music.playback.player.mediasource;

import com.apple.android.music.playback.model.MediaAssetInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ProtectedSampleStream implements SampleStream {
    private static final int TRACK_ID_UNKNOWN = -1;
    private final MediaAssetInfo assetInfo;
    private Format format;
    private final SampleStream source;
    private final int track;

    public ProtectedSampleStream(SampleStream sampleStream, MediaAssetInfo mediaAssetInfo, int i10) {
        this.source = sampleStream;
        this.assetInfo = mediaAssetInfo;
        this.track = i10;
    }

    public MediaAssetInfo getAssetInfo() {
        return this.assetInfo;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int getTrack() {
        return this.track;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
        return this.source.isReady();
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() throws IOException {
        this.source.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z10) {
        int data = this.source.readData(formatHolder, decoderInputBuffer, z10);
        Format format = formatHolder.format;
        if (format != null) {
            this.format = format;
        }
        if (this.format != null) {
            int protectionType = this.assetInfo.getProtectionType();
            if (protectionType == 1) {
                decoderInputBuffer.appCryptoInfo.reset();
                return data;
            }
            decoderInputBuffer.appCryptoInfo.protectionType = protectionType;
            if (protectionType == 3) {
                int iIntValue = Integer.valueOf(this.format.f53897id).intValue();
                decoderInputBuffer.appCryptoInfo.data1 = this.assetInfo.getSinf1(iIntValue);
                decoderInputBuffer.appCryptoInfo.data2 = this.assetInfo.getSinf2(iIntValue);
                return data;
            }
            if (protectionType == 2) {
                int iIntValue2 = Integer.valueOf(this.format.f53897id).intValue();
                decoderInputBuffer.appCryptoInfo.data1 = this.assetInfo.getDpInfo(iIntValue2);
                decoderInputBuffer.appCryptoInfo.data2 = new byte[0];
                return data;
            }
            if (protectionType == 6) {
                int iIntValue3 = Integer.valueOf(this.format.f53897id).intValue();
                decoderInputBuffer.appCryptoInfo.data1 = this.assetInfo.getSinf1(iIntValue3);
                decoderInputBuffer.appCryptoInfo.data2 = new byte[0];
            }
        }
        return data;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long j10) {
        return this.source.skipData(j10);
    }
}
