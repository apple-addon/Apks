package p338q8;

import Bj.a;
import I2.e;
import U8.b;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.notifications.TemplateParameters;

/* JADX INFO: renamed from: q8.h7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5925h7 extends AbstractC5908g7 implements b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f72535b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final b f72536c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72537d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5925h7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (LinearLayout) objArrC[0], (AutosizeTextView) objArrC[2]);
        this.f72537d0 = -1L;
        this.f72423X.setTag(null);
        this.f72424Y.setTag(null);
        ImageView imageView = (ImageView) objArrC[1];
        this.f72535b0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72536c0 = new b(this, 1);
        x();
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
            this.f72537d0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72425Z;
        BaseCollectionItemView baseCollectionItemView = this.f72426a0;
        if (r10 != null) {
            r10.z(0, view, baseCollectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) obj;
            n0(0, baseCollectionItemView);
            this.f72426a0 = baseCollectionItemView;
            synchronized (this) {
                this.f72537d0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72425Z = (R0) obj;
        synchronized (this) {
            this.f72537d0 |= 2;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        Drawable drawableF;
        String subTitle;
        String title;
        String reason;
        synchronized (this) {
            j10 = this.f72537d0;
            this.f72537d0 = 0L;
        }
        BaseCollectionItemView baseCollectionItemView = this.f72426a0;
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
            drawableF = a.f(this.f72423X.getContext(), z10 ? R.drawable.button_a_background : R.drawable.subscription_upsell_button_background);
            i10 = z10 ? 8 : 0;
            i11 = i12;
        } else {
            i10 = 0;
            drawableF = null;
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
            this.f72423X.setBackground(drawableF);
            this.f72424Y.setCompactTextAlternative(subTitle);
            e.a(this.f72424Y, spannedFromHtml);
            this.f72535b0.setVisibility(i10);
        }
        if ((j10 & 4) != 0) {
            this.f72423X.setOnClickListener(this.f72536c0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72537d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72537d0 = 4L;
        }
        b0();
    }
}
