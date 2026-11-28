package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.BR;
import p119f8.g;

/* JADX INFO: renamed from: q8.ve, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6168ve extends AbstractC6151ue {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f73716f0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final J6 f73717c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final AbsolutePeekCarousel f73718d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73719e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73716f0 = fVar;
        fVar.a(0, new String[]{"header_section_a"}, new int[]{2}, new int[]{R.layout.header_section_a});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6168ve(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f73716f0, null);
        this.f73719e0 = -1L;
        J6 j10 = (J6) objArrC[2];
        this.f73717c0 = j10;
        if (j10 != null) {
            j10.l = this;
        }
        ((LinearLayout) objArrC[0]).setTag(null);
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) objArrC[1];
        this.f73718d0 = absolutePeekCarousel;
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
            this.f73719e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73660Y = (R0) obj;
            synchronized (this) {
                this.f73719e0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (420 == i10) {
            this.f73661Z = (g) obj;
            synchronized (this) {
                this.f73719e0 |= 4;
            }
            notifyPropertyChanged(BR.structureController);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f73662a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73719e0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            PageModule pageModule = (PageModule) obj;
            n0(0, pageModule);
            this.f73659X = pageModule;
            synchronized (this) {
                this.f73719e0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (357 != i10) {
            return false;
        }
        this.f73663b0 = (RecyclerView.t) obj;
        synchronized (this) {
            this.f73719e0 |= 16;
        }
        notifyPropertyChanged(BR.recyclerViewPool);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73719e0;
            this.f73719e0 = 0L;
        }
        R0 r10 = this.f73660Y;
        g gVar = this.f73661Z;
        int i10 = this.f73662a0;
        PageModule pageModule = this.f73659X;
        RecyclerView.t tVar = this.f73663b0;
        long j11 = 61 & j10;
        if ((34 & j10) != 0) {
            this.f73717c0.p0(r10);
        }
        if ((j10 & 33) != 0) {
            this.f73717c0.o0(pageModule);
        }
        if (j11 != 0) {
            G0.E((InterfaceC6171w0) this.f30570k, this.f73718d0, pageModule, gVar, tVar, 14, i10);
        }
        this.f73717c0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73719e0 != 0) {
                    return true;
                }
                return this.f73717c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73719e0 = 32L;
        }
        this.f73717c0.x();
        b0();
    }
}
