package p338q8;

import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.model.CollectionItemView;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A6 extends AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f69541a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f69541a0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f69541a0 |= 2;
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
        this.f72576Z = collectionItemView;
        synchronized (this) {
            this.f69541a0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69541a0;
            this.f69541a0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f72576Z;
        long j11 = j10 & 7;
        String imageUrl = (j11 == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
        if (j11 != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f72574X, imageUrl, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69541a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69541a0 = 4L;
        }
        b0();
    }
}
