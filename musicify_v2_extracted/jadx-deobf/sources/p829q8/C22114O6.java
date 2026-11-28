package p829q8;

import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.O6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22114O6 extends AbstractC22097N6 {

    /* JADX INFO: renamed from: f0 */
    public long f72436f0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (207 == i10) {
            this.f72356e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72436f0 |= 1;
            }
            notifyPropertyChanged(207);
            m11684b0();
            return true;
        }
        if (251 == i10) {
            this.f72354c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72436f0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isSeeAllVisible);
            m11684b0();
            return true;
        }
        if (217 == i10) {
            this.f72355d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72436f0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isDividerVisible);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72353b0 = (String) obj;
        synchronized (this) {
            this.f72436f0 |= 8;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0076 A[PHI: r2
      0x0076: PHI (r2v2 long) = (r2v1 long), (r2v14 long) binds: [B:22:0x0063, B:28:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x0091 A[PHI: r2
      0x0091: PHI (r2v4 long) = (r2v3 long), (r2v12 long) binds: [B:33:0x007e, B:39:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        float dimension2;
        int i10;
        int i11;
        long j11;
        int i12;
        String string;
        synchronized (this) {
            j10 = this.f72436f0;
            this.f72436f0 = 0L;
        }
        boolean z10 = this.f72356e0;
        boolean z11 = this.f72354c0;
        boolean z12 = this.f72355d0;
        String str = this.f72353b0;
        long j12 = j10 & 17;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z10 ? 69632L : 34816L;
            }
            Resources resources = this.f72350Y.getResources();
            dimension2 = z10 ? resources.getDimension(R.dimen.listen_now_header_with_subtitle_margin_bottom) : resources.getDimension(R.dimen.listen_now_header_title_margin_bottom);
            dimension = z10 ? this.f72352a0.getResources().getDimension(R.dimen.listen_now_header_with_subtitle_margin_bottom) : this.f72352a0.getResources().getDimension(R.dimen.listen_now_header_title_margin_bottom);
        } else {
            dimension = 0.0f;
            dimension2 = 0.0f;
        }
        long j13 = j10 & 18;
        boolean z13 = false;
        if (j13 == 0) {
            i10 = 0;
        } else {
            if (j13 != 0) {
                j10 |= z11 ? 64L : 32L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j14 = j10 & 20;
        if (j14 == 0) {
            i11 = 0;
        } else {
            if (j14 != 0) {
                j10 |= z12 ? 16384L : 8192L;
            }
            if (z12) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        long j15 = j10 & 24;
        Spanned spannedFromHtml = null;
        if (j15 != 0) {
            boolean z14 = str == null;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            j11 = 0;
            string = this.f72350Y.getResources().getString(R.string.ax_section_title_heading, str);
            if (j15 != 0) {
                j10 |= z14 ? 1024L : 512L;
            }
            if ((j10 & 24) != 0) {
                j10 |= zIsEmpty ? 256L : 128L;
            }
            i12 = zIsEmpty ? 8 : 0;
            z13 = z14;
        } else {
            j11 = 0;
            i12 = 0;
            string = null;
        }
        long j16 = j10 & 24;
        if (j16 != j11) {
            if (z13) {
                str = "";
            }
            spannedFromHtml = Html.fromHtml(str);
        }
        Spanned spanned = spannedFromHtml;
        if ((j10 & 20) != j11) {
            this.f72349X.setVisibility(i11);
        }
        if (j16 != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72350Y.setContentDescription(string);
            }
            C2177e.m3548a(this.f72350Y, spanned);
            this.f72351Z.setVisibility(i12);
        }
        if ((j10 & 17) != j11) {
            C21972G0.m28603A(this.f72350Y, 0.0f, dimension2);
            C21972G0.m28604B(this.f72352a0, 0.0f, dimension);
        }
        if ((j10 & 18) != j11) {
            this.f72352a0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72436f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72436f0 = 16L;
        }
        m11684b0();
    }
}
