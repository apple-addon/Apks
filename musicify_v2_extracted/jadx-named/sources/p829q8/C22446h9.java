package p829q8;

import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.h9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22446h9 extends AbstractC22428g9 {

    /* JADX INFO: renamed from: d0 */
    public long f74251d0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74251d0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74251d0 |= 2;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74251d0 |= 4;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f74251d0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74142b0 = collectionItemView;
        synchronized (this) {
            this.f74251d0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        String imageUrl;
        synchronized (this) {
            j10 = this.f74251d0;
            this.f74251d0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74142b0;
        String title = null;
        if ((31 & j10) != 0) {
            String subTitle = ((j10 & 25) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            imageUrl = ((j10 & 19) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 21) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            String str2 = title;
            title = subTitle;
            str = str2;
        } else {
            str = null;
            imageUrl = null;
        }
        if ((25 & j10) != 0) {
            C2177e.m3548a(this.f74138X, title);
        }
        if ((21 & j10) != 0) {
            C2177e.m3548a(this.f74140Z, str);
        }
        if ((j10 & 19) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74141a0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74251d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74251d0 = 16L;
        }
        m11684b0();
    }
}
