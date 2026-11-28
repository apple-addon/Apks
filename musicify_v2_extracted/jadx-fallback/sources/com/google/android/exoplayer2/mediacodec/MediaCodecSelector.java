package com.google.android.exoplayer2.mediacodec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface MediaCodecSelector {
    public static final com.google.android.exoplayer2.mediacodec.MediaCodecSelector DEFAULT = null;


    static {
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector$1 r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecSelector$1
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector.DEFAULT = r0
            return
    }

    java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfos(java.lang.String r1, boolean r2, boolean r3) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;

    com.google.android.exoplayer2.mediacodec.MediaCodecInfo getPassthroughDecoderInfo() throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;
}
