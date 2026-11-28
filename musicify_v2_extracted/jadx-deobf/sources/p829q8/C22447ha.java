package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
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

/* JADX INFO: renamed from: q8.ha */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22447ha extends AbstractC22411fa implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: t0 */
    public static final SparseIntArray f74252t0;

    /* JADX INFO: renamed from: o0 */
    public final ConstraintLayout f74253o0;

    /* JADX INFO: renamed from: p0 */
    public final ViewOnClickListenerC6669b f74254p0;

    /* JADX INFO: renamed from: q0 */
    public final ViewOnLongClickListenerC6670c f74255q0;

    /* JADX INFO: renamed from: r0 */
    public final ViewOnClickListenerC6669b f74256r0;

    /* JADX INFO: renamed from: s0 */
    public long f74257s0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74252t0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 12);
        sparseIntArray.put(R.id.fill_mask, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22447ha(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 14, null, f74252t0);
        super(interfaceC8877f, view, (View) objArrM11671C[12], (View) objArrM11671C[13], (CustomTextView) objArrM11671C[11], (CustomImageView) objArrM11671C[7], (CustomImageView) objArrM11671C[6], (View) objArrM11671C[0], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[10], (CustomTextView) objArrM11671C[9], null, (CustomTextView) objArrM11671C[8], (MaterialCardView) objArrM11671C[4], (CustomTextView) objArrM11671C[1]);
        this.f74257s0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[5];
        this.f74253o0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f74039Z.setTag(null);
        this.f74040a0.setTag(null);
        this.f74041b0.setTag(null);
        this.f74042c0.setTag(null);
        this.f74043d0.setTag(null);
        this.f74044e0.setTag(null);
        this.f74045f0.setTag(null);
        this.f74046g0.setTag(null);
        this.f74048i0.setTag(null);
        this.f74049j0.setTag(null);
        this.f74050k0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74254p0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74255q0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f74256r0 = new ViewOnClickListenerC6669b(this, 3);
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
                this.f74257s0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74257s0 |= 2;
            }
            return true;
        }
        if (i11 == 68) {
            synchronized (this) {
                this.f74257s0 |= 32;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74257s0 |= 64;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f74257s0 |= 128;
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
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f74052m0;
        int i12 = this.f74053n0;
        C12178y0 c12178y1 = this.f74051l0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo2737z(i12, view, c12178y1);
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
                this.f74257s0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74053n0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74257s0 |= 8;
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
            this.f74257s0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String string;
        String str;
        int iM11677p;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int iM11677p2;
        Spanned spannedFromHtml;
        CharSequence charSequence;
        String subTitle;
        String title;
        String artworkBGColor;
        synchronized (this) {
            j10 = this.f74257s0;
            this.f74257s0 = 0L;
        }
        C12178y0 c12178y0 = this.f74051l0;
        int i12 = this.f74053n0;
        if ((483 & j10) != 0) {
            long j14 = j10 & 257;
            z11 = true;
            if (j14 != 0) {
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
                string = this.f74039Z.getResources().getString(R.string.ax_multiply_full_schedule_label_template, title);
                iM11677p = C15493F.m19335o(artworkBGColor);
                if (j14 != 0) {
                    j10 |= zIsEmpty ? 16384L : 8192L;
                }
                i10 = 8;
                i11 = zIsEmpty ? 4 : 8;
                z10 = iM11677p != -1;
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
                iM11677p = 0;
                i10 = 0;
                i11 = 0;
                z10 = false;
            }
            m11695n0(1, null);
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
            iM11677p = 0;
            i10 = 0;
            i11 = 0;
            z10 = false;
            z11 = false;
        }
        long j16 = j10 & 264;
        String string2 = j16 != j11 ? this.f74049j0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i12)) : null;
        long j17 = j10 & j13;
        if (j17 != j11) {
            iM11677p2 = z10 ? iM11677p : ViewDataBinding.m11677p(this.f74040a0, R.color.artwork_background_color);
            if (!z10) {
                iM11677p = ViewDataBinding.m11677p(this.f74041b0, R.color.artwork_background_color);
            }
        } else {
            iM11677p = 0;
            iM11677p2 = 0;
        }
        long j18 = j10 & j12;
        if (j18 != j11) {
            spannedFromHtml = Html.fromHtml(z11 ? "" : null);
        } else {
            spannedFromHtml = null;
        }
        if ((j10 & 256) != j11) {
            this.f74253o0.setOnClickListener(this.f74254p0);
            this.f74253o0.setOnLongClickListener(this.f74255q0);
            this.f74039Z.setOnClickListener(this.f74256r0);
            this.f74040a0.setDefaultBackgroundVisible(false);
            this.f74041b0.setDefaultBackgroundVisible(false);
        }
        if (j17 != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f74039Z.setContentDescription(string);
            }
            this.f74040a0.setBackground(new ColorDrawable(iM11677p2));
            this.f74041b0.setBackground(new ColorDrawable(iM11677p));
            C2177e.m3548a(this.f74043d0, str);
            this.f74043d0.setVisibility(i10);
            this.f31023k.mo11711p().m28833M(this.f74044e0, c12178y0);
            this.f74050k0.setVisibility(i11);
        }
        if ((j10 & 259) != j11) {
            InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f31023k;
            CustomImageView customImageView = this.f74040a0;
            EnumC19326a enumC19326a = EnumC19326a.SPECIFIC_RECTANGLE;
            C21972G0.m28622m(interfaceC22696w0, customImageView, null, null, enumC19326a, null, null, null, null, 0.0f, null);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74041b0, null, null, enumC19326a, null, null, null, C21972G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
        }
        if ((j10 & 387) != j11) {
            charSequence = null;
            C2177e.m3548a(this.f74045f0, null);
        } else {
            charSequence = null;
        }
        if ((j10 & 323) != j11) {
            C2177e.m3548a(this.f74046g0, charSequence);
        }
        if (j18 != j11) {
            C2177e.m3548a(this.f74048i0, spannedFromHtml);
        }
        if (j16 == j11 || ViewDataBinding.f31006L < 4) {
            return;
        }
        this.f74049j0.setContentDescription(string2);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74257s0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74257s0 = 256L;
        }
        m11684b0();
    }
}
