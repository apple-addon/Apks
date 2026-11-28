package I2;

import M0.k;
import android.content.Context;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.fragment.Q;
import com.google.android.exoplayer2.C;
import p338q8.C6081qb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f6958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O6.a f6959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E5.b f6960c;

    public c(k kVar, O6.a aVar, E5.b bVar) {
        this.f6958a = kVar;
        this.f6959b = aVar;
        this.f6960c = bVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
        e1 e1Var;
        k kVar = this.f6958a;
        if (kVar == null || (e1Var = ((C6081qb) kVar.f11891a).f73211h0) == null) {
            return;
        }
        Y0 y10 = e1Var.f46401V;
        y10.f46305b = i10;
        y10.notifyPropertyChanged(122);
        y10.notifyPropertyChanged(BR.totalTime);
        y10.notifyPropertyChanged(BR.elapsedTimeFormatted);
        y10.notifyPropertyChanged(BR.totalTimeFormatted);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        e1 e1Var;
        O6.a aVar = this.f6959b;
        if (aVar == null || (e1Var = ((C6081qb) aVar.f14777a).f73211h0) == null) {
            return;
        }
        Q q2 = e1Var.f46404Y;
        if (q2 != null) {
            q2.onStartTrackingTouch(seekBar);
        }
        e1Var.f46403X = true;
        Y0 y10 = e1Var.f46401V;
        y10.f46310g = true;
        y10.notifyPropertyChanged(BR.seeking);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        E5.b bVar = this.f6960c;
        if (bVar != null) {
            C6081qb c6081qb = (C6081qb) bVar.f3194a;
            e1 e1Var = c6081qb.f73211h0;
            Y0 y10 = c6081qb.f73210g0;
            if (e1Var != null) {
                Context context = c6081qb.f30564d.getContext();
                Q q2 = e1Var.f46404Y;
                if (q2 != null) {
                    q2.onStopTrackingTouch(seekBar);
                }
                if (e1Var.f46403X) {
                    AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                    if (accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                        accessibilityEventObtain.getText().add(Bj.a.g(context, y10.f46305b) + context.getString(R.string.ellapsed) + Bj.a.g(context, y10.f46306c) + context.getString(R.string.duration));
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    }
                }
                e1Var.f46403X = false;
                Y0 y11 = e1Var.f46401V;
                y11.f46310g = false;
                y11.notifyPropertyChanged(BR.seeking);
                e1Var.H0(((long) seekBar.getProgress()) * 1000, false);
            }
        }
    }
}
