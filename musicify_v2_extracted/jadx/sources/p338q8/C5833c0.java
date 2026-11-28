package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5833c0 extends AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f71961b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f71962c0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Vf f71963Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f71964a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f71961b0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{4}, new int[]{R.layout.view_loader_include});
        fVar.a(1, new String[]{"button_a", "button_a_inverse"}, new int[]{2, 3}, new int[]{R.layout.button_a, R.layout.button_a_inverse});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71962c0 = sparseIntArray;
        sparseIntArray.put(R.id.container, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5833c0(f fVar, View view) {
        super(fVar, view, 2);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f71961b0, f71962c0);
        X0 x10 = (X0) objArrC[3];
        V0 v9 = (V0) objArrC[2];
        this.f71882X = x10;
        this.f71883Y = v9;
        this.f71964a0 = -1L;
        X0 x11 = (X0) this.f71882X;
        if (x11 != null) {
            x11.l = this;
        }
        V0 v10 = (V0) this.f71883Y;
        if (v10 != null) {
            v10.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
        Vf vf2 = (Vf) objArrC[4];
        this.f71963Z = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        ((RelativeLayout) objArrC[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71964a0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71964a0 |= 2;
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
            this.f71964a0 = 0L;
        }
        ((V0) this.f71883Y).m();
        ((X0) this.f71882X).m();
        this.f71963Z.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71964a0 != 0) {
                    return true;
                }
                return ((V0) this.f71883Y).v() || ((X0) this.f71882X).v() || this.f71963Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71964a0 = 4L;
        }
        ((V0) this.f71883Y).x();
        ((X0) this.f71882X).x();
        this.f71963Z.x();
        b0();
    }
}
