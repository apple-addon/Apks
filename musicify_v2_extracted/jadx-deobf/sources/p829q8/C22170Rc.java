package p829q8;

import com.apple.android.music.model.BaseShow;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Rc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22170Rc extends AbstractC22154Qc {

    /* JADX INFO: renamed from: d0 */
    public long f72734d0;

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
            this.f72734d0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        mo28716o0((BaseShow) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String ratingName;
        String genreYearDescription;
        int i10;
        int i11;
        boolean zHasHD;
        boolean zHasCC;
        synchronized (this) {
            j10 = this.f72734d0;
            this.f72734d0 = 0L;
        }
        BaseShow baseShow = this.f72655c0;
        long j11 = j10 & 3;
        String durationInMins = null;
        int i12 = 0;
        if (j11 != 0) {
            if (baseShow != null) {
                durationInMins = baseShow.getDurationInMins();
                zHasHD = baseShow.hasHD();
                zHasCC = baseShow.hasCC();
                genreYearDescription = baseShow.getGenreYearDescription();
                ratingName = baseShow.getRatingName();
            } else {
                ratingName = null;
                genreYearDescription = null;
                zHasHD = false;
                zHasCC = false;
            }
            if (j11 != 0) {
                j10 |= zHasHD ? 8L : 4L;
            }
            if ((j10 & 3) != 0) {
                j10 |= zHasCC ? 128L : 64L;
            }
            boolean z10 = durationInMins != null;
            i11 = zHasHD ? 0 : 8;
            int i13 = zHasCC ? 0 : 8;
            if ((j10 & 3) != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            i10 = z10 ? 0 : 8;
            i12 = i13;
        } else {
            ratingName = null;
            genreYearDescription = null;
            i10 = 0;
            i11 = 0;
        }
        if ((j10 & 3) != 0) {
            this.f72650X.setVisibility(i12);
            this.f72651Y.setVisibility(i11);
            C2177e.m3548a(this.f72652Z, durationInMins);
            this.f72652Z.setVisibility(i10);
            C2177e.m3548a(this.f72653a0, genreYearDescription);
            C2177e.m3548a(this.f72654b0, ratingName);
        }
    }

    @Override // p829q8.AbstractC22154Qc
    /* JADX INFO: renamed from: o0 */
    public final void mo28716o0(BaseShow baseShow) {
        m11695n0(0, baseShow);
        this.f72655c0 = baseShow;
        synchronized (this) {
            this.f72734d0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72734d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72734d0 = 2L;
        }
        m11684b0();
    }
}
