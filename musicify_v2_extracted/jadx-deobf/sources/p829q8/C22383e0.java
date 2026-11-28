package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22383e0 extends AbstractC22365d0 {

    /* JADX INFO: renamed from: h0 */
    public static final ViewDataBinding.C8869f f73915h0;

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f73916i0;

    /* JADX INFO: renamed from: f0 */
    public final AbstractC22241Vf f73917f0;

    /* JADX INFO: renamed from: g0 */
    public long f73918g0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(9);
        f73915h0 = c8869f;
        c8869f.m11700a(1, new String[]{"view_loader_include"}, new int[]{4}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(2, new String[]{"simple_center_title"}, new int[]{3}, new int[]{R.layout.simple_center_title});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73916i0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 5);
        sparseIntArray.put(R.id.app_bar_layout, 6);
        sparseIntArray.put(R.id.foryou_recommendation_recyclerview, 7);
        sparseIntArray.put(R.id.floating_app_bar_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22383e0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, f73915h0, f73916i0);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArrM11671C[2];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C[1];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        super(interfaceC8877f, view, collapsingToolbarLayout, coordinatorLayout, frameLayout, (RecyclerView) objArrM11671C[7], (AbstractC22255Wc) objArrM11671C[3]);
        this.f73918g0 = -1L;
        this.f73806X.setTag(null);
        this.f73807Y.setTag(null);
        this.f73808Z.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[4];
        this.f73917f0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        AbstractC22255Wc abstractC22255Wc = this.f73810b0;
        if (abstractC22255Wc != null) {
            abstractC22255Wc.f31024l = this;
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
                this.f73918g0 |= 1;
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
            this.f73918g0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f73810b0.mo11685g0(interfaceC9131C);
        this.f73917f0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (82 == i10) {
            mo28862o0(((Integer) obj).intValue());
            return true;
        }
        if (418 == i10) {
            mo28863p0((AbstractC9138H) obj);
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f73918g0;
            this.f73918g0 = 0L;
        }
        int i10 = this.f73812d0;
        AbstractC9138H<Integer> abstractC9138H = this.f73811c0;
        String str = this.f73813e0;
        long j11 = 22 & j10;
        if (j11 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null) + i10;
        } else {
            iM11674e0 = 0;
        }
        long j12 = j10 & 24;
        if (j11 != 0) {
            C2178f.m3554f(this.f73806X, iM11674e0);
        }
        if (j12 != 0) {
            this.f73810b0.setTitle(str);
        }
        this.f73810b0.m11692m();
        this.f73917f0.m11692m();
    }

    @Override // p829q8.AbstractC22365d0
    /* JADX INFO: renamed from: o0 */
    public final void mo28862o0(int i10) {
        this.f73812d0 = i10;
        synchronized (this) {
            this.f73918g0 |= 4;
        }
        notifyPropertyChanged(82);
        m11684b0();
    }

    @Override // p829q8.AbstractC22365d0
    /* JADX INFO: renamed from: p0 */
    public final void mo28863p0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(1, abstractC9138H);
        this.f73811c0 = abstractC9138H;
        synchronized (this) {
            this.f73918g0 |= 2;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22365d0
    public final void setTitle(String str) {
        this.f73813e0 = str;
        synchronized (this) {
            this.f73918g0 |= 8;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73918g0 != 0) {
                    return true;
                }
                return this.f73810b0.mo11696v() || this.f73917f0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73918g0 = 16L;
        }
        this.f73810b0.mo11697x();
        this.f73917f0.mo11697x();
        m11684b0();
    }
}
