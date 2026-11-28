package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W8 extends V8 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f71438f0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71439e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71438f0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 4);
        sparseIntArray.put(R.id.right_guideline, 5);
        sparseIntArray.put(R.id.text_barrier, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (423 == i10) {
            this.f71352c0 = (String) obj;
            synchronized (this) {
                this.f71439e0 |= 1;
            }
            notifyPropertyChanged(BR.subTitle);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71351b0 = (String) obj;
            synchronized (this) {
                this.f71439e0 |= 2;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (173 != i10) {
            return false;
        }
        this.f71353d0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f71439e0 |= 4;
        }
        notifyPropertyChanged(BR.hideSchedule);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f A[PHI: r2
      0x002f: PHI (r2v1 long) = (r2v0 long), (r2v14 long) binds: [B:7:0x0019, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        long j12;
        int i11;
        boolean z10;
        String string;
        synchronized (this) {
            j10 = this.f71439e0;
            this.f71439e0 = 0L;
        }
        String str = this.f71352c0;
        String str2 = this.f71351b0;
        boolean z11 = this.f71353d0;
        long j13 = j10 & 9;
        int i12 = 0;
        if (j13 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (j13 != 0) {
                j10 |= !zIsEmpty ? 512L : 256L;
            }
            if (zIsEmpty) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j14 = j10 & 10;
        Spanned spannedFromHtml = null;
        if (j14 != 0) {
            z10 = str2 == null;
            boolean zIsEmpty2 = TextUtils.isEmpty(str2);
            j11 = 0;
            j12 = 9;
            string = this.f71347X.getResources().getString(R.string.ax_multiply_full_schedule_label_template, str2);
            if (j14 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if ((j10 & 10) != 0) {
                j10 |= zIsEmpty2 ? 128L : 64L;
            }
            i11 = zIsEmpty2 ? 8 : 0;
        } else {
            j11 = 0;
            j12 = 9;
            i11 = 0;
            z10 = false;
            string = null;
        }
        long j15 = j10 & 12;
        if (j15 != j11) {
            if (j15 != j11) {
                j10 |= z11 ? 2048L : 1024L;
            }
            i12 = z11 ? 8 : 0;
        }
        long j16 = 10 & j10;
        if (j16 != j11) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml = Html.fromHtml(str2);
        }
        Spanned spanned = spannedFromHtml;
        if (j16 != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f71347X.setContentDescription(string);
            }
            e.a(this.f71350a0, spanned);
            this.f71350a0.setVisibility(i11);
        }
        if ((j10 & 12) != j11) {
            this.f71347X.setVisibility(i12);
        }
        if ((j10 & j12) != j11) {
            e.a(this.f71349Z, str);
            this.f71349Z.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71439e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71439e0 = 8L;
        }
        b0();
    }
}
