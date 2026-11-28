package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.ka, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5978ka extends AbstractC5817b1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f72805c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final M5 f72806a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72807b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f72805c0 = fVar;
        fVar.a(0, new String[]{"grid_a_c"}, new int[]{1}, new int[]{R.layout.grid_a_c});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5978ka(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f72805c0, null);
        this.f72807b0 = -1L;
        M5 m10 = (M5) objArrC[1];
        this.f72806a0 = m10;
        if (m10 != null) {
            m10.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72807b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (235 == i10) {
            ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72807b0 |= 2;
            }
            notifyPropertyChanged(BR.isLaunchAsLibraryItem);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72807b0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f72807b0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (294 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f72807b0 |= 16;
            }
            notifyPropertyChanged(BR.moduleFcKind);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f71884X = collectionItemView;
        synchronized (this) {
            this.f72807b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72807b0;
            this.f72807b0 = 0L;
        }
        int i10 = this.f71886Z;
        R0 r10 = this.f71885Y;
        CollectionItemView collectionItemView = this.f71884X;
        long j11 = 34 & j10;
        long j12 = 36 & j10;
        long j13 = 40 & j10;
        long j14 = 48 & j10;
        if ((j10 & 33) != 0) {
            this.f72806a0.o0(collectionItemView);
        }
        if (j13 != 0) {
            this.f72806a0.p0(r10);
        }
        if (j11 != 0) {
            this.f72806a0.getClass();
        }
        if (j14 != 0) {
            this.f72806a0.getClass();
        }
        if (j12 != 0) {
            this.f72806a0.setPosition(i10);
        }
        this.f72806a0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72807b0 != 0) {
                    return true;
                }
                return this.f72806a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72807b0 = 32L;
        }
        this.f72806a0.x();
        b0();
    }
}
