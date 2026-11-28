package p829q8;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p173I2.C2177e;
import p173I2.C2178f;
import p212K.C3065y0;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.va */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22689va extends AbstractC22672ua implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f75411j0;

    /* JADX INFO: renamed from: k0 */
    public long f75412k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22689va(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[1]);
        this.f75412k0 = -1L;
        this.f75346X.setTag(null);
        this.f75347Y.setTag(null);
        this.f75348Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75411j0 = new ViewOnClickListenerC6669b(this, 1);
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
        View.OnClickListener onClickListener = this.f75357i0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (207 == i10) {
            this.f75351c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75412k0 |= 1;
            }
            notifyPropertyChanged(207);
            m11684b0();
            return true;
        }
        if (181 == i10) {
            this.f75352d0 = (Float) obj;
            synchronized (this) {
                this.f75412k0 |= 2;
            }
            notifyPropertyChanged(C13449BR.horizontalMarginOverride);
            m11684b0();
            return true;
        }
        if (38 == i10) {
            this.f75356h0 = (Integer) obj;
            synchronized (this) {
                this.f75412k0 |= 4;
            }
            notifyPropertyChanged(38);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f75350b0 = (String) obj;
            synchronized (this) {
                this.f75412k0 |= 8;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (446 == i10) {
            this.f75353e0 = (Float) obj;
            synchronized (this) {
                this.f75412k0 |= 16;
            }
            notifyPropertyChanged(C13449BR.topPadding);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75355g0 = (Integer) obj;
            synchronized (this) {
                this.f75412k0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (312 == i10) {
            this.f75357i0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f75412k0 |= 64;
            }
            notifyPropertyChanged(C13449BR.onHeaderClickListener);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f75349a0 = (SpannableString) obj;
            synchronized (this) {
                this.f75412k0 |= 128;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f75354f0 = (Boolean) obj;
        synchronized (this) {
            this.f75412k0 |= 256;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x015b A[PHI: r2
      0x015b: PHI (r2v6 long) = (r2v5 long), (r2v39 long) binds: [B:76:0x0141, B:85:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f75412k0;
            this.f75412k0 = 0L;
        }
        boolean z14 = this.f75351c0;
        Float f10 = this.f75352d0;
        Integer num = this.f75356h0;
        String str2 = this.f75350b0;
        Float f11 = this.f75353e0;
        Integer num2 = this.f75355g0;
        View.OnClickListener onClickListener = this.f75357i0;
        SpannableString spannableString = this.f75349a0;
        Boolean bool = this.f75354f0;
        long j11 = j10 & 513;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z14 ? 32768L : 16384L;
            }
            if (z14) {
                z10 = true;
                dimension = this.f75346X.getResources().getDimension(R.dimen.listen_now_header_with_subtitle_margin_bottom);
            } else {
                z10 = true;
                dimension = this.f75346X.getResources().getDimension(R.dimen.padding_14);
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
            String string2 = this.f75347Y.getResources().getString(R.string.ax_section_subtitle_subheading, str2);
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            long j16 = j14 != 0 ? j15 | (zIsEmpty ? 2048L : 1024L) : j15;
            str = string2;
            i10 = zIsEmpty ? 8 : 0;
            j10 = j16;
        } else {
            str = null;
            i10 = 0;
        }
        float fM11673c0 = (j10 & 528) != 0 ? ViewDataBinding.m11673c0(f11) : 0.0f;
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
                string = this.f75348Z.getResources().getString(R.string.ax_section_title_heading, spannableString);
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
        int iM11677p = j19 != 0 ? z12 ? ViewDataBinding.m11677p(this.f75346X, android.R.color.transparent) : num.intValue() : 0;
        long j20 = j10 & 514;
        float dimension2 = j20 != 0 ? z11 ? this.f75346X.getResources().getDimension(R.dimen.endMargin) : f10.floatValue() : 0.0f;
        long j21 = j10 & 800;
        if (j21 != 0 && z13) {
            bool2 = bool;
        }
        Boolean bool3 = bool2;
        if (j19 != 0) {
            this.f75346X.setBackground(new ColorDrawable(iM11677p));
        }
        if ((j10 & 576) != 0 && ViewDataBinding.f31006L >= 16) {
            this.f75346X.setImportantForAccessibility(i11);
        }
        if ((j10 & 528) != 0) {
            C2178f.m3554f(this.f75346X, fM11673c0);
        }
        if (j20 != 0) {
            C2178f.m3553e(this.f75346X, dimension2);
            C2178f.m3552d(this.f75346X, dimension2);
        }
        if ((j10 & 513) != 0) {
            C2178f.m3551c(this.f75346X, dimension);
        }
        if ((j10 & 512) != 0) {
            this.f75346X.setOnClickListener(this.f75411j0);
        }
        if ((j10 & 520) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f75347Y.setContentDescription(str);
            }
            C2177e.m3548a(this.f75347Y, str2);
            this.f75347Y.setVisibility(i10);
        }
        if (j21 != 0) {
            C22193T1.m28773k(this.f75347Y, bool3, num2);
            C22193T1.m28772j(this.f75348Z, bool3);
        }
        if ((j10 & 640) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f75348Z.setContentDescription(string);
        }
        if ((j10 & 928) != 0) {
            CustomTextView view = this.f75348Z;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            if (spannableString == null) {
                return;
            }
            view.setText(spannableString);
            ImageSpan[] imageSpanArr = (ImageSpan[]) spannableString.getSpans(0, spannableString.length(), ImageSpan.class);
            C19981l.m26522d(imageSpanArr);
            if (imageSpanArr.length == 0) {
                return;
            }
            if (num2 == null || bool == null) {
                color = view.getContext().getColor(R.color.label_color);
            } else {
                Context context = view.getContext();
                C19981l.m26524f(context, "getContext(...)");
                color = C22193T1.m28767e(context, bool, R.color.secondary_label_color, num2, new C3065y0(7), 16);
            }
            for (ImageSpan imageSpan : imageSpanArr) {
                imageSpan.getDrawable().setTint(color);
            }
            view.invalidate();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75412k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75412k0 = 512L;
        }
        m11684b0();
    }
}
