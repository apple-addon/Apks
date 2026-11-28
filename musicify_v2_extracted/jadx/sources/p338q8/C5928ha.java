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

/* JADX INFO: renamed from: q8.ha, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5928ha extends AbstractC5894fa implements b.a, c.a {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final SparseIntArray f72544t0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ConstraintLayout f72545o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final b f72546p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final c f72547q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final b f72548r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f72549s0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72544t0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 12);
        sparseIntArray.put(R.id.fill_mask, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5928ha(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 14, null, f72544t0);
        super(fVar, view, (View) objArrC[12], (View) objArrC[13], (CustomTextView) objArrC[11], (CustomImageView) objArrC[7], (CustomImageView) objArrC[6], (View) objArrC[0], (CustomTextView) objArrC[3], (CustomTextView) objArrC[2], (CustomTextView) objArrC[10], (CustomTextView) objArrC[9], null, (CustomTextView) objArrC[8], (MaterialCardView) objArrC[4], (CustomTextView) objArrC[1]);
        this.f72549s0 = -1L;
        k(InterfaceC6171w0.class);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[5];
        this.f72545o0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f72331Z.setTag(null);
        this.f72332a0.setTag(null);
        this.f72333b0.setTag(null);
        this.f72334c0.setTag(null);
        this.f72335d0.setTag(null);
        this.f72336e0.setTag(null);
        this.f72337f0.setTag(null);
        this.f72338g0.setTag(null);
        this.f72340i0.setTag(null);
        this.f72341j0.setTag(null);
        this.f72342k0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72546p0 = new b(this, 1);
        this.f72547q0 = new c(this, 2);
        this.f72548r0 = new b(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72549s0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72549s0 |= 2;
            }
            return true;
        }
        if (i11 == 68) {
            synchronized (this) {
                this.f72549s0 |= 32;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72549s0 |= 64;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f72549s0 |= 128;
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
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f72344m0;
        int i12 = this.f72345n0;
        y0 y0Var2 = this.f72343l0;
        if (r11 != null) {
            r11.z(i12, view, y0Var2);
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
                this.f72549s0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72345n0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72549s0 |= 8;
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
            this.f72549s0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String string;
        String str;
        int iP;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int iP2;
        Spanned spannedFromHtml;
        CharSequence charSequence;
        String subTitle;
        String title;
        String artworkBGColor;
        synchronized (this) {
            j10 = this.f72549s0;
            this.f72549s0 = 0L;
        }
        y0 y0Var = this.f72343l0;
        int i12 = this.f72345n0;
        if ((483 & j10) != 0) {
            long j14 = j10 & 257;
            z11 = true;
            if (j14 != 0) {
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
                string = this.f72331Z.getResources().getString(R.string.ax_multiply_full_schedule_label_template, title);
                iP = F.o(artworkBGColor);
                if (j14 != 0) {
                    j10 |= zIsEmpty ? 16384L : 8192L;
                }
                i10 = 8;
                i11 = zIsEmpty ? 4 : 8;
                z10 = iP != -1;
                if ((j10 & 257) != 0) {
                    j10 |= !zIsEmpty ? 4096L : 2048L;
                }
                if ((j10 & 257) != 0) {
                    j10 |= z10 ? 66560L : 33280L;
                }
                if (!zIsEmpty) {
                    i10 = 0;
                }
            } else {
                j11 = 0;
                j12 = 291;
                string = null;
                subTitle = null;
                iP = 0;
                i10 = 0;
                i11 = 0;
                z10 = false;
            }
            n0(1, null);
            long j15 = j10 & j12;
            if (j15 == j11) {
                z11 = false;
            } else if (j15 != j11) {
                j10 |= 262144;
            }
            str = subTitle;
            j13 = 257;
        } else {
            j11 = 0;
            j12 = 291;
            j13 = 257;
            string = null;
            str = null;
            iP = 0;
            i10 = 0;
            i11 = 0;
            z10 = false;
            z11 = false;
        }
        long j16 = j10 & 264;
        String string2 = j16 != j11 ? this.f72341j0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i12)) : null;
        long j17 = j10 & j13;
        if (j17 != j11) {
            iP2 = z10 ? iP : ViewDataBinding.p(this.f72332a0, R.color.artwork_background_color);
            if (!z10) {
                iP = ViewDataBinding.p(this.f72333b0, R.color.artwork_background_color);
            }
        } else {
            iP = 0;
            iP2 = 0;
        }
        long j18 = j10 & j12;
        if (j18 != j11) {
            spannedFromHtml = Html.fromHtml(z11 ? "" : null);
        } else {
            spannedFromHtml = null;
        }
        if ((j10 & 256) != j11) {
            this.f72545o0.setOnClickListener(this.f72546p0);
            this.f72545o0.setOnLongClickListener(this.f72547q0);
            this.f72331Z.setOnClickListener(this.f72548r0);
            this.f72332a0.setDefaultBackgroundVisible(false);
            this.f72333b0.setDefaultBackgroundVisible(false);
        }
        if (j17 != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f72331Z.setContentDescription(string);
            }
            this.f72332a0.setBackground(new ColorDrawable(iP2));
            this.f72333b0.setBackground(new ColorDrawable(iP));
            e.a(this.f72335d0, str);
            this.f72335d0.setVisibility(i10);
            this.f30570k.p().M(this.f72336e0, y0Var);
            this.f72342k0.setVisibility(i11);
        }
        if ((j10 & 259) != j11) {
            InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f30570k;
            CustomImageView customImageView = this.f72332a0;
            a aVar = a.SPECIFIC_RECTANGLE;
            G0.m(interfaceC6171w0, customImageView, null, null, aVar, null, null, null, null, 0.0f, null);
            G0.m((InterfaceC6171w0) this.f30570k, this.f72333b0, null, null, aVar, null, null, null, G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
        }
        if ((j10 & 387) != j11) {
            charSequence = null;
            e.a(this.f72337f0, null);
        } else {
            charSequence = null;
        }
        if ((j10 & 323) != j11) {
            e.a(this.f72338g0, charSequence);
        }
        if (j18 != j11) {
            e.a(this.f72340i0, spannedFromHtml);
        }
        if (j16 == j11 || ViewDataBinding.f30553L < 4) {
            return;
        }
        this.f72341j0.setContentDescription(string2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72549s0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72549s0 = 256L;
        }
        b0();
    }
}
