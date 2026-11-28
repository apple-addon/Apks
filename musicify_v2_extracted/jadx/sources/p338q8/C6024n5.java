package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6024n5 extends AbstractC6007m5 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f73039c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f73040d0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Vf f73041a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73042b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73039c0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73040d0 = sparseIntArray;
        sparseIntArray.put(R.id.search_results_recyclerview, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6024n5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f73039c0, f73040d0);
        super(fVar, view, (View) objArrC[0], (RecyclerView) objArrC[2]);
        this.f73042b0 = -1L;
        this.f72944X.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f73041a0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (181 != i10) {
            return false;
        }
        this.f72946Z = (Float) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73042b0 = 0L;
        }
        this.f73041a0.m();
    }

    @Override // p338q8.AbstractC6007m5
    public final void o0(Float f10) {
        this.f72946Z = f10;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73042b0 != 0) {
                    return true;
                }
                return this.f73041a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73042b0 = 2L;
        }
        this.f73041a0.x();
        b0();
    }
}
