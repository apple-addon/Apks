package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ha extends AbstractC6188x0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f70099Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70100Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70099Z = sparseIntArray;
        sparseIntArray.put(R.id.buttons_end_guidelines, 1);
        sparseIntArray.put(R.id.close_button, 2);
        sparseIntArray.put(R.id.logo, 3);
        sparseIntArray.put(R.id.title, 4);
        sparseIntArray.put(R.id.message, 5);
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
            this.f70100Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70100Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70100Y = 1L;
        }
        b0();
    }
}
