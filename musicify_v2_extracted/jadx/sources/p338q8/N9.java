package p338q8;

import I2.e;
import android.text.SpannableString;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N9 extends M9 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f70657k0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70658j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70657k0 = sparseIntArray;
        sparseIntArray.put(R.id.image_view_shadow_container, 6);
        sparseIntArray.put(R.id.link_expiry_loader, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70658j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (393 == i10) {
            this.f70561i0 = (Boolean) obj;
            synchronized (this) {
                this.f70658j0 |= 2;
            }
            notifyPropertyChanged(BR.showShareButtons);
            b0();
            return true;
        }
        if (80 == i10) {
            this.f70558f0 = (String) obj;
            synchronized (this) {
                this.f70658j0 |= 4;
            }
            notifyPropertyChanged(80);
            b0();
            return true;
        }
        if (208 == i10) {
            this.f70560h0 = (Boolean) obj;
            synchronized (this) {
                this.f70658j0 |= 8;
            }
            notifyPropertyChanged(BR.isButtonEnabled);
            b0();
            return true;
        }
        if (135 == i10) {
            this.f70559g0 = (SpannableString) obj;
            synchronized (this) {
                this.f70658j0 |= 16;
            }
            notifyPropertyChanged(135);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70557e0 = (Integer) obj;
            synchronized (this) {
                this.f70658j0 |= 32;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70556d0 = (String) obj;
            synchronized (this) {
                this.f70658j0 |= 64;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h3 = (H) obj;
        m0(0, h3);
        this.f70555c0 = h3;
        synchronized (this) {
            this.f70658j0 |= 1;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037 A[PHI: r2
      0x0037: PHI (r2v1 long) = (r2v0 long), (r2v14 long) binds: [B:7:0x0021, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        int iE0;
        boolean z11;
        String[] value;
        int i11;
        long j11;
        boolean z12;
        SpannableString spannableString;
        String str;
        synchronized (this) {
            j10 = this.f70658j0;
            this.f70658j0 = 0L;
        }
        Boolean bool = this.f70561i0;
        String str2 = this.f70558f0;
        Boolean bool2 = this.f70560h0;
        SpannableString spannableString2 = this.f70559g0;
        Integer num = this.f70557e0;
        String str3 = this.f70556d0;
        H<String[]> h3 = this.f70555c0;
        long j12 = j10 & 130;
        if (j12 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j12 != 0) {
                j10 |= zF0 ? 8192L : 4096L;
            }
            if (zF0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        long j13 = j10 & 165;
        if (j13 != 0) {
            iE0 = ViewDataBinding.e0(num);
            value = h3 != null ? h3.getValue() : null;
            int length = value != null ? value.length : 0;
            z11 = length > 1;
            z10 = length == 1;
            if (j13 != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            if ((j10 & 165) != 0) {
                j10 = z10 ? j10 | 32768 : j10 | 16384;
            }
        } else {
            z10 = false;
            iE0 = 0;
            z11 = false;
            value = null;
        }
        boolean zF1 = (j10 & 136) != 0 ? ViewDataBinding.f0(bool2) : false;
        long j14 = j10 & 144;
        if (j14 != 0) {
            boolean z13 = spannableString2 == null;
            if (j14 != 0) {
                j10 |= z13 ? 2048L : 1024L;
            }
            i11 = z13 ? 8 : 0;
        } else {
            i11 = 0;
        }
        long j15 = 192 & j10;
        long j16 = j10 & 165;
        String[] strArr = (j16 == 0 || !z11) ? null : value;
        String str4 = (j16 == 0 || !z10) ? null : ((j10 & 32768) == 0 || value == null) ? null : (String) ViewDataBinding.r(value);
        if (j16 != 0) {
            int i12 = iE0;
            String str5 = str4;
            spannableString = spannableString2;
            long j17 = j10;
            str = str3;
            z12 = zF1;
            j11 = j17;
            G0.n((InterfaceC6171w0) this.f30570k, this.f70550X, str5, strArr, str2, false, a.BOUNDED_BOX, EnumC3607i0.SQUARE, null, i12, false);
        } else {
            j11 = j10;
            z12 = zF1;
            spannableString = spannableString2;
            str = str3;
        }
        if ((j11 & 136) != 0) {
            this.f70551Y.setEnabled(z12);
            this.f70552Z.setEnabled(z12);
        }
        if ((j11 & 130) != 0) {
            this.f70551Y.setVisibility(i10);
            this.f70552Z.setVisibility(i10);
        }
        if ((j11 & 144) != 0) {
            e.a(this.f70553a0, spannableString);
            this.f70553a0.setVisibility(i11);
        }
        if (j15 != 0) {
            e.a(this.f70554b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70658j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70658j0 = 128L;
        }
        b0();
    }
}
