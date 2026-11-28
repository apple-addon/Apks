package p338q8;

import I2.e;
import android.R;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L2 extends K2 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70411l0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            r0((Integer) obj);
            return true;
        }
        if (190 == i10) {
            setImageUrl((String) obj);
            return true;
        }
        if (154 == i10) {
            p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (68 == i10) {
            setCaption((String) obj);
            return true;
        }
        if (323 == i10) {
            q0((Integer) obj);
            return true;
        }
        if (28 == i10) {
            o0((EnumC3607i0) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (188 != i10) {
            return false;
        }
        this.f70325e0 = (Drawable) obj;
        synchronized (this) {
            this.f70411l0 |= 128;
        }
        notifyPropertyChanged(188);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e A[PHI: r2
      0x003e: PHI (r2v1 long) = (r2v0 long), (r2v26 long) binds: [B:7:0x0020, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        String str;
        float dimension;
        int i13;
        synchronized (this) {
            j10 = this.f70411l0;
            this.f70411l0 = 0L;
        }
        Integer num = this.f70329i0;
        String str2 = this.f70324d0;
        boolean z11 = this.f70331k0;
        String str3 = this.f70328h0;
        Integer num2 = this.f70326f0;
        EnumC3607i0 enumC3607i0 = this.f70330j0;
        String str4 = this.f70327g0;
        Drawable drawable = this.f70325e0;
        long j11 = j10 & 257;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z12 = ViewDataBinding.e0(num) == 0;
            if (j11 != 0) {
                j10 |= z12 ? 262144L : 131072L;
            }
            if (z12) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j12 = j10 & 260;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 81920L : 40960L;
            }
            z10 = !z11;
            int i14 = z11 ? 0 : 8;
            i12 = z11 ? R.attr.selectableItemBackground : R.color.transparent;
            i11 = i14;
        } else {
            i11 = 0;
            i12 = 0;
            z10 = false;
        }
        long j13 = j10 & 264;
        String string = null;
        if (j13 != r4) {
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            long j14 = j10;
            String string2 = this.f70318X.getResources().getString(com.apple.android.music.R.string.ax_section_subtitle_subheading, str3);
            if (j13 != r4) {
                j14 |= zIsEmpty ? 5120L : 2560L;
            }
            str = string2;
            i13 = zIsEmpty ? 8 : 0;
            dimension = zIsEmpty ? this.f70319Y.getResources().getDimension(com.apple.android.music.R.dimen.list_bottom_padding_small) : 0.0f;
            j10 = j14;
        } else {
            str = null;
            dimension = 0.0f;
            i13 = 0;
        }
        long j15 = j10 & 320;
        long j16 = j10;
        if (j15 != r4) {
            string = this.f70319Y.getResources().getString(com.apple.android.music.R.string.ax_section_title_heading, str4);
        }
        String str5 = string;
        long j17 = j16 & 384;
        if ((j16 & 264) != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f70318X.setContentDescription(str);
            }
            e.a(this.f70318X, str3);
            this.f70318X.setVisibility(i13);
            G0.A(this.f70319Y, 0.0f, dimension);
        }
        if (j15 != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f70319Y.setContentDescription(str5);
            }
            e.a(this.f70319Y, str4);
        }
        if (j17 != r4) {
            this.f70320Z.setImageDrawable(drawable);
        }
        if ((j16 & 260) != r4) {
            this.f70320Z.setSuppressClickState(z10);
            this.f70321a0.setVisibility(i11);
            this.f70322b0.setBackground(new ColorDrawable(i12));
        }
        if ((j16 & 306) != r4) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70320Z, str2, null, null, false, null, enumC3607i0, num2, 0, false);
        }
        if ((j16 & 257) != 0) {
            this.f70323c0.setVisibility(i10);
        }
    }

    @Override // p338q8.K2
    public final void o0(EnumC3607i0 enumC3607i0) {
        this.f70330j0 = enumC3607i0;
        synchronized (this) {
            this.f70411l0 |= 32;
        }
        notifyPropertyChanged(28);
        b0();
    }

    @Override // p338q8.K2
    public final void p0(boolean z10) {
        this.f70331k0 = z10;
        synchronized (this) {
            this.f70411l0 |= 4;
        }
        notifyPropertyChanged(BR.hasArtistLink);
        b0();
    }

    @Override // p338q8.K2
    public final void q0(Integer num) {
        this.f70326f0 = num;
        synchronized (this) {
            this.f70411l0 |= 16;
        }
        notifyPropertyChanged(323);
        b0();
    }

    @Override // p338q8.K2
    public final void r0(Integer num) {
        this.f70329i0 = num;
        synchronized (this) {
            this.f70411l0 |= 1;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.K2
    public final void setCaption(String str) {
        this.f70328h0 = str;
        synchronized (this) {
            this.f70411l0 |= 8;
        }
        notifyPropertyChanged(68);
        b0();
    }

    @Override // p338q8.K2
    public final void setImageUrl(String str) {
        this.f70324d0 = str;
        synchronized (this) {
            this.f70411l0 |= 2;
        }
        notifyPropertyChanged(BR.imageUrl);
        b0();
    }

    @Override // p338q8.K2
    public final void setTitle(String str) {
        this.f70327g0 = str;
        synchronized (this) {
            this.f70411l0 |= 64;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70411l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70411l0 = 256L;
        }
        b0();
    }
}
