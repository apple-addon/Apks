package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22295Z1 extends AbstractC22278Y1 {

    /* JADX INFO: renamed from: j0 */
    public static final ViewDataBinding.C8869f f73384j0;

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f73385k0;

    /* JADX INFO: renamed from: i0 */
    public long f73386i0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(8);
        f73384j0 = c8869f;
        c8869f.m11700a(1, new String[]{"calendar_badge_large"}, new int[]{5}, new int[]{R.layout.calendar_badge_large});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73385k0 = sparseIntArray;
        sparseIntArray.put(R.id.end_barrier, 6);
        sparseIntArray.put(R.id.menu_action_button, 7);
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
            this.f73386i0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73318h0 = (Integer) obj;
            synchronized (this) {
                this.f73386i0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (103 == i10) {
            this.f73317g0 = (String) obj;
            synchronized (this) {
                this.f73386i0 |= 4;
            }
            notifyPropertyChanged(103);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73314d0 = (String) obj;
            synchronized (this) {
                this.f73386i0 |= 8;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73315e0 = (String) obj;
            synchronized (this) {
                this.f73386i0 |= 16;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (295 != i10) {
            return false;
        }
        this.f73316f0 = (String) obj;
        synchronized (this) {
            this.f73386i0 |= 32;
        }
        notifyPropertyChanged(C13449BR.month);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73386i0;
            this.f73386i0 = 0L;
        }
        Integer num = this.f73318h0;
        String str = this.f73317g0;
        String str2 = this.f73314d0;
        String str3 = this.f73315e0;
        String str4 = this.f73316f0;
        long j11 = j10 & 66;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = ViewDataBinding.m11674e0(num) == 0;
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
            this.f73308X.mo28558p0(str);
        }
        if ((j10 & 64) != 0) {
            this.f73308X.mo28557o0(ViewDataBinding.m11677p(this.f31017d, R.color.secondary_background_color));
            this.f73308X.mo28559q0(ViewDataBinding.m11677p(this.f31017d, R.color.label_color));
            this.f73308X.mo28561s0(ViewDataBinding.m11677p(this.f31017d, R.color.color_primary));
        }
        if (j14 != 0) {
            this.f73308X.mo28560r0(str4);
        }
        if ((j10 & 66) != 0) {
            this.f73309Y.setVisibility(i10);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f73312b0, str3);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f73313c0, str2);
        }
        this.f73308X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73386i0 != 0) {
                    return true;
                }
                return this.f73308X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73386i0 = 64L;
        }
        this.f73308X.mo11697x();
        m11684b0();
    }
}
