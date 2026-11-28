package p338q8;

import I2.e;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.SparseIntArray;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5818b2 extends AbstractC5801a2 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f71887l0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f71888k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71887l0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 6);
        sparseIntArray.put(R.id.top_guide, 7);
        sparseIntArray.put(R.id.bottom_guide, 8);
        sparseIntArray.put(R.id.start_guide, 9);
        sparseIntArray.put(R.id.end_guide, 10);
        sparseIntArray.put(R.id.bottom_barrier, 11);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (383 == i10) {
            this.f71807i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71888k0 |= 1;
            }
            notifyPropertyChanged(383);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f71805g0 = (String) obj;
            synchronized (this) {
                this.f71888k0 |= 2;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (189 == i10) {
            this.f71803e0 = (Integer) obj;
            synchronized (this) {
                this.f71888k0 |= 4;
            }
            notifyPropertyChanged(189);
            b0();
            return true;
        }
        if (428 == i10) {
            this.f71808j0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71888k0 |= 8;
            }
            notifyPropertyChanged(BR.symbolImageRes);
            b0();
            return true;
        }
        if (180 == i10) {
            this.f71802d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71888k0 |= 16;
            }
            notifyPropertyChanged(BR.horizontalMargin);
            b0();
            return true;
        }
        if (12 == i10) {
            this.f71806h0 = (String) obj;
            synchronized (this) {
                this.f71888k0 |= 32;
            }
            notifyPropertyChanged(12);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71804f0 = (String) obj;
            synchronized (this) {
                this.f71888k0 |= 64;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (8 == i10) {
            return true;
        }
        if (188 != i10) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 long) = (r2v0 long), (r2v13 long) binds: [B:7:0x0021, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        PorterDuff.Mode mode;
        boolean z10;
        int i11;
        synchronized (this) {
            j10 = this.f71888k0;
            this.f71888k0 = 0L;
        }
        boolean z11 = this.f71807i0;
        String str = this.f71805g0;
        Integer num = this.f71803e0;
        int i12 = this.f71808j0;
        float f10 = this.f71802d0;
        String str2 = this.f71806h0;
        String str3 = this.f71804f0;
        long j11 = j10 & 513;
        int iIntValue = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z11 ? 131072L : 65536L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 4;
            }
        }
        long j12 = j10 & 516;
        if (j12 != 0) {
            z10 = num == null;
            boolean z12 = num != null;
            if (j12 != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
            if ((j10 & 516) != 0) {
                j10 |= z12 ? 32768L : 16384L;
            }
            mode = z12 ? PorterDuff.Mode.SRC_IN : PorterDuff.Mode.SRC_ATOP;
        } else {
            mode = null;
            z10 = false;
        }
        long j13 = j10 & 520;
        if (j13 != 0) {
            boolean z13 = i12 > 0;
            if (j13 != 0) {
                j10 |= z13 ? 8192L : 4096L;
            }
            i11 = z13 ? 0 : 8;
        } else {
            i11 = 0;
        }
        long j14 = j10 & 528;
        long j15 = j10 & 544;
        long j16 = j10 & 576;
        long j17 = j10 & 516;
        if (j17 != r4 && !z10) {
            iIntValue = num.intValue();
        }
        if (j14 != r4) {
            I8.z(this.f71796X, f10);
            I8.y(this.f71796X, f10);
        }
        if ((j10 & 514) != r4) {
            e.a(this.f71797Y, str);
        }
        if ((j10 & 520) != r4) {
            ImageView imageView = this.f71798Z;
            DateFormat dateFormat = G0.f69971a;
            imageView.setImageResource(i12);
            this.f71798Z.setVisibility(i11);
        }
        if (j17 != r4) {
            if (ViewDataBinding.f30553L >= 21) {
                this.f71798Z.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
            this.f71798Z.setImageTintMode(mode);
        }
        if (j16 != r4) {
            e.a(this.f71799a0, str3);
        }
        if (j15 != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f71800b0.setContentDescription(str2);
            }
            e.a(this.f71800b0, str2);
        }
        if ((j10 & 513) != 0) {
            this.f71801c0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71888k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71888k0 = 512L;
        }
        b0();
    }
}
