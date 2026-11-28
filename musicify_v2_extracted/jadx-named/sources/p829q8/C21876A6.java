package p829q8;

import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.model.CollectionItemView;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.A6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21876A6 extends AbstractC22455i0 {

    /* JADX INFO: renamed from: a0 */
    public long f71249a0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71249a0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f71249a0 |= 2;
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
        this.f74284Z = collectionItemView;
        synchronized (this) {
            this.f71249a0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71249a0;
            this.f71249a0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f74284Z;
        long j11 = j10 & 7;
        String imageUrl = (j11 == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
        if (j11 != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f74282X, imageUrl, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71249a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71249a0 = 4L;
        }
        m11684b0();
    }
}
