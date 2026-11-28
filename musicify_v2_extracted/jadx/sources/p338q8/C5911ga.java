package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.y0;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;
import p199j7.a;

/* JADX INFO: renamed from: q8.ga, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5911ga extends AbstractC5894fa implements b.a, c.a {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final SparseIntArray f72435v0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final MaterialCardView f72436o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final ConstraintLayout f72437p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final b f72438q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final b f72439r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final c f72440s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final b f72441t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public long f72442u0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72435v0 = sparseIntArray;
        sparseIntArray.put(R.id.right_guideline, 12);
        sparseIntArray.put(R.id.divider, 13);
        sparseIntArray.put(R.id.title_image_vertical_space, 14);
        sparseIntArray.put(R.id.fill_mask, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5911ga(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 16, null, f72435v0);
        View view2 = (View) objArrC[13];
        View view3 = (View) objArrC[15];
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        CustomImageView customImageView = (CustomImageView) objArrC[7];
        CustomImageView customImageView2 = (CustomImageView) objArrC[6];
        View view4 = (View) objArrC[0];
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        CustomTextView customTextView3 = (CustomTextView) objArrC[1];
        CustomTextView customTextView4 = (CustomTextView) objArrC[10];
        CustomTextView customTextView5 = (CustomTextView) objArrC[9];
        ImageView imageView = (ImageView) objArrC[11];
        CustomTextView customTextView6 = (CustomTextView) objArrC[8];
        super(fVar, view, view2, view3, customTextView, customImageView, customImageView2, view4, customTextView2, customTextView3, customTextView4, customTextView5, imageView, customTextView6, null, null);
        this.f72442u0 = -1L;
        k(InterfaceC6171w0.class);
        MaterialCardView materialCardView = (MaterialCardView) objArrC[4];
        this.f72436o0 = materialCardView;
        materialCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[5];
        this.f72437p0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f72331Z.setTag(null);
        this.f72332a0.setTag(null);
        this.f72333b0.setTag(null);
        this.f72334c0.setTag(null);
        this.f72335d0.setTag(null);
        this.f72336e0.setTag(null);
        this.f72337f0.setTag(null);
        this.f72338g0.setTag(null);
        this.f72339h0.setTag(null);
        this.f72340i0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72438q0 = new b(this, 1);
        this.f72439r0 = new b(this, 2);
        this.f72440s0 = new c(this, 3);
        this.f72441t0 = new b(this, 4);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72442u0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72442u0 |= 2;
            }
            return true;
        }
        if (i11 == 68) {
            synchronized (this) {
                this.f72442u0 |= 32;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72442u0 |= 64;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f72442u0 |= 128;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f72344m0;
            int i11 = this.f72345n0;
            y0 y0Var = this.f72343l0;
            if (r10 != null) {
                r10.z(i11, view, y0Var);
                return;
            }
            return;
        }
        if (i10 == 2) {
            R0 r11 = this.f72344m0;
            int i12 = this.f72345n0;
            y0 y0Var2 = this.f72343l0;
            if (r11 != null) {
                r11.z(i12, view, y0Var2);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        R0 r12 = this.f72344m0;
        int i13 = this.f72345n0;
        y0 y0Var3 = this.f72343l0;
        if (r12 != null) {
            r12.z(i13, view, y0Var3);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72344m0;
        int i10 = this.f72345n0;
        y0 y0Var = this.f72343l0;
        if (r10 != null) {
            return r10.s(i10, view, y0Var);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (294 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            y0 y0Var = (y0) obj;
            n0(0, y0Var);
            this.f72343l0 = y0Var;
            synchronized (this) {
                this.f72442u0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72345n0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72442u0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72344m0 = (R0) obj;
        synchronized (this) {
            this.f72442u0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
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
    public final void l() {
        long j10;
        long j11;
        long j12;
        String string;
        String string2;
        String subTitle;
        int i10;
        int iP;
        boolean z10;
        boolean z11;
        long j13;
        String string3;
        long j14;
        int iP2;
        long j15;
        Spanned spannedFromHtml;
        CharSequence charSequence;
        String str;
        String title;
        String artworkBGColor;
        synchronized (this) {
            j10 = this.f72442u0;
            this.f72442u0 = 0L;
        }
        y0 y0Var = this.f72343l0;
        int i11 = this.f72345n0;
        if ((483 & j10) != 0) {
            long j16 = j10 & 257;
            z11 = true;
            if (j16 != 0) {
                if (y0Var != null) {
                    subTitle = y0Var.getSubTitle();
                    title = y0Var.getTitle();
                    artworkBGColor = y0Var.getArtworkBGColor();
                } else {
                    subTitle = null;
                    title = null;
                    artworkBGColor = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(subTitle);
                j11 = 0;
                j12 = 291;
                string = this.f72339h0.getResources().getString(R.string.ax_multiply_play_button_template, title);
                string2 = this.f72331Z.getResources().getString(R.string.ax_multiply_full_schedule_label_template, title);
                iP = F.o(artworkBGColor);
                z10 = iP != -1;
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
                iP = 0;
                z10 = false;
            }
            n0(1, null);
            long j17 = j10 & j12;
            if (j17 != j11) {
                if (j17 != j11) {
                    j10 |= 65536;
                }
            }
            j13 = j10 & 264;
            if (j13 != j11) {
                string3 = this.f72436o0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i11));
            } else {
                string3 = null;
            }
            j14 = j10 & 257;
            if (j14 != j11) {
                if (z10) {
                    iP2 = iP;
                } else {
                    iP2 = ViewDataBinding.p(this.f72332a0, R.color.artwork_background_color);
                }
                if (!z10) {
                    iP = ViewDataBinding.p(this.f72333b0, R.color.artwork_background_color);
                }
            } else {
                iP = 0;
                iP2 = 0;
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
            if (j13 != j11 && ViewDataBinding.f30553L >= 4) {
                this.f72436o0.setContentDescription(string3);
            }
            if ((j10 & 256) != j11) {
                this.f72437p0.setOnClickListener(this.f72439r0);
                this.f72437p0.setOnLongClickListener(this.f72440s0);
                this.f72331Z.setOnClickListener(this.f72438q0);
                this.f72332a0.setDefaultBackgroundVisible(false);
                this.f72333b0.setDefaultBackgroundVisible(false);
                this.f72333b0.setTranslationStyle(CustomImageView.d.POSITIVE_Y_BY_VIEW_HEIGHT);
                this.f72339h0.setOnClickListener(this.f72441t0);
            }
            if (j14 != j11) {
                if (ViewDataBinding.f30553L >= 4) {
                    this.f72331Z.setContentDescription(string2);
                    this.f72339h0.setContentDescription(string);
                }
                this.f72332a0.setBackground(new ColorDrawable(iP2));
                this.f72333b0.setBackground(new ColorDrawable(iP));
                e.a(this.f72335d0, subTitle);
                this.f72335d0.setVisibility(i10);
                this.f30570k.p().M(this.f72336e0, y0Var);
            }
            if ((259 & j10) != j11) {
                InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f30570k;
                CustomImageView customImageView = this.f72332a0;
                a aVar = a.SPECIFIC_RECTANGLE;
                G0.m(interfaceC6171w0, customImageView, null, null, aVar, null, null, null, null, 0.0f, null);
                G0.m((InterfaceC6171w0) this.f30570k, this.f72333b0, null, null, aVar, null, null, null, G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
            }
            if ((387 & j10) != j11) {
                charSequence = null;
                e.a(this.f72337f0, null);
            } else {
                charSequence = null;
            }
            if ((j10 & 323) != j11) {
                e.a(this.f72338g0, charSequence);
            }
            if (j15 != j11) {
                e.a(this.f72340i0, spannedFromHtml);
            }
        }
        j11 = 0;
        j12 = 291;
        string = null;
        string2 = null;
        subTitle = null;
        i10 = 0;
        iP = 0;
        z10 = false;
        z11 = false;
        j13 = j10 & 264;
        if (j13 != j11) {
            string3 = this.f72436o0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i11));
        } else {
            string3 = null;
        }
        j14 = j10 & 257;
        if (j14 != j11) {
            if (z10) {
                iP2 = iP;
            } else {
                iP2 = ViewDataBinding.p(this.f72332a0, R.color.artwork_background_color);
            }
            if (!z10) {
                iP = ViewDataBinding.p(this.f72333b0, R.color.artwork_background_color);
            }
        } else {
            iP = 0;
            iP2 = 0;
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
            this.f72436o0.setContentDescription(string3);
        }
        if ((j10 & 256) != j11) {
            this.f72437p0.setOnClickListener(this.f72439r0);
            this.f72437p0.setOnLongClickListener(this.f72440s0);
            this.f72331Z.setOnClickListener(this.f72438q0);
            this.f72332a0.setDefaultBackgroundVisible(false);
            this.f72333b0.setDefaultBackgroundVisible(false);
            this.f72333b0.setTranslationStyle(CustomImageView.d.POSITIVE_Y_BY_VIEW_HEIGHT);
            this.f72339h0.setOnClickListener(this.f72441t0);
        }
        if (j14 != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f72331Z.setContentDescription(string2);
                this.f72339h0.setContentDescription(string);
            }
            this.f72332a0.setBackground(new ColorDrawable(iP2));
            this.f72333b0.setBackground(new ColorDrawable(iP));
            e.a(this.f72335d0, subTitle);
            this.f72335d0.setVisibility(i10);
            this.f30570k.p().M(this.f72336e0, y0Var);
        }
        if ((259 & j10) != j11) {
            InterfaceC6171w0 interfaceC6171w1 = (InterfaceC6171w0) this.f30570k;
            CustomImageView customImageView2 = this.f72332a0;
            a aVar2 = a.SPECIFIC_RECTANGLE;
            G0.m(interfaceC6171w1, customImageView2, null, null, aVar2, null, null, null, null, 0.0f, null);
            G0.m((InterfaceC6171w0) this.f30570k, this.f72333b0, null, null, aVar2, null, null, null, G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
        }
        if ((387 & j10) != j11) {
            charSequence = null;
            e.a(this.f72337f0, null);
        } else {
            charSequence = null;
        }
        if ((j10 & 323) != j11) {
            e.a(this.f72338g0, charSequence);
        }
        if (j15 != j11) {
            e.a(this.f72340i0, spannedFromHtml);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72442u0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72442u0 = 256L;
        }
        b0();
    }
}
