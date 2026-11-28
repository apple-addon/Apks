package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6141u4 extends AbstractC6124t4 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f73608b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f73609c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73610a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73608b0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73609c0 = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 2);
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
            this.f73610a0 |= 1;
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
            this.f73610a0 = 0L;
        }
        this.f73539Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73610a0 != 0) {
                    return true;
                }
                return this.f73539Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73610a0 = 2L;
        }
        this.f73539Y.x();
        b0();
    }
}
