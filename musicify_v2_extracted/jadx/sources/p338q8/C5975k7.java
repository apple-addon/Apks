package p338q8;

import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.k7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5975k7 extends AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72792Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72792Z |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72792Z |= 4;
            }
            return true;
        }
        if (i11 != 191) {
            return false;
        }
        synchronized (this) {
            this.f72792Z |= 8;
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
        this.f71883Y = collectionItemView;
        synchronized (this) {
            this.f72792Z |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String imageUrl;
        String[] imageUrls;
        synchronized (this) {
            j10 = this.f72792Z;
            this.f72792Z = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f71883Y;
        long j11 = j10 & 29;
        if (j11 == 0 || collectionItemView == null) {
            imageUrl = null;
            imageUrls = null;
        } else {
            imageUrl = collectionItemView.getImageUrl();
            imageUrls = collectionItemView.getImageUrls();
        }
        if (j11 != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f71882X, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72792Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72792Z = 16L;
        }
        b0();
    }
}
