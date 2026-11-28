package p338q8;

import Bj.a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6070q0 extends AbstractC6053p0 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final ViewDataBinding.f f73233g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f73234h0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final FrameLayout f73235e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73236f0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f73233g0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        fVar.a(1, new String[]{"bubble_tip_standard"}, new int[]{2}, new int[]{R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73234h0 = sparseIntArray;
        sparseIntArray.put(R.id.fastscroller, 4);
        sparseIntArray.put(R.id.recycler_view, 5);
        sparseIntArray.put(R.id.floating_app_bar_container, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6070q0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f73233g0, f73234h0);
        super(fVar, view, (ConstraintLayout) objArrC[1], (FastScroller) objArrC[4], (ComposeView) objArrC[6], (Vf) objArrC[3], (T0) objArrC[2], (ExclusiveViewPoolEpoxyRecyclerView) objArrC[5]);
        this.f73236f0 = -1L;
        this.f73163X.setTag(null);
        Vf vf2 = this.f73166a0;
        if (vf2 != null) {
            vf2.l = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f73235e0 = frameLayout;
        frameLayout.setTag(null);
        T0 t9 = this.f73167b0;
        if (t9 != null) {
            t9.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73236f0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73236f0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (363 != i10) {
            if (451 != i10) {
                return false;
            }
            ((Boolean) obj).getClass();
            return true;
        }
        this.f73169d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f73236f0 |= 4;
        }
        notifyPropertyChanged(BR.rootPaddingTop);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73236f0;
            this.f73236f0 = 0L;
        }
        int i10 = this.f73169d0;
        if ((20 & j10) != 0) {
            I2.f.f(this.f73235e0, i10);
        }
        if ((j10 & 16) != 0) {
            this.f73167b0.o0(this.f30564d.getResources().getDimension(R.dimen.endMargin));
            this.f73167b0.t0(true);
            this.f73167b0.v0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f73167b0.u0(-1.0f);
            this.f73167b0.A0(true);
            this.f73167b0.s0(this.f30564d.getResources().getDimension(R.dimen.tooltip_image_width));
            this.f73167b0.p0(this.f30564d.getResources().getDimension(R.dimen.tooltip_image_height));
            this.f73167b0.q0(a.f(this.f30564d.getContext(), R.drawable.ic_classical_tooltip));
            this.f73167b0.setTitle(this.f30564d.getResources().getString(R.string.tooltip_classical_title));
            this.f73167b0.w0(this.f30564d.getResources().getString(R.string.tooltip_classical_description_album));
        }
        this.f73167b0.m();
        this.f73166a0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73236f0 != 0) {
                    return true;
                }
                return this.f73167b0.v() || this.f73166a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73236f0 = 16L;
        }
        this.f73167b0.x();
        this.f73166a0.x();
        b0();
    }
}
