package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J extends B {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f70204a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f70205b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f70206Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f70207Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f70204a0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70205b0 = sparseIntArray;
        sparseIntArray.put(R.id.cvv_description_text, 2);
        sparseIntArray.put(R.id.cvv_edittext, 3);
        sparseIntArray.put(R.id.buttons_bottom_bar, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public J(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f70204a0, f70205b0);
        super(fVar, view, (FrameLayout) objArrC[0]);
        this.f70207Z = -1L;
        this.f69581X.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f70206Y = vf2;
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
            this.f70207Z = 0L;
        }
        this.f70206Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70207Z != 0) {
                    return true;
                }
                return this.f70206Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70207Z = 1L;
        }
        this.f70206Y.x();
        b0();
    }
}
