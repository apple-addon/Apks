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

/* JADX INFO: renamed from: q8.F8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21963F8 extends AbstractC21946E8 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f71641i0;

    /* JADX INFO: renamed from: d0 */
    public final FrameLayout f71642d0;

    /* JADX INFO: renamed from: e0 */
    public final View f71643e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f71644f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f71645g0;

    /* JADX INFO: renamed from: h0 */
    public long f71646h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71641i0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21963F8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, f71641i0);
        super(interfaceC8877f, view, new C8889p((ViewStub) objArrM11671C[2]), (ImageView) objArrM11671C[4]);
        this.f71646h0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71571X.f31052e = this;
        this.f71572Y.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f71642d0 = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArrM11671C[1];
        this.f71643e0 = view2;
        view2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f71644f0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71645g0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f71646h0 |= 1;
            }
            return true;
        }
        if (i11 != 195) {
            return false;
        }
        synchronized (this) {
            this.f71646h0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71575b0;
        int i11 = this.f71576c0;
        CollectionItemView collectionItemView = this.f71573Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f71574a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71646h0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71576c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71646h0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71575b0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71646h0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f71573Z = collectionItemView;
        synchronized (this) {
            this.f71646h0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        boolean zIsInLibrary;
        synchronized (this) {
            j10 = this.f71646h0;
            j11 = 0;
            this.f71646h0 = 0L;
        }
        boolean z10 = this.f71574a0;
        int i11 = this.f71576c0;
        InterfaceC11571R0 interfaceC11571R0 = this.f71575b0;
        CollectionItemView collectionItemView = this.f71573Z;
        long j12 = 34 & j10;
        int i12 = 0;
        if (j12 != 0) {
            int i13 = C22014I8.f71867b;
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
            int iM28611b = (j10 & 33) != 0 ? C21972G0.m28611b(collectionItemView) : 0;
            zIsInLibrary = collectionItemView != null ? collectionItemView.isInLibrary() : false;
            i12 = iM28611b;
        } else {
            zIsInLibrary = false;
        }
        if ((33 & j10) != 0) {
            if (this.f71571X.m11719a()) {
                this.f71571X.f31049b.mo11688j0(75, collectionItemView);
            }
            this.f71643e0.setVisibility(i12);
            this.f31023k.mo11711p().mo17204c(this.f71644f0, collectionItemView);
        } else {
            j11 = 0;
        }
        if (j14 != 0 && this.f71571X.m11719a()) {
            this.f71571X.f31049b.mo11688j0(95, interfaceC11571R0);
        }
        if (j12 != 0) {
            if (this.f71571X.m11719a()) {
                this.f71571X.f31049b.mo11688j0(219, Boolean.valueOf(z10));
            }
            if (!this.f71571X.m11719a()) {
                this.f71571X.f31048a.setVisibility(i10);
            }
            this.f71572Y.setVisibility(i10);
        }
        if (j13 != 0 && this.f71571X.m11719a()) {
            this.f71571X.f31049b.mo11688j0(76, Integer.valueOf(i11));
        }
        if (j15 != 0 && this.f71571X.m11719a()) {
            this.f71571X.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(zIsInLibrary));
        }
        if ((j10 & 32) != j11) {
            this.f71642d0.setOnClickListener(this.f71645g0);
        }
        ViewDataBinding viewDataBinding = this.f71571X.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71646h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71646h0 = 32L;
        }
        m11684b0();
    }
}
