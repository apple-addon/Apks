package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.ta */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22655ta extends AbstractC22638sa {

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f75268i0;

    /* JADX INFO: renamed from: h0 */
    public long f75269h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75268i0 = sparseIntArray;
        sparseIntArray.put(R.id.title_top_margin, 4);
        sparseIntArray.put(R.id.title_divider, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (260 == i10) {
            this.f75171d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75269h0 |= 1;
            }
            notifyPropertyChanged(C13449BR.isTitleEditable);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f75170c0 = (String) obj;
            synchronized (this) {
                this.f75269h0 |= 2;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (214 == i10) {
            this.f75174g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75269h0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isDescriptionEnabled);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f75172e0 = (String) obj;
            synchronized (this) {
                this.f75269h0 |= 8;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (215 != i10) {
            return false;
        }
        this.f75173f0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f75269h0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isDescriptionVisible);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75269h0;
            this.f75269h0 = 0L;
        }
        boolean z10 = this.f75171d0;
        String str = this.f75170c0;
        boolean z11 = this.f75174g0;
        String str2 = this.f75172e0;
        boolean z12 = this.f75173f0;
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
            C2177e.m3548a(this.f75165X, str2);
        }
        if ((j10 & 48) != 0) {
            this.f75165X.setVisibility(i10);
            this.f75168a0.setVisibility(i10);
        }
        if ((36 & j10) != 0) {
            this.f75165X.setEnabled(z11);
        }
        if ((34 & j10) != 0) {
            C2177e.m3548a(this.f75166Y, str);
        }
        if ((j10 & 33) != 0) {
            this.f75166Y.setEnabled(z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75269h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75269h0 = 32L;
        }
        m11684b0();
    }
}
