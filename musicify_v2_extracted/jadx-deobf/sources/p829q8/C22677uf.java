package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.uf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22677uf extends AbstractC22660tf {

    /* JADX INFO: renamed from: h0 */
    public static final ViewDataBinding.C8869f f75372h0;

    /* JADX INFO: renamed from: e0 */
    public final FrameLayout f75373e0;

    /* JADX INFO: renamed from: f0 */
    public final AbstractC22167R9 f75374f0;

    /* JADX INFO: renamed from: g0 */
    public long f75375g0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f75372h0 = c8869f;
        c8869f.m11700a(0, new String[]{"medium_list_item"}, new int[]{1}, new int[]{R.layout.medium_list_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22677uf(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f75372h0, null);
        this.f75375g0 = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f75373e0 = frameLayout;
        frameLayout.setTag(null);
        AbstractC22167R9 abstractC22167R9 = (AbstractC22167R9) objArrM11671C[1];
        this.f75374f0 = abstractC22167R9;
        if (abstractC22167R9 != null) {
            abstractC22167R9.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75375g0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f75296a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75375g0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f75297b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75375g0 |= 4;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f75295Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75375g0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (37 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f75294Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75375g0 |= 32;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f75298c0 = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f75375g0 |= 64;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f75299d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75375g0 |= 128;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            if (280 != i10) {
                return false;
            }
            ((Integer) obj).getClass();
            return true;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f75293X = collectionItemView;
        synchronized (this) {
            this.f75375g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75375g0;
            this.f75375g0 = 0L;
        }
        boolean z10 = this.f75296a0;
        boolean z11 = this.f75297b0;
        int i10 = this.f75295Z;
        InterfaceC11571R0 interfaceC11571R0 = this.f75294Y;
        InterfaceC22696w0 interfaceC22696w0 = this.f75298c0;
        boolean z12 = this.f75299d0;
        CollectionItemView collectionItemView = this.f75293X;
        long j11 = 514 & j10;
        long j12 = 516 & j10;
        long j13 = 520 & j10;
        long j14 = 544 & j10;
        long j15 = j10 & 576;
        long j16 = j10 & 640;
        long j17 = j10 & 513;
        if ((j10 & 512) != 0) {
            FrameLayout frameLayout = this.f75373e0;
            frameLayout.setBackground(new ColorDrawable(ViewDataBinding.m11677p(frameLayout, R.color.secondary_background_color)));
            this.f75374f0.mo28730u0(this.f31017d.getResources().getDimension(R.dimen.default_padding));
        }
        if (j12 != 0) {
            this.f75374f0.mo28724o0(z11);
        }
        if (j15 != 0) {
            this.f75374f0.mo28725p0(interfaceC22696w0);
        }
        if (j17 != 0) {
            this.f75374f0.mo28726q0(collectionItemView);
        }
        if (j14 != 0) {
            this.f75374f0.mo28727r0(interfaceC11571R0);
        }
        if (j11 != 0) {
            this.f75374f0.mo28728s0(z10);
        }
        if (j16 != 0) {
            this.f75374f0.mo28729t0(z12);
        }
        if (j13 != 0) {
            this.f75374f0.setPosition(i10);
        }
        this.f75374f0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75375g0 != 0) {
                    return true;
                }
                return this.f75374f0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75375g0 = 512L;
        }
        this.f75374f0.mo11697x();
        m11684b0();
    }
}
