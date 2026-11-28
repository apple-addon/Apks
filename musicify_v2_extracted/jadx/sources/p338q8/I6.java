package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I6 extends H6 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f70152b0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70153a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70152b0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_title_textview, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70153a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (424 != i10) {
            return false;
        }
        o0((H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70153a0;
            this.f70153a0 = 0L;
        }
        H<String> h3 = this.f70095Z;
        long j11 = j10 & 3;
        String value = (j11 == 0 || h3 == null) ? null : h3.getValue();
        if (j11 != 0) {
            e.a(this.f70093X, value);
        }
    }

    @Override // p338q8.H6
    public final void o0(H<String> h3) {
        m0(0, h3);
        this.f70095Z = h3;
        synchronized (this) {
            this.f70153a0 |= 1;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70153a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70153a0 = 2L;
        }
        b0();
    }
}
