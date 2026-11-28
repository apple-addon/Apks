package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.equalizer.BandLevelBar;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.renderer.equalizer.FrequencyBand;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Qf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22157Qf extends AbstractC22140Pf {

    /* JADX INFO: renamed from: a0 */
    public final BandLevelBar f72674a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f72675b0;

    /* JADX INFO: renamed from: c0 */
    public long f72676c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22157Qf(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        this.f72676c0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        BandLevelBar bandLevelBar = (BandLevelBar) objArrM11671C[1];
        this.f72674a0 = bandLevelBar;
        bandLevelBar.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f72675b0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (44 == i10) {
            this.f72564Y = (FrequencyBand) obj;
            synchronized (this) {
                this.f72676c0 |= 1;
            }
            notifyPropertyChanged(44);
            m11684b0();
            return true;
        }
        if (373 == i10) {
            this.f72565Z = (BandLevelBar.InterfaceC12373a) obj;
            synchronized (this) {
                this.f72676c0 |= 2;
            }
            notifyPropertyChanged(C13449BR.seekBarChangeListener);
            m11684b0();
            return true;
        }
        if (149 != i10) {
            return false;
        }
        this.f72563X = (String) obj;
        synchronized (this) {
            this.f72676c0 |= 4;
        }
        notifyPropertyChanged(C13449BR.frequencyTxt);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72676c0;
            this.f72676c0 = 0L;
        }
        FrequencyBand frequencyBand = this.f72564Y;
        BandLevelBar.InterfaceC12373a interfaceC12373a = this.f72565Z;
        String str = this.f72563X;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j12 != 0) {
            this.f72674a0.setBandLevelListener(interfaceC12373a);
        }
        if (j11 != 0) {
            this.f72674a0.setBand(frequencyBand);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f72675b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72676c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72676c0 = 8L;
        }
        m11684b0();
    }
}
