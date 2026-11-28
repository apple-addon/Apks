package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Va extends Ua {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71378b0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71378b0 |= 1;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f71378b0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f71255Z = (R0) obj;
            return true;
        }
        if (174 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        o0((CollectionItemView) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0047 A[PHI: r2
      0x0047: PHI (r2v4 long) = (r2v0 long), (r2v8 long) binds: [B:13:0x002b, B:22:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        String description;
        synchronized (this) {
            j10 = this.f71378b0;
            this.f71378b0 = 0L;
        }
        boolean z10 = this.f71256a0;
        CollectionItemView collectionItemView = this.f71254Y;
        boolean z11 = false;
        boolean z12 = (j10 & 66) != 0 ? !z10 : false;
        Spanned spannedFromHtml = null;
        if ((j10 & 97) != 0) {
            long j11 = j10 & 65;
            if (j11 == 0) {
                i10 = 0;
            } else {
                boolean zIsCompact = collectionItemView != null ? collectionItemView.isCompact() : false;
                if (j11 != 0) {
                    j10 |= zIsCompact ? 1024L : 512L;
                }
                if (zIsCompact) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            }
            description = collectionItemView != null ? collectionItemView.getDescription() : null;
            boolean z13 = description == null;
            if ((j10 & 97) != 0) {
                j10 |= z13 ? 256L : 128L;
            }
            z11 = z13;
        } else {
            i10 = 0;
            description = null;
        }
        long j12 = 97 & j10;
        if (j12 != 0) {
            if (z11) {
                description = "";
            }
            spannedFromHtml = Html.fromHtml(description);
        }
        Spanned spanned = spannedFromHtml;
        if (j12 != 0) {
            e.a(this.f71253X, spanned);
        }
        if ((j10 & 65) != 0) {
            this.f71253X.setVisibility(i10);
        }
        if ((j10 & 66) != 0) {
            this.f71253X.setEllipsizeEnabled(z12);
        }
    }

    @Override // p338q8.Ua
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71254Y = collectionItemView;
        synchronized (this) {
            this.f71378b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.Ua
    public final void p0(R0 r10) {
        this.f71255Z = r10;
    }

    @Override // p338q8.Ua
    public final void q0(boolean z10) {
        this.f71256a0 = z10;
        synchronized (this) {
            this.f71378b0 |= 2;
        }
        notifyPropertyChanged(BR.hideEllipse);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71378b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71378b0 = 64L;
        }
        b0();
    }
}
