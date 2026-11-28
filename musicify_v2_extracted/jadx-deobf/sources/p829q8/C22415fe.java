package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.fe */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22415fe extends AbstractC22738y8 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: l0 */
    public static final SparseIntArray f74082l0;

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f74083f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f74084g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnLongClickListenerC6670c f74085h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f74086i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f74087j0;

    /* JADX INFO: renamed from: k0 */
    public long f74088k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74082l0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22415fe(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, f74082l0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[5];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        super(view, (ImageView) objArrM11671C[2], interfaceC8877f, (CustomImageView) objArrM11671C[1], customTextView, customTextView2, customTextView3);
        this.f74088k0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((CustomTextView) this.f75648a0).setTag(null);
        ((CustomTextView) this.f75647Z).setTag(null);
        ((CustomTextView) this.f75649b0).setTag(null);
        ((ImageView) this.f75650c0).setTag(null);
        ((CustomImageView) this.f75651d0).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f74083f0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[6];
        this.f74084g0 = customTextView4;
        customTextView4.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74085h0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f74086i0 = new ViewOnClickListenerC6669b(this, 3);
        this.f74087j0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f74088k0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74088k0 |= 8;
            }
            return true;
        }
        if (i11 == 370) {
            synchronized (this) {
                this.f74088k0 |= 16;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f74088k0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f75645X;
            int i11 = this.f75646Y;
            CollectionItemView collectionItemView = this.f75652e0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f75645X;
        CollectionItemView collectionItemView2 = this.f75652e0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15840b(view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75645X;
        int i10 = this.f75646Y;
        CollectionItemView collectionItemView = this.f75652e0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f75646Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74088k0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f75652e0 = collectionItemView;
            synchronized (this) {
                this.f74088k0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f75645X = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74088k0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float f10;
        long j11;
        long j12;
        String str;
        String str2;
        String secondarySubTitle;
        String str3;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        int i11;
        boolean z11;
        String subTitle;
        synchronized (this) {
            j10 = this.f74088k0;
            this.f74088k0 = 0L;
        }
        CollectionItemView collectionItemView = this.f75652e0;
        Spanned spannedFromHtml2 = null;
        boolean z12 = false;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            long j13 = j10 & 81;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z11 = secondarySubTitle == null;
                boolean z13 = secondarySubTitle != null;
                if (j13 != 0) {
                    j10 |= z11 ? 1024L : 512L;
                }
                if ((j10 & 81) != 0) {
                    j10 |= z13 ? 256L : 128L;
                }
                i11 = z13 ? 0 : 8;
            } else {
                secondarySubTitle = null;
                i11 = 0;
                z11 = false;
            }
            String title = ((j10 & 97) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            String imageUrl = ((j10 & 73) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            long j14 = j10 & 65;
            if (j14 != 0) {
                if (collectionItemView != null) {
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                    subTitle = collectionItemView.getSubTitle();
                } else {
                    subTitle = null;
                }
                z12 = subTitle == null;
                if (j14 != 0) {
                    j10 |= z12 ? 4096L : 2048L;
                }
                f10 = imageAspectRatio;
                j11 = 0;
                i10 = i11;
                z10 = z12;
                z12 = z11;
                str = title;
                j12 = 65;
                str2 = subTitle;
                str3 = imageUrl;
            } else {
                f10 = 0.0f;
                j11 = 0;
                i10 = i11;
                z10 = false;
                z12 = z11;
                str3 = imageUrl;
                str2 = null;
                str = title;
                j12 = 65;
            }
        } else {
            f10 = 0.0f;
            j11 = 0;
            j12 = 65;
            str = null;
            str2 = null;
            secondarySubTitle = null;
            str3 = null;
            i10 = 0;
            z10 = false;
        }
        long j15 = 81 & j10;
        if (j15 != j11) {
            if (z12) {
                secondarySubTitle = "";
            }
            spannedFromHtml = Html.fromHtml(secondarySubTitle);
        } else {
            spannedFromHtml = null;
        }
        long j16 = j10 & j12;
        if (j16 != j11) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str2);
        }
        if (j15 != j11) {
            C2177e.m3548a((CustomTextView) this.f75648a0, spannedFromHtml);
            ((CustomTextView) this.f75648a0).setVisibility(i10);
        }
        if (j16 != j11) {
            C2177e.m3548a((CustomTextView) this.f75647Z, spannedFromHtml2);
            ((CustomImageView) this.f75651d0).setAspectRatio(f10);
            this.f31023k.mo11711p().m28826E(this.f74084g0, collectionItemView);
        }
        if ((j10 & 97) != j11) {
            C2177e.m3548a((CustomTextView) this.f75649b0, str);
        }
        if ((64 & j10) != j11) {
            ((ImageView) this.f75650c0).setOnClickListener(this.f74086i0);
            this.f74083f0.setOnClickListener(this.f74087j0);
            this.f74083f0.setOnLongClickListener(this.f74085h0);
        }
        if ((j10 & 73) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f75651d0, str3, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74088k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74088k0 = 64L;
        }
        m11684b0();
    }
}
