package p338q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.ab, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5810ab extends A0 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final ViewDataBinding.f f71846h0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final LinearLayout f71847d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Ua f71848e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Ya f71849f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71850g0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f71846h0 = fVar;
        fVar.a(3, new String[]{"paragraph_a2_body_layout", "paragraph_a2_description_layout"}, new int[]{4, 5}, new int[]{R.layout.paragraph_a2_body_layout, R.layout.paragraph_a2_description_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5810ab(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f71846h0, null);
        super(fVar, view, (View) objArrC[1], (CustomTextView) objArrC[2]);
        this.f71850g0 = -1L;
        k(InterfaceC6171w0.class);
        this.f69520X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f71847d0 = linearLayout;
        linearLayout.setTag(null);
        ((LinearLayout) objArrC[3]).setTag(null);
        Ua ua2 = (Ua) objArrC[4];
        this.f71848e0 = ua2;
        if (ua2 != null) {
            ua2.l = this;
        }
        Ya ya2 = (Ya) objArrC[5];
        this.f71849f0 = ya2;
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
            this.f71850g0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            this.f69524b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71850g0 |= 2;
            }
            notifyPropertyChanged(BR.hideEllipse);
            b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f71850g0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69523a0 = (R0) obj;
            synchronized (this) {
                this.f71850g0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (174 == i10) {
            this.f69525c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71850g0 |= 16;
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
            this.f71850g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71850g0;
            this.f71850g0 = 0L;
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
        int backgroundColor = (j12 == 0 || collectionItemView == null) ? 0 : collectionItemView.getBackgroundColor();
        int iB = (64 & j10) != 0 ? G0.b(collectionItemView) : 0;
        long j13 = 49 & j10;
        if (j13 != 0) {
            i10 = z11 ? 8 : iB;
        }
        if (j13 != 0) {
            this.f69520X.setVisibility(i10);
        }
        if (j12 != 0) {
            this.f71847d0.setBackground(new ColorDrawable(backgroundColor));
            this.f71848e0.o0(collectionItemView);
            this.f71849f0.o0(collectionItemView);
            this.f30570k.p().c(this.f69521Y, collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f71848e0.p0(r10);
            this.f71849f0.p0(r10);
        }
        if ((34 & j10) != 0) {
            this.f71848e0.q0(z10);
            this.f71849f0.getClass();
        }
        if ((48 & j10) != 0) {
            this.f71848e0.getClass();
            this.f71849f0.getClass();
        }
        if ((j10 & 36) != 0) {
            this.f71848e0.getClass();
            this.f71849f0.getClass();
        }
        this.f71848e0.m();
        this.f71849f0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71850g0 != 0) {
                    return true;
                }
                return this.f71848e0.v() || this.f71849f0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71850g0 = 32L;
        }
        this.f71848e0.x();
        this.f71849f0.x();
        b0();
    }
}
