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

/* JADX INFO: renamed from: q8.b6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22335b6 extends AbstractC22317a6 {

    /* JADX INFO: renamed from: g0 */
    public static final ViewDataBinding.C8869f f73625g0;

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f73626c0;

    /* JADX INFO: renamed from: d0 */
    public final AbstractC22029J6 f73627d0;

    /* JADX INFO: renamed from: e0 */
    public final AbsolutePeekCarousel f73628e0;

    /* JADX INFO: renamed from: f0 */
    public long f73629f0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f73625g0 = c8869f;
        c8869f.m11700a(0, new String[]{"header_section_a"}, new int[]{2}, new int[]{R.layout.header_section_a});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22335b6(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f73625g0, null);
        this.f73629f0 = -1L;
        m11689k(InterfaceC22696w0.class);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73626c0 = linearLayout;
        linearLayout.setTag(null);
        AbstractC22029J6 abstractC22029J6 = (AbstractC22029J6) objArrM11671C[2];
        this.f73627d0 = abstractC22029J6;
        if (abstractC22029J6 != null) {
            abstractC22029J6.f31024l = this;
        }
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) objArrM11671C[1];
        this.f73628e0 = absolutePeekCarousel;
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
            this.f73629f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (420 == i10) {
            this.f73532Z = (InterfaceC18421g) obj;
            synchronized (this) {
                this.f73629f0 |= 2;
            }
            notifyPropertyChanged(C13449BR.structureController);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73533a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73629f0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73531Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73629f0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            PageModule pageModule = (PageModule) obj;
            m11695n0(0, pageModule);
            this.f73530X = pageModule;
            synchronized (this) {
                this.f73629f0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (357 != i10) {
            return false;
        }
        this.f73534b0 = (RecyclerView.C9419t) obj;
        synchronized (this) {
            this.f73629f0 |= 16;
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
            j10 = this.f73629f0;
            this.f73629f0 = 0L;
        }
        InterfaceC18421g interfaceC18421g = this.f73532Z;
        int i10 = this.f73533a0;
        InterfaceC11571R0 interfaceC11571R0 = this.f73531Y;
        PageModule pageModule = this.f73530X;
        RecyclerView.C9419t c9419t = this.f73534b0;
        int iM11677p = 0;
        iM11677p = 0;
        if ((j10 & 55) != 0) {
            long j11 = j10 & 33;
            if (j11 != 0) {
                boolean hasExtraBackgroundColor = pageModule != null ? pageModule.getHasExtraBackgroundColor() : false;
                if (j11 != 0) {
                    j10 |= hasExtraBackgroundColor ? 128L : 64L;
                }
                iM11677p = ViewDataBinding.m11677p(this.f73626c0, hasExtraBackgroundColor ? R.color.secondary_background_color : R.color.background_color);
            }
        }
        long j12 = j10 & 40;
        if ((33 & j10) != 0) {
            this.f73626c0.setBackground(new ColorDrawable(iM11677p));
            this.f73627d0.mo28660o0(pageModule);
            this.f31023k.mo11711p();
        }
        if (j12 != 0) {
            this.f73627d0.mo28661p0(interfaceC11571R0);
        }
        if ((36 & j10) != 0) {
            this.f73627d0.setPosition(i10);
        }
        if ((j10 & 55) != 0) {
            C21972G0.m28607E((InterfaceC22696w0) this.f31023k, this.f73628e0, pageModule, interfaceC18421g, c9419t, 1, i10);
        }
        this.f73627d0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73629f0 != 0) {
                    return true;
                }
                return this.f73627d0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73629f0 = 32L;
        }
        this.f73627d0.mo11697x();
        m11684b0();
    }
}
