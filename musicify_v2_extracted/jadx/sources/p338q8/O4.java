package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O4 extends N4 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f70715h0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70716g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70715h0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 3);
        sparseIntArray.put(R.id.btn_close, 4);
        sparseIntArray.put(R.id.recycler_view, 5);
        sparseIntArray.put(R.id.floating_app_bar_container, 6);
        sparseIntArray.put(R.id.fuse_progress_indicator, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (319 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70716g0;
            this.f70716g0 = 0L;
        }
        String str = this.f70631f0;
        long j11 = j10 & 3;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str == null;
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        if ((j10 & 3) != 0) {
            this.f70625Z.setVisibility(i10);
            e.a(this.f70628c0, str);
        }
    }

    @Override // p338q8.N4
    public final void o0(String str) {
        this.f70631f0 = str;
        synchronized (this) {
            this.f70716g0 |= 1;
        }
        notifyPropertyChanged(319);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70716g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70716g0 = 2L;
        }
        b0();
    }
}
