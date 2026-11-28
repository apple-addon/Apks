package p829q8;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.notifications.TemplateParameters;
import p041Bj.C0433a;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.h7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22444h7 extends AbstractC22426g7 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: b0 */
    public final ImageView f74243b0;

    /* JADX INFO: renamed from: c0 */
    public final ViewOnClickListenerC6669b f74244c0;

    /* JADX INFO: renamed from: d0 */
    public long f74245d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22444h7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (AutosizeTextView) objArrM11671C[2]);
        this.f74245d0 = -1L;
        this.f74131X.setTag(null);
        this.f74132Y.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[1];
        this.f74243b0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74244c0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74245d0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74133Z;
        BaseCollectionItemView baseCollectionItemView = this.f74134a0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(0, view, baseCollectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) obj;
            m11695n0(0, baseCollectionItemView);
            this.f74134a0 = baseCollectionItemView;
            synchronized (this) {
                this.f74245d0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74133Z = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74245d0 |= 2;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        Drawable drawableM810f;
        String subTitle;
        String title;
        String reason;
        synchronized (this) {
            j10 = this.f74245d0;
            this.f74245d0 = 0L;
        }
        BaseCollectionItemView baseCollectionItemView = this.f74134a0;
        long j11 = j10 & 5;
        int i11 = 0;
        Spanned spannedFromHtml = null;
        if (j11 != 0) {
            if (baseCollectionItemView != null) {
                subTitle = baseCollectionItemView.getSubTitle();
                title = baseCollectionItemView.getTitle();
                reason = baseCollectionItemView.getReason();
            } else {
                reason = null;
                subTitle = null;
                title = null;
            }
            int i12 = title == null ? 1 : 0;
            boolean z10 = reason == TemplateParameters.DisplayStyle.WARNING.getDisplayStyle();
            if (j11 != 0) {
                j10 |= i12 != 0 ? 64L : 32L;
            }
            if ((j10 & 5) != 0) {
                j10 |= z10 ? 272L : 136L;
            }
            drawableM810f = C0433a.m810f(this.f74131X.getContext(), z10 ? R.drawable.button_a_background : R.drawable.subscription_upsell_button_background);
            i10 = z10 ? 8 : 0;
            i11 = i12;
        } else {
            i10 = 0;
            drawableM810f = null;
            subTitle = null;
            title = null;
        }
        long j12 = 5 & j10;
        if (j12 != 0) {
            if (i11 != 0) {
                title = "";
            }
            spannedFromHtml = Html.fromHtml(title);
        }
        if (j12 != 0) {
            this.f74131X.setBackground(drawableM810f);
            this.f74132Y.setCompactTextAlternative(subTitle);
            C2177e.m3548a(this.f74132Y, spannedFromHtml);
            this.f74243b0.setVisibility(i10);
        }
        if ((j10 & 4) != 0) {
            this.f74131X.setOnClickListener(this.f74244c0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74245d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74245d0 = 4L;
        }
        m11684b0();
    }
}
