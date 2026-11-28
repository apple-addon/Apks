package com.apple.android.music.equalizer;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.apple.android.music.playback.renderer.equalizer.FrequencyBand;
import p261M8.C3655a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BandLevelBar extends C3655a implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: b */
    public InterfaceC12373a f44288b;

    /* JADX INFO: renamed from: c */
    public FrequencyBand f44289c;

    /* JADX INFO: renamed from: com.apple.android.music.equalizer.BandLevelBar$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC12373a {
        /* JADX INFO: renamed from: E0 */
        void mo16334E0(FrequencyBand frequencyBand, int i10, boolean z10);

        /* JADX INFO: renamed from: d */
        void mo16335d();

        /* JADX INFO: renamed from: y0 */
        void mo16336y0();
    }

    public BandLevelBar(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
        InterfaceC12373a interfaceC12373a = this.f44288b;
        if (interfaceC12373a != null) {
            FrequencyBand frequencyBand = this.f44289c;
            interfaceC12373a.mo16334E0(frequencyBand, (int) (((i10 / 100.0f) * (frequencyBand.getMaxLevel() - this.f44289c.getMinLevel())) + this.f44289c.getMinLevel()), z10);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        InterfaceC12373a interfaceC12373a = this.f44288b;
        if (interfaceC12373a == null) {
            return;
        }
        interfaceC12373a.mo16336y0();
        throw null;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        InterfaceC12373a interfaceC12373a = this.f44288b;
        if (interfaceC12373a != null) {
            interfaceC12373a.mo16335d();
        }
    }

    public void setBand(FrequencyBand frequencyBand) {
        if (frequencyBand != null) {
            this.f44289c = frequencyBand;
            setProgress((int) (((frequencyBand.getLevel() - frequencyBand.getMinLevel()) / (frequencyBand.getMaxLevel() - frequencyBand.getMinLevel())) * 100.0f));
        }
    }

    public void setBandLevelListener(InterfaceC12373a interfaceC12373a) {
        this.f44288b = interfaceC12373a;
    }

    public BandLevelBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BandLevelBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOnSeekBarChangeListener(this);
    }
}
