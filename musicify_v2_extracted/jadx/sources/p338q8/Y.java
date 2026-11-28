package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends X {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f71593a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f71594b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f71595Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f71596Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f71593a0 = fVar;
        fVar.a(1, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71594b0 = sparseIntArray;
        sparseIntArray.put(R.id.multiroom_recyclerview, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Y(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f71593a0, f71594b0);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        super(fVar, view, linearLayout);
        this.f71596Z = -1L;
        this.f71473X.setTag(null);
        ((FrameLayout) objArrC[1]).setTag(null);
        Vf vf2 = (Vf) objArrC[2];
        this.f71595Y = vf2;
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
            this.f71596Z = 0L;
        }
        this.f71595Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71596Z != 0) {
                    return true;
                }
                return this.f71595Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71596Z = 1L;
        }
        this.f71595Y.x();
        b0();
    }
}
