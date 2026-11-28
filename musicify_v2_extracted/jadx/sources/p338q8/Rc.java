package p338q8;

import I2.e;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Rc extends Qc {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71026d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71026d0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        o0((BaseShow) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String ratingName;
        String genreYearDescription;
        int i10;
        int i11;
        boolean zHasHD;
        boolean zHasCC;
        synchronized (this) {
            j10 = this.f71026d0;
            this.f71026d0 = 0L;
        }
        BaseShow baseShow = this.f70947c0;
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
            this.f70942X.setVisibility(i12);
            this.f70943Y.setVisibility(i11);
            e.a(this.f70944Z, durationInMins);
            this.f70944Z.setVisibility(i10);
            e.a(this.f70945a0, genreYearDescription);
            e.a(this.f70946b0, ratingName);
        }
    }

    @Override // p338q8.Qc
    public final void o0(BaseShow baseShow) {
        n0(0, baseShow);
        this.f70947c0 = baseShow;
        synchronized (this) {
            this.f71026d0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71026d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71026d0 = 2L;
        }
        b0();
    }
}
