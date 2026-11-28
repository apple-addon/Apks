package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.le */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22523le extends AbstractC22634s6 {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f74633g0;

    /* JADX INFO: renamed from: f0 */
    public long f74634f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74633g0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.icon, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (65 == i10) {
            this.f75140e0 = (String) obj;
            synchronized (this) {
                this.f74634f0 |= 1;
            }
            notifyPropertyChanged(65);
            m11684b0();
            return true;
        }
        if (422 == i10) {
            this.f75139d0 = (String) obj;
            synchronized (this) {
                this.f74634f0 |= 2;
            }
            notifyPropertyChanged(C13449BR.subText);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f75138c0 = (String) obj;
        synchronized (this) {
            this.f74634f0 |= 4;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74634f0;
            this.f74634f0 = 0L;
        }
        String str = (String) this.f75140e0;
        String str2 = (String) this.f75139d0;
        String str3 = (String) this.f75138c0;
        long j11 = j10 & 10;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str2 == null;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        long j12 = 12 & j10;
        if ((9 & j10) != 0) {
            C2177e.m3548a((CustomTextButton) this.f75134Y, str);
        }
        if ((j10 & 10) != 0) {
            C2177e.m3548a(this.f75133X, str2);
            this.f75133X.setVisibility(i10);
        }
        if (j12 != 0) {
            C2177e.m3548a((CustomTextView) this.f75137b0, str3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74634f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74634f0 = 8L;
        }
        m11684b0();
    }
}
