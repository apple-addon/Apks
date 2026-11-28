package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.he */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22451he extends AbstractC22433ge {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f74269g0;

    /* JADX INFO: renamed from: f0 */
    public long f74270f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74269g0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (224 == i10) {
            this.f74183e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74270f0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f74181c0 = (String) obj;
            synchronized (this) {
                this.f74270f0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f74182d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74270f0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            return true;
        }
        if (441 == i10) {
            this.f74179a0 = (String) obj;
            synchronized (this) {
                this.f74270f0 |= 32;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f74180b0 = (String) obj;
        synchronized (this) {
            this.f74270f0 |= 64;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74270f0;
            this.f74270f0 = 0L;
        }
        boolean z10 = this.f74183e0;
        String str = this.f74181c0;
        boolean z11 = this.f74182d0;
        String str2 = this.f74179a0;
        String str3 = this.f74180b0;
        long j11 = 170 & j10;
        long j12 = 132 & j10;
        if ((192 & j10) != 0) {
            C2177e.m3548a(this.f74176X, str3);
        }
        if ((160 & j10) != 0) {
            C2177e.m3548a(this.f74177Y, str2);
        }
        if (j11 != 0) {
            C22193T1.m28763a(this.f74177Y, z11, z10, str2);
        }
        if ((j10 & 128) != 0) {
            this.f74178Z.setAspectRatio(1.7777778f);
        }
        if (j12 != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f74178Z, str, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, null, null, 0, false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74270f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74270f0 = 128L;
        }
        m11684b0();
    }
}
