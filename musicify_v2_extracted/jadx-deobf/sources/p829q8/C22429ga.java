package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.C12178y0;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.ga */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22429ga extends AbstractC22411fa implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: v0 */
    public static final SparseIntArray f74143v0;

    /* JADX INFO: renamed from: o0 */
    public final MaterialCardView f74144o0;

    /* JADX INFO: renamed from: p0 */
    public final ConstraintLayout f74145p0;

    /* JADX INFO: renamed from: q0 */
    public final ViewOnClickListenerC6669b f74146q0;

    /* JADX INFO: renamed from: r0 */
    public final ViewOnClickListenerC6669b f74147r0;

    /* JADX INFO: renamed from: s0 */
    public final ViewOnLongClickListenerC6670c f74148s0;

    /* JADX INFO: renamed from: t0 */
    public final ViewOnClickListenerC6669b f74149t0;

    /* JADX INFO: renamed from: u0 */
    public long f74150u0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74143v0 = sparseIntArray;
        sparseIntArray.put(R.id.right_guideline, 12);
        sparseIntArray.put(R.id.divider, 13);
        sparseIntArray.put(R.id.title_image_vertical_space, 14);
        sparseIntArray.put(R.id.fill_mask, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22429ga(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 16, null, f74143v0);
        View view2 = (View) objArrM11671C[13];
        View view3 = (View) objArrM11671C[15];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[7];
        CustomImageView customImageView2 = (CustomImageView) objArrM11671C[6];
        View view4 = (View) objArrM11671C[0];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[1];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[10];
        CustomTextView customTextView5 = (CustomTextView) objArrM11671C[9];
        ImageView imageView = (ImageView) objArrM11671C[11];
        CustomTextView customTextView6 = (CustomTextView) objArrM11671C[8];
        super(interfaceC8877f, view, view2, view3, customTextView, customImageView, customImageView2, view4, customTextView2, customTextView3, customTextView4, customTextView5, imageView, customTextView6, null, null);
        this.f74150u0 = -1L;
        m11689k(InterfaceC22696w0.class);
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[4];
        this.f74144o0 = materialCardView;
        materialCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[5];
        this.f74145p0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f74039Z.setTag(null);
        this.f74040a0.setTag(null);
        this.f74041b0.setTag(null);
        this.f74042c0.setTag(null);
        this.f74043d0.setTag(null);
        this.f74044e0.setTag(null);
        this.f74045f0.setTag(null);
        this.f74046g0.setTag(null);
        this.f74047h0.setTag(null);
        this.f74048i0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74146q0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74147r0 = new ViewOnClickListenerC6669b(this, 2);
        this.f74148s0 = new ViewOnLongClickListenerC6670c(this, 3);
        this.f74149t0 = new ViewOnClickListenerC6669b(this, 4);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74150u0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74150u0 |= 2;
            }
            return true;
        }
        if (i11 == 68) {
            synchronized (this) {
                this.f74150u0 |= 32;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74150u0 |= 64;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f74150u0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f74052m0;
            int i11 = this.f74053n0;
            C12178y0 c12178y0 = this.f74051l0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, c12178y0);
                return;
            }
            return;
        }
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R1 = this.f74052m0;
            int i12 = this.f74053n0;
            C12178y0 c12178y1 = this.f74051l0;
            if (interfaceC11571R1 != null) {
                interfaceC11571R1.mo2737z(i12, view, c12178y1);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R2 = this.f74052m0;
        int i13 = this.f74053n0;
        C12178y0 c12178y2 = this.f74051l0;
        if (interfaceC11571R2 != null) {
            interfaceC11571R2.mo2737z(i13, view, c12178y2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74052m0;
        int i10 = this.f74053n0;
        C12178y0 c12178y0 = this.f74051l0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, c12178y0);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (294 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            C12178y0 c12178y0 = (C12178y0) obj;
            m11695n0(0, c12178y0);
            this.f74051l0 = c12178y0;
            synchronized (this) {
                this.f74150u0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74053n0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74150u0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74052m0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74150u0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:66:0x0116  */
    /* JADX WARN: Code duplicated, block: B:68:0x0146  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0184  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        String string;
        String string2;
        String subTitle;
        int i10;
        int iM11677p;
        boolean z10;
        boolean z11;
        long j13;
        String string3;
        long j14;
        int iM11677p2;
        long j15;
        Spanned spannedFromHtml;
        CharSequence charSequence;
        String str;
        String title;
        String artworkBGColor;
        synchronized (this) {
            j10 = this.f74150u0;
            this.f74150u0 = 0L;
        }
        C12178y0 c12178y0 = this.f74051l0;
        int i11 = this.f74053n0;
        if ((483 & j10) != 0) {
            long j16 = j10 & 257;
            z11 = true;
            if (j16 != 0) {
                if (c12178y0 != null) {
                    subTitle = c12178y0.getSubTitle();
                    title = c12178y0.getTitle();
                    artworkBGColor = c12178y0.getArtworkBGColor();
                } else {
                    subTitle = null;
                    title = null;
                    artworkBGColor = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(subTitle);
                j11 = 0;
                j12 = 291;
                string = this.f74047h0.getResources().getString(R.string.ax_multiply_play_button_template, title);
                string2 = this.f74039Z.getResources().getString(R.string.ax_multiply_full_schedule_label_template, title);
                iM11677p = C15493F.m19335o(artworkBGColor);
                z10 = iM11677p != -1;
                if (j16 != 0) {
                    j10 |= !zIsEmpty ? 4096L : 2048L;
                }
                if ((j10 & 257) != 0) {
                    j10 |= z10 ? 17408L : 8704L;
                }
                i10 = !zIsEmpty ? 0 : 8;
            } else {
                j11 = 0;
                j12 = 291;
                string = null;
                string2 = null;
                subTitle = null;
                i10 = 0;
                iM11677p = 0;
                z10 = false;
            }
            m11695n0(1, null);
            long j17 = j10 & j12;
            if (j17 != j11) {
                if (j17 != j11) {
                    j10 |= 65536;
                }
            }
            j13 = j10 & 264;
            if (j13 != j11) {
                string3 = this.f74144o0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i11));
            } else {
                string3 = null;
            }
            j14 = j10 & 257;
            if (j14 != j11) {
                if (z10) {
                    iM11677p2 = iM11677p;
                } else {
                    iM11677p2 = ViewDataBinding.m11677p(this.f74040a0, R.color.artwork_background_color);
                }
                if (!z10) {
                    iM11677p = ViewDataBinding.m11677p(this.f74041b0, R.color.artwork_background_color);
                }
            } else {
                iM11677p = 0;
                iM11677p2 = 0;
            }
            j15 = j10 & j12;
            if (j15 != j11) {
                if (z11) {
                    str = "";
                } else {
                    str = null;
                }
                spannedFromHtml = Html.fromHtml(str);
            } else {
                spannedFromHtml = null;
            }
            if (j13 != j11 && ViewDataBinding.f31006L >= 4) {
                this.f74144o0.setContentDescription(string3);
            }
            if ((j10 & 256) != j11) {
                this.f74145p0.setOnClickListener(this.f74147r0);
                this.f74145p0.setOnLongClickListener(this.f74148s0);
                this.f74039Z.setOnClickListener(this.f74146q0);
                this.f74040a0.setDefaultBackgroundVisible(false);
                this.f74041b0.setDefaultBackgroundVisible(false);
                this.f74041b0.setTranslationStyle(CustomImageView.EnumC11495d.POSITIVE_Y_BY_VIEW_HEIGHT);
                this.f74047h0.setOnClickListener(this.f74149t0);
            }
            if (j14 != j11) {
                if (ViewDataBinding.f31006L >= 4) {
                    this.f74039Z.setContentDescription(string2);
                    this.f74047h0.setContentDescription(string);
                }
                this.f74040a0.setBackground(new ColorDrawable(iM11677p2));
                this.f74041b0.setBackground(new ColorDrawable(iM11677p));
                C2177e.m3548a(this.f74043d0, subTitle);
                this.f74043d0.setVisibility(i10);
                this.f31023k.mo11711p().m28833M(this.f74044e0, c12178y0);
            }
            if ((259 & j10) != j11) {
                InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f31023k;
                CustomImageView customImageView = this.f74040a0;
                EnumC19326a enumC19326a = EnumC19326a.SPECIFIC_RECTANGLE;
                C21972G0.m28622m(interfaceC22696w0, customImageView, null, null, enumC19326a, null, null, null, null, 0.0f, null);
                C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74041b0, null, null, enumC19326a, null, null, null, C21972G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
            }
            if ((387 & j10) != j11) {
                charSequence = null;
                C2177e.m3548a(this.f74045f0, null);
            } else {
                charSequence = null;
            }
            if ((j10 & 323) != j11) {
                C2177e.m3548a(this.f74046g0, charSequence);
            }
            if (j15 != j11) {
                C2177e.m3548a(this.f74048i0, spannedFromHtml);
            }
        }
        j11 = 0;
        j12 = 291;
        string = null;
        string2 = null;
        subTitle = null;
        i10 = 0;
        iM11677p = 0;
        z10 = false;
        z11 = false;
        j13 = j10 & 264;
        if (j13 != j11) {
            string3 = this.f74144o0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i11));
        } else {
            string3 = null;
        }
        j14 = j10 & 257;
        if (j14 != j11) {
            if (z10) {
                iM11677p2 = iM11677p;
            } else {
                iM11677p2 = ViewDataBinding.m11677p(this.f74040a0, R.color.artwork_background_color);
            }
            if (!z10) {
                iM11677p = ViewDataBinding.m11677p(this.f74041b0, R.color.artwork_background_color);
            }
        } else {
            iM11677p = 0;
            iM11677p2 = 0;
        }
        j15 = j10 & j12;
        if (j15 != j11) {
            if (z11) {
                str = "";
            } else {
                str = null;
            }
            spannedFromHtml = Html.fromHtml(str);
        } else {
            spannedFromHtml = null;
        }
        if (j13 != j11) {
            this.f74144o0.setContentDescription(string3);
        }
        if ((j10 & 256) != j11) {
            this.f74145p0.setOnClickListener(this.f74147r0);
            this.f74145p0.setOnLongClickListener(this.f74148s0);
            this.f74039Z.setOnClickListener(this.f74146q0);
            this.f74040a0.setDefaultBackgroundVisible(false);
            this.f74041b0.setDefaultBackgroundVisible(false);
            this.f74041b0.setTranslationStyle(CustomImageView.EnumC11495d.POSITIVE_Y_BY_VIEW_HEIGHT);
            this.f74047h0.setOnClickListener(this.f74149t0);
        }
        if (j14 != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f74039Z.setContentDescription(string2);
                this.f74047h0.setContentDescription(string);
            }
            this.f74040a0.setBackground(new ColorDrawable(iM11677p2));
            this.f74041b0.setBackground(new ColorDrawable(iM11677p));
            C2177e.m3548a(this.f74043d0, subTitle);
            this.f74043d0.setVisibility(i10);
            this.f31023k.mo11711p().m28833M(this.f74044e0, c12178y0);
        }
        if ((259 & j10) != j11) {
            InterfaceC22696w0 interfaceC22696w1 = (InterfaceC22696w0) this.f31023k;
            CustomImageView customImageView2 = this.f74040a0;
            EnumC19326a enumC19326a2 = EnumC19326a.SPECIFIC_RECTANGLE;
            C21972G0.m28622m(interfaceC22696w1, customImageView2, null, null, enumC19326a2, null, null, null, null, 0.0f, null);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74041b0, null, null, enumC19326a2, null, null, null, C21972G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
        }
        if ((387 & j10) != j11) {
            charSequence = null;
            C2177e.m3548a(this.f74045f0, null);
        } else {
            charSequence = null;
        }
        if ((j10 & 323) != j11) {
            C2177e.m3548a(this.f74046g0, charSequence);
        }
        if (j15 != j11) {
            C2177e.m3548a(this.f74048i0, spannedFromHtml);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74150u0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74150u0 = 256L;
        }
        m11684b0();
    }
}
