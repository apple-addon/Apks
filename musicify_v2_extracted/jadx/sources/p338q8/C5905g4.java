package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5905g4 extends AbstractC5888f4 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f72414c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72415b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72414c0 = sparseIntArray;
        sparseIntArray.put(R.id.cancel_button, 1);
        sparseIntArray.put(R.id.amplify_code_loading_apple_logo, 2);
        sparseIntArray.put(R.id.amplify_code_loading_title_container, 3);
        sparseIntArray.put(R.id.amplify_code_loading_title, 4);
        sparseIntArray.put(R.id.amplify_code_loading_description, 5);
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
            j10 = this.f72415b0;
            this.f72415b0 = 0L;
        }
        boolean z10 = this.f72309a0;
        boolean z11 = this.f72308Z;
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
            this.f72307Y.setVisibility(i10);
        }
    }

    @Override // p338q8.AbstractC5888f4
    public final void o0(boolean z10) {
        this.f72309a0 = z10;
        synchronized (this) {
            this.f72415b0 |= 1;
        }
        notifyPropertyChanged(BR.errorMode);
        b0();
    }

    @Override // p338q8.AbstractC5888f4
    public final void p0(boolean z10) {
        this.f72308Z = z10;
        synchronized (this) {
            this.f72415b0 |= 2;
        }
        notifyPropertyChanged(BR.needsInputCode);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72415b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72415b0 = 4L;
        }
        b0();
    }
}
