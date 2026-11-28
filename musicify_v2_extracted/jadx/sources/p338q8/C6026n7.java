package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.n7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6026n7 extends AbstractC6035o {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f73045c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73046b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73045c0 = sparseIntArray;
        sparseIntArray.put(R.id.main_view, 4);
        sparseIntArray.put(R.id.logo, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73046b0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73046b0 |= 4;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f73046b0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73046b0 |= 16;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f73046b0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f73095a0 = collectionItemView;
        synchronized (this) {
            this.f73046b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String title;
        String subTitle;
        String imageUrl;
        String[] imageUrls;
        Spanned spanned;
        float f10;
        synchronized (this) {
            j10 = this.f73046b0;
            this.f73046b0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f73095a0;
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
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f73092X, imageUrl, collectionItemView, null, EnumC3607i0.SQUARE, imageUrls, null, null, 0.0f, null);
        } else {
            spanned = spannedFromHtml;
            f10 = imageAspectRatio;
        }
        if ((j10 & 65) != r4) {
            this.f30570k.p().v((CustomImageView) this.f73092X, f10, collectionItemView);
        }
        if ((j10 & 81) != 0) {
            e.a((CustomTextView) this.f73093Y, title);
        }
        if (j12 != 0) {
            e.a((CustomTextView) this.f73094Z, spanned);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73046b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73046b0 = 64L;
        }
        b0();
    }
}
