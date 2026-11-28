package p338q8;

import I2.e;
import U8.b;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6224z2 extends AbstractC6207y2 implements b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f74021l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f74022m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6224z2(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(view, (ConstraintLayout) objArrC[0], fVar, (CustomImageView) objArrC[1], (CustomTextView) objArrC[2], (CustomTextView) objArrC[3]);
        this.f74022m0 = -1L;
        this.f73897X.setTag(null);
        this.f73898Y.setTag(null);
        this.f73899Z.setTag(null);
        this.f73900a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74021l0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener = this.f73910k0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f73905f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74022m0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (207 == i10) {
            this.f73909j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74022m0 |= 2;
            }
            notifyPropertyChanged(207);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f73901b0 = (String) obj;
            synchronized (this) {
                this.f74022m0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (141 == i10) {
            this.f73908i0 = (String) obj;
            synchronized (this) {
                this.f74022m0 |= 8;
            }
            notifyPropertyChanged(141);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f73903d0 = (Integer) obj;
            synchronized (this) {
                this.f74022m0 |= 16;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73902c0 = (String) obj;
            synchronized (this) {
                this.f74022m0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (312 == i10) {
            this.f73910k0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f74022m0 |= 64;
            }
            notifyPropertyChanged(BR.onHeaderClickListener);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f73904e0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f74022m0 |= 128;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f73906g0 = (Integer) obj;
            synchronized (this) {
                this.f74022m0 |= 256;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73907h0 = (SpannableString) obj;
        synchronized (this) {
            this.f74022m0 |= 512;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        boolean z10;
        int iE0;
        String str;
        String str2;
        String str3;
        long j11;
        Resources resources;
        int i10;
        synchronized (this) {
            j10 = this.f74022m0;
            this.f74022m0 = 0L;
        }
        float f10 = this.f73905f0;
        boolean z11 = this.f73909j0;
        String str4 = this.f73901b0;
        String str5 = this.f73908i0;
        Integer num = this.f73903d0;
        String str6 = this.f73902c0;
        EnumC3607i0 enumC3607i0 = this.f73904e0;
        Integer num2 = this.f73906g0;
        SpannableString spannableString = this.f73907h0;
        long j12 = j10 & 1026;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 65536L : 32768L;
            }
            if (z11) {
                resources = this.f73899Z.getResources();
                i10 = R.dimen.listen_now_header_with_subtitle_margin_bottom;
            } else {
                resources = this.f73899Z.getResources();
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
                z10 = enumC3607i0 == EnumC3607i0.CIRCLE;
                if (j13 != 0) {
                    j10 |= z10 ? 4096L : 2048L;
                }
            } else {
                z10 = false;
            }
            iE0 = ViewDataBinding.e0(num2);
        } else {
            z10 = false;
            iE0 = 0;
        }
        long j14 = j10 & 1032;
        if (j14 != r4) {
            long j15 = j10;
            String string = this.f73898Y.getResources().getString(R.string.ax_section_subtitle_subheading, str5);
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
        String string2 = j17 != r4 ? this.f73900a0.getResources().getString(R.string.ax_section_title_heading, spannableString) : null;
        if ((j10 & 1025) != r4) {
            this.f73897X.setAspectRatio(f10);
        }
        if ((j10 & 1152) != r4) {
            this.f73897X.setCircularImage(z10);
        }
        if (j16 != r4) {
            this.f73897X.setBackgroundColor(str6);
        }
        if ((j10 & 1428) != r4) {
            str2 = str5;
            int i12 = iE0;
            str3 = str;
            G0.n((InterfaceC6171w0) this.f30570k, this.f73897X, str4, null, null, false, null, enumC3607i0, num, i12, false);
        } else {
            str2 = str5;
            str3 = str;
        }
        if ((j10 & 1032) != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f73898Y.setContentDescription(str3);
            }
            e.a(this.f73898Y, str2);
            this.f73898Y.setVisibility(i11);
        }
        if ((j10 & 1024) != r4) {
            this.f73899Z.setOnClickListener(this.f74021l0);
        }
        if ((j10 & 1026) != 0) {
            G0.A(this.f73899Z, 0.0f, dimension);
        }
        if (j17 != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f73900a0.setContentDescription(string2);
            }
            e.a(this.f73900a0, spannableString);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f74022m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74022m0 = 1024L;
        }
        b0();
    }
}
