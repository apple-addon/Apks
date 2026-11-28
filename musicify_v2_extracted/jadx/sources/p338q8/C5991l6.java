package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.r;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.EditorialImageType;
import java.text.DateFormat;
import p199j7.a;

/* JADX INFO: renamed from: q8.l6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5991l6 extends I2 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ViewDataBinding.f f72859e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AbstractC6008m6 f72860c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72861d0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f72859e0 = fVar;
        fVar.a(0, new String[]{"header_page_b_common"}, new int[]{3}, new int[]{R.layout.header_page_b_common});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5991l6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f72859e0, null);
        super(fVar, view, (LinearLayout) objArrC[0], (CustomImageView) objArrC[2], (CustomImageView) objArrC[1]);
        this.f72861d0 = -1L;
        ((LinearLayout) this.f70142Z).setTag(null);
        ((CustomImageView) this.f70143a0).setTag(null);
        ((CustomImageView) this.f70140X).setTag(null);
        AbstractC6008m6 abstractC6008m6 = (AbstractC6008m6) objArrC[3];
        this.f72860c0 = abstractC6008m6;
        if (abstractC6008m6 != null) {
            abstractC6008m6.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72861d0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72861d0 |= 2;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f72861d0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(1, collectionItemView);
            this.f70141Y = collectionItemView;
            synchronized (this) {
                this.f72861d0 |= 2;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f70144b0 = (r) obj;
        synchronized (this) {
            this.f72861d0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f72861d0;
            this.f72861d0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f70141Y;
        r rVar = (r) this.f70144b0;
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
                DateFormat dateFormat = G0.f69971a;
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
            n0(0, editor);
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
            ((CustomImageView) this.f70143a0).setVisibility(i12);
        }
        if ((j10 & j12) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f70143a0, imageUrl, null, a.SPECIFIC_RECTANGLE, EnumC3607i0.CIRCLE, null, null, null, 0.0f, null);
        }
        if ((16 & j10) != 0) {
            ((CustomImageView) this.f70140X).setGradientMask(true);
            this.f72860c0.q0(true);
        }
        if ((j10 & j11) != 0) {
            ((CustomImageView) this.f70140X).setVisibility(i10);
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f70140X, imageUrlWithEditorialType, collectionItemView, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
            this.f72860c0.f30564d.setVisibility(i11);
            this.f72860c0.o0(collectionItemView);
            this.f72860c0.r0(z10);
        }
        if ((j10 & 20) != 0) {
            this.f72860c0.p0(rVar);
        }
        this.f72860c0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72861d0 != 0) {
                    return true;
                }
                return this.f72860c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72861d0 = 16L;
        }
        this.f72860c0.x();
        b0();
    }
}
