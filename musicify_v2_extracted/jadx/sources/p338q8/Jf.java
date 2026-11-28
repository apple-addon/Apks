package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Jf extends If {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f70304b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f70305c0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Vf f70306Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70307a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f70304b0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70305c0 = sparseIntArray;
        sparseIntArray.put(R.id.list_view, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Jf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f70304b0, f70305c0);
        super(view, (FrameLayout) objArrC[0], fVar, (RecyclerView) objArrC[2]);
        this.f70307a0 = -1L;
        this.f70202X.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f70306Z = vf2;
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
            this.f70307a0 = 0L;
        }
        this.f70306Z.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70307a0 != 0) {
                    return true;
                }
                return this.f70306Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70307a0 = 1L;
        }
        this.f70306Z.x();
        b0();
    }
}
