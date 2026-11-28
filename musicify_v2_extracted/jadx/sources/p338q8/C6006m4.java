package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6006m4 extends AbstractC5989l4 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ViewDataBinding.f f72941e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f72942f0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72943d0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f72941e0 = fVar;
        fVar.a(0, new String[]{"fragment_amplify_code_loading", "fragment_amplify_code_loading_with_code_input", "fragment_amplify_dialog_error"}, new int[]{1, 2, 3}, new int[]{R.layout.fragment_amplify_code_loading, R.layout.fragment_amplify_code_loading_with_code_input, R.layout.fragment_amplify_dialog_error});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72942f0 = sparseIntArray;
        sparseIntArray.put(R.id.amplify_loading_loader, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72943d0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72943d0 |= 2;
            }
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72943d0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (299 == i10) {
            p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (133 != i10) {
            return false;
        }
        o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72943d0;
            this.f72943d0 = 0L;
        }
        boolean z10 = this.f72853b0;
        boolean z11 = this.f72854c0;
        long j11 = 40 & j10;
        long j12 = j10 & 48;
        if (j11 != 0) {
            this.f72850Y.p0(z10);
            this.f72852a0.p0(z10);
        }
        if (j12 != 0) {
            this.f72850Y.o0(z11);
            this.f72851Z.o0(z11);
            this.f72852a0.o0(z11);
        }
        this.f72852a0.m();
        this.f72850Y.m();
        this.f72851Z.m();
    }

    @Override // p338q8.AbstractC5989l4
    public final void o0(boolean z10) {
        this.f72854c0 = z10;
        synchronized (this) {
            this.f72943d0 |= 16;
        }
        notifyPropertyChanged(BR.errorMode);
        b0();
    }

    @Override // p338q8.AbstractC5989l4
    public final void p0(boolean z10) {
        this.f72853b0 = z10;
        synchronized (this) {
            this.f72943d0 |= 8;
        }
        notifyPropertyChanged(BR.needsInputCode);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72943d0 != 0) {
                    return true;
                }
                return this.f72852a0.v() || this.f72850Y.v() || this.f72851Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72943d0 = 32L;
        }
        this.f72852a0.x();
        this.f72850Y.x();
        this.f72851Z.x();
        b0();
    }
}
