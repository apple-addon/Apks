package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.EditorialImageType;
import java.text.DateFormat;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.l6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22515l6 extends AbstractC22008I2 {

    /* JADX INFO: renamed from: e0 */
    public static final ViewDataBinding.C8869f f74567e0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22532m6 f74568c0;

    /* JADX INFO: renamed from: d0 */
    public long f74569d0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f74567e0 = c8869f;
        c8869f.m11700a(0, new String[]{"header_page_b_common"}, new int[]{3}, new int[]{R.layout.header_page_b_common});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22515l6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, f74567e0, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (CustomImageView) objArrM11671C[2], (CustomImageView) objArrM11671C[1]);
        this.f74569d0 = -1L;
        ((LinearLayout) this.f71850Z).setTag(null);
        ((CustomImageView) this.f71851a0).setTag(null);
        ((CustomImageView) this.f71848X).setTag(null);
        AbstractC22532m6 abstractC22532m6 = (AbstractC22532m6) objArrM11671C[3];
        this.f74568c0 = abstractC22532m6;
        if (abstractC22532m6 != null) {
            abstractC22532m6.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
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
                this.f74569d0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74569d0 |= 2;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f74569d0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(1, collectionItemView);
            this.f71849Y = collectionItemView;
            synchronized (this) {
                this.f74569d0 |= 2;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71852b0 = (C11931r) obj;
        synchronized (this) {
            this.f74569d0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        String imageUrlWithEditorialType;
        String imageUrl;
        boolean z12;
        int contentType;
        boolean z13;
        int i12;
        synchronized (this) {
            j10 = this.f74569d0;
            this.f74569d0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f71849Y;
        C11931r c11931r = (C11931r) this.f71852b0;
        if ((27 & j10) != 0) {
            long j13 = j10 & 19;
            if (j13 != 0) {
                boolean z14 = collectionItemView instanceof Editor;
                z11 = !z14;
                if (j13 != 0) {
                    j10 = !z14 ? j10 | 1024 : j10 | 512;
                }
            } else {
                z11 = false;
            }
            long j14 = j10 & 18;
            if (j14 != 0) {
                DateFormat dateFormat = C21972G0.f71679a;
                j12 = 26;
                z10 = (collectionItemView.getContentType() == 10 || collectionItemView.getContentType() == 12 || collectionItemView.getContentType() == 6 || collectionItemView.getContentType() == 11) ? false : true;
                i11 = collectionItemView.getTitle() == null ? 8 : 0;
                j11 = 18;
                imageUrlWithEditorialType = collectionItemView.getImageUrlWithEditorialType(EditorialImageType.BANNER_UBER, EditorialImageType.SUBSCRIPTION_COVER);
                boolean z15 = imageUrlWithEditorialType == null;
                if (j14 != 0) {
                    j10 |= z15 ? 4096L : 2048L;
                }
                i10 = z15 ? 8 : 0;
            } else {
                j11 = 18;
                j12 = 26;
                i10 = 0;
                z10 = false;
                i11 = 0;
                imageUrlWithEditorialType = null;
            }
            imageUrl = ((j10 & j12) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
        } else {
            j11 = 18;
            j12 = 26;
            i10 = 0;
            z10 = false;
            i11 = 0;
            z11 = false;
            imageUrlWithEditorialType = null;
            imageUrl = null;
        }
        if ((j10 & 512) == 0) {
            z12 = false;
        } else {
            Editor editor = collectionItemView != null ? (Editor) collectionItemView : null;
            m11695n0(0, editor);
            if ((editor != null ? editor.getBrandType() : null) != Editor.BrandType.SHOW) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        long j15 = j10 & 19;
        if (j15 != 0) {
            if (z11) {
                z12 = true;
            }
            if (j15 != 0) {
                j10 = z12 ? j10 | 16384 : j10 | 8192;
            }
        } else {
            z12 = false;
        }
        long j16 = j10 & 16384;
        if (j16 != 0) {
            contentType = collectionItemView != null ? collectionItemView.getContentType() : 0;
            z13 = contentType == 11;
            if (j16 != 0) {
                j10 = z13 ? j10 | 64 : j10 | 32;
            }
        } else {
            contentType = 0;
            z13 = false;
        }
        boolean z16 = (j10 & 32) != 0 && contentType == 12;
        if ((j10 & 16384) == 0) {
            z16 = false;
        } else if (z13) {
            z16 = true;
        }
        long j17 = j10 & 19;
        if (j17 != 0) {
            if (!z12) {
                z16 = false;
            }
            if (j17 != 0) {
                j10 |= z16 ? 256L : 128L;
            }
            i12 = z16 ? 0 : 8;
        } else {
            i12 = 0;
        }
        if ((j10 & 19) != 0) {
            ((CustomImageView) this.f71851a0).setVisibility(i12);
        }
        if ((j10 & j12) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f71851a0, imageUrl, null, EnumC19326a.SPECIFIC_RECTANGLE, EnumC12444i0.CIRCLE, null, null, null, 0.0f, null);
        }
        if ((16 & j10) != 0) {
            ((CustomImageView) this.f71848X).setGradientMask(true);
            this.f74568c0.mo28984q0(true);
        }
        if ((j10 & j11) != 0) {
            ((CustomImageView) this.f71848X).setVisibility(i10);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f71848X, imageUrlWithEditorialType, collectionItemView, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
            this.f74568c0.f31017d.setVisibility(i11);
            this.f74568c0.mo28982o0(collectionItemView);
            this.f74568c0.mo28985r0(z10);
        }
        if ((j10 & 20) != 0) {
            this.f74568c0.mo28983p0(c11931r);
        }
        this.f74568c0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74569d0 != 0) {
                    return true;
                }
                return this.f74568c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74569d0 = 16L;
        }
        this.f74568c0.mo11697x();
        m11684b0();
    }
}
