package p338q8;

import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.equalizer.BandLevelBar;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.renderer.equalizer.FrequencyBand;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Qf extends Pf {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final BandLevelBar f70966a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f70967b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70968c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qf(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        this.f70968c0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        BandLevelBar bandLevelBar = (BandLevelBar) objArrC[1];
        this.f70966a0 = bandLevelBar;
        bandLevelBar.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f70967b0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (44 == i10) {
            this.f70856Y = (FrequencyBand) obj;
            synchronized (this) {
                this.f70968c0 |= 1;
            }
            notifyPropertyChanged(44);
            b0();
            return true;
        }
        if (373 == i10) {
            this.f70857Z = (BandLevelBar.a) obj;
            synchronized (this) {
                this.f70968c0 |= 2;
            }
            notifyPropertyChanged(BR.seekBarChangeListener);
            b0();
            return true;
        }
        if (149 != i10) {
            return false;
        }
        this.f70855X = (String) obj;
        synchronized (this) {
            this.f70968c0 |= 4;
        }
        notifyPropertyChanged(BR.frequencyTxt);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70968c0;
            this.f70968c0 = 0L;
        }
        FrequencyBand frequencyBand = this.f70856Y;
        BandLevelBar.a aVar = this.f70857Z;
        String str = this.f70855X;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j12 != 0) {
            this.f70966a0.setBandLevelListener(aVar);
        }
        if (j11 != 0) {
            this.f70966a0.setBand(frequencyBand);
        }
        if (j13 != 0) {
            e.a(this.f70967b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70968c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70968c0 = 8L;
        }
        b0();
    }
}
