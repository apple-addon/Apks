package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: renamed from: q8.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6125t5 extends AbstractC6108s5 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f73541c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f73542d0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Vf f73543a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73544b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f73541c0 = fVar;
        fVar.a(0, new String[]{"library_details_search_bar", "view_loader_include"}, new int[]{1, 2}, new int[]{R.layout.library_details_search_bar, R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73542d0 = sparseIntArray;
        sparseIntArray.put(R.id.grouping_recycler, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6125t5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f73541c0, f73542d0);
        super(fVar, view, (ScrollInterceptingEpoxyRecyclerView) objArrC[3], (AbstractC6145u8) objArrC[1], (ConstraintLayout) objArrC[0]);
        this.f73544b0 = -1L;
        AbstractC6145u8 abstractC6145u8 = this.f73423Y;
        if (abstractC6145u8 != null) {
            abstractC6145u8.l = this;
        }
        Vf vf2 = (Vf) objArrC[2];
        this.f73543a0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        this.f73424Z.setTag(null);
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
            this.f73544b0 |= 1;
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
            j10 = this.f73544b0;
            this.f73544b0 = 0L;
        }
        if ((j10 & 2) != 0) {
            this.f73423Y.o0(Float.valueOf(this.f30564d.getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
        }
        this.f73423Y.m();
        this.f73543a0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73544b0 != 0) {
                    return true;
                }
                return this.f73423Y.v() || this.f73543a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73544b0 = 2L;
        }
        this.f73423Y.x();
        this.f73543a0.x();
        b0();
    }
}
