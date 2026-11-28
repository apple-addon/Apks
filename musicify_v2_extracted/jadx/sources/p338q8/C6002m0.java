package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6002m0 extends AbstractC5985l0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f72930b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f72931c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72932a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f72930b0 = fVar;
        fVar.a(0, new String[]{"view_loader_include", "welcome_offer"}, new int[]{1, 2}, new int[]{R.layout.view_loader_include, R.layout.welcome_offer});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72931c0 = sparseIntArray;
        sparseIntArray.put(R.id.dialog_view, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72932a0 |= 1;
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
            this.f72932a0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (315 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f72932a0 = 0L;
        }
        this.f72826Y.m();
        this.f72827Z.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72932a0 != 0) {
                    return true;
                }
                return this.f72826Y.v() || this.f72827Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72932a0 = 8L;
        }
        this.f72826Y.x();
        this.f72827Z.x();
        b0();
    }
}
