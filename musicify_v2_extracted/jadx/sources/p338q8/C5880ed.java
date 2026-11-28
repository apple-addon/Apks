package p338q8;

import I2.e;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.F;

/* JADX INFO: renamed from: q8.ed, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5880ed extends AbstractC5863dd {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72251c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72251c0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72251c0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72251c0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72251c0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72251c0 |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[PHI: r2
      0x0047: PHI (r2v3 long) = (r2v0 long), (r2v7 long) binds: [B:9:0x0024, B:21:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String title;
        String imageUrl;
        String artworkBGColor;
        int i10;
        boolean zIsExplicit;
        boolean z10;
        int contentType;
        synchronized (this) {
            j10 = this.f72251c0;
            this.f72251c0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72172b0;
        String strJ = null;
        float f10 = 0.0f;
        if ((249 & j10) != 0) {
            long j12 = j10 & 193;
            if (j12 == 0) {
                i10 = 0;
            } else {
                boolean z11 = (collectionItemView != null ? collectionItemView.getSubTitle() : null) == null;
                if (j12 != 0) {
                    j10 |= z11 ? 512L : 256L;
                }
                if (z11) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            }
            long j13 = j10 & 129;
            if (j13 != 0) {
                if (collectionItemView != null) {
                    contentType = collectionItemView.getContentType();
                    artworkBGColor = collectionItemView.getArtworkBGColor();
                } else {
                    artworkBGColor = null;
                    contentType = 0;
                }
                j11 = 0;
                f10 = (contentType == 2 || contentType == 3 || contentType == 4 || contentType == 6) ? 1.7777778f : 1.0f;
                z10 = F.o(artworkBGColor) != -1;
                if (j13 != 0) {
                    j10 |= z10 ? 2048L : 1024L;
                }
            } else {
                j11 = 0;
                artworkBGColor = null;
                z10 = false;
            }
            if ((j10 & 177) == j11 || collectionItemView == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            imageUrl = ((j10 & 137) == j11 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
        } else {
            j11 = 0;
            title = null;
            imageUrl = null;
            artworkBGColor = null;
            i10 = 0;
            zIsExplicit = false;
            z10 = false;
        }
        long j14 = 129 & j10;
        if (j14 != j11) {
            strJ = z10 ? artworkBGColor : F.j(ViewDataBinding.p(this.f72170Z, R.color.artwork_background_color));
        }
        if ((j10 & 193) != j11) {
            this.f72168X.setVisibility(i10);
        }
        if (j14 != j11) {
            this.f30570k.p().m(this.f72168X, collectionItemView);
            this.f30570k.p().d(this.f72168X, collectionItemView, false);
            this.f72170Z.setAspectRatio(f10);
            this.f72170Z.setBackgroundColor(strJ);
            G0.w(this.f72171a0, collectionItemView);
            G0.t(this.f72171a0, collectionItemView);
        }
        if ((j10 & 137) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72170Z, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
        if ((145 & j10) != j11) {
            e.a(this.f72171a0, title);
        }
        if ((j10 & 177) != j11) {
            T1.b(this.f72171a0, zIsExplicit, title);
        }
    }

    @Override // p338q8.AbstractC5863dd
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f72172b0 = collectionItemView;
        synchronized (this) {
            this.f72251c0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72251c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72251c0 = 128L;
        }
        b0();
    }
}
