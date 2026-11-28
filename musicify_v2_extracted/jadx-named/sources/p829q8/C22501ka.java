package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.ka */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22501ka extends AbstractC22330b1 {

    /* JADX INFO: renamed from: c0 */
    public static final ViewDataBinding.C8869f f74513c0;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22079M5 f74514a0;

    /* JADX INFO: renamed from: b0 */
    public long f74515b0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f74513c0 = c8869f;
        c8869f.m11700a(0, new String[]{"grid_a_c"}, new int[]{1}, new int[]{R.layout.grid_a_c});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22501ka(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f74513c0, null);
        this.f74515b0 = -1L;
        AbstractC22079M5 abstractC22079M5 = (AbstractC22079M5) objArrM11671C[1];
        this.f74514a0 = abstractC22079M5;
        if (abstractC22079M5 != null) {
            abstractC22079M5.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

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
            this.f74515b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (235 == i10) {
            ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74515b0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isLaunchAsLibraryItem);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74515b0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73593Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74515b0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (294 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f74515b0 |= 16;
            }
            notifyPropertyChanged(C13449BR.moduleFcKind);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f73592X = collectionItemView;
        synchronized (this) {
            this.f74515b0 |= 1;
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
            j10 = this.f74515b0;
            this.f74515b0 = 0L;
        }
        int i10 = this.f73594Z;
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        CollectionItemView collectionItemView = this.f73592X;
        long j11 = 34 & j10;
        long j12 = 36 & j10;
        long j13 = 40 & j10;
        long j14 = 48 & j10;
        if ((j10 & 33) != 0) {
            this.f74514a0.mo28673o0(collectionItemView);
        }
        if (j13 != 0) {
            this.f74514a0.mo28674p0(interfaceC11571R0);
        }
        if (j11 != 0) {
            this.f74514a0.getClass();
        }
        if (j14 != 0) {
            this.f74514a0.getClass();
        }
        if (j12 != 0) {
            this.f74514a0.setPosition(i10);
        }
        this.f74514a0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74515b0 != 0) {
                    return true;
                }
                return this.f74514a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74515b0 = 32L;
        }
        this.f74514a0.mo11697x();
        m11684b0();
    }
}
