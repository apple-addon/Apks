package p829q8;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.L2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22059L2 extends AbstractC22042K2 {

    /* JADX INFO: renamed from: l0 */
    public long f72119l0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            mo28666r0((Integer) obj);
            return true;
        }
        if (190 == i10) {
            setImageUrl((String) obj);
            return true;
        }
        if (154 == i10) {
            mo28664p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (68 == i10) {
            setCaption((String) obj);
            return true;
        }
        if (323 == i10) {
            mo28665q0((Integer) obj);
            return true;
        }
        if (28 == i10) {
            mo28663o0((EnumC12444i0) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (188 != i10) {
            return false;
        }
        this.f72033e0 = (Drawable) obj;
        synchronized (this) {
            this.f72119l0 |= 128;
        }
        notifyPropertyChanged(188);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e A[PHI: r2
      0x003e: PHI (r2v1 long) = (r2v0 long), (r2v26 long) binds: [B:7:0x0020, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        String str;
        float dimension;
        int i13;
        synchronized (this) {
            j10 = this.f72119l0;
            this.f72119l0 = 0L;
        }
        Integer num = this.f72037i0;
        String str2 = this.f72032d0;
        boolean z11 = this.f72039k0;
        String str3 = this.f72036h0;
        Integer num2 = this.f72034f0;
        EnumC12444i0 enumC12444i0 = this.f72038j0;
        String str4 = this.f72035g0;
        Drawable drawable = this.f72033e0;
        long j11 = j10 & 257;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z12 = ViewDataBinding.m11674e0(num) == 0;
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
            String string2 = this.f72026X.getResources().getString(com.apple.android.music.R.string.ax_section_subtitle_subheading, str3);
            if (j13 != r4) {
                j14 |= zIsEmpty ? 5120L : 2560L;
            }
            str = string2;
            i13 = zIsEmpty ? 8 : 0;
            dimension = zIsEmpty ? this.f72027Y.getResources().getDimension(com.apple.android.music.R.dimen.list_bottom_padding_small) : 0.0f;
            j10 = j14;
        } else {
            str = null;
            dimension = 0.0f;
            i13 = 0;
        }
        long j15 = j10 & 320;
        long j16 = j10;
        if (j15 != r4) {
            string = this.f72027Y.getResources().getString(com.apple.android.music.R.string.ax_section_title_heading, str4);
        }
        String str5 = string;
        long j17 = j16 & 384;
        if ((j16 & 264) != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72026X.setContentDescription(str);
            }
            C2177e.m3548a(this.f72026X, str3);
            this.f72026X.setVisibility(i13);
            C21972G0.m28603A(this.f72027Y, 0.0f, dimension);
        }
        if (j15 != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72027Y.setContentDescription(str5);
            }
            C2177e.m3548a(this.f72027Y, str4);
        }
        if (j17 != r4) {
            this.f72028Z.setImageDrawable(drawable);
        }
        if ((j16 & 260) != r4) {
            this.f72028Z.setSuppressClickState(z10);
            this.f72029a0.setVisibility(i11);
            this.f72030b0.setBackground(new ColorDrawable(i12));
        }
        if ((j16 & 306) != r4) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72028Z, str2, null, null, false, null, enumC12444i0, num2, 0, false);
        }
        if ((j16 & 257) != 0) {
            this.f72031c0.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22042K2
    /* JADX INFO: renamed from: o0 */
    public final void mo28663o0(EnumC12444i0 enumC12444i0) {
        this.f72038j0 = enumC12444i0;
        synchronized (this) {
            this.f72119l0 |= 32;
        }
        notifyPropertyChanged(28);
        m11684b0();
    }

    @Override // p829q8.AbstractC22042K2
    /* JADX INFO: renamed from: p0 */
    public final void mo28664p0(boolean z10) {
        this.f72039k0 = z10;
        synchronized (this) {
            this.f72119l0 |= 4;
        }
        notifyPropertyChanged(C13449BR.hasArtistLink);
        m11684b0();
    }

    @Override // p829q8.AbstractC22042K2
    /* JADX INFO: renamed from: q0 */
    public final void mo28665q0(Integer num) {
        this.f72034f0 = num;
        synchronized (this) {
            this.f72119l0 |= 16;
        }
        notifyPropertyChanged(323);
        m11684b0();
    }

    @Override // p829q8.AbstractC22042K2
    /* JADX INFO: renamed from: r0 */
    public final void mo28666r0(Integer num) {
        this.f72037i0 = num;
        synchronized (this) {
            this.f72119l0 |= 1;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22042K2
    public final void setCaption(String str) {
        this.f72036h0 = str;
        synchronized (this) {
            this.f72119l0 |= 8;
        }
        notifyPropertyChanged(68);
        m11684b0();
    }

    @Override // p829q8.AbstractC22042K2
    public final void setImageUrl(String str) {
        this.f72032d0 = str;
        synchronized (this) {
            this.f72119l0 |= 2;
        }
        notifyPropertyChanged(C13449BR.imageUrl);
        m11684b0();
    }

    @Override // p829q8.AbstractC22042K2
    public final void setTitle(String str) {
        this.f72035g0 = str;
        synchronized (this) {
            this.f72119l0 |= 64;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72119l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72119l0 = 256L;
        }
        m11684b0();
    }
}
