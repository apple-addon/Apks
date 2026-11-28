package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U8 extends AbstractC6056p3 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f71249a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f71250Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71249a0 = sparseIntArray;
        sparseIntArray.put(R.id.subtitle, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        this.f73177Y = (String) obj;
        synchronized (this) {
            this.f71250Z |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71250Z;
            this.f71250Z = 0L;
        }
        String str = this.f73177Y;
        if ((j10 & 3) != 0) {
            e.a(this.f73176X, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71250Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71250Z = 2L;
        }
        b0();
    }
}
