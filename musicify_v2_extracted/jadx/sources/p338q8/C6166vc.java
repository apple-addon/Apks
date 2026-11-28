package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.vc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6166vc extends AbstractC6001m {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f73713Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73714Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73713Z = sparseIntArray;
        sparseIntArray.put(R.id.main_content, 1);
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
            j10 = this.f73714Y;
            this.f73714Y = 0L;
        }
        if ((j10 & 1) != 0) {
            G0.p(this.f72929X, 0.0f);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73714Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73714Y = 1L;
        }
        b0();
    }
}
