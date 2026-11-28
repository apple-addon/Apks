package p338q8;

import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F8 extends E8 implements b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f69933i0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final FrameLayout f69934d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final View f69935e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f69936f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f69937g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69938h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69933i0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, f69933i0);
        super(fVar, view, new p((ViewStub) objArrC[2]), (ImageView) objArrC[4]);
        this.f69938h0 = -1L;
        k(InterfaceC6171w0.class);
        this.f69863X.f30598e = this;
        this.f69864Y.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f69934d0 = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArrC[1];
        this.f69935e0 = view2;
        view2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f69936f0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69937g0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f69938h0 |= 1;
            }
            return true;
        }
        if (i11 != 195) {
            return false;
        }
        synchronized (this) {
            this.f69938h0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f69867b0;
        int i11 = this.f69868c0;
        CollectionItemView collectionItemView = this.f69865Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f69866a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69938h0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f69868c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f69938h0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69867b0 = (R0) obj;
            synchronized (this) {
                this.f69938h0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f69865Z = collectionItemView;
        synchronized (this) {
            this.f69938h0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        boolean zIsInLibrary;
        synchronized (this) {
            j10 = this.f69938h0;
            j11 = 0;
            this.f69938h0 = 0L;
        }
        boolean z10 = this.f69866a0;
        int i11 = this.f69868c0;
        R0 r10 = this.f69867b0;
        CollectionItemView collectionItemView = this.f69865Z;
        long j12 = 34 & j10;
        int i12 = 0;
        if (j12 != 0) {
            int i13 = I8.f70159b;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        long j13 = 36 & j10;
        long j14 = 40 & j10;
        long j15 = 49 & j10;
        if (j15 != 0) {
            int iB = (j10 & 33) != 0 ? G0.b(collectionItemView) : 0;
            zIsInLibrary = collectionItemView != null ? collectionItemView.isInLibrary() : false;
            i12 = iB;
        } else {
            zIsInLibrary = false;
        }
        if ((33 & j10) != 0) {
            if (this.f69863X.a()) {
                this.f69863X.f30595b.j0(75, collectionItemView);
            }
            this.f69935e0.setVisibility(i12);
            this.f30570k.p().c(this.f69936f0, collectionItemView);
        } else {
            j11 = 0;
        }
        if (j14 != 0 && this.f69863X.a()) {
            this.f69863X.f30595b.j0(95, r10);
        }
        if (j12 != 0) {
            if (this.f69863X.a()) {
                this.f69863X.f30595b.j0(219, Boolean.valueOf(z10));
            }
            if (!this.f69863X.a()) {
                this.f69863X.f30594a.setVisibility(i10);
            }
            this.f69864Y.setVisibility(i10);
        }
        if (j13 != 0 && this.f69863X.a()) {
            this.f69863X.f30595b.j0(76, Integer.valueOf(i11));
        }
        if (j15 != 0 && this.f69863X.a()) {
            this.f69863X.f30595b.j0(BR.isItemSelected, Boolean.valueOf(zIsInLibrary));
        }
        if ((j10 & 32) != j11) {
            this.f69934d0.setOnClickListener(this.f69937g0);
        }
        ViewDataBinding viewDataBinding = this.f69863X.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69938h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69938h0 = 32L;
        }
        b0();
    }
}
