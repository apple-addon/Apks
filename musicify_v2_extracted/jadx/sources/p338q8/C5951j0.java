package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5951j0 extends AbstractC5935i0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f72677b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f72678c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72679a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f72677b0 = fVar;
        fVar.a(0, new String[]{"button_a", "button_a_inverse"}, new int[]{1, 2}, new int[]{R.layout.button_a, R.layout.button_a_inverse});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72678c0 = sparseIntArray;
        sparseIntArray.put(R.id.container, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72679a0 |= 1;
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
            this.f72679a0 |= 2;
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
            this.f72679a0 = 0L;
        }
        ((V0) this.f72575Y).m();
        ((X0) this.f72574X).m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72679a0 != 0) {
                    return true;
                }
                return ((V0) this.f72575Y).v() || ((X0) this.f72574X).v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72679a0 = 4L;
        }
        ((V0) this.f72575Y).x();
        ((X0) this.f72574X).x();
        b0();
    }
}
