package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Space;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.playback.C13449BR;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: renamed from: q8.C4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21908C4 extends AbstractC21891B4 {

    /* JADX INFO: renamed from: k0 */
    public static final ViewDataBinding.C8869f f71408k0;

    /* JADX INFO: renamed from: l0 */
    public static final SparseIntArray f71409l0;

    /* JADX INFO: renamed from: i0 */
    public final AbstractC22241Vf f71410i0;

    /* JADX INFO: renamed from: j0 */
    public long f71411j0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(10);
        f71408k0 = c8869f;
        c8869f.m11700a(0, new String[]{"listen_now_page_header_c2_profile", "search_layout", "view_loader_include", "search_offline_layout"}, new int[]{3, 4, 5, 6}, new int[]{R.layout.listen_now_page_header_c2_profile, R.layout.search_layout, R.layout.view_loader_include, R.layout.search_offline_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71409l0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 7);
        sparseIntArray.put(R.id.landing_search_recycler, 8);
        sparseIntArray.put(R.id.floating_app_bar_container, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21908C4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, f71408k0, f71409l0);
        super(interfaceC8877f, view, (BlurTarget) objArrM11671C[7], (ComposeView) objArrM11671C[9], (AbstractC22521lc) objArrM11671C[4], (BlurView) objArrM11671C[2], (ExclusiveViewPoolEpoxyRecyclerView) objArrM11671C[8], (ConstraintLayout) objArrM11671C[0], (AbstractC22606qc) objArrM11671C[6], (Space) objArrM11671C[1], (AbstractC22183S8) objArrM11671C[3]);
        this.f71411j0 = -1L;
        AbstractC22521lc abstractC22521lc = this.f71308Z;
        if (abstractC22521lc != null) {
            abstractC22521lc.f31024l = this;
        }
        this.f71309a0.setTag(null);
        this.f71311c0.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[5];
        this.f71410i0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        AbstractC22606qc abstractC22606qc = this.f71312d0;
        if (abstractC22606qc != null) {
            abstractC22606qc.f31024l = this;
        }
        this.f71313e0.setTag(null);
        AbstractC22183S8 abstractC22183S8 = this.f71314f0;
        if (abstractC22183S8 != null) {
            abstractC22183S8.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71411j0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71411j0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71411j0 |= 4;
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
            this.f71411j0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f71314f0.mo11685g0(interfaceC9131C);
        this.f71308Z.mo11685g0(interfaceC9131C);
        this.f71410i0.mo11685g0(interfaceC9131C);
        this.f71312d0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (226 == i10) {
            mo28577o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (418 != i10) {
            return false;
        }
        mo28578p0((AbstractC9138H) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025 A[PHI: r0
      0x0025: PHI (r0v2 long) = (r0v1 long), (r0v13 long) binds: [B:6:0x0013, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f71411j0;
            this.f71411j0 = 0L;
        }
        boolean z10 = this.f71316h0;
        AbstractC9138H<Integer> abstractC9138H = this.f71315g0;
        long j11 = j10 & 48;
        int iM11674e0 = 0;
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
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null);
        }
        if ((j10 & 48) != 0) {
            this.f71308Z.f31017d.setVisibility(i10);
            this.f71309a0.setVisibility(i10);
        }
        if ((j10 & 32) != 0) {
            if (ViewDataBinding.f31006L >= 21) {
                this.f71309a0.setClipToOutline(true);
            }
            this.f71314f0.mo28748o0(Float.valueOf(0.0f));
        }
        if (j12 != 0) {
            C21972G0.m28603A(this.f71313e0, iM11674e0, 0.0f);
        }
        this.f71314f0.m11692m();
        this.f71308Z.m11692m();
        this.f71410i0.m11692m();
        this.f71312d0.m11692m();
    }

    @Override // p829q8.AbstractC21891B4
    /* JADX INFO: renamed from: o0 */
    public final void mo28577o0(boolean z10) {
        this.f71316h0 = z10;
        synchronized (this) {
            this.f71411j0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isFloatingSearchBarHidden);
        m11684b0();
    }

    @Override // p829q8.AbstractC21891B4
    /* JADX INFO: renamed from: p0 */
    public final void mo28578p0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(1, abstractC9138H);
        this.f71315g0 = abstractC9138H;
        synchronized (this) {
            this.f71411j0 |= 2;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71411j0 != 0) {
                    return true;
                }
                return this.f71314f0.mo11696v() || this.f71308Z.mo11696v() || this.f71410i0.mo11696v() || this.f71312d0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71411j0 = 32L;
        }
        this.f71314f0.mo11697x();
        this.f71308Z.mo11697x();
        this.f71410i0.mo11697x();
        this.f71312d0.mo11697x();
        m11684b0();
    }
}
