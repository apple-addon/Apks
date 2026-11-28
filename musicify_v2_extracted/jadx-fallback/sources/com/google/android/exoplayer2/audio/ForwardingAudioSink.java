package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ForwardingAudioSink implements com.google.android.exoplayer2.audio.AudioSink {
    private final com.google.android.exoplayer2.audio.AudioSink sink;

    public ForwardingAudioSink(com.google.android.exoplayer2.audio.AudioSink r1) {
            r0 = this;
            r0.<init>()
            r0.sink = r1
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void configure(int r1, int r2, int r3, int r4, int[] r5, int r6, int r7) throws com.google.android.exoplayer2.audio.AudioSink.ConfigurationException {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.configure(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.disableTunneling()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void enableTunnelingV21(int r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.enableTunnelingV21(r1)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.flush()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            long r0 = r0.getCurrentPositionUs(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            com.google.android.exoplayer2.PlaybackParameters r0 = r0.getPlaybackParameters()
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean handleBuffer(java.nio.ByteBuffer r1, long r2) throws com.google.android.exoplayer2.audio.AudioSink.InitializationException, com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            boolean r0 = r0.handleBuffer(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.handleDiscontinuity()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            boolean r0 = r0.hasPendingData()
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            boolean r0 = r0.isEnded()
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.pause()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.play()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.playToEndOfStream()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.reset()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.setAudioAttributes(r1)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioSessionId(int r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.setAudioSessionId(r1)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAuxEffectInfo(com.google.android.exoplayer2.audio.AuxEffectInfo r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.setAuxEffectInfo(r1)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setListener(com.google.android.exoplayer2.audio.AudioSink.Listener r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.setListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.setPlaybackParameters(r1)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            r0.setVolume(r1)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean supportsOutput(int r1, int r2) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.sink
            boolean r0 = r0.supportsOutput(r1, r2)
            return r0
    }
}
