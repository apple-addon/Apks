package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.r6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22617r6 extends AbstractC22600q6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f75068o0;

    /* JADX INFO: renamed from: h0 */
    public final PageHeaderActionButton f75069h0;

    /* JADX INFO: renamed from: i0 */
    public final TintableImageView f75070i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f75071j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f75072k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f75073l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnClickListenerC6669b f75074m0;

    /* JADX INFO: renamed from: n0 */
    public long f75075n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75068o0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 8);
        sparseIntArray.put(R.id.duration, 9);
        sparseIntArray.put(R.id.meta_data_container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22617r6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f75068o0);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[5];
        ImageView imageView = (ImageView) objArrM11671C[2];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        super(interfaceC8877f, view, relativeLayout, customTextView, customTextView2, customTextView3, imageView, customImageView);
        this.f75075n0 = -1L;
        this.f74970X.setTag(null);
        this.f74971Y.setTag(null);
        this.f74972Z.setTag(null);
        this.f74973a0.setTag(null);
        this.f74974b0.setTag(null);
        this.f74975c0.setTag(null);
        PageHeaderActionButton pageHeaderActionButton = (PageHeaderActionButton) objArrM11671C[6];
        this.f75069h0 = pageHeaderActionButton;
        pageHeaderActionButton.setTag(null);
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[7];
        this.f75070i0 = tintableImageView;
        tintableImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75071j0 = new ViewOnClickListenerC6669b(this, 3);
        this.f75072k0 = new ViewOnClickListenerC6669b(this, 1);
        this.f75073l0 = new ViewOnClickListenerC6669b(this, 4);
        this.f75074m0 = new ViewOnClickListenerC6669b(this, 2);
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
                this.f75075n0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f75075n0 |= 16;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f75075n0 |= 32;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f75075n0 |= 64;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f75075n0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f74976d0;
            CollectionItemView collectionItemView = this.f74977e0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo15840b(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R1 = this.f74976d0;
            int i11 = this.f74979g0;
            CollectionItemView collectionItemView2 = this.f74977e0;
            if (interfaceC11571R1 != null) {
                interfaceC11571R1.mo2737z(i11, view, collectionItemView2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            InterfaceC11571R0 interfaceC11571R2 = this.f74976d0;
            CollectionItemView collectionItemView3 = this.f74977e0;
            if (interfaceC11571R2 != null) {
                interfaceC11571R2.mo15847t(view, collectionItemView3);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R3 = this.f74976d0;
        CollectionItemView collectionItemView4 = this.f74977e0;
        if (interfaceC11571R3 != null) {
            interfaceC11571R3.mo15841f(view, collectionItemView4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f74978f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75075n0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74979g0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75075n0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74977e0 = collectionItemView;
            synchronized (this) {
                this.f75075n0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74976d0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f75075n0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027 A[PHI: r2
      0x0027: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x0015, B:13:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        String title;
        String subTitle;
        String str;
        String secondarySubTitle;
        Spanned spannedFromHtml;
        boolean z11;
        synchronized (this) {
            j10 = this.f75075n0;
            this.f75075n0 = 0L;
        }
        boolean z12 = this.f74978f0;
        CollectionItemView collectionItemView = this.f74977e0;
        long j11 = j10 & 258;
        boolean z13 = false;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z12 ? 16384L : 8192L;
            }
            if (z12) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        Spanned spannedFromHtml2 = null;
        if ((497 & j10) != 0) {
            long j12 = j10 & 321;
            if (j12 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z11 = subTitle == null;
                if (j12 != 0) {
                    j10 |= z11 ? 1024L : 512L;
                }
            } else {
                z11 = false;
                subTitle = null;
            }
            title = ((j10 & 289) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            String imageUrl = ((j10 & 273) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            long j13 = j10 & 385;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z13 = secondarySubTitle == null;
                if (j13 != 0) {
                    j10 |= z13 ? 4096L : 2048L;
                }
                z10 = z13;
            } else {
                z10 = false;
                secondarySubTitle = null;
            }
            z13 = z11;
            str = imageUrl;
        } else {
            z10 = false;
            title = null;
            subTitle = null;
            str = null;
            secondarySubTitle = null;
        }
        long j14 = j10 & 321;
        if (j14 != 0) {
            if (z13) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        } else {
            spannedFromHtml = null;
        }
        long j15 = 385 & j10;
        if (j15 != 0) {
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml2 = Html.fromHtml(secondarySubTitle);
        }
        Spanned spanned = spannedFromHtml2;
        if ((289 & j10) != 0) {
            C2177e.m3548a(this.f74971Y, title);
        }
        if ((256 & j10) != 0) {
            this.f74972Z.setOnClickListener(this.f75074m0);
            this.f74974b0.setOnClickListener(this.f75072k0);
            this.f75069h0.setOnClickListener(this.f75071j0);
            this.f75070i0.setOnClickListener(this.f75073l0);
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f74972Z, spannedFromHtml);
        }
        if (j15 != 0) {
            C2177e.m3548a(this.f74973a0, spanned);
        }
        if ((j10 & 273) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74975c0, str, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if ((258 & j10) != 0) {
            this.f75069h0.setVisibility(i10);
        }
        if ((j10 & 257) != 0) {
            AbstractC11598a.m15881a(this.f75069h0, collectionItemView, null, null, false, false, false, 0, false, false, false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75075n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75075n0 = 256L;
        }
        m11684b0();
    }
}
