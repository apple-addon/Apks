package p338q8;

import I2.e;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.h9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5927h9 extends AbstractC5910g9 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72543d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72543d0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72543d0 |= 2;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72543d0 |= 4;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72543d0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f72434b0 = collectionItemView;
        synchronized (this) {
            this.f72543d0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        String imageUrl;
        synchronized (this) {
            j10 = this.f72543d0;
            this.f72543d0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72434b0;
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
            e.a(this.f72430X, title);
        }
        if ((21 & j10) != 0) {
            e.a(this.f72432Z, str);
        }
        if ((j10 & 19) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72433a0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72543d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72543d0 = 16L;
        }
        b0();
    }
}
