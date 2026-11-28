package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.T7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22199T7 extends AbstractC22182S7 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f72882k0;

    /* JADX INFO: renamed from: c0 */
    public final RelativeLayout f72883c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f72884d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f72885e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f72886f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f72887g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnLongClickListenerC6670c f72888h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f72889i0;

    /* JADX INFO: renamed from: j0 */
    public long f72890j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72882k0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_text_container, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22199T7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, f72882k0);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        super(interfaceC8877f, view, customImageView);
        this.f72890j0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((CustomImageView) this.f72795b0).setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f72883c0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f72884d0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f72885e0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f72886f0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[5];
        this.f72887g0 = customTextView4;
        customTextView4.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72888h0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f72889i0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f72890j0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72890j0 |= 16;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72890j0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72890j0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72792Y;
        int i11 = this.f72793Z;
        CollectionItemView collectionItemView = this.f72791X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72792Y;
        int i10 = this.f72793Z;
        CollectionItemView collectionItemView = this.f72791X;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72793Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72890j0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72791X = collectionItemView;
            synchronized (this) {
                this.f72890j0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (402 == i10) {
            this.f72794a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72890j0 |= 4;
            }
            notifyPropertyChanged(402);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72792Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72890j0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8 A[PHI: r4
      0x00c8: PHI (r4v3 int) = (r4v2 int), (r4v25 int) binds: [B:52:0x00bb, B:56:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7 A[PHI: r4
      0x00f7: PHI (r4v5 int) = (r4v4 int), (r4v23 int) binds: [B:69:0x00e9, B:73:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String title;
        String subTitle;
        String imageUrl;
        int contentType;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        synchronized (this) {
            j10 = this.f72890j0;
            this.f72890j0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72791X;
        boolean z16 = this.f72794a0;
        Spanned spannedFromHtml = null;
        int i10 = 0;
        float imageAspectRatio = 0.0f;
        if ((245 & j10) != 0) {
            long j12 = j10 & 193;
            if (j12 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z11 = subTitle == null;
                if (j12 != 0) {
                    j10 = z11 ? j10 | 8192 : j10 | 4096;
                }
            } else {
                subTitle = null;
                z11 = false;
            }
            title = ((j10 & 161) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            imageUrl = ((j10 & 145) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            long j13 = j10 & 197;
            if (j13 != 0) {
                if (collectionItemView != null) {
                    contentType = collectionItemView.getContentType();
                    j11 = 0;
                } else {
                    j11 = 0;
                    contentType = 0;
                }
                z10 = contentType == 33;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 2097152 : j10 | 1048576;
                }
            } else {
                j11 = 0;
                contentType = 0;
                z10 = false;
            }
            if ((j10 & 129) != j11 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
        } else {
            j11 = 0;
            title = null;
            subTitle = null;
            imageUrl = null;
            contentType = 0;
            z10 = false;
            z11 = false;
        }
        float f10 = imageAspectRatio;
        if ((1048576 & j10) == j11) {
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
        if (j14 != j11) {
            if (z10) {
                z12 = true;
            }
            if (j14 != j11) {
                j10 = z12 ? j10 | 131072 : j10 | 65536;
            }
        } else {
            z12 = false;
        }
        if ((j10 & 65536) == j11) {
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
        if (j15 != j11) {
            if (z12) {
                z13 = true;
            }
            if (j15 != j11) {
                j10 = z13 ? j10 | 2048 : j10 | 1024;
            }
        } else {
            z13 = false;
        }
        long j16 = j10 & 1024;
        if (j16 != j11) {
            z14 = !z16;
            if (j16 != j11) {
                j10 = !z16 ? j10 | 512 : j10 | 256;
            }
        } else {
            z14 = false;
        }
        if ((j10 & 512) == j11) {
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
        if ((j10 & 1024) == j11 || !z14) {
            z15 = false;
        }
        long j17 = j10 & 197;
        if (j17 != j11) {
            if (z13) {
                z15 = true;
            }
            if (j17 != j11) {
                j10 = z15 ? j10 | 524288 : j10 | 262144;
            }
        } else {
            z15 = false;
        }
        if ((j10 & 262144) != j11) {
            if (collectionItemView != null) {
                subTitle = collectionItemView.getSubTitle();
            }
            z11 = subTitle == null;
            if ((j10 & 193) != j11) {
                j10 = z11 ? j10 | 8192 : j10 | 4096;
            }
        }
        long j18 = j10 & 197;
        if (j18 != j11) {
            boolean z17 = z15 ? true : z11;
            if (j18 != j11) {
                j10 |= z17 ? 32768L : 16384L;
            }
            if (z17) {
                i10 = 8;
            }
        }
        int i11 = i10;
        long j19 = j10 & 193;
        if (j19 != j11) {
            if (z11) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        }
        Spanned spanned = spannedFromHtml;
        if ((j10 & 145) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f72795b0, imageUrl, collectionItemView, null, EnumC12444i0.CIRCLE, null, null, null, 0.0f, null);
        }
        if ((j10 & 129) != j11) {
            this.f31023k.mo11711p().mo16512v((CustomImageView) this.f72795b0, f10, collectionItemView);
            this.f31023k.mo11711p().m28826E(this.f72886f0, collectionItemView);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            c22245w2Mo11711p.m28831J(this.f72887g0, collectionItemView);
        }
        if ((j10 & 128) != j11) {
            this.f72883c0.setOnClickListener(this.f72889i0);
            this.f72883c0.setOnLongClickListener(this.f72888h0);
        }
        if ((j10 & 161) != j11) {
            C2177e.m3548a(this.f72884d0, title);
        }
        if (j19 != j11) {
            C2177e.m3548a(this.f72885e0, spanned);
        }
        if ((j10 & 197) != j11) {
            this.f72885e0.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72890j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72890j0 = 128L;
        }
        m11684b0();
    }
}
