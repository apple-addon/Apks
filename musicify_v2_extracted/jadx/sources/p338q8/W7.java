package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W7 extends AbstractC5817b1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f71435c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final U7 f71436a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71437b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f71435c0 = fVar;
        fVar.a(0, new String[]{"large_list_d_multiroom"}, new int[]{1}, new int[]{R.layout.large_list_d_multiroom});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f71435c0, null);
        this.f71437b0 = -1L;
        U7 u9 = (U7) objArrC[1];
        this.f71436a0 = u9;
        if (u9 != null) {
            u9.l = this;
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
            this.f71437b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f71437b0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71437b0 |= 4;
            }
            notifyPropertyChanged(336);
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
            this.f71437b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71437b0;
            this.f71437b0 = 0L;
        }
        R0 r10 = this.f71885Y;
        int i10 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        long j11 = 10 & j10;
        long j12 = 12 & j10;
        if ((9 & j10) != 0) {
            this.f71436a0.o0(collectionItemView);
        }
        if (j11 != 0) {
            this.f71436a0.p0(r10);
        }
        if ((j10 & 8) != 0) {
            this.f71436a0.q0(true);
        }
        if (j12 != 0) {
            this.f71436a0.setPosition(i10);
        }
        this.f71436a0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71437b0 != 0) {
                    return true;
                }
                return this.f71436a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71437b0 = 8L;
        }
        this.f71436a0.x();
        b0();
    }
}
