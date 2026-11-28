package p338q8;

import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.td, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6133td extends AbstractC6116sd {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73580Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73580Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        this.f73487Y = (CollectionItemView) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73580Z = 0L;
        }
    }

    @Override // p338q8.AbstractC6116sd
    public final void o0(CollectionItemView collectionItemView) {
        this.f73487Y = collectionItemView;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73580Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73580Z = 2L;
        }
        b0();
    }
}
