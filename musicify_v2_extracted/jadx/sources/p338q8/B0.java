package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 extends A0 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final ViewDataBinding.f f69582i0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final FrameLayout f69583d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Ua f69584e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f69585f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Ya f69586g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69587h0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f69582i0 = fVar;
        fVar.a(3, new String[]{"paragraph_a2_body_layout"}, new int[]{5}, new int[]{R.layout.paragraph_a2_body_layout});
        fVar.a(4, new String[]{"paragraph_a2_description_layout"}, new int[]{6}, new int[]{R.layout.paragraph_a2_description_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public B0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f69582i0, null);
        super(fVar, view, (View) objArrC[1], (CustomTextView) objArrC[2]);
        this.f69587h0 = -1L;
        k(InterfaceC6171w0.class);
        this.f69520X.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[3];
        this.f69583d0 = frameLayout;
        frameLayout.setTag(null);
        Ua ua2 = (Ua) objArrC[5];
        this.f69584e0 = ua2;
        if (ua2 != null) {
            ua2.l = this;
        }
        FrameLayout frameLayout2 = (FrameLayout) objArrC[4];
        this.f69585f0 = frameLayout2;
        frameLayout2.setTag(null);
        Ya ya2 = (Ya) objArrC[6];
        this.f69586g0 = ya2;
        if (ya2 != null) {
            ya2.l = this;
        }
        this.f69521Y.setTag(null);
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
            this.f69587h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            this.f69524b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69587h0 |= 2;
            }
            notifyPropertyChanged(BR.hideEllipse);
            b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f69587h0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69523a0 = (R0) obj;
            synchronized (this) {
                this.f69587h0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (174 == i10) {
            this.f69525c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69587h0 |= 16;
            }
            notifyPropertyChanged(BR.hideSeparator);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f69522Z = collectionItemView;
        synchronized (this) {
            this.f69587h0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69587h0;
            this.f69587h0 = 0L;
        }
        boolean z10 = this.f69524b0;
        R0 r10 = this.f69523a0;
        boolean z11 = this.f69525c0;
        CollectionItemView collectionItemView = this.f69522Z;
        long j11 = j10 & 49;
        if (j11 != 0 && j11 != 0) {
            j10 = z11 ? j10 | 128 : j10 | 64;
        }
        long j12 = 33 & j10;
        int i10 = 0;
        int iB = (64 & j10) != 0 ? G0.b(collectionItemView) : 0;
        long j13 = 49 & j10;
        if (j13 != 0) {
            i10 = z11 ? 8 : iB;
        }
        if (j13 != 0) {
            this.f69520X.setVisibility(i10);
        }
        if (j12 != 0) {
            FrameLayout frameLayout = this.f69583d0;
            frameLayout.getLayoutParams().width = f1.o(frameLayout.getContext().getResources().getInteger(R.integer.grid_b_column_count), 2);
            this.f69584e0.o0(collectionItemView);
            FrameLayout frameLayout2 = this.f69585f0;
            int integer = frameLayout2.getContext().getResources().getInteger(R.integer.grid_b_column_count);
            frameLayout2.getLayoutParams().width = frameLayout2.getContext().getResources().getDimensionPixelSize(R.dimen.endMargin) + frameLayout2.getContext().getResources().getDimensionPixelSize(R.dimen.middleMargin) + f1.o(integer, integer - 2);
            this.f69586g0.o0(collectionItemView);
            this.f30570k.p().c(this.f69521Y, collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f69584e0.p0(r10);
            this.f69586g0.p0(r10);
        }
        if ((34 & j10) != 0) {
            this.f69584e0.q0(z10);
            this.f69586g0.getClass();
        }
        if ((48 & j10) != 0) {
            this.f69584e0.getClass();
            this.f69586g0.getClass();
        }
        if ((j10 & 36) != 0) {
            this.f69584e0.getClass();
            this.f69586g0.getClass();
        }
        this.f69584e0.m();
        this.f69586g0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69587h0 != 0) {
                    return true;
                }
                return this.f69584e0.v() || this.f69586g0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69587h0 = 32L;
        }
        this.f69584e0.x();
        this.f69586g0.x();
        b0();
    }
}
