package com.google.android.exoplayer2.mediacodec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements MediaCodecUtil.ScoreProvider {
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider
    public final int getScore(Object obj) {
        return MediaCodecUtil.lambda$applyWorkarounds$2((MediaCodecInfo) obj);
    }
}
