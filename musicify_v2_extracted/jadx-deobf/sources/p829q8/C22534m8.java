package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;

/* JADX INFO: renamed from: q8.m8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22534m8 extends AbstractC22517l8 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f74665d0;

    /* JADX INFO: renamed from: c0 */
    public long f74666c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f74665d0 = c8869f;
        c8869f.m11700a(1, new String[]{"library_button_b"}, new int[]{3}, new int[]{R.layout.library_button_b});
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
            this.f74666c0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (212 != i10) {
            if (310 != i10) {
                return false;
            }
            mo28971o0(((Boolean) obj).booleanValue());
            return true;
        }
        this.f74583b0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f74666c0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isDarkBG);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[PHI: r0
      0x0024: PHI (r0v2 long) = (r0v1 long), (r0v7 long) binds: [B:6:0x0013, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f74666c0;
            this.f74666c0 = 0L;
        }
        boolean z10 = this.f74583b0;
        boolean z11 = this.f74582a0;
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
            this.f74579X.setVisibility(i10);
        }
        if ((8 & j10) != 0) {
            this.f74581Z.mo28992o0(C0433a.m810f(this.f31017d.getContext(), R.drawable.ic_actionsheet_createstation));
            this.f74581Z.mo28993p0(String.valueOf(this.f31017d.getResources().getString(R.string.start_radio)));
            this.f74581Z.mo28995r0(false);
            this.f74581Z.mo28996s0(Boolean.FALSE);
        }
        if ((j10 & 10) != 0) {
            this.f74581Z.mo28994q0(z10);
        }
        this.f74581Z.m11692m();
    }

    @Override // p829q8.AbstractC22517l8
    /* JADX INFO: renamed from: o0 */
    public final void mo28971o0(boolean z10) {
        this.f74582a0 = z10;
        synchronized (this) {
            this.f74666c0 |= 4;
        }
        notifyPropertyChanged(C13449BR.offline);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74666c0 != 0) {
                    return true;
                }
                return this.f74581Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74666c0 = 8L;
        }
        this.f74581Z.mo11697x();
        m11684b0();
    }
}
