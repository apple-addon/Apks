package p338q8;

import I2.e;
import K.C1570y0;
import U8.b;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: q8.va, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6164va extends AbstractC6147ua implements b.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f73703j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f73704k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6164va(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (LinearLayout) objArrC[0], (CustomTextView) objArrC[2], (CustomTextView) objArrC[1]);
        this.f73704k0 = -1L;
        this.f73638X.setTag(null);
        this.f73639Y.setTag(null);
        this.f73640Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73703j0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener = this.f73649i0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (207 == i10) {
            this.f73643c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73704k0 |= 1;
            }
            notifyPropertyChanged(207);
            b0();
            return true;
        }
        if (181 == i10) {
            this.f73644d0 = (Float) obj;
            synchronized (this) {
                this.f73704k0 |= 2;
            }
            notifyPropertyChanged(BR.horizontalMarginOverride);
            b0();
            return true;
        }
        if (38 == i10) {
            this.f73648h0 = (Integer) obj;
            synchronized (this) {
                this.f73704k0 |= 4;
            }
            notifyPropertyChanged(38);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f73642b0 = (String) obj;
            synchronized (this) {
                this.f73704k0 |= 8;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (446 == i10) {
            this.f73645e0 = (Float) obj;
            synchronized (this) {
                this.f73704k0 |= 16;
            }
            notifyPropertyChanged(BR.topPadding);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73647g0 = (Integer) obj;
            synchronized (this) {
                this.f73704k0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (312 == i10) {
            this.f73649i0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f73704k0 |= 64;
            }
            notifyPropertyChanged(BR.onHeaderClickListener);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f73641a0 = (SpannableString) obj;
            synchronized (this) {
                this.f73704k0 |= 128;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f73646f0 = (Boolean) obj;
        synchronized (this) {
            this.f73704k0 |= 256;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x015b A[PHI: r2
      0x015b: PHI (r2v6 long) = (r2v5 long), (r2v39 long) binds: [B:76:0x0141, B:85:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        float dimension;
        boolean z11;
        boolean z12;
        String str;
        int i10;
        String string;
        boolean z13;
        int i11;
        int color;
        synchronized (this) {
            j10 = this.f73704k0;
            this.f73704k0 = 0L;
        }
        boolean z14 = this.f73643c0;
        Float f10 = this.f73644d0;
        Integer num = this.f73648h0;
        String str2 = this.f73642b0;
        Float f11 = this.f73645e0;
        Integer num2 = this.f73647g0;
        View.OnClickListener onClickListener = this.f73649i0;
        SpannableString spannableString = this.f73641a0;
        Boolean bool = this.f73646f0;
        long j11 = j10 & 513;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z14 ? 32768L : 16384L;
            }
            if (z14) {
                z10 = true;
                dimension = this.f73638X.getResources().getDimension(R.dimen.listen_now_header_with_subtitle_margin_bottom);
            } else {
                z10 = true;
                dimension = this.f73638X.getResources().getDimension(R.dimen.padding_14);
            }
        } else {
            z10 = true;
            dimension = 0.0f;
        }
        long j12 = j10 & 514;
        if (j12 != 0) {
            z11 = f10 == null ? z10 : false;
            if (j12 != 0) {
                j10 |= z11 ? 524288L : 262144L;
            }
        } else {
            z11 = false;
        }
        long j13 = j10 & 516;
        if (j13 != 0) {
            z12 = num == null ? z10 : false;
            if (j13 != 0) {
                j10 |= z12 ? 8192L : 4096L;
            }
        } else {
            z12 = false;
        }
        long j14 = j10 & 520;
        Boolean bool2 = null;
        if (j14 != 0) {
            long j15 = j10;
            String string2 = this.f73639Y.getResources().getString(R.string.ax_section_subtitle_subheading, str2);
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            long j16 = j14 != 0 ? j15 | (zIsEmpty ? 2048L : 1024L) : j15;
            str = string2;
            i10 = zIsEmpty ? 8 : 0;
            j10 = j16;
        } else {
            str = null;
            i10 = 0;
        }
        float fC0 = (j10 & 528) != 0 ? ViewDataBinding.c0(f11) : 0.0f;
        if ((j10 & 928) != 0) {
            long j17 = j10 & 800;
            if (j17 != 0) {
                z13 = num2 != null ? z10 : false;
                if (j17 != 0) {
                    j10 |= z13 ? 2097152L : 1048576L;
                }
            } else {
                z13 = false;
            }
            if ((j10 & 640) != 0) {
                string = this.f73640Z.getResources().getString(R.string.ax_section_title_heading, spannableString);
                j10 = j10;
            } else {
                string = null;
            }
        } else {
            string = null;
            z13 = false;
        }
        long j18 = j10 & 576;
        if (j18 == 0) {
            i11 = 0;
        } else {
            boolean z15 = onClickListener == null ? z10 : false;
            if (j18 != 0) {
                j10 |= z15 ? 131072L : 65536L;
            }
            if (z15) {
                i11 = 2;
            } else {
                i11 = 0;
            }
        }
        long j19 = j10 & 516;
        int iP = j19 != 0 ? z12 ? ViewDataBinding.p(this.f73638X, android.R.color.transparent) : num.intValue() : 0;
        long j20 = j10 & 514;
        float dimension2 = j20 != 0 ? z11 ? this.f73638X.getResources().getDimension(R.dimen.endMargin) : f10.floatValue() : 0.0f;
        long j21 = j10 & 800;
        if (j21 != 0 && z13) {
            bool2 = bool;
        }
        Boolean bool3 = bool2;
        if (j19 != 0) {
            this.f73638X.setBackground(new ColorDrawable(iP));
        }
        if ((j10 & 576) != 0 && ViewDataBinding.f30553L >= 16) {
            this.f73638X.setImportantForAccessibility(i11);
        }
        if ((j10 & 528) != 0) {
            I2.f.f(this.f73638X, fC0);
        }
        if (j20 != 0) {
            I2.f.e(this.f73638X, dimension2);
            I2.f.d(this.f73638X, dimension2);
        }
        if ((j10 & 513) != 0) {
            I2.f.c(this.f73638X, dimension);
        }
        if ((j10 & 512) != 0) {
            this.f73638X.setOnClickListener(this.f73703j0);
        }
        if ((j10 & 520) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f73639Y.setContentDescription(str);
            }
            e.a(this.f73639Y, str2);
            this.f73639Y.setVisibility(i10);
        }
        if (j21 != 0) {
            T1.k(this.f73639Y, bool3, num2);
            T1.j(this.f73640Z, bool3);
        }
        if ((j10 & 640) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f73640Z.setContentDescription(string);
        }
        if ((j10 & 928) != 0) {
            CustomTextView view = this.f73640Z;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            if (spannableString == null) {
                return;
            }
            view.setText(spannableString);
            ImageSpan[] imageSpanArr = (ImageSpan[]) spannableString.getSpans(0, spannableString.length(), ImageSpan.class);
            l.d(imageSpanArr);
            if (imageSpanArr.length == 0) {
                return;
            }
            if (num2 == null || bool == null) {
                color = view.getContext().getColor(R.color.label_color);
            } else {
                Context context = view.getContext();
                l.f(context, "getContext(...)");
                color = T1.e(context, bool, R.color.secondary_label_color, num2, new C1570y0(7), 16);
            }
            for (ImageSpan imageSpan : imageSpanArr) {
                imageSpan.getDrawable().setTint(color);
            }
            view.invalidate();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73704k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73704k0 = 512L;
        }
        b0();
    }
}
