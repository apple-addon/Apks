package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.C13449BR;
import p637f8.InterfaceC18421g;

/* JADX INFO: renamed from: q8.De */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21935De extends AbstractC21918Ce {

    /* JADX INFO: renamed from: g0 */
    public static final ViewDataBinding.C8869f f71524g0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22029J6 f71525c0;

    /* JADX INFO: renamed from: d0 */
    public final LinearLayout f71526d0;

    /* JADX INFO: renamed from: e0 */
    public final AbsolutePeekCarousel f71527e0;

    /* JADX INFO: renamed from: f0 */
    public long f71528f0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f71524g0 = c8869f;
        c8869f.m11700a(0, new String[]{"header_section_a"}, new int[]{2}, new int[]{R.layout.header_section_a});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21935De(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f71524g0, null);
        this.f71528f0 = -1L;
        AbstractC22029J6 abstractC22029J6 = (AbstractC22029J6) objArrM11671C[2];
        this.f71525c0 = abstractC22029J6;
        if (abstractC22029J6 != null) {
            abstractC22029J6.f31024l = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f71526d0 = linearLayout;
        linearLayout.setTag(null);
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) objArrM11671C[1];
        this.f71527e0 = absolutePeekCarousel;
        absolutePeekCarousel.setTag(null);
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
            this.f71528f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71440Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71528f0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (420 == i10) {
            this.f71441Z = (InterfaceC18421g) obj;
            synchronized (this) {
                this.f71528f0 |= 4;
            }
            notifyPropertyChanged(C13449BR.structureController);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71442a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71528f0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            PageModule pageModule = (PageModule) obj;
            m11695n0(0, pageModule);
            this.f71439X = pageModule;
            synchronized (this) {
                this.f71528f0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (357 != i10) {
            return false;
        }
        this.f71443b0 = (RecyclerView.C9419t) obj;
        synchronized (this) {
            this.f71528f0 |= 16;
        }
        notifyPropertyChanged(C13449BR.recyclerViewPool);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71528f0;
            this.f71528f0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f71440Y;
        InterfaceC18421g interfaceC18421g = this.f71441Z;
        int i10 = this.f71442a0;
        PageModule pageModule = this.f71439X;
        RecyclerView.C9419t c9419t = this.f71443b0;
        long j11 = 34 & j10;
        long j12 = 61 & j10;
        int backgroundColor = (j12 == 0 || (j10 & 33) == 0 || pageModule == null) ? 0 : pageModule.getBackgroundColor();
        if (j11 != 0) {
            this.f71525c0.mo28661p0(interfaceC11571R0);
        }
        if ((j10 & 33) != 0) {
            this.f71525c0.mo28660o0(pageModule);
            this.f71526d0.setBackground(new ColorDrawable(backgroundColor));
        }
        if (j12 != 0) {
            C21972G0.m28607E((InterfaceC22696w0) this.f31023k, this.f71527e0, pageModule, interfaceC18421g, c9419t, 6, i10);
        }
        this.f71525c0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71528f0 != 0) {
                    return true;
                }
                return this.f71525c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71528f0 = 32L;
        }
        this.f71525c0.mo11697x();
        m11684b0();
    }
}
