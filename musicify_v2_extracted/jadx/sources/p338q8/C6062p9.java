package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.p9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6062p9 extends AbstractC6045o9 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f73196e0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73197d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73196e0 = sparseIntArray;
        sparseIntArray.put(R.id.bg_line_flexbox, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (178 == i10) {
            p0((Boolean) obj);
            return true;
        }
        if (177 == i10) {
            o0((Float) obj);
            return true;
        }
        if (304 != i10) {
            return false;
        }
        q0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean zF0;
        float fC0;
        synchronized (this) {
            j10 = this.f73197d0;
            this.f73197d0 = 0L;
        }
        Boolean bool = this.f73131a0;
        Float f10 = this.f73132b0;
        Float f11 = this.f73133c0;
        long j11 = j10 & 15;
        if (j11 != 0) {
            zF0 = ViewDataBinding.f0(bool);
            if (j11 != 0) {
                j10 |= zF0 ? 32L : 16L;
            }
        } else {
            zF0 = false;
        }
        long j12 = j10 & 15;
        if (j12 != 0) {
            if (!zF0) {
                f10 = f11;
            }
            fC0 = ViewDataBinding.c0(f10);
        } else {
            fC0 = 0.0f;
        }
        if (j12 == 0 || ViewDataBinding.f30553L < 11) {
            return;
        }
        this.f73129Y.setScaleX(fC0);
        this.f73129Y.setScaleY(fC0);
    }

    @Override // p338q8.AbstractC6045o9
    public final void o0(Float f10) {
        this.f73132b0 = f10;
        synchronized (this) {
            this.f73197d0 |= 2;
        }
        notifyPropertyChanged(BR.highlightScale);
        b0();
    }

    @Override // p338q8.AbstractC6045o9
    public final void p0(Boolean bool) {
        this.f73131a0 = bool;
        synchronized (this) {
            this.f73197d0 |= 1;
        }
        notifyPropertyChanged(BR.highlighted);
        b0();
    }

    @Override // p338q8.AbstractC6045o9
    public final void q0(Float f10) {
        this.f73133c0 = f10;
        synchronized (this) {
            this.f73197d0 |= 4;
        }
        notifyPropertyChanged(BR.normalScale);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73197d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73197d0 = 8L;
        }
        b0();
    }
}
