package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15557f1;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.V7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22233V7 extends AbstractC22216U7 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: d0 */
    public final RelativeLayout f73047d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f73048e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f73049f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f73050g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f73051h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f73052i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnLongClickListenerC6670c f73053j0;

    /* JADX INFO: renamed from: k0 */
    public long f73054k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22233V7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, null);
        super(view, (View) objArrM11671C[6], interfaceC8877f, (CustomImageView) objArrM11671C[1]);
        this.f73054k0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72951X.setTag(null);
        this.f72952Y.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f73047d0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f73048e0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f73049f0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f73050g0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[5];
        this.f73051h0 = customTextView4;
        customTextView4.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73052i0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73053j0 = new ViewOnLongClickListenerC6670c(this, 2);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73054k0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73054k0 |= 16;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73054k0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f73054k0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72954a0;
        int i11 = this.f72955b0;
        CollectionItemView collectionItemView = this.f72953Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72954a0;
        int i10 = this.f72955b0;
        CollectionItemView collectionItemView = this.f72953Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (92 == i10) {
            mo28788o0((CollectionItemView) obj);
            return true;
        }
        if (402 == i10) {
            mo28790q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo28789p0((InterfaceC11571R0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0135  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195 A[PHI: r2
      0x0195: PHI (r2v7 long) = (r2v6 long), (r2v10 long) binds: [B:128:0x017c, B:137:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7 A[PHI: r5
      0x00c7: PHI (r5v2 int) = (r5v1 int), (r5v25 int) binds: [B:52:0x00ba, B:56:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4 A[PHI: r5
      0x00f4: PHI (r5v4 int) = (r5v3 int), (r5v23 int) binds: [B:69:0x00e6, B:73:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String title;
        String imageUrl;
        long j11;
        float f10;
        int contentType;
        boolean z10;
        boolean z11;
        String subTitle;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10;
        Spanned spannedFromHtml;
        Spanned spanned;
        String subTitle2;
        boolean z16;
        synchronized (this) {
            j10 = this.f73054k0;
            this.f73054k0 = 0L;
        }
        int i11 = this.f72955b0;
        CollectionItemView collectionItemView = this.f72953Z;
        boolean z17 = this.f72956c0;
        float imageAspectRatio = 0.0f;
        if ((245 & j10) != 0) {
            long j12 = j10 & 193;
            if (j12 != 0) {
                subTitle2 = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z16 = subTitle2 == null;
                if (j12 != 0) {
                    j10 = z16 ? j10 | 8192 : j10 | 4096;
                }
            } else {
                subTitle2 = null;
                z16 = false;
            }
            title = ((j10 & 161) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            imageUrl = ((j10 & 145) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            long j13 = j10 & 197;
            if (j13 != 0) {
                contentType = collectionItemView != null ? collectionItemView.getContentType() : 0;
                z10 = contentType == 33;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 2097152 : j10 | 1048576;
                }
            } else {
                contentType = 0;
                z10 = false;
            }
            if ((j10 & 129) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            f10 = imageAspectRatio;
            subTitle = subTitle2;
            z11 = z16;
            j11 = 129;
        } else {
            title = null;
            imageUrl = null;
            j11 = 129;
            f10 = 0.0f;
            contentType = 0;
            z10 = false;
            z11 = false;
            subTitle = null;
        }
        if ((1048576 & j10) == 0) {
            z12 = false;
        } else {
            if (collectionItemView != null) {
                contentType = collectionItemView.getContentType();
            }
            if (contentType == 6) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        long j14 = j10 & 197;
        if (j14 != 0) {
            if (z10) {
                z12 = true;
            }
            if (j14 != 0) {
                j10 = z12 ? j10 | 131072 : j10 | 65536;
            }
        } else {
            z12 = false;
        }
        if ((j10 & 65536) == 0) {
            z13 = false;
        } else {
            if (collectionItemView != null) {
                contentType = collectionItemView.getContentType();
            }
            if (contentType == 30) {
                z13 = true;
            } else {
                z13 = false;
            }
        }
        long j15 = j10 & 197;
        if (j15 != 0) {
            if (z12) {
                z13 = true;
            }
            if (j15 != 0) {
                j10 = z13 ? j10 | 2048 : j10 | 1024;
            }
        } else {
            z13 = false;
        }
        long j16 = j10 & 1024;
        if (j16 != 0) {
            z14 = !z17;
            if (j16 != 0) {
                j10 = !z17 ? j10 | 512 : j10 | 256;
            }
        } else {
            z14 = false;
        }
        if ((j10 & 512) == 0) {
            z15 = false;
        } else {
            if (collectionItemView != null) {
                contentType = collectionItemView.getContentType();
            }
            if (contentType == 9) {
                z15 = true;
            } else {
                z15 = false;
            }
        }
        if ((j10 & 1024) == 0 || !z14) {
            z15 = false;
        }
        long j17 = j10 & 197;
        if (j17 != 0) {
            if (z13) {
                z15 = true;
            }
            if (j17 != 0) {
                j10 = z15 ? j10 | 524288 : j10 | 262144;
            }
        } else {
            z15 = false;
        }
        if ((262144 & j10) != 0) {
            if (collectionItemView != null) {
                subTitle = collectionItemView.getSubTitle();
            }
            z11 = subTitle == null;
            if ((j10 & 193) != 0) {
                j10 = z11 ? j10 | 8192 : j10 | 4096;
            }
        }
        long j18 = j10 & 197;
        if (j18 == 0) {
            i10 = 0;
        } else {
            boolean z18 = z15 ? true : z11;
            if (j18 != 0) {
                j10 |= z18 ? 32768L : 16384L;
            }
            if (z18) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j19 = j10 & 193;
        if (j19 != 0) {
            if (z11) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        } else {
            spannedFromHtml = null;
        }
        if ((130 & j10) != 0) {
            this.f31023k.mo11711p().mo16523a(i11, this.f72951X, null);
        }
        if ((j10 & j11) != 0) {
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            CustomImageView customImageView = this.f72952Y;
            if (C15557f1.m19406j(customImageView.getContext())) {
                int iM19411o = C15557f1.m19411o(customImageView.getContext().getResources().getInteger(R.integer.grid_b_column_count), c22245w2Mo11711p.mo18849z());
                ViewGroup.LayoutParams layoutParams = customImageView.getLayoutParams();
                layoutParams.width = iM19411o;
                layoutParams.height = (int) (iM19411o / collectionItemView.getImageAspectRatio());
                customImageView.setLayoutParams(layoutParams);
            }
            this.f31023k.mo11711p().mo16512v(this.f72952Y, f10, collectionItemView);
            this.f31023k.mo11711p().m28826E(this.f73050g0, collectionItemView);
            C22245W2 c22245w2Mo11711p2 = this.f31023k.mo11711p();
            c22245w2Mo11711p2.m28831J(this.f73051h0, collectionItemView);
        }
        if ((j10 & 145) != 0) {
            spanned = spannedFromHtml;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72952Y, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            spanned = spannedFromHtml;
        }
        if ((128 & j10) != 0) {
            this.f73047d0.setOnClickListener(this.f73052i0);
            this.f73047d0.setOnLongClickListener(this.f73053j0);
        }
        if ((j10 & 161) != 0) {
            C2177e.m3548a(this.f73048e0, title);
        }
        if (j19 != 0) {
            C2177e.m3548a(this.f73049f0, spanned);
        }
        if ((j10 & 197) != 0) {
            this.f73049f0.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22216U7
    /* JADX INFO: renamed from: o0 */
    public final void mo28788o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72953Z = collectionItemView;
        synchronized (this) {
            this.f73054k0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22216U7
    /* JADX INFO: renamed from: p0 */
    public final void mo28789p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72954a0 = interfaceC11571R0;
        synchronized (this) {
            this.f73054k0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22216U7
    /* JADX INFO: renamed from: q0 */
    public final void mo28790q0(boolean z10) {
        this.f72956c0 = z10;
        synchronized (this) {
            this.f73054k0 |= 4;
        }
        notifyPropertyChanged(402);
        m11684b0();
    }

    @Override // p829q8.AbstractC22216U7
    public final void setPosition(int i10) {
        this.f72955b0 = i10;
        synchronized (this) {
            this.f73054k0 |= 2;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73054k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73054k0 = 128L;
        }
        m11684b0();
    }
}
