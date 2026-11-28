package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I extends AbstractC6136u {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final ViewDataBinding.f f70128Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f70129a0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Vf f70130X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70131Y;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f70128Z = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70129a0 = sparseIntArray;
        sparseIntArray.put(R.id.list_view, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f70128Z, f70129a0);
        this.f70131Y = -1L;
        Vf vf2 = (Vf) objArrC[1];
        this.f70130X = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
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
            this.f70131Y = 0L;
        }
        this.f70130X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70131Y != 0) {
                    return true;
                }
                return this.f70130X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70131Y = 1L;
        }
        this.f70130X.x();
        b0();
    }
}
