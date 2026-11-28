package p173I2;

import android.content.Context;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.fragment.C13757Q;
import com.google.android.exoplayer2.C16311C;
import p041Bj.C0433a;
import p093E5.C1000b;
import p253M0.C3578k;
import p300O6.C4398a;
import p829q8.C22605qb;

/* JADX INFO: renamed from: I2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2175c implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3578k f7026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4398a f7027b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1000b f7028c;

    public C2175c(C3578k c3578k, C4398a c4398a, C1000b c1000b) {
        this.f7026a = c3578k;
        this.f7027b = c4398a;
        this.f7028c = c1000b;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
        C13655e1 c13655e1;
        C3578k c3578k = this.f7026a;
        if (c3578k == null || (c13655e1 = ((C22605qb) c3578k.f12031a).f74919h0) == null) {
            return;
        }
        C13638Y0 c13638y0 = c13655e1.f47672V;
        c13638y0.f47575b = i10;
        c13638y0.notifyPropertyChanged(122);
        c13638y0.notifyPropertyChanged(C13449BR.totalTime);
        c13638y0.notifyPropertyChanged(C13449BR.elapsedTimeFormatted);
        c13638y0.notifyPropertyChanged(C13449BR.totalTimeFormatted);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        C13655e1 c13655e1;
        C4398a c4398a = this.f7027b;
        if (c4398a == null || (c13655e1 = ((C22605qb) c4398a.f14966a).f74919h0) == null) {
            return;
        }
        C13757Q c13757q = c13655e1.f47675Y;
        if (c13757q != null) {
            c13757q.onStartTrackingTouch(seekBar);
        }
        c13655e1.f47674X = true;
        C13638Y0 c13638y0 = c13655e1.f47672V;
        c13638y0.f47580g = true;
        c13638y0.notifyPropertyChanged(C13449BR.seeking);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        C1000b c1000b = this.f7028c;
        if (c1000b != null) {
            C22605qb c22605qb = (C22605qb) c1000b.f3199a;
            C13655e1 c13655e1 = c22605qb.f74919h0;
            C13638Y0 c13638y0 = c22605qb.f74918g0;
            if (c13655e1 != null) {
                Context context = c22605qb.f31017d.getContext();
                C13757Q c13757q = c13655e1.f47675Y;
                if (c13757q != null) {
                    c13757q.onStopTrackingTouch(seekBar);
                }
                if (c13655e1.f47674X) {
                    AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                    if (accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                        accessibilityEventObtain.getText().add(C0433a.m811g(context, c13638y0.f47575b) + context.getString(R.string.ellapsed) + C0433a.m811g(context, c13638y0.f47576c) + context.getString(R.string.duration));
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    }
                }
                c13655e1.f47674X = false;
                C13638Y0 c13638y1 = c13655e1.f47672V;
                c13638y1.f47580g = false;
                c13638y1.notifyPropertyChanged(C13449BR.seeking);
                c13655e1.m17306H0(((long) seekBar.getProgress()) * 1000, false);
            }
        }
    }
}
