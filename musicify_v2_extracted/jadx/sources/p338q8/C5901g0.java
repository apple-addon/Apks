package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5901g0 extends AbstractC5884f0 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f72401k0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72402j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72401k0 = sparseIntArray;
        sparseIntArray.put(R.id.guideline_44, 7);
        sparseIntArray.put(R.id.artwork, 8);
        sparseIntArray.put(R.id.family_setup_loader, 9);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (68 == i10) {
            this.f72287g0 = (String) obj;
            synchronized (this) {
                this.f72402j0 |= 1;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (146 == i10) {
            this.f72286f0 = (String) obj;
            synchronized (this) {
                this.f72402j0 |= 2;
            }
            notifyPropertyChanged(BR.footnote);
            b0();
            return true;
        }
        if (423 == i10) {
            this.f72285e0 = (String) obj;
            synchronized (this) {
                this.f72402j0 |= 4;
            }
            notifyPropertyChanged(BR.subTitle);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f72284d0 = (String) obj;
            synchronized (this) {
                this.f72402j0 |= 8;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (55 == i10) {
            this.f72289i0 = (String) obj;
            synchronized (this) {
                this.f72402j0 |= 16;
            }
            notifyPropertyChanged(55);
            b0();
            return true;
        }
        if (54 != i10) {
            return false;
        }
        this.f72288h0 = (String) obj;
        synchronized (this) {
            this.f72402j0 |= 32;
        }
        notifyPropertyChanged(54);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72402j0;
            this.f72402j0 = 0L;
        }
        String str = this.f72287g0;
        String str2 = this.f72286f0;
        String str3 = this.f72285e0;
        String str4 = this.f72284d0;
        String str5 = this.f72289i0;
        String str6 = this.f72288h0;
        long j11 = 65 & j10;
        long j12 = 66 & j10;
        long j13 = 68 & j10;
        long j14 = 72 & j10;
        long j15 = 80 & j10;
        if ((j10 & 96) != 0) {
            e.a(this.f72278X, str6);
        }
        if (j15 != 0) {
            e.a(this.f72279Y, str5);
        }
        if (j11 != 0) {
            e.a(this.f72280Z, str);
        }
        if (j12 != 0) {
            e.a(this.f72281a0, str2);
        }
        if (j13 != 0) {
            e.a(this.f72282b0, str3);
        }
        if (j14 != 0) {
            e.a(this.f72283c0, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72402j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72402j0 = 64L;
        }
        b0();
    }
}
