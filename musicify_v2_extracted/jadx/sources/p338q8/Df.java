package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Df extends Cf {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f69821i0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69822h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69821i0 = sparseIntArray;
        sparseIntArray.put(R.id.legibility_gradient, 5);
        sparseIntArray.put(R.id.space, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f69742d0 = (String) obj;
            synchronized (this) {
                this.f69822h0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f69744f0 = (String) obj;
            synchronized (this) {
                this.f69822h0 |= 2;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (100 == i10) {
            this.f69745g0 = (String) obj;
            synchronized (this) {
                this.f69822h0 |= 4;
            }
            notifyPropertyChanged(100);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f69743e0 = (String) obj;
        synchronized (this) {
            this.f69822h0 |= 8;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f69822h0;
            this.f69822h0 = 0L;
        }
        String str = this.f69742d0;
        String str2 = this.f69744f0;
        String str3 = this.f69745g0;
        String str4 = this.f69743e0;
        long j11 = j10 & 18;
        boolean z11 = false;
        if (j11 != 0) {
            z10 = str2 == null;
            if (j11 != 0) {
                j10 |= z10 ? 320L : 160L;
            }
            i10 = z10 ? 8 : 0;
        } else {
            i10 = 0;
            z10 = false;
        }
        long j12 = j10 & 20;
        if (j12 != 0) {
            boolean z12 = str3 == null;
            if (j12 != 0) {
                j10 |= z12 ? 1024L : 512L;
            }
            z11 = z12;
        }
        long j13 = j10 & 24;
        long j14 = 18 & j10;
        Spanned spannedFromHtml2 = null;
        if (j14 != 0) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml = Html.fromHtml(str2);
        } else {
            spannedFromHtml = null;
        }
        long j15 = j10 & 20;
        if (j15 != 0) {
            if (z11) {
                str3 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str3);
        }
        if (j15 != 0) {
            e.a(this.f69736X, spannedFromHtml2);
        }
        if (j14 != 0) {
            e.a(this.f69738Z, spannedFromHtml);
            this.f69738Z.setVisibility(i10);
        }
        if (j13 != 0) {
            e.a(this.f69740b0, str4);
        }
        if ((j10 & 17) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f69741c0, str, null, null, false, a.SPECIFIC_RECTANGLE, null, null, 0, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69822h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69822h0 = 16L;
        }
        b0();
    }
}
