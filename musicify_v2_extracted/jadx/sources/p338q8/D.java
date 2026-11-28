package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D extends B {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f69746a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f69747b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f69748Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69749Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f69746a0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69747b0 = sparseIntArray;
        sparseIntArray.put(R.id.root_view, 2);
        sparseIntArray.put(R.id.btn_send_by_email, 3);
        sparseIntArray.put(R.id.terms_textview, 4);
        sparseIntArray.put(R.id.buttons_bottom_bar, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f69746a0, f69747b0);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        super(fVar, view, frameLayout);
        this.f69749Z = -1L;
        this.f69581X.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f69748Y = vf2;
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
            this.f69749Z = 0L;
        }
        this.f69748Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69749Z != 0) {
                    return true;
                }
                return this.f69748Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69749Z = 1L;
        }
        this.f69748Y.x();
        b0();
    }
}
