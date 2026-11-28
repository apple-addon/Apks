package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.n7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22550n7 extends AbstractC22559o {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f74753c0;

    /* JADX INFO: renamed from: b0 */
    public long f74754b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74753c0 = sparseIntArray;
        sparseIntArray.put(R.id.main_view, 4);
        sparseIntArray.put(R.id.logo, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74754b0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74754b0 |= 4;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f74754b0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74754b0 |= 16;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f74754b0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74803a0 = collectionItemView;
        synchronized (this) {
            this.f74754b0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String title;
        String subTitle;
        String imageUrl;
        String[] imageUrls;
        Spanned spanned;
        float f10;
        synchronized (this) {
            j10 = this.f74754b0;
            this.f74754b0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f74803a0;
        boolean z10 = false;
        Spanned spannedFromHtml = null;
        float imageAspectRatio = 0.0f;
        if ((125 & j10) != 0) {
            long j11 = j10 & 97;
            if (j11 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z10 = subTitle == null;
                if (j11 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
            } else {
                subTitle = null;
            }
            title = ((j10 & 81) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            if ((j10 & 77) == 0 || collectionItemView == null) {
                imageUrl = null;
                imageUrls = null;
            } else {
                imageUrl = collectionItemView.getImageUrl();
                imageUrls = collectionItemView.getImageUrls();
            }
            if ((j10 & 65) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
        } else {
            title = null;
            subTitle = null;
            imageUrl = null;
            imageUrls = null;
        }
        long j12 = 97 & j10;
        if (j12 != 0) {
            if (z10) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        }
        if ((77 & j10) != 0) {
            f10 = imageAspectRatio;
            spanned = spannedFromHtml;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f74800X, imageUrl, collectionItemView, null, EnumC12444i0.SQUARE, imageUrls, null, null, 0.0f, null);
        } else {
            spanned = spannedFromHtml;
            f10 = imageAspectRatio;
        }
        if ((j10 & 65) != r4) {
            this.f31023k.mo11711p().mo16512v((CustomImageView) this.f74800X, f10, collectionItemView);
        }
        if ((j10 & 81) != 0) {
            C2177e.m3548a((CustomTextView) this.f74801Y, title);
        }
        if (j12 != 0) {
            C2177e.m3548a((CustomTextView) this.f74802Z, spanned);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74754b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74754b0 = 64L;
        }
        m11684b0();
    }
}
