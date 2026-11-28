package p829q8;

import android.text.Html;
import android.text.Spanned;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Va */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22236Va extends AbstractC22219Ua {

    /* JADX INFO: renamed from: b0 */
    public long f73086b0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73086b0 |= 1;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f73086b0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (170 == i10) {
            mo28793q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f72963Z = (InterfaceC11571R0) obj;
            return true;
        }
        if (174 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        mo28791o0((CollectionItemView) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0047 A[PHI: r2
      0x0047: PHI (r2v4 long) = (r2v0 long), (r2v8 long) binds: [B:13:0x002b, B:22:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        String description;
        synchronized (this) {
            j10 = this.f73086b0;
            this.f73086b0 = 0L;
        }
        boolean z10 = this.f72964a0;
        CollectionItemView collectionItemView = this.f72962Y;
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
            C2177e.m3548a(this.f72961X, spanned);
        }
        if ((j10 & 65) != 0) {
            this.f72961X.setVisibility(i10);
        }
        if ((j10 & 66) != 0) {
            this.f72961X.setEllipsizeEnabled(z12);
        }
    }

    @Override // p829q8.AbstractC22219Ua
    /* JADX INFO: renamed from: o0 */
    public final void mo28791o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72962Y = collectionItemView;
        synchronized (this) {
            this.f73086b0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22219Ua
    /* JADX INFO: renamed from: p0 */
    public final void mo28792p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72963Z = interfaceC11571R0;
    }

    @Override // p829q8.AbstractC22219Ua
    /* JADX INFO: renamed from: q0 */
    public final void mo28793q0(boolean z10) {
        this.f72964a0 = z10;
        synchronized (this) {
            this.f73086b0 |= 2;
        }
        notifyPropertyChanged(C13449BR.hideEllipse);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73086b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73086b0 = 64L;
        }
        m11684b0();
    }
}
