package com.apple.android.music.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EQActivityFragment extends com.apple.android.music.common.fragment.C3464a implements android.widget.AdapterView.OnItemSelectedListener, android.widget.CompoundButton.OnCheckedChangeListener, com.apple.android.music.equalizer.BandLevelBar.a, android.widget.SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.widget.SeekBar f43078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.SeekBar f43079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig f43080c;

    public EQActivityFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.equalizer.BandLevelBar.a
    public final void E0(com.apple.android.music.playback.renderer.equalizer.FrequencyBand r1, int r2, boolean r3) {
            r0 = this;
            if (r3 != 0) goto L3
            return
        L3:
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r0 = r0.f43080c
            r0.setFrequencyBandLevel(r1, r2)
            r1.getIdx()
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.equalizer.BandLevelBar.a
    public final void d() {
            r3 = this;
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r0 = r3.f43080c
            int r1 = r0.getCurrentPresetIdx()
            r2 = -1
            if (r1 != r2) goto L13
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r3 = r3.f43080c
            java.util.List r3 = r3.getCustomConfig()
            r0.setCustomConfig(r3)
            return
        L13:
            r3 = 0
            throw r3
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(android.widget.CompoundButton r1, boolean r2) {
            r0 = this;
            r0 = 0
            if (r2 != 0) goto L4
            throw r0
        L4:
            throw r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            r1 = 1
            r0.setHasOptionsMenu(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(android.view.Menu r2, android.view.MenuInflater r3) {
            r1 = this;
            androidx.fragment.app.t r0 = r1.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.equalizer.EQActivity
            if (r0 == 0) goto L37
            super.onCreateOptionsMenu(r2, r3)
            r0 = 2131689474(0x7f0f0002, float:1.9007964E38)
            r3.inflate(r0, r2)
            r3 = 2131362666(0x7f0a036a, float:1.834512E38)
            android.view.MenuItem r0 = r2.findItem(r3)
            if (r0 == 0) goto L37
            android.view.MenuItem r2 = r2.findItem(r3)
            android.view.View r2 = r2.getActionView()
            r3 = 2131362665(0x7f0a0369, float:1.8345117E38)
            android.view.View r2 = r2.findViewById(r3)
            android.widget.Switch r2 = (android.widget.Switch) r2
            r2.setOnCheckedChangeListener(r1)
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r1 = r1.f43080c
            boolean r1 = r1.isEnabled()
            r2.setChecked(r1)
        L37:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            r4 = 2131558976(0x7f0d0240, float:1.8743283E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r3 = com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig.getInstance()
            r1.f43080c = r3
            r3 = 2131362667(0x7f0a036b, float:1.8345121E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.equalizer.EQView r3 = (com.apple.android.music.equalizer.EQView) r3
            r3 = 2131362124(0x7f0a014c, float:1.834402E38)
            android.view.View r3 = r2.findViewById(r3)
            android.widget.SeekBar r3 = (android.widget.SeekBar) r3
            r1.f43078a = r3
            r3 = 2131364478(0x7f0a0a7e, float:1.8348794E38)
            android.view.View r3 = r2.findViewById(r3)
            android.widget.SeekBar r3 = (android.widget.SeekBar) r3
            r1.f43079b = r3
            android.widget.SeekBar r3 = r1.f43078a
            r3.setOnSeekBarChangeListener(r1)
            android.widget.SeekBar r3 = r1.f43079b
            r3.setOnSeekBarChangeListener(r1)
            r1 = 2131364062(0x7f0a08de, float:1.834795E38)
            android.view.View r1 = r2.findViewById(r1)
            android.widget.Spinner r1 = (android.widget.Spinner) r1
            r1 = 0
            throw r1
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(android.widget.AdapterView<?> r1) {
            r0 = this;
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(android.widget.SeekBar r1, int r2, boolean r3) {
            r0 = this;
            android.widget.SeekBar r0 = r0.f43078a
            if (r1 == r0) goto L5
            return
        L5:
            r0 = 0
            throw r0
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(android.widget.SeekBar r1) {
            r0 = this;
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(android.widget.SeekBar r2) {
            r1 = this;
            android.widget.SeekBar r0 = r1.f43078a
            if (r2 != r0) goto L10
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r1 = r1.f43080c
            int r2 = r2.getProgress()
            int r2 = r2 * 10
            r1.setBassBoost(r2)
            return
        L10:
            android.widget.SeekBar r0 = r1.f43079b
            if (r2 != r0) goto L1f
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r1 = r1.f43080c
            int r2 = r2.getProgress()
            int r2 = r2 * 10
            r1.setSurroundSound(r2)
        L1f:
            return
    }

    @Override // com.apple.android.music.equalizer.BandLevelBar.a
    public final void y0() {
            r4 = this;
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r0 = r4.f43080c
            int r1 = r0.getCurrentPresetIdx()
            r2 = -1
            r3 = 0
            if (r1 != r2) goto L17
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r1 = r4.f43080c
            java.util.List r1 = r1.getCustomConfig()
            r0.setCustomConfig(r1)
            r4.getContext()
            throw r3
        L17:
            throw r3
    }
}
