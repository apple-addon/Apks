package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E5 extends D5 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f69852c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f69853d0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Vf f69854a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f69855b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f69852c0 = fVar;
        fVar.a(0, new String[]{"collection_search_layout", "view_loader_include"}, new int[]{1, 2}, new int[]{R.layout.collection_search_layout, R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69853d0 = sparseIntArray;
        sparseIntArray.put(R.id.grouping_recycler, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f69852c0, f69853d0);
        super(fVar, view, (ScrollInterceptingEpoxyRecyclerView) objArrC[3], (R1) objArrC[1], (ConstraintLayout) objArrC[0]);
        this.f69855b0 = -1L;
        Vf vf2 = (Vf) objArrC[2];
        this.f69854a0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        R1 r10 = this.f69761Y;
        if (r10 != null) {
            r10.l = this;
        }
        this.f69762Z.setTag(null);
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
            this.f69855b0 |= 1;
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
            j10 = this.f69855b0;
            this.f69855b0 = 0L;
        }
        if ((j10 & 2) != 0) {
            this.f69761Y.q0(this.f30564d.getResources().getString(R.string.search_hint_complete));
        }
        this.f69761Y.m();
        this.f69854a0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69855b0 != 0) {
                    return true;
                }
                return this.f69761Y.v() || this.f69854a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69855b0 = 2L;
        }
        this.f69761Y.x();
        this.f69854a0.x();
        b0();
    }
}
