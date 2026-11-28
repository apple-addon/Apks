package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.bb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5827bb extends Pa {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f71932f0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Ua f71933b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Ya f71934c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Space f71935d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71936e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f71932f0 = fVar;
        fVar.a(0, new String[]{"paragraph_a2_body_layout", "paragraph_a2_description_layout"}, new int[]{3, 4}, new int[]{R.layout.paragraph_a2_body_layout, R.layout.paragraph_a2_description_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5827bb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f71932f0, null);
        super(fVar, view, (CustomTextView) objArrC[1], 1);
        this.f71936e0 = -1L;
        k(InterfaceC6171w0.class);
        ((LinearLayout) objArrC[0]).setTag(null);
        Ua ua2 = (Ua) objArrC[3];
        this.f71933b0 = ua2;
        if (ua2 != null) {
            ua2.l = this;
        }
        Ya ya2 = (Ya) objArrC[4];
        this.f71934c0 = ya2;
        if (ya2 != null) {
            ya2.l = this;
        }
        Space space = (Space) objArrC[2];
        this.f71935d0 = space;
        space.setTag(null);
        this.f70836X.setTag(null);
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
            this.f71936e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            this.f70837Y = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71936e0 |= 2;
            }
            notifyPropertyChanged(BR.hideEllipse);
            b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f71936e0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f70839a0 = (R0) obj;
            synchronized (this) {
                this.f71936e0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (174 == i10) {
            ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71936e0 |= 16;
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
        this.f70838Z = collectionItemView;
        synchronized (this) {
            this.f71936e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71936e0;
            this.f71936e0 = 0L;
        }
        boolean z10 = this.f70837Y;
        R0 r10 = (R0) this.f70839a0;
        CollectionItemView collectionItemView = (CollectionItemView) this.f70838Z;
        long j11 = j10 & 33;
        int i10 = 0;
        if (j11 != 0) {
            boolean z11 = (collectionItemView != null ? collectionItemView.getContentTitle1() : null) != null;
            if (j11 != 0) {
                j10 |= z11 ? 128L : 64L;
            }
            if (!z11) {
                i10 = 8;
            }
        }
        if ((33 & j10) != 0) {
            this.f71933b0.o0(collectionItemView);
            this.f71934c0.o0(collectionItemView);
            this.f71935d0.setVisibility(i10);
            this.f30570k.p().c(this.f70836X, collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f71933b0.p0(r10);
            this.f71934c0.p0(r10);
        }
        if ((36 & j10) != 0) {
            this.f71933b0.getClass();
            this.f71934c0.getClass();
        }
        if ((34 & j10) != 0) {
            this.f71933b0.q0(z10);
            this.f71934c0.getClass();
        }
        if ((j10 & 48) != 0) {
            this.f71933b0.getClass();
            this.f71934c0.getClass();
        }
        this.f71933b0.m();
        this.f71934c0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71936e0 != 0) {
                    return true;
                }
                return this.f71933b0.v() || this.f71934c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71936e0 = 32L;
        }
        this.f71933b0.x();
        this.f71934c0.x();
        b0();
    }
}
