package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.v8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6162v8 extends AbstractC6145u8 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f73700c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73701b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73700c0 = sparseIntArray;
        sparseIntArray.put(R.id.btn_back, 2);
        sparseIntArray.put(R.id.btn_check, 3);
        sparseIntArray.put(R.id.search_view, 4);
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
            j10 = this.f73701b0;
            this.f73701b0 = 0L;
        }
        Float f10 = this.f73631a0;
        long j11 = j10 & 3;
        boolean z10 = false;
        float dimension2 = 0.0f;
        if (j11 != 0) {
            z10 = f10 == null;
            if (j11 != 0) {
                j10 |= z10 ? 40L : 20L;
            }
            dimension = z10 ? this.f73630Z.getResources().getDimension(R.dimen.endMargin) : -1.0f;
        } else {
            dimension = 0.0f;
        }
        long j12 = j10 & 3;
        if (j12 != 0) {
            dimension2 = z10 ? this.f73630Z.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        }
        if (j12 != 0) {
            I8.z(this.f73630Z, dimension2);
            I8.y(this.f73630Z, dimension2);
            G0.q(this.f73630Z, dimension);
        }
    }

    @Override // p338q8.AbstractC6145u8
    public final void o0(Float f10) {
        this.f73631a0 = f10;
        synchronized (this) {
            this.f73701b0 |= 1;
        }
        notifyPropertyChanged(BR.horizontalMarginOverride);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73701b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73701b0 = 2L;
        }
        b0();
    }
}
