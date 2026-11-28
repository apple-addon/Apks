package p829q8;

import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.wd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22709wd extends AbstractC22692vd {

    /* JADX INFO: renamed from: Y */
    public long f75504Y;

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
            this.f75504Y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        this.f75423X = (CollectionItemView) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f75504Y = 0L;
        }
    }

    @Override // p829q8.AbstractC22692vd
    /* JADX INFO: renamed from: o0 */
    public final void mo29067o0(CollectionItemView collectionItemView) {
        this.f75423X = collectionItemView;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75504Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75504Y = 2L;
        }
        m11684b0();
    }
}
