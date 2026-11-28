package p829q8;

import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.k7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22498k7 extends AbstractC22329b0 {

    /* JADX INFO: renamed from: Z */
    public long f74500Z;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74500Z |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74500Z |= 4;
            }
            return true;
        }
        if (i11 != 191) {
            return false;
        }
        synchronized (this) {
            this.f74500Z |= 8;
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
        this.f73591Y = collectionItemView;
        synchronized (this) {
            this.f74500Z |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String imageUrl;
        String[] imageUrls;
        synchronized (this) {
            j10 = this.f74500Z;
            this.f74500Z = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f73591Y;
        long j11 = j10 & 29;
        if (j11 == 0 || collectionItemView == null) {
            imageUrl = null;
            imageUrls = null;
        } else {
            imageUrl = collectionItemView.getImageUrl();
            imageUrls = collectionItemView.getImageUrls();
        }
        if (j11 != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f73590X, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74500Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74500Z = 16L;
        }
        m11684b0();
    }
}
