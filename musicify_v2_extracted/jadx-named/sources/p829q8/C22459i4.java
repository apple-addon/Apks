package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.i4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22459i4 extends AbstractC22441h4 {

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f74290f0;

    /* JADX INFO: renamed from: e0 */
    public long f74291e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74290f0 = sparseIntArray;
        sparseIntArray.put(R.id.center_guide, 1);
        sparseIntArray.put(R.id.cancel_button, 2);
        sparseIntArray.put(R.id.amplify_code_loading_apple_logo, 3);
        sparseIntArray.put(R.id.amplify_code_loading_title_container, 4);
        sparseIntArray.put(R.id.amplify_code_loading_title, 5);
        sparseIntArray.put(R.id.amplify_code_loading_description, 6);
        sparseIntArray.put(R.id.editRedeemCode, 7);
        sparseIntArray.put(R.id.continue_button, 8);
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
            mo28926o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (299 != i10) {
            return false;
        }
        mo28927p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74291e0;
            this.f74291e0 = 0L;
        }
        boolean z10 = this.f74228d0;
        boolean z11 = this.f74227c0;
        long j11 = j10 & 7;
        int i10 = 0;
        if (j11 != 0) {
            boolean z12 = (!z10) & z11;
            if (j11 != 0) {
                j10 |= z12 ? 16L : 8L;
            }
            if (!z12) {
                i10 = 8;
            }
        }
        if ((j10 & 7) != 0) {
            this.f74226b0.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22441h4
    /* JADX INFO: renamed from: o0 */
    public final void mo28926o0(boolean z10) {
        this.f74228d0 = z10;
        synchronized (this) {
            this.f74291e0 |= 1;
        }
        notifyPropertyChanged(C13449BR.errorMode);
        m11684b0();
    }

    @Override // p829q8.AbstractC22441h4
    /* JADX INFO: renamed from: p0 */
    public final void mo28927p0(boolean z10) {
        this.f74227c0 = z10;
        synchronized (this) {
            this.f74291e0 |= 2;
        }
        notifyPropertyChanged(C13449BR.needsInputCode);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74291e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74291e0 = 4L;
        }
        m11684b0();
    }
}
