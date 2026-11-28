package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.C13449BR;
import p637f8.InterfaceC18421g;

/* JADX INFO: renamed from: q8.Nc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22103Nc extends AbstractC22086Mc {

    /* JADX INFO: renamed from: a0 */
    public final AbsolutePeekCarousel f72369a0;

    /* JADX INFO: renamed from: b0 */
    public long f72370b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22103Nc(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        this.f72370b0 = -1L;
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) objArrM11671C[1];
        this.f72369a0 = absolutePeekCarousel;
        absolutePeekCarousel.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72370b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (420 == i10) {
            this.f72284Y = (InterfaceC18421g) obj;
            synchronized (this) {
                this.f72370b0 |= 2;
            }
            notifyPropertyChanged(C13449BR.structureController);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f72285Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72370b0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        PageModule pageModule = (PageModule) obj;
        m11695n0(0, pageModule);
        this.f72283X = pageModule;
        synchronized (this) {
            this.f72370b0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72370b0;
            this.f72370b0 = 0L;
        }
        InterfaceC18421g interfaceC18421g = this.f72284Y;
        int i10 = this.f72285Z;
        PageModule pageModule = this.f72283X;
        if ((j10 & 15) != 0) {
            C21972G0.m28607E((InterfaceC22696w0) this.f31023k, this.f72369a0, pageModule, interfaceC18421g, null, 11, i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72370b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72370b0 = 8L;
        }
        m11684b0();
    }
}
