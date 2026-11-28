package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.g4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22423g4 extends AbstractC22405f4 {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f74122c0;

    /* JADX INFO: renamed from: b0 */
    public long f74123b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74122c0 = sparseIntArray;
        sparseIntArray.put(R.id.cancel_button, 1);
        sparseIntArray.put(R.id.amplify_code_loading_apple_logo, 2);
        sparseIntArray.put(R.id.amplify_code_loading_title_container, 3);
        sparseIntArray.put(R.id.amplify_code_loading_title, 4);
        sparseIntArray.put(R.id.amplify_code_loading_description, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (133 == i10) {
            mo28897o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (299 != i10) {
            return false;
        }
        mo28898p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74123b0;
            this.f74123b0 = 0L;
        }
        boolean z10 = this.f74017a0;
        boolean z11 = this.f74016Z;
        long j11 = j10 & 7;
        if (j11 != 0 && j11 != 0) {
            j10 |= z11 ? 16L : 8L;
        }
        long j12 = j10 & 7;
        int i10 = 0;
        if (j12 != 0) {
            if (z11) {
                z10 = true;
            }
            if (j12 != 0) {
                j10 |= z10 ? 64L : 32L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        if ((j10 & 7) != 0) {
            this.f74015Y.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22405f4
    /* JADX INFO: renamed from: o0 */
    public final void mo28897o0(boolean z10) {
        this.f74017a0 = z10;
        synchronized (this) {
            this.f74123b0 |= 1;
        }
        notifyPropertyChanged(C13449BR.errorMode);
        m11684b0();
    }

    @Override // p829q8.AbstractC22405f4
    /* JADX INFO: renamed from: p0 */
    public final void mo28898p0(boolean z10) {
        this.f74016Z = z10;
        synchronized (this) {
            this.f74123b0 |= 2;
        }
        notifyPropertyChanged(C13449BR.needsInputCode);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74123b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74123b0 = 4L;
        }
        m11684b0();
    }
}
