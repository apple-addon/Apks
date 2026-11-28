package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.D7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21928D7 extends AbstractC21911C7 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: j0 */
    public static final SparseIntArray f71475j0;

    /* JADX INFO: renamed from: e0 */
    public final FrameLayout f71476e0;

    /* JADX INFO: renamed from: f0 */
    public final View f71477f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f71478g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f71479h0;

    /* JADX INFO: renamed from: i0 */
    public long f71480i0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71475j0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21928D7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, f71475j0);
        super(interfaceC8877f, view, new C8889p((ViewStub) objArrM11671C[2]), (ImageView) objArrM11671C[4]);
        this.f71480i0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71416X.f31052e = this;
        this.f71417Y.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f71476e0 = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArrM11671C[1];
        this.f71477f0 = view2;
        view2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f71478g0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71479h0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71480i0 |= 1;
            }
            return true;
        }
        if (i11 != 195) {
            return false;
        }
        synchronized (this) {
            this.f71480i0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71420b0;
        int i11 = this.f71421c0;
        CollectionItemView collectionItemView = this.f71418Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f71419a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71480i0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71421c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71480i0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71420b0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71480i0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71418Z = collectionItemView;
            synchronized (this) {
                this.f71480i0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f71422d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f71480i0 |= 16;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[PHI: r2
      0x0042: PHI (r2v1 long) = (r2v0 long), (r2v4 long) binds: [B:14:0x002d, B:23:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        long j11;
        int i12;
        int i13;
        int i14;
        synchronized (this) {
            j10 = this.f71480i0;
            this.f71480i0 = 0L;
        }
        boolean z10 = this.f71419a0;
        int i15 = this.f71421c0;
        InterfaceC11571R0 interfaceC11571R0 = this.f71420b0;
        CollectionItemView collectionItemView = this.f71418Z;
        int i16 = this.f71422d0;
        boolean zIsInLibrary = false;
        if ((j10 & 66) != 0) {
            int i17 = C22014I8.f71867b;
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
            if (this.f71416X.m11719a()) {
                this.f71416X.f31049b.mo11688j0(75, collectionItemView);
            }
            i12 = i10;
            i13 = i11;
            j11 = 0;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71477f0, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f31023k.mo11711p().mo17204c(this.f71478g0, collectionItemView);
        } else {
            j11 = 0;
            i12 = i10;
            i13 = i11;
        }
        if (j13 != 0 && this.f71416X.m11719a()) {
            this.f71416X.f31049b.mo11688j0(95, interfaceC11571R0);
        }
        if ((68 & j10) != j11 && this.f71416X.m11719a()) {
            this.f71416X.f31049b.mo11688j0(76, Integer.valueOf(i15));
        }
        if ((j10 & 66) != j11) {
            if (this.f71416X.m11719a()) {
                this.f71416X.f31049b.mo11688j0(219, Boolean.valueOf(z10));
            }
            if (this.f71416X.m11719a()) {
                this.f71416X.f31049b.mo11688j0(77, Integer.valueOf(i12));
            }
            if (this.f71416X.m11719a()) {
                i14 = i12;
            } else {
                i14 = i12;
                this.f71416X.f31048a.setVisibility(i14);
            }
            this.f71417Y.setVisibility(i14);
        }
        if (j14 != 0 && this.f71416X.m11719a()) {
            this.f71416X.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z12));
        }
        if ((64 & j10) != j11) {
            this.f71476e0.setOnClickListener(this.f71479h0);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            FrameLayout frameLayout = this.f71476e0;
            c22245w2Mo11711p.mo17205u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), 0.0f, null, 0);
        }
        if ((j10 & 84) != j11) {
            this.f71477f0.setVisibility(i13);
        }
        ViewDataBinding viewDataBinding = this.f71416X.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71480i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71480i0 = 64L;
        }
        m11684b0();
    }
}
