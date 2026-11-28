package p338q8;

import I2.f;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.mc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6014mc extends AbstractC5997lc {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f72972f0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72973e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72972f0 = sparseIntArray;
        sparseIntArray.put(R.id.search_view_background_stroke, 1);
        sparseIntArray.put(R.id.search_view_background, 2);
        sparseIntArray.put(R.id.btn_back, 3);
        sparseIntArray.put(R.id.btn_check, 4);
        sparseIntArray.put(R.id.searchview, 5);
        sparseIntArray.put(R.id.dummyView, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (181 != i10) {
            return false;
        }
        o0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f72973e0;
            this.f72973e0 = 0L;
        }
        Float f10 = this.f72912d0;
        long j11 = j10 & 3;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = f10 == null;
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
        }
        long j12 = j10 & 3;
        if (j12 != 0) {
            dimension = z10 ? this.f72909a0.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension = 0.0f;
        }
        if (j12 != 0) {
            f.e(this.f72909a0, dimension);
            f.d(this.f72909a0, dimension);
        }
    }

    @Override // p338q8.AbstractC5997lc
    public final void o0(Float f10) {
        this.f72912d0 = f10;
        synchronized (this) {
            this.f72973e0 |= 1;
        }
        notifyPropertyChanged(BR.horizontalMarginOverride);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72973e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72973e0 = 2L;
        }
        b0();
    }
}
