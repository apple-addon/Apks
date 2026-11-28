package p338q8;

import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.ud, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6150ud extends AbstractC6116sd {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73658Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73658Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        o0((CollectionItemView) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73658Z;
            this.f73658Z = 0L;
        }
        CollectionItemView collectionItemView = this.f73487Y;
        if ((j10 & 3) != 0) {
            this.f30570k.p().H(this.f73486X, collectionItemView);
            this.f30570k.p().d(this.f73486X, collectionItemView, false);
        }
    }

    @Override // p338q8.AbstractC6116sd
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f73487Y = collectionItemView;
        synchronized (this) {
            this.f73658Z |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73658Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73658Z = 2L;
        }
        b0();
    }
}
