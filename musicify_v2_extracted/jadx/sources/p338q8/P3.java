package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P3 extends O3 implements b.a, c.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f70795g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final c f70796h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f70797i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70798j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public P3(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (View) objArrC[1], (ImageView) objArrC[2], (CustomTextView) objArrC[3], (FrameLayout) objArrC[0]);
        this.f70798j0 = -1L;
        this.f70706X.setTag(null);
        this.f70707Y.setTag(null);
        this.f70708Z.setTag(null);
        this.f70709a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70795g0 = new b(this, 1);
        this.f70796h0 = new c(this, 3);
        this.f70797i0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70798j0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f70798j0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f70711c0;
            int i11 = this.f70712d0;
            CollectionItemView collectionItemView = this.f70710b0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = this.f70711c0;
        int i12 = this.f70712d0;
        CollectionItemView collectionItemView2 = this.f70710b0;
        if (r11 != null) {
            r11.z(i12, view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70711c0;
        int i10 = this.f70712d0;
        CollectionItemView collectionItemView = this.f70710b0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f70713e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70798j0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f70712d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70798j0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (95 == i10) {
            p0((R0) obj);
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f70714f0 = (Boolean) obj;
        synchronized (this) {
            this.f70798j0 |= 16;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f70798j0;
            this.f70798j0 = 0L;
        }
        boolean z10 = this.f70713e0;
        CollectionItemView collectionItemView = this.f70710b0;
        Boolean bool = this.f70714f0;
        long j11 = j10 & 66;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 1280L : 640L;
            }
            dimension = this.f70708Z.getResources().getDimension(z10 ? R.dimen.smaller_margin_0 : R.dimen.endMargin);
            if (!z10) {
                i10 = 8;
            }
        } else {
            dimension = 0.0f;
        }
        long j12 = 97 & j10;
        String title = (j12 == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        if ((80 & j10) != 0) {
            T1.i(this.f70706X, bool);
            T1.j(this.f70708Z, bool);
            T1.g(this.f70708Z, bool);
            T1.g(this.f70709a0, bool);
        }
        if ((64 & j10) != 0) {
            this.f70707Y.setOnClickListener(this.f70795g0);
            this.f70708Z.setOnClickListener(this.f70797i0);
            this.f70708Z.setOnLongClickListener(this.f70796h0);
        }
        if ((j10 & 66) != 0) {
            this.f70707Y.setVisibility(i10);
            I2.f.e(this.f70708Z, dimension);
        }
        if (j12 != 0) {
            e.a(this.f70708Z, title);
        }
    }

    @Override // p338q8.O3
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f70710b0 = collectionItemView;
        synchronized (this) {
            this.f70798j0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.O3
    public final void p0(R0 r10) {
        this.f70711c0 = r10;
        synchronized (this) {
            this.f70798j0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70798j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70798j0 = 64L;
        }
        b0();
    }
}
