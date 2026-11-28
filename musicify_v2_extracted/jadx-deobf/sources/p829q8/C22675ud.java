package p829q8;

import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.ud */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22675ud extends AbstractC22641sd {

    /* JADX INFO: renamed from: Z */
    public long f75366Z;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75366Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        mo29042o0((CollectionItemView) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75366Z;
            this.f75366Z = 0L;
        }
        CollectionItemView collectionItemView = this.f75195Y;
        if ((j10 & 3) != 0) {
            this.f31023k.mo11711p().m28829H(this.f75194X, collectionItemView);
            this.f31023k.mo11711p().mo18848d(this.f75194X, collectionItemView, false);
        }
    }

    @Override // p829q8.AbstractC22641sd
    /* JADX INFO: renamed from: o0 */
    public final void mo29042o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f75195Y = collectionItemView;
        synchronized (this) {
            this.f75366Z |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75366Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75366Z = 2L;
        }
        m11684b0();
    }
}
