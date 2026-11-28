package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22419g0 extends AbstractC22401f0 {

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f74109k0;

    /* JADX INFO: renamed from: j0 */
    public long f74110j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74109k0 = sparseIntArray;
        sparseIntArray.put(R.id.guideline_44, 7);
        sparseIntArray.put(R.id.artwork, 8);
        sparseIntArray.put(R.id.family_setup_loader, 9);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (68 == i10) {
            this.f73995g0 = (String) obj;
            synchronized (this) {
                this.f74110j0 |= 1;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (146 == i10) {
            this.f73994f0 = (String) obj;
            synchronized (this) {
                this.f74110j0 |= 2;
            }
            notifyPropertyChanged(C13449BR.footnote);
            m11684b0();
            return true;
        }
        if (423 == i10) {
            this.f73993e0 = (String) obj;
            synchronized (this) {
                this.f74110j0 |= 4;
            }
            notifyPropertyChanged(C13449BR.subTitle);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73992d0 = (String) obj;
            synchronized (this) {
                this.f74110j0 |= 8;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (55 == i10) {
            this.f73997i0 = (String) obj;
            synchronized (this) {
                this.f74110j0 |= 16;
            }
            notifyPropertyChanged(55);
            m11684b0();
            return true;
        }
        if (54 != i10) {
            return false;
        }
        this.f73996h0 = (String) obj;
        synchronized (this) {
            this.f74110j0 |= 32;
        }
        notifyPropertyChanged(54);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74110j0;
            this.f74110j0 = 0L;
        }
        String str = this.f73995g0;
        String str2 = this.f73994f0;
        String str3 = this.f73993e0;
        String str4 = this.f73992d0;
        String str5 = this.f73997i0;
        String str6 = this.f73996h0;
        long j11 = 65 & j10;
        long j12 = 66 & j10;
        long j13 = 68 & j10;
        long j14 = 72 & j10;
        long j15 = 80 & j10;
        if ((j10 & 96) != 0) {
            C2177e.m3548a(this.f73986X, str6);
        }
        if (j15 != 0) {
            C2177e.m3548a(this.f73987Y, str5);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f73988Z, str);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f73989a0, str2);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f73990b0, str3);
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f73991c0, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74110j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74110j0 = 64L;
        }
        m11684b0();
    }
}
