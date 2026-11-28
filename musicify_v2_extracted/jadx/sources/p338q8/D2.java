package p338q8;

import I2.f;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D2 extends C2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f69754c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f69755b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69754c0 = sparseIntArray;
        sparseIntArray.put(R.id.pager, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (181 == i10) {
            o0((Float) obj);
            return true;
        }
        if (310 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f69755b0;
            this.f69755b0 = 0L;
        }
        Float f10 = this.f69698a0;
        long j11 = j10 & 5;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = f10 == null;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
        }
        long j12 = j10 & 5;
        if (j12 != 0) {
            dimension = z10 ? this.f69697Z.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension = 0.0f;
        }
        if (j12 != 0) {
            f.e(this.f69697Z, dimension);
            f.d(this.f69697Z, dimension);
        }
    }

    @Override // p338q8.C2
    public final void o0(Float f10) {
        this.f69698a0 = f10;
        synchronized (this) {
            this.f69755b0 |= 1;
        }
        notifyPropertyChanged(BR.horizontalMarginOverride);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69755b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69755b0 = 4L;
        }
        b0();
    }
}
