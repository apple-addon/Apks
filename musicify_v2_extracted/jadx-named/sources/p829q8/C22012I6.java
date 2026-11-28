package p829q8;

import android.util.SparseIntArray;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.I6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22012I6 extends AbstractC21995H6 {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f71860b0;

    /* JADX INFO: renamed from: a0 */
    public long f71861a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71860b0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_title_textview, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71861a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (424 != i10) {
            return false;
        }
        mo28645o0((AbstractC9138H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71861a0;
            this.f71861a0 = 0L;
        }
        AbstractC9138H<String> abstractC9138H = this.f71803Z;
        long j11 = j10 & 3;
        String value = (j11 == 0 || abstractC9138H == null) ? null : abstractC9138H.getValue();
        if (j11 != 0) {
            C2177e.m3548a(this.f71801X, value);
        }
    }

    @Override // p829q8.AbstractC21995H6
    /* JADX INFO: renamed from: o0 */
    public final void mo28645o0(AbstractC9138H<String> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f71803Z = abstractC9138H;
        synchronized (this) {
            this.f71861a0 |= 1;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71861a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71861a0 = 2L;
        }
        m11684b0();
    }
}
