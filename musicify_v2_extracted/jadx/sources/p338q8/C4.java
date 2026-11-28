package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Space;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.playback.BR;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4 extends B4 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final ViewDataBinding.f f69700k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f69701l0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Vf f69702i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69703j0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(10);
        f69700k0 = fVar;
        fVar.a(0, new String[]{"listen_now_page_header_c2_profile", "search_layout", "view_loader_include", "search_offline_layout"}, new int[]{3, 4, 5, 6}, new int[]{R.layout.listen_now_page_header_c2_profile, R.layout.search_layout, R.layout.view_loader_include, R.layout.search_offline_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69701l0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 7);
        sparseIntArray.put(R.id.landing_search_recycler, 8);
        sparseIntArray.put(R.id.floating_app_bar_container, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, f69700k0, f69701l0);
        super(fVar, view, (BlurTarget) objArrC[7], (ComposeView) objArrC[9], (AbstractC5997lc) objArrC[4], (BlurView) objArrC[2], (ExclusiveViewPoolEpoxyRecyclerView) objArrC[8], (ConstraintLayout) objArrC[0], (AbstractC6082qc) objArrC[6], (Space) objArrC[1], (S8) objArrC[3]);
        this.f69703j0 = -1L;
        AbstractC5997lc abstractC5997lc = this.f69600Z;
        if (abstractC5997lc != null) {
            abstractC5997lc.l = this;
        }
        this.f69601a0.setTag(null);
        this.f69603c0.setTag(null);
        Vf vf2 = (Vf) objArrC[5];
        this.f69702i0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        AbstractC6082qc abstractC6082qc = this.f69604d0;
        if (abstractC6082qc != null) {
            abstractC6082qc.l = this;
        }
        this.f69605e0.setTag(null);
        S8 s10 = this.f69606f0;
        if (s10 != null) {
            s10.l = this;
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
                this.f69703j0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f69703j0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f69703j0 |= 4;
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
            this.f69703j0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f69606f0.g0(c10);
        this.f69600Z.g0(c10);
        this.f69702i0.g0(c10);
        this.f69604d0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (226 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (418 != i10) {
            return false;
        }
        p0((H) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025 A[PHI: r0
      0x0025: PHI (r0v2 long) = (r0v1 long), (r0v13 long) binds: [B:6:0x0013, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f69703j0;
            this.f69703j0 = 0L;
        }
        boolean z10 = this.f69608h0;
        H<Integer> h3 = this.f69607g0;
        long j11 = j10 & 48;
        int iE0 = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j12 = 34 & j10;
        if (j12 != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        }
        if ((j10 & 48) != 0) {
            this.f69600Z.f30564d.setVisibility(i10);
            this.f69601a0.setVisibility(i10);
        }
        if ((j10 & 32) != 0) {
            if (ViewDataBinding.f30553L >= 21) {
                this.f69601a0.setClipToOutline(true);
            }
            this.f69606f0.o0(Float.valueOf(0.0f));
        }
        if (j12 != 0) {
            G0.A(this.f69605e0, iE0, 0.0f);
        }
        this.f69606f0.m();
        this.f69600Z.m();
        this.f69702i0.m();
        this.f69604d0.m();
    }

    @Override // p338q8.B4
    public final void o0(boolean z10) {
        this.f69608h0 = z10;
        synchronized (this) {
            this.f69703j0 |= 16;
        }
        notifyPropertyChanged(BR.isFloatingSearchBarHidden);
        b0();
    }

    @Override // p338q8.B4
    public final void p0(H<Integer> h3) {
        m0(1, h3);
        this.f69607g0 = h3;
        synchronized (this) {
            this.f69703j0 |= 2;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69703j0 != 0) {
                    return true;
                }
                return this.f69606f0.v() || this.f69600Z.v() || this.f69702i0.v() || this.f69604d0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69703j0 = 32L;
        }
        this.f69606f0.x();
        this.f69600Z.x();
        this.f69702i0.x();
        this.f69604d0.x();
        b0();
    }
}
