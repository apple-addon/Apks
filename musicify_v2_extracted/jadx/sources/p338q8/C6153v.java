package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6153v extends AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final SparseIntArray f73668Y;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f73669X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73668Y = sparseIntArray;
        sparseIntArray.put(R.id.birthday_picker_button, 1);
        sparseIntArray.put(R.id.buttons_bottom_bar, 2);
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
            this.f73669X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73669X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73669X = 1L;
        }
        b0();
    }
}
