package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6107s4 extends B {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f73418a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f73419b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f73420Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73421Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73418a0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73419b0 = sparseIntArray;
        sparseIntArray.put(R.id.downloading_recyclerview, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6107s4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f73418a0, f73419b0);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        super(fVar, view, frameLayout);
        this.f73421Z = -1L;
        this.f69581X.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f73420Y = vf2;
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
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73421Z = 0L;
        }
        this.f73420Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73421Z != 0) {
                    return true;
                }
                return this.f73420Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73421Z = 1L;
        }
        this.f73420Y.x();
        b0();
    }
}
