package p338q8;

import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.wd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6184wd extends AbstractC6167vd {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73796Y;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73796Y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        this.f73715X = (CollectionItemView) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73796Y = 0L;
        }
    }

    @Override // p338q8.AbstractC6167vd
    public final void o0(CollectionItemView collectionItemView) {
        this.f73715X = collectionItemView;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73796Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73796Y = 2L;
        }
        b0();
    }
}
