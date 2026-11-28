package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.BR;
import p119f8.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Nc extends Mc {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AbsolutePeekCarousel f70661a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70662b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nc(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        this.f70662b0 = -1L;
        ((FrameLayout) objArrC[0]).setTag(null);
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) objArrC[1];
        this.f70661a0 = absolutePeekCarousel;
        absolutePeekCarousel.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70662b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (420 == i10) {
            this.f70576Y = (g) obj;
            synchronized (this) {
                this.f70662b0 |= 2;
            }
            notifyPropertyChanged(BR.structureController);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f70577Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70662b0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        PageModule pageModule = (PageModule) obj;
        n0(0, pageModule);
        this.f70575X = pageModule;
        synchronized (this) {
            this.f70662b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70662b0;
            this.f70662b0 = 0L;
        }
        g gVar = this.f70576Y;
        int i10 = this.f70577Z;
        PageModule pageModule = this.f70575X;
        if ((j10 & 15) != 0) {
            G0.E((InterfaceC6171w0) this.f30570k, this.f70661a0, pageModule, gVar, null, 11, i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70662b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70662b0 = 8L;
        }
        b0();
    }
}
