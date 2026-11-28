package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: renamed from: q8.he, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5932he extends AbstractC5915ge {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f72561g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72562f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72561g0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (224 == i10) {
            this.f72475e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72562f0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f72473c0 = (String) obj;
            synchronized (this) {
                this.f72562f0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f72474d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72562f0 |= 8;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (26 == i10) {
            return true;
        }
        if (441 == i10) {
            this.f72471a0 = (String) obj;
            synchronized (this) {
                this.f72562f0 |= 32;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f72472b0 = (String) obj;
        synchronized (this) {
            this.f72562f0 |= 64;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72562f0;
            this.f72562f0 = 0L;
        }
        boolean z10 = this.f72475e0;
        String str = this.f72473c0;
        boolean z11 = this.f72474d0;
        String str2 = this.f72471a0;
        String str3 = this.f72472b0;
        long j11 = 170 & j10;
        long j12 = 132 & j10;
        if ((192 & j10) != 0) {
            e.a(this.f72468X, str3);
        }
        if ((160 & j10) != 0) {
            e.a(this.f72469Y, str2);
        }
        if (j11 != 0) {
            T1.a(this.f72469Y, z11, z10, str2);
        }
        if ((j10 & 128) != 0) {
            this.f72470Z.setAspectRatio(1.7777778f);
        }
        if (j12 != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f72470Z, str, null, null, false, a.SPECIFIC_RECTANGLE, null, null, 0, false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72562f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72562f0 = 128L;
        }
        b0();
    }
}
