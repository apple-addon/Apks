package p338q8;

import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6052p extends AbstractC6035o {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73162b0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73162b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73094Z = (R0) obj;
            return true;
        }
        if (150 == i10) {
            return true;
        }
        if (24 == i10) {
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (105 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 == i10) {
            this.f73095a0 = (CollectionItemView) obj;
            return true;
        }
        if (232 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (256 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (107 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73162b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73162b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73162b0 = 512L;
        }
        b0();
    }
}
