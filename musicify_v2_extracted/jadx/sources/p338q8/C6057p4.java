package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6057p4 extends X {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f73178Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73179Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73178Z = sparseIntArray;
        sparseIntArray.put(R.id.floating_app_bar_container, 1);
        sparseIntArray.put(R.id.pager_sliding_tabs, 2);
        sparseIntArray.put(R.id.pager, 3);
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
            this.f73179Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73179Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73179Y = 1L;
        }
        b0();
    }
}
