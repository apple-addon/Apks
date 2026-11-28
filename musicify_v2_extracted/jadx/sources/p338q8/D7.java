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
public final class D7 extends C7 implements b.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final SparseIntArray f69767j0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final FrameLayout f69768e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final View f69769f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f69770g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f69771h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f69772i0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69767j0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, f69767j0);
        super(fVar, view, new p((ViewStub) objArrC[2]), (ImageView) objArrC[4]);
        this.f69772i0 = -1L;
        k(InterfaceC6171w0.class);
        this.f69708X.f30598e = this;
        this.f69709Y.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f69768e0 = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArrC[1];
        this.f69769f0 = view2;
        view2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f69770g0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69771h0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f69772i0 |= 1;
            }
            return true;
        }
        if (i11 != 195) {
            return false;
        }
        synchronized (this) {
            this.f69772i0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f69712b0;
        int i11 = this.f69713c0;
        CollectionItemView collectionItemView = this.f69710Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f69711a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69772i0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f69713c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f69772i0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69712b0 = (R0) obj;
            synchronized (this) {
                this.f69772i0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f69710Z = collectionItemView;
            synchronized (this) {
                this.f69772i0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f69714d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f69772i0 |= 16;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[PHI: r2
      0x0042: PHI (r2v1 long) = (r2v0 long), (r2v4 long) binds: [B:14:0x002d, B:23:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        long j11;
        int i12;
        int i13;
        int i14;
        synchronized (this) {
            j10 = this.f69772i0;
            this.f69772i0 = 0L;
        }
        boolean z10 = this.f69711a0;
        int i15 = this.f69713c0;
        R0 r10 = this.f69712b0;
        CollectionItemView collectionItemView = this.f69710Z;
        int i16 = this.f69714d0;
        boolean zIsInLibrary = false;
        if ((j10 & 66) != 0) {
            int i17 = I8.f70159b;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        long j12 = j10 & 84;
        if (j12 != 0) {
            boolean z11 = i15 == i16;
            if (j12 != 0) {
                j10 |= z11 ? 256L : 128L;
            }
            i11 = z11 ? 8 : 0;
        }
        long j13 = 72 & j10;
        long j14 = 97 & j10;
        if (j14 != 0 && collectionItemView != null) {
            zIsInLibrary = collectionItemView.isInLibrary();
        }
        boolean z12 = zIsInLibrary;
        if ((65 & j10) != 0) {
            if (this.f69708X.a()) {
                this.f69708X.f30595b.j0(75, collectionItemView);
            }
            i12 = i10;
            i13 = i11;
            j11 = 0;
            G0.m((InterfaceC6171w0) this.f30570k, this.f69769f0, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f30570k.p().c(this.f69770g0, collectionItemView);
        } else {
            j11 = 0;
            i12 = i10;
            i13 = i11;
        }
        if (j13 != 0 && this.f69708X.a()) {
            this.f69708X.f30595b.j0(95, r10);
        }
        if ((68 & j10) != j11 && this.f69708X.a()) {
            this.f69708X.f30595b.j0(76, Integer.valueOf(i15));
        }
        if ((j10 & 66) != j11) {
            if (this.f69708X.a()) {
                this.f69708X.f30595b.j0(219, Boolean.valueOf(z10));
            }
            if (this.f69708X.a()) {
                this.f69708X.f30595b.j0(77, Integer.valueOf(i12));
            }
            if (this.f69708X.a()) {
                i14 = i12;
            } else {
                i14 = i12;
                this.f69708X.f30594a.setVisibility(i14);
            }
            this.f69709Y.setVisibility(i14);
        }
        if (j14 != 0 && this.f69708X.a()) {
            this.f69708X.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z12));
        }
        if ((64 & j10) != j11) {
            this.f69768e0.setOnClickListener(this.f69771h0);
            W2 w2P = this.f30570k.p();
            FrameLayout frameLayout = this.f69768e0;
            w2P.u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), 0.0f, null, 0);
        }
        if ((j10 & 84) != j11) {
            this.f69769f0.setVisibility(i13);
        }
        ViewDataBinding viewDataBinding = this.f69708X.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69772i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69772i0 = 64L;
        }
        b0();
    }
}
