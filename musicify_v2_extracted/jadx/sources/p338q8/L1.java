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
public final class L1 extends AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f70407b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f70408c0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Vf f70409Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70410a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f70407b0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        fVar.a(1, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70408c0 = sparseIntArray;
        sparseIntArray.put(R.id.playlist_recyclerview, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L1(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f70407b0, f70408c0);
        LinearLayout linearLayout = (LinearLayout) objArrC[1];
        Vf vf2 = (Vf) objArrC[3];
        this.f71882X = linearLayout;
        this.f71883Y = vf2;
        this.f70410a0 = -1L;
        ((LinearLayout) this.f71882X).setTag(null);
        Vf vf3 = (Vf) this.f71883Y;
        if (vf3 != null) {
            vf3.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
        Vf vf4 = (Vf) objArrC[2];
        this.f70409Z = vf4;
        if (vf4 != null) {
            vf4.l = this;
        }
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
            this.f70410a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f70410a0 = 0L;
        }
        this.f70409Z.m();
        ((Vf) this.f71883Y).m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70410a0 != 0) {
                    return true;
                }
                return this.f70409Z.v() || ((Vf) this.f71883Y).v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70410a0 = 2L;
        }
        this.f70409Z.x();
        ((Vf) this.f71883Y).x();
        b0();
    }
}
