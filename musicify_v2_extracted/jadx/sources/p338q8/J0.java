package p338q8;

import Bj.a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 extends I0 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f70208d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f70209e0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Vf f70210b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70211c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f70208d0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{4}, new int[]{R.layout.view_loader_include});
        fVar.a(1, new String[]{"bubble_tip_standard", "bubble_tip_standard"}, new int[]{2, 3}, new int[]{R.layout.bubble_tip_standard, R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70209e0 = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public J0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f70208d0, f70209e0);
        super(fVar, view, (ConstraintLayout) objArrC[1], (T0) objArrC[3], (T0) objArrC[2], (ScrollInterceptingEpoxyRecyclerView) objArrC[5]);
        this.f70211c0 = -1L;
        this.f70132X.setTag(null);
        T0 t9 = this.f70133Y;
        if (t9 != null) {
            t9.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
        Vf vf2 = (Vf) objArrC[4];
        this.f70210b0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        T0 t10 = this.f70134Z;
        if (t10 != null) {
            t10.l = this;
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
                this.f70211c0 |= 1;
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
            this.f70211c0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70211c0;
            this.f70211c0 = 0L;
        }
        if ((j10 & 4) != 0) {
            this.f70133Y.o0(this.f30564d.getResources().getDimension(R.dimen.endMargin));
            this.f70133Y.t0(true);
            this.f70133Y.v0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f70133Y.u0(-1.0f);
            this.f70133Y.A0(true);
            this.f70133Y.s0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f70133Y.p0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f70133Y.q0(a.f(this.f30564d.getContext(), R.drawable.tooltip_bubble_tip_artist));
            this.f70133Y.r0(Integer.valueOf(ViewDataBinding.p(this.f30564d, R.color.secondary_label_color)));
            this.f70133Y.setTitle(this.f30564d.getResources().getString(R.string.tooltip_favorite_artists_title));
            this.f70133Y.w0(this.f30564d.getResources().getString(R.string.tooltip_favorite_artists_description));
            this.f70134Z.o0(this.f30564d.getResources().getDimension(R.dimen.endMargin));
            this.f70134Z.t0(true);
            this.f70134Z.v0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f70134Z.u0(-1.0f);
            this.f70134Z.A0(true);
            this.f70134Z.s0(this.f30564d.getResources().getDimension(R.dimen.tooltip_image_width));
            this.f70134Z.p0(this.f30564d.getResources().getDimension(R.dimen.tooltip_image_height));
            this.f70134Z.q0(a.f(this.f30564d.getContext(), R.drawable.ic_classical_tooltip));
            this.f70134Z.setTitle(this.f30564d.getResources().getString(R.string.tooltip_classical_title));
            this.f70134Z.w0(this.f30564d.getResources().getString(R.string.tooltip_classical_description_artist));
        }
        this.f70134Z.m();
        this.f70133Y.m();
        this.f70210b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70211c0 != 0) {
                    return true;
                }
                return this.f70134Z.v() || this.f70133Y.v() || this.f70210b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70211c0 = 4L;
        }
        this.f70134Z.x();
        this.f70133Y.x();
        this.f70210b0.x();
        b0();
    }
}
