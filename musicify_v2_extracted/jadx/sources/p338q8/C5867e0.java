package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: renamed from: q8.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5867e0 extends AbstractC5850d0 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final ViewDataBinding.f f72207h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f72208i0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Vf f72209f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72210g0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(9);
        f72207h0 = fVar;
        fVar.a(1, new String[]{"view_loader_include"}, new int[]{4}, new int[]{R.layout.view_loader_include});
        fVar.a(2, new String[]{"simple_center_title"}, new int[]{3}, new int[]{R.layout.simple_center_title});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72208i0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 5);
        sparseIntArray.put(R.id.app_bar_layout, 6);
        sparseIntArray.put(R.id.foryou_recommendation_recyclerview, 7);
        sparseIntArray.put(R.id.floating_app_bar_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5867e0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, f72207h0, f72208i0);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArrC[2];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC[1];
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        super(fVar, view, collapsingToolbarLayout, coordinatorLayout, frameLayout, (RecyclerView) objArrC[7], (Wc) objArrC[3]);
        this.f72210g0 = -1L;
        this.f72098X.setTag(null);
        this.f72099Y.setTag(null);
        this.f72100Z.setTag(null);
        Vf vf2 = (Vf) objArrC[4];
        this.f72209f0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        Wc wc2 = this.f72102b0;
        if (wc2 != null) {
            wc2.l = this;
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
                this.f72210g0 |= 1;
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
            this.f72210g0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f72102b0.g0(c10);
        this.f72209f0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (82 == i10) {
            o0(((Integer) obj).intValue());
            return true;
        }
        if (418 == i10) {
            p0((H) obj);
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iE0;
        synchronized (this) {
            j10 = this.f72210g0;
            this.f72210g0 = 0L;
        }
        int i10 = this.f72104d0;
        H<Integer> h3 = this.f72103c0;
        String str = this.f72105e0;
        long j11 = 22 & j10;
        if (j11 != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null) + i10;
        } else {
            iE0 = 0;
        }
        long j12 = j10 & 24;
        if (j11 != 0) {
            I2.f.f(this.f72098X, iE0);
        }
        if (j12 != 0) {
            this.f72102b0.setTitle(str);
        }
        this.f72102b0.m();
        this.f72209f0.m();
    }

    @Override // p338q8.AbstractC5850d0
    public final void o0(int i10) {
        this.f72104d0 = i10;
        synchronized (this) {
            this.f72210g0 |= 4;
        }
        notifyPropertyChanged(82);
        b0();
    }

    @Override // p338q8.AbstractC5850d0
    public final void p0(H<Integer> h3) {
        m0(1, h3);
        this.f72103c0 = h3;
        synchronized (this) {
            this.f72210g0 |= 2;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // p338q8.AbstractC5850d0
    public final void setTitle(String str) {
        this.f72105e0 = str;
        synchronized (this) {
            this.f72210g0 |= 8;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72210g0 != 0) {
                    return true;
                }
                return this.f72102b0.v() || this.f72209f0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72210g0 = 16L;
        }
        this.f72102b0.x();
        this.f72209f0.x();
        b0();
    }
}
