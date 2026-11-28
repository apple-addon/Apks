package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21988H extends AbstractC21971G {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f71767g0;

    /* JADX INFO: renamed from: f0 */
    public long f71768f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71767g0 = sparseIntArray;
        sparseIntArray.put(R.id.subtitles_view, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (242 == i10) {
            this.f71676c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71768f0 |= 1;
            }
            notifyPropertyChanged(C13449BR.isPiP);
            m11684b0();
            return true;
        }
        if (258 == i10) {
            mo28602p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (109 != i10) {
            return false;
        }
        mo28601o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float f10;
        float f11;
        synchronized (this) {
            j10 = this.f71768f0;
            this.f71768f0 = 0L;
        }
        boolean z10 = this.f71676c0;
        boolean z11 = this.f71678e0;
        String str = this.f71677d0;
        long j11 = j10 & 9;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        long j12 = j10 & 10;
        float f12 = 0.0f;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 2688L : 1344L;
            }
            f11 = z11 ? 1.0f : 0.5f;
            f12 = z11 ? 0.5f : 1.0f;
            f10 = z11 ? 0.0f : 0.5f;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        long j13 = j10 & 12;
        if ((9 & j10) != 0) {
            this.f71672Y.setVisibility(i10);
        }
        if ((j10 & 10) != 0) {
            C22193T1.m28776n(this.f71672Y, Float.valueOf(f12));
            C22193T1.m28780r(this.f71672Y, f11);
            C22193T1.m28776n(this.f71674a0, Float.valueOf(f12));
            C22193T1.m28780r(this.f71674a0, f10);
        }
        if (j13 != 0) {
            C21972G0.m28610a(this.f71675b0, str);
        }
    }

    @Override // p829q8.AbstractC21971G
    /* JADX INFO: renamed from: o0 */
    public final void mo28601o0(String str) {
        this.f71677d0 = str;
        synchronized (this) {
            this.f71768f0 |= 4;
        }
        notifyPropertyChanged(109);
        m11684b0();
    }

    @Override // p829q8.AbstractC21971G
    /* JADX INFO: renamed from: p0 */
    public final void mo28602p0(boolean z10) {
        this.f71678e0 = z10;
        synchronized (this) {
            this.f71768f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isTableTopPosture);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71768f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71768f0 = 8L;
        }
        m11684b0();
    }
}
