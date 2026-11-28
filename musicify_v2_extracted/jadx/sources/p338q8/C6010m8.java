package p338q8;

import Bj.a;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.m8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6010m8 extends AbstractC5993l8 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f72957d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72958c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f72957d0 = fVar;
        fVar.a(1, new String[]{"library_button_b"}, new int[]{3}, new int[]{R.layout.library_button_b});
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72958c0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (212 != i10) {
            if (310 != i10) {
                return false;
            }
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        this.f72875b0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72958c0 |= 2;
        }
        notifyPropertyChanged(BR.isDarkBG);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[PHI: r0
      0x0024: PHI (r0v2 long) = (r0v1 long), (r0v7 long) binds: [B:6:0x0013, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f72958c0;
            this.f72958c0 = 0L;
        }
        boolean z10 = this.f72875b0;
        boolean z11 = this.f72874a0;
        long j11 = j10 & 12;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z11 ? 32L : 16L;
            }
            if (z11) {
                i10 = 4;
            } else {
                i10 = 0;
            }
        }
        if ((12 & j10) != 0) {
            this.f72871X.setVisibility(i10);
        }
        if ((8 & j10) != 0) {
            this.f72873Z.o0(a.f(this.f30564d.getContext(), R.drawable.ic_actionsheet_createstation));
            this.f72873Z.p0(String.valueOf(this.f30564d.getResources().getString(R.string.start_radio)));
            this.f72873Z.r0(false);
            this.f72873Z.s0(Boolean.FALSE);
        }
        if ((j10 & 10) != 0) {
            this.f72873Z.q0(z10);
        }
        this.f72873Z.m();
    }

    @Override // p338q8.AbstractC5993l8
    public final void o0(boolean z10) {
        this.f72874a0 = z10;
        synchronized (this) {
            this.f72958c0 |= 4;
        }
        notifyPropertyChanged(BR.offline);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72958c0 != 0) {
                    return true;
                }
                return this.f72873Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72958c0 = 8L;
        }
        this.f72873Z.x();
        b0();
    }
}
