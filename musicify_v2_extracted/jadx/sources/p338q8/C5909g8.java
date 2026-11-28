package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.g8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5909g8 extends AbstractC5892f8 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f72427Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f72428Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72427Z = sparseIntArray;
        sparseIntArray.put(R.id.image_container, 1);
        sparseIntArray.put(R.id.button_off, 2);
        sparseIntArray.put(R.id.button_on, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 != i10) {
            return false;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f72428Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72428Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72428Y = 2L;
        }
        b0();
    }
}
