package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15493F;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.ed */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22396ed extends AbstractC22378dd {

    /* JADX INFO: renamed from: c0 */
    public long f73959c0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73959c0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73959c0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73959c0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f73959c0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f73959c0 |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            mo28878o0((CollectionItemView) obj);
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f73959c0;
            this.f73959c0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73880b0;
        String strM19330j = null;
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
                z10 = C15493F.m19335o(artworkBGColor) != -1;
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
            strM19330j = z10 ? artworkBGColor : C15493F.m19330j(ViewDataBinding.m11677p(this.f73878Z, R.color.artwork_background_color));
        }
        if ((j10 & 193) != j11) {
            this.f73876X.setVisibility(i10);
        }
        if (j14 != j11) {
            this.f31023k.mo11711p().mo24262m(this.f73876X, collectionItemView);
            this.f31023k.mo11711p().mo18848d(this.f73876X, collectionItemView, false);
            this.f73878Z.setAspectRatio(f10);
            this.f73878Z.setBackgroundColor(strM19330j);
            C21972G0.m28632w(this.f73879a0, collectionItemView);
            C21972G0.m28629t(this.f73879a0, collectionItemView);
        }
        if ((j10 & 137) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73878Z, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
        if ((145 & j10) != j11) {
            C2177e.m3548a(this.f73879a0, title);
        }
        if ((j10 & 177) != j11) {
            C22193T1.m28764b(this.f73879a0, zIsExplicit, title);
        }
    }

    @Override // p829q8.AbstractC22378dd
    /* JADX INFO: renamed from: o0 */
    public final void mo28878o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f73880b0 = collectionItemView;
        synchronized (this) {
            this.f73959c0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73959c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73959c0 = 128L;
        }
        m11684b0();
    }
}
