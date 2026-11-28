package com.apple.android.music.equalizer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig;
import com.apple.android.music.playback.renderer.equalizer.FrequencyBand;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EQActivityFragment extends C11883a implements AdapterView.OnItemSelectedListener, CompoundButton.OnCheckedChangeListener, BandLevelBar.InterfaceC12373a, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a */
    public SeekBar f44290a;

    /* JADX INFO: renamed from: b */
    public SeekBar f44291b;

    /* JADX INFO: renamed from: c */
    public DefaultEqualizerConfig f44292c;

    @Override // com.apple.android.music.equalizer.BandLevelBar.InterfaceC12373a
    /* JADX INFO: renamed from: E0 */
    public final void mo16334E0(FrequencyBand frequencyBand, int i10, boolean z10) {
        if (z10) {
            this.f44292c.setFrequencyBandLevel(frequencyBand, i10);
            frequencyBand.getIdx();
            throw null;
        }
    }

    @Override // com.apple.android.music.equalizer.BandLevelBar.InterfaceC12373a
    /* JADX INFO: renamed from: d */
    public final void mo16335d() throws Throwable {
        DefaultEqualizerConfig defaultEqualizerConfig = this.f44292c;
        if (defaultEqualizerConfig.getCurrentPresetIdx() != -1) {
            throw null;
        }
        defaultEqualizerConfig.setCustomConfig(this.f44292c.getCustomConfig());
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        if (!z10) {
            throw null;
        }
        throw null;
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (getActivity() instanceof EQActivity) {
            super.onCreateOptionsMenu(menu, menuInflater);
            menuInflater.inflate(R.menu.activity_eq, menu);
            if (menu.findItem(R.id.eq_toggle) != null) {
                Switch r10 = (Switch) menu.findItem(R.id.eq_toggle).getActionView().findViewById(R.id.eq_switch);
                r10.setOnCheckedChangeListener(this);
                r10.setChecked(this.f44292c.isEnabled());
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_equalizer, viewGroup, false);
        this.f44292c = DefaultEqualizerConfig.getInstance();
        this.f44290a = (SeekBar) viewInflate.findViewById(R.id.bass_boost);
        this.f44291b = (SeekBar) viewInflate.findViewById(R.id.surround_sound);
        this.f44290a.setOnSeekBarChangeListener(this);
        this.f44291b.setOnSeekBarChangeListener(this);
        throw null;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        throw null;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
        if (seekBar == this.f44290a) {
            throw null;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar == this.f44290a) {
            this.f44292c.setBassBoost(seekBar.getProgress() * 10);
        } else if (seekBar == this.f44291b) {
            this.f44292c.setSurroundSound(seekBar.getProgress() * 10);
        }
    }

    @Override // com.apple.android.music.equalizer.BandLevelBar.InterfaceC12373a
    /* JADX INFO: renamed from: y0 */
    public final void mo16336y0() throws Throwable {
        DefaultEqualizerConfig defaultEqualizerConfig = this.f44292c;
        if (defaultEqualizerConfig.getCurrentPresetIdx() != -1) {
            throw null;
        }
        defaultEqualizerConfig.setCustomConfig(this.f44292c.getCustomConfig());
        getContext();
        throw null;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }
}
