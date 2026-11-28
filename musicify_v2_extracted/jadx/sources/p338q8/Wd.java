package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Wd extends AbstractC6136u {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final ViewDataBinding.f f71454Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f71455a0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Vf f71456X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f71457Y;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f71454Z = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71455a0 = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 2);
        sparseIntArray.put(R.id.floating_app_bar_container, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wd(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f71454Z, f71455a0);
        this.f71457Y = -1L;
        Vf vf2 = (Vf) objArrC[1];
        this.f71456X = vf2;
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
            this.f71457Y = 0L;
        }
        this.f71456X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71457Y != 0) {
                    return true;
                }
                return this.f71456X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71457Y = 1L;
        }
        this.f71456X.x();
        b0();
    }
}
