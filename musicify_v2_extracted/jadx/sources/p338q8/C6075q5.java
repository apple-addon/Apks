package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6075q5 extends AbstractC6058p5 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f73258d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f73259e0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Vf f73260b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73261c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f73258d0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73259e0 = sparseIntArray;
        sparseIntArray.put(R.id.search_results_recyclerview, 2);
        sparseIntArray.put(R.id.fragment_container, 3);
        sparseIntArray.put(R.id.progress_loader, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6075q5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f73258d0, f73259e0);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        super(fVar, view, null, relativeLayout, (RecyclerView) objArrC[2]);
        this.f73261c0 = -1L;
        this.f73181Y.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f73260b0 = vf2;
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
        this.f73183a0 = (Float) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73261c0 = 0L;
        }
        this.f73260b0.m();
    }

    @Override // p338q8.AbstractC6058p5
    public final void o0(Float f10) {
        this.f73183a0 = f10;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73261c0 != 0) {
                    return true;
                }
                return this.f73260b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73261c0 = 2L;
        }
        this.f73260b0.x();
        b0();
    }
}
