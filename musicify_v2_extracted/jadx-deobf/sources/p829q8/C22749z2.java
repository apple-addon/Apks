package p829q8;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22749z2 extends AbstractC22732y2 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f75729l0;

    /* JADX INFO: renamed from: m0 */
    public long f75730m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22749z2(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(view, (ConstraintLayout) objArrM11671C[0], interfaceC8877f, (CustomImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[3]);
        this.f75730m0 = -1L;
        this.f75605X.setTag(null);
        this.f75606Y.setTag(null);
        this.f75607Z.setTag(null);
        this.f75608a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75729l0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View.OnClickListener onClickListener = this.f75618k0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            this.f75613f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f75730m0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (207 == i10) {
            this.f75617j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75730m0 |= 2;
            }
            notifyPropertyChanged(207);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f75609b0 = (String) obj;
            synchronized (this) {
                this.f75730m0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (141 == i10) {
            this.f75616i0 = (String) obj;
            synchronized (this) {
                this.f75730m0 |= 8;
            }
            notifyPropertyChanged(141);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f75611d0 = (Integer) obj;
            synchronized (this) {
                this.f75730m0 |= 16;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75610c0 = (String) obj;
            synchronized (this) {
                this.f75730m0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (312 == i10) {
            this.f75618k0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f75730m0 |= 64;
            }
            notifyPropertyChanged(C13449BR.onHeaderClickListener);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f75612e0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f75730m0 |= 128;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f75614g0 = (Integer) obj;
            synchronized (this) {
                this.f75730m0 |= 256;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f75615h0 = (SpannableString) obj;
        synchronized (this) {
            this.f75730m0 |= 512;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        boolean z10;
        int iM11674e0;
        String str;
        String str2;
        String str3;
        long j11;
        Resources resources;
        int i10;
        synchronized (this) {
            j10 = this.f75730m0;
            this.f75730m0 = 0L;
        }
        float f10 = this.f75613f0;
        boolean z11 = this.f75617j0;
        String str4 = this.f75609b0;
        String str5 = this.f75616i0;
        Integer num = this.f75611d0;
        String str6 = this.f75610c0;
        EnumC12444i0 enumC12444i0 = this.f75612e0;
        Integer num2 = this.f75614g0;
        SpannableString spannableString = this.f75615h0;
        long j12 = j10 & 1026;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 65536L : 32768L;
            }
            if (z11) {
                resources = this.f75607Z.getResources();
                i10 = R.dimen.listen_now_header_with_subtitle_margin_bottom;
            } else {
                resources = this.f75607Z.getResources();
                i10 = R.dimen.padding_14;
            }
            dimension = resources.getDimension(i10);
        } else {
            dimension = 0.0f;
        }
        int i11 = 0;
        if ((j10 & 1428) != 0) {
            long j13 = j10 & 1152;
            if (j13 != 0) {
                z10 = enumC12444i0 == EnumC12444i0.CIRCLE;
                if (j13 != 0) {
                    j10 |= z10 ? 4096L : 2048L;
                }
            } else {
                z10 = false;
            }
            iM11674e0 = ViewDataBinding.m11674e0(num2);
        } else {
            z10 = false;
            iM11674e0 = 0;
        }
        long j14 = j10 & 1032;
        if (j14 != r4) {
            long j15 = j10;
            String string = this.f75606Y.getResources().getString(R.string.ax_section_subtitle_subheading, str5);
            boolean zIsEmpty = TextUtils.isEmpty(str5);
            if (j14 != r4) {
                j11 = j15 | (zIsEmpty ? 16384L : 8192L);
            } else {
                j11 = j15;
            }
            i11 = zIsEmpty ? 8 : 0;
            str = string;
            j10 = j11;
        } else {
            str = null;
        }
        long j16 = 1056 & j10;
        long j17 = j10 & 1536;
        String string2 = j17 != r4 ? this.f75608a0.getResources().getString(R.string.ax_section_title_heading, spannableString) : null;
        if ((j10 & 1025) != r4) {
            this.f75605X.setAspectRatio(f10);
        }
        if ((j10 & 1152) != r4) {
            this.f75605X.setCircularImage(z10);
        }
        if (j16 != r4) {
            this.f75605X.setBackgroundColor(str6);
        }
        if ((j10 & 1428) != r4) {
            str2 = str5;
            int i12 = iM11674e0;
            str3 = str;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f75605X, str4, null, null, false, null, enumC12444i0, num, i12, false);
        } else {
            str2 = str5;
            str3 = str;
        }
        if ((j10 & 1032) != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f75606Y.setContentDescription(str3);
            }
            C2177e.m3548a(this.f75606Y, str2);
            this.f75606Y.setVisibility(i11);
        }
        if ((j10 & 1024) != r4) {
            this.f75607Z.setOnClickListener(this.f75729l0);
        }
        if ((j10 & 1026) != 0) {
            C21972G0.m28603A(this.f75607Z, 0.0f, dimension);
        }
        if (j17 != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f75608a0.setContentDescription(string2);
            }
            C2177e.m3548a(this.f75608a0, spannableString);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75730m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75730m0 = 1024L;
        }
        m11684b0();
    }
}
