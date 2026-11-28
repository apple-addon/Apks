package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ka extends AbstractC6136u {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f70347Z;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final RelativeLayout f70348X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70349Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70347Z = sparseIntArray;
        sparseIntArray.put(R.id.btn_back, 1);
        sparseIntArray.put(R.id.btn_check, 2);
        sparseIntArray.put(R.id.searchview, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ka(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, f70347Z);
        this.f70349Y = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f70348X = relativeLayout;
        relativeLayout.setTag(null);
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
        long j10;
        synchronized (this) {
            j10 = this.f70349Y;
            this.f70349Y = 0L;
        }
        if ((j10 & 1) != 0) {
            RelativeLayout relativeLayout = this.f70348X;
            float dimension = relativeLayout.getResources().getDimension(R.dimen.endMargin);
            G0.r(relativeLayout, dimension, dimension);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70349Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70349Y = 1L;
        }
        b0();
    }
}
