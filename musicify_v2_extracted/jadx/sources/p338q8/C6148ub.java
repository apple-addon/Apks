package p338q8;

import Bj.a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.f1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.ub, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6148ub extends AbstractC6131tb {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final ViewDataBinding.f f73650o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f73651p0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final Vf f73652m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f73653n0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(13);
        f73650o0 = fVar;
        fVar.a(0, new String[]{"collection_search_layout"}, new int[]{8}, new int[]{R.layout.collection_search_layout});
        fVar.a(1, new String[]{"view_loader_include"}, new int[]{7}, new int[]{R.layout.view_loader_include});
        fVar.a(3, new String[]{"collection_search_layout"}, new int[]{6}, new int[]{R.layout.collection_search_layout});
        fVar.a(5, new String[]{"bubble_tip_standard"}, new int[]{9}, new int[]{R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73651p0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 10);
        sparseIntArray.put(R.id.fastscroller, 11);
        sparseIntArray.put(R.id.floating_app_bar_container, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6148ub(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 13, f73650o0, f73651p0);
        super(fVar, view, (BlurTarget) objArrC[10], (ConstraintLayout) objArrC[5], (T0) objArrC[9], (CollapsingToolbarLayout) objArrC[3], (AppBarLayout) objArrC[2], (FastScroller) objArrC[11], (ComposeView) objArrC[12], (R1) objArrC[6], (CoordinatorLayout) objArrC[1], (FrameLayout) objArrC[0], (ExclusiveViewPoolEpoxyRecyclerView) objArrC[4], (R1) objArrC[8]);
        this.f73653n0 = -1L;
        this.f73563Y.setTag(null);
        T0 t9 = this.f73564Z;
        if (t9 != null) {
            t9.l = this;
        }
        this.f73565a0.setTag(null);
        this.f73566b0.setTag(null);
        Vf vf2 = (Vf) objArrC[7];
        this.f73652m0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        R1 r10 = this.f73569e0;
        if (r10 != null) {
            r10.l = this;
        }
        this.f73570f0.setTag(null);
        this.f73571g0.setTag(null);
        this.f73572h0.setTag(null);
        R1 r11 = this.f73573i0;
        if (r11 != null) {
            r11.l = this;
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
                this.f73653n0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73653n0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73653n0 |= 4;
            }
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73653n0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f73569e0.g0(c10);
        this.f73652m0.g0(c10);
        this.f73573i0.g0(c10);
        this.f73564Z.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (363 == i10) {
            p0(((Integer) obj).intValue());
            return true;
        }
        if (231 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (451 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (418 != i10) {
            return false;
        }
        q0((H) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034 A[PHI: r2
      0x0034: PHI (r2v1 long) = (r2v0 long), (r2v5 long) binds: [B:11:0x0022, B:17:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f73653n0;
            this.f73653n0 = 0L;
        }
        int i11 = this.f73575k0;
        boolean z10 = this.f73576l0;
        H<Integer> h3 = this.f73574j0;
        int iD = 0;
        int i12 = (j10 & 144) != 0 ? -i11 : 0;
        long j11 = j10 & 160;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 2;
            }
        }
        long j12 = 136 & j10;
        if (j12 != 0) {
            iD = f1.d(this.f30564d.getContext()) + ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        }
        if ((128 & j10) != 0) {
            this.f73564Z.o0(this.f30564d.getResources().getDimension(R.dimen.endMargin));
            this.f73564Z.p0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f73564Z.q0(a.f(this.f30564d.getContext(), R.drawable.bubbletip_collaboration));
            this.f73564Z.r0(Integer.valueOf(ViewDataBinding.p(this.f30564d, R.color.label_color)));
            this.f73564Z.s0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f73564Z.t0(true);
            this.f73564Z.u0(-1.0f);
            this.f73564Z.v0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f73564Z.w0(this.f30564d.getResources().getString(R.string.tooltip_collaboration_playlist_description));
            this.f73564Z.setTitle(this.f30564d.getResources().getString(R.string.tooltip_collaboration_playlist_title));
            this.f73564Z.A0(true);
            this.f73569e0.q0(this.f30564d.getResources().getString(R.string.search));
            this.f73573i0.o0(true);
            this.f73573i0.q0(this.f30564d.getResources().getString(R.string.search));
        }
        if ((j10 & 144) != r4) {
            float f10 = i11;
            I2.f.f(this.f73566b0, f10);
            I2.f.f(this.f73572h0, f10);
            G0.A(this.f73572h0, i12, 0.0f);
        }
        if ((j10 & 160) != 0 && ViewDataBinding.f30553L >= 9) {
            this.f73572h0.setOverScrollMode(i10);
        }
        if (j12 != 0) {
            this.f73573i0.p0(iD);
        }
        this.f73569e0.m();
        this.f73652m0.m();
        this.f73573i0.m();
        this.f73564Z.m();
    }

    @Override // p338q8.AbstractC6131tb
    public final void o0(boolean z10) {
        this.f73576l0 = z10;
        synchronized (this) {
            this.f73653n0 |= 32;
        }
        notifyPropertyChanged(BR.isInUberHeader);
        b0();
    }

    @Override // p338q8.AbstractC6131tb
    public final void p0(int i10) {
        this.f73575k0 = i10;
        synchronized (this) {
            this.f73653n0 |= 16;
        }
        notifyPropertyChanged(BR.rootPaddingTop);
        b0();
    }

    @Override // p338q8.AbstractC6131tb
    public final void q0(H<Integer> h3) {
        m0(3, h3);
        this.f73574j0 = h3;
        synchronized (this) {
            this.f73653n0 |= 8;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73653n0 != 0) {
                    return true;
                }
                return this.f73569e0.v() || this.f73652m0.v() || this.f73573i0.v() || this.f73564Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73653n0 = 128L;
        }
        this.f73569e0.x();
        this.f73652m0.x();
        this.f73573i0.x();
        this.f73564Z.x();
        b0();
    }
}
