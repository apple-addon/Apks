package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.J1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22024J1 extends AbstractC22007I1 {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f71920c0;

    /* JADX INFO: renamed from: b0 */
    public long f71921b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71920c0 = sparseIntArray;
        sparseIntArray.put(R.id.approve_btn, 3);
        sparseIntArray.put(R.id.decline_btn, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 == i10) {
            setImageUrl((String) obj);
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71921b0;
            this.f71921b0 = 0L;
        }
        String str = this.f71847a0;
        String str2 = this.f71846Z;
        long j11 = j10 & 5;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str != null;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((6 & j10) != 0) {
            this.f71844X.setUserName(str2);
        }
        if ((j10 & 5) != 0) {
            this.f71845Y.setVisibility(i10);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71845Y, str, null, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // p829q8.AbstractC22007I1
    public final void setImageUrl(String str) {
        this.f71847a0 = str;
        synchronized (this) {
            this.f71921b0 |= 1;
        }
        notifyPropertyChanged(C13449BR.imageUrl);
        m11684b0();
    }

    @Override // p829q8.AbstractC22007I1
    public final void setTitle(String str) {
        this.f71846Z = str;
        synchronized (this) {
            this.f71921b0 |= 2;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71921b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71921b0 = 4L;
        }
        m11684b0();
    }
}
