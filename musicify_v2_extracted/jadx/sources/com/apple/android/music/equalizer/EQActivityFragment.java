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
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig;
import com.apple.android.music.playback.renderer.equalizer.FrequencyBand;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EQActivityFragment extends C3464a implements AdapterView.OnItemSelectedListener, CompoundButton.OnCheckedChangeListener, BandLevelBar.a, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SeekBar f43078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SeekBar f43079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DefaultEqualizerConfig f43080c;

    @Override // com.apple.android.music.equalizer.BandLevelBar.a
    public final void E0(FrequencyBand frequencyBand, int i10, boolean z10) {
        if (z10) {
            this.f43080c.setFrequencyBandLevel(frequencyBand, i10);
            frequencyBand.getIdx();
            throw null;
        }
    }

    @Override // com.apple.android.music.equalizer.BandLevelBar.a
    public final void d() throws Throwable {
        DefaultEqualizerConfig defaultEqualizerConfig = this.f43080c;
        if (defaultEqualizerConfig.getCurrentPresetIdx() != -1) {
            throw null;
        }
        defaultEqualizerConfig.setCustomConfig(this.f43080c.getCustomConfig());
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        if (!z10) {
            throw null;
        }
        throw null;
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (getActivity() instanceof EQActivity) {
            super.onCreateOptionsMenu(menu, menuInflater);
            menuInflater.inflate(R.menu.activity_eq, menu);
            if (menu.findItem(R.id.eq_toggle) != null) {
                Switch r10 = (Switch) menu.findItem(R.id.eq_toggle).getActionView().findViewById(R.id.eq_switch);
                r10.setOnCheckedChangeListener(this);
                r10.setChecked(this.f43080c.isEnabled());
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_equalizer, viewGroup, false);
        this.f43080c = DefaultEqualizerConfig.getInstance();
        this.f43078a = (SeekBar) viewInflate.findViewById(R.id.bass_boost);
        this.f43079b = (SeekBar) viewInflate.findViewById(R.id.surround_sound);
        this.f43078a.setOnSeekBarChangeListener(this);
        this.f43079b.setOnSeekBarChangeListener(this);
        throw null;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        throw null;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
        if (seekBar == this.f43078a) {
            throw null;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar == this.f43078a) {
            this.f43080c.setBassBoost(seekBar.getProgress() * 10);
        } else if (seekBar == this.f43079b) {
            this.f43080c.setSurroundSound(seekBar.getProgress() * 10);
        }
    }

    @Override // com.apple.android.music.equalizer.BandLevelBar.a
    public final void y0() throws Throwable {
        DefaultEqualizerConfig defaultEqualizerConfig = this.f43080c;
        if (defaultEqualizerConfig.getCurrentPresetIdx() != -1) {
            throw null;
        }
        defaultEqualizerConfig.setCustomConfig(this.f43080c.getCustomConfig());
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
