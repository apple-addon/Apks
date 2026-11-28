package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.sf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6118sf extends AbstractC6072q2 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f73492b0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final S6 f73493Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73494a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f73492b0 = fVar;
        fVar.a(0, new String[]{"header_section_b2"}, new int[]{1}, new int[]{R.layout.header_section_b2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6118sf(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f73492b0, null);
        this.f73494a0 = -1L;
        S6 s10 = (S6) objArrC[1];
        this.f73493Z = s10;
        if (s10 != null) {
            s10.l = this;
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
            this.f73494a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73242Y = (R0) obj;
            synchronized (this) {
                this.f73494a0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f73494a0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73241X = collectionItemView;
            synchronized (this) {
                this.f73494a0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (250 != i10) {
            return false;
        }
        ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f73494a0 |= 8;
        }
        notifyPropertyChanged(BR.isSeeAllInvisible);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73494a0;
            this.f73494a0 = 0L;
        }
        R0 r10 = this.f73242Y;
        CollectionItemView collectionItemView = this.f73241X;
        long j11 = 18 & j10;
        long j12 = 20 & j10;
        long j13 = 17 & j10;
        long j14 = 24 & j10;
        if ((j10 & 16) != 0) {
            this.f73493Z.o0(ViewDataBinding.p(this.f30564d, R.color.background_color));
            this.f73493Z.r0(this.f30564d.getResources().getDimension(R.dimen.default_padding));
        }
        if (j13 != 0) {
            this.f73493Z.p0(collectionItemView);
        }
        if (j11 != 0) {
            this.f73493Z.q0(r10);
        }
        if (j14 != 0) {
            this.f73493Z.getClass();
        }
        if (j12 != 0) {
            this.f73493Z.getClass();
        }
        this.f73493Z.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73494a0 != 0) {
                    return true;
                }
                return this.f73493Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73494a0 = 16L;
        }
        this.f73493Z.x();
        b0();
    }
}
