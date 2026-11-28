package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class fg extends eg {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f72387c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72388b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72387c0 = sparseIntArray;
        sparseIntArray.put(R.id.image_container, 2);
        sparseIntArray.put(R.id.vocal_on, 3);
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
            j10 = this.f72388b0;
            this.f72388b0 = 0L;
        }
        if ((j10 & 1) == 0 || ViewDataBinding.f30553L < 11) {
            return;
        }
        this.f72272Z.setActivated(true);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72388b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72388b0 = 1L;
        }
        b0();
    }
}
