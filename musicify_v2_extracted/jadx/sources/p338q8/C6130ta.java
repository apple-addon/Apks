package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.ta, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6130ta extends AbstractC6113sa {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f73560i0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73561h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73560i0 = sparseIntArray;
        sparseIntArray.put(R.id.title_top_margin, 4);
        sparseIntArray.put(R.id.title_divider, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (260 == i10) {
            this.f73463d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73561h0 |= 1;
            }
            notifyPropertyChanged(BR.isTitleEditable);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f73462c0 = (String) obj;
            synchronized (this) {
                this.f73561h0 |= 2;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (214 == i10) {
            this.f73466g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73561h0 |= 4;
            }
            notifyPropertyChanged(BR.isDescriptionEnabled);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f73464e0 = (String) obj;
            synchronized (this) {
                this.f73561h0 |= 8;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (215 != i10) {
            return false;
        }
        this.f73465f0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f73561h0 |= 16;
        }
        notifyPropertyChanged(BR.isDescriptionVisible);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73561h0;
            this.f73561h0 = 0L;
        }
        boolean z10 = this.f73463d0;
        String str = this.f73462c0;
        boolean z11 = this.f73466g0;
        String str2 = this.f73464e0;
        boolean z12 = this.f73465f0;
        long j11 = j10 & 48;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z12 ? 128L : 64L;
            }
            if (!z12) {
                i10 = 8;
            }
        }
        if ((40 & j10) != 0) {
            e.a(this.f73457X, str2);
        }
        if ((j10 & 48) != 0) {
            this.f73457X.setVisibility(i10);
            this.f73460a0.setVisibility(i10);
        }
        if ((36 & j10) != 0) {
            this.f73457X.setEnabled(z11);
        }
        if ((34 & j10) != 0) {
            e.a(this.f73458Y, str);
        }
        if ((j10 & 33) != 0) {
            this.f73458Y.setEnabled(z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73561h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73561h0 = 32L;
        }
        b0();
    }
}
