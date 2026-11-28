package p829q8;

import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22576p extends AbstractC22559o {

    /* JADX INFO: renamed from: b0 */
    public long f74870b0;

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
            this.f74870b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f74802Z = (InterfaceC11571R0) obj;
            return true;
        }
        if (150 == i10) {
            return true;
        }
        if (24 == i10) {
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (105 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 == i10) {
            this.f74803a0 = (CollectionItemView) obj;
            return true;
        }
        if (232 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (256 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (107 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74870b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74870b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74870b0 = 512L;
        }
        m11684b0();
    }
}
