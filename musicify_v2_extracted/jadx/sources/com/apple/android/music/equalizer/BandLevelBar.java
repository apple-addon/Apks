package com.apple.android.music.equalizer;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.apple.android.music.playback.renderer.equalizer.FrequencyBand;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BandLevelBar extends M8.a implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f43076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrequencyBand f43077c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void E0(FrequencyBand frequencyBand, int i10, boolean z10);

        void d();

        void y0();
    }

    public BandLevelBar(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
        a aVar = this.f43076b;
        if (aVar != null) {
            FrequencyBand frequencyBand = this.f43077c;
            aVar.E0(frequencyBand, (int) (((i10 / 100.0f) * (frequencyBand.getMaxLevel() - this.f43077c.getMinLevel())) + this.f43077c.getMinLevel()), z10);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        a aVar = this.f43076b;
        if (aVar == null) {
            return;
        }
        aVar.y0();
        throw null;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        a aVar = this.f43076b;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void setBand(FrequencyBand frequencyBand) {
        if (frequencyBand != null) {
            this.f43077c = frequencyBand;
            setProgress((int) (((frequencyBand.getLevel() - frequencyBand.getMinLevel()) / (frequencyBand.getMaxLevel() - frequencyBand.getMinLevel())) * 100.0f));
        }
    }

    public void setBandLevelListener(a aVar) {
        this.f43076b = aVar;
    }

    public BandLevelBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BandLevelBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOnSeekBarChangeListener(this);
    }
}
