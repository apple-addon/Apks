package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F extends AbstractC6136u {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final ViewDataBinding.f f69892Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f69893a0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Vf f69894X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f69895Y;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(9);
        f69892Z = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69893a0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 2);
        sparseIntArray.put(android.R.id.list, 3);
        sparseIntArray.put(R.id.payment_info, 4);
        sparseIntArray.put(R.id.image_creditcard, 5);
        sparseIntArray.put(R.id.paymenthod_maintitle, 6);
        sparseIntArray.put(R.id.paymenthod_details, 7);
        sparseIntArray.put(R.id.info_buttons_bottom_bar, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, f69892Z, f69893a0);
        this.f69895Y = -1L;
        Vf vf2 = (Vf) objArrC[1];
        this.f69894X = vf2;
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
            this.f69895Y = 0L;
        }
        this.f69894X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69895Y != 0) {
                    return true;
                }
                return this.f69894X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69895Y = 1L;
        }
        this.f69894X.x();
        b0();
    }
}
