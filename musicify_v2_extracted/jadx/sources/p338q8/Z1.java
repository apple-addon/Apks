package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z1 extends Y1 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final ViewDataBinding.f f71676j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f71677k0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f71678i0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(8);
        f71676j0 = fVar;
        fVar.a(1, new String[]{"calendar_badge_large"}, new int[]{5}, new int[]{R.layout.calendar_badge_large});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71677k0 = sparseIntArray;
        sparseIntArray.put(R.id.end_barrier, 6);
        sparseIntArray.put(R.id.menu_action_button, 7);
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
            this.f71678i0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71610h0 = (Integer) obj;
            synchronized (this) {
                this.f71678i0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (103 == i10) {
            this.f71609g0 = (String) obj;
            synchronized (this) {
                this.f71678i0 |= 4;
            }
            notifyPropertyChanged(103);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71606d0 = (String) obj;
            synchronized (this) {
                this.f71678i0 |= 8;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71607e0 = (String) obj;
            synchronized (this) {
                this.f71678i0 |= 16;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (295 != i10) {
            return false;
        }
        this.f71608f0 = (String) obj;
        synchronized (this) {
            this.f71678i0 |= 32;
        }
        notifyPropertyChanged(BR.month);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71678i0;
            this.f71678i0 = 0L;
        }
        Integer num = this.f71610h0;
        String str = this.f71609g0;
        String str2 = this.f71606d0;
        String str3 = this.f71607e0;
        String str4 = this.f71608f0;
        long j11 = j10 & 66;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = ViewDataBinding.e0(num) == 0;
            if (j11 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        long j12 = 72 & j10;
        long j13 = 80 & j10;
        long j14 = 96 & j10;
        if ((68 & j10) != 0) {
            this.f71600X.p0(str);
        }
        if ((j10 & 64) != 0) {
            this.f71600X.o0(ViewDataBinding.p(this.f30564d, R.color.secondary_background_color));
            this.f71600X.q0(ViewDataBinding.p(this.f30564d, R.color.label_color));
            this.f71600X.s0(ViewDataBinding.p(this.f30564d, R.color.color_primary));
        }
        if (j14 != 0) {
            this.f71600X.r0(str4);
        }
        if ((j10 & 66) != 0) {
            this.f71601Y.setVisibility(i10);
        }
        if (j13 != 0) {
            e.a(this.f71604b0, str3);
        }
        if (j12 != 0) {
            e.a(this.f71605c0, str2);
        }
        this.f71600X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71678i0 != 0) {
                    return true;
                }
                return this.f71600X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71678i0 = 64L;
        }
        this.f71600X.x();
        b0();
    }
}
