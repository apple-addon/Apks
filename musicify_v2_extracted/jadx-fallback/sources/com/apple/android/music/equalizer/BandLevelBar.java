package com.apple.android.music.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BandLevelBar extends M8.a implements android.widget.SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.equalizer.BandLevelBar.a f43076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.playback.renderer.equalizer.FrequencyBand f43077c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void E0(com.apple.android.music.playback.renderer.equalizer.FrequencyBand r1, int r2, boolean r3);

        void d();

        void y0();
    }

    public BandLevelBar(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public BandLevelBar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public BandLevelBar(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r0.setOnSeekBarChangeListener(r0)
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(android.widget.SeekBar r4, int r5, boolean r6) {
            r3 = this;
            com.apple.android.music.equalizer.BandLevelBar$a r4 = r3.f43076b
            if (r4 == 0) goto L23
            com.apple.android.music.playback.renderer.equalizer.FrequencyBand r0 = r3.f43077c
            float r5 = (float) r5
            r1 = 1120403456(0x42c80000, float:100.0)
            float r5 = r5 / r1
            int r1 = r0.getMaxLevel()
            com.apple.android.music.playback.renderer.equalizer.FrequencyBand r2 = r3.f43077c
            int r2 = r2.getMinLevel()
            int r1 = r1 - r2
            float r1 = (float) r1
            float r5 = r5 * r1
            com.apple.android.music.playback.renderer.equalizer.FrequencyBand r3 = r3.f43077c
            int r3 = r3.getMinLevel()
            float r3 = (float) r3
            float r5 = r5 + r3
            int r3 = (int) r5
            r4.E0(r0, r3, r6)
        L23:
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(android.widget.SeekBar r1) {
            r0 = this;
            com.apple.android.music.equalizer.BandLevelBar$a r0 = r0.f43076b
            if (r0 != 0) goto L5
            return
        L5:
            r0.y0()
            r0 = 0
            throw r0
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(android.widget.SeekBar r1) {
            r0 = this;
            com.apple.android.music.equalizer.BandLevelBar$a r0 = r0.f43076b
            if (r0 == 0) goto L7
            r0.d()
        L7:
            return
    }

    public void setBand(com.apple.android.music.playback.renderer.equalizer.FrequencyBand r3) {
            r2 = this;
            if (r3 == 0) goto L20
            r2.f43077c = r3
            int r0 = r3.getLevel()
            int r1 = r3.getMinLevel()
            int r0 = r0 - r1
            float r0 = (float) r0
            int r1 = r3.getMaxLevel()
            int r3 = r3.getMinLevel()
            int r1 = r1 - r3
            float r3 = (float) r1
            float r0 = r0 / r3
            r3 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r3
            int r3 = (int) r0
            r2.setProgress(r3)
        L20:
            return
    }

    public void setBandLevelListener(com.apple.android.music.equalizer.BandLevelBar.a r1) {
            r0 = this;
            r0.f43076b = r1
            return
    }
}
