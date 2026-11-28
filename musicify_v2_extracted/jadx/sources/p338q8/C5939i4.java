package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5939i4 extends AbstractC5922h4 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f72582f0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72583e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72582f0 = sparseIntArray;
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
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (133 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (299 != i10) {
            return false;
        }
        p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72583e0;
            this.f72583e0 = 0L;
        }
        boolean z10 = this.f72520d0;
        boolean z11 = this.f72519c0;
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
            this.f72518b0.setVisibility(i10);
        }
    }

    @Override // p338q8.AbstractC5922h4
    public final void o0(boolean z10) {
        this.f72520d0 = z10;
        synchronized (this) {
            this.f72583e0 |= 1;
        }
        notifyPropertyChanged(BR.errorMode);
        b0();
    }

    @Override // p338q8.AbstractC5922h4
    public final void p0(boolean z10) {
        this.f72519c0 = z10;
        synchronized (this) {
            this.f72583e0 |= 2;
        }
        notifyPropertyChanged(BR.needsInputCode);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72583e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72583e0 = 4L;
        }
        b0();
    }
}
