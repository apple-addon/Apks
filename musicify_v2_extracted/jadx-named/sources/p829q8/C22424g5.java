package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.g5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22424g5 extends AbstractC22406f5 {

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f74124f0;

    /* JADX INFO: renamed from: e0 */
    public long f74125e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74124f0 = sparseIntArray;
        sparseIntArray.put(R.id.qrcode, 3);
        sparseIntArray.put(R.id.fuse_progress_indicator, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (424 != i10) {
            return false;
        }
        mo28899o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74125e0;
            this.f74125e0 = 0L;
        }
        String str = this.f74023c0;
        String str2 = this.f74024d0;
        long j11 = 5 & j10;
        if ((j10 & 6) != 0) {
            C2177e.m3548a(this.f74021a0, str2);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f74022b0, str);
        }
    }

    @Override // p829q8.AbstractC22406f5
    /* JADX INFO: renamed from: o0 */
    public final void mo28899o0(String str) {
        this.f74024d0 = str;
        synchronized (this) {
            this.f74125e0 |= 2;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
    }

    @Override // p829q8.AbstractC22406f5
    public final void setTitle(String str) {
        this.f74023c0 = str;
        synchronized (this) {
            this.f74125e0 |= 1;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74125e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74125e0 = 4L;
        }
        m11684b0();
    }
}
