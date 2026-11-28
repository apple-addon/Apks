package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.sf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22643sf extends AbstractC22596q2 {

    /* JADX INFO: renamed from: b0 */
    public static final ViewDataBinding.C8869f f75200b0;

    /* JADX INFO: renamed from: Z */
    public final AbstractC22181S6 f75201Z;

    /* JADX INFO: renamed from: a0 */
    public long f75202a0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f75200b0 = c8869f;
        c8869f.m11700a(0, new String[]{"header_section_b2"}, new int[]{1}, new int[]{R.layout.header_section_b2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22643sf(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f75200b0, null);
        this.f75202a0 = -1L;
        AbstractC22181S6 abstractC22181S6 = (AbstractC22181S6) objArrM11671C[1];
        this.f75201Z = abstractC22181S6;
        if (abstractC22181S6 != null) {
            abstractC22181S6.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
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
            this.f75202a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f74950Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75202a0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f75202a0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74949X = collectionItemView;
            synchronized (this) {
                this.f75202a0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (250 != i10) {
            return false;
        }
        ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f75202a0 |= 8;
        }
        notifyPropertyChanged(C13449BR.isSeeAllInvisible);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75202a0;
            this.f75202a0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f74950Y;
        CollectionItemView collectionItemView = this.f74949X;
        long j11 = 18 & j10;
        long j12 = 20 & j10;
        long j13 = 17 & j10;
        long j14 = 24 & j10;
        if ((j10 & 16) != 0) {
            this.f75201Z.mo28744o0(ViewDataBinding.m11677p(this.f31017d, R.color.background_color));
            this.f75201Z.mo28747r0(this.f31017d.getResources().getDimension(R.dimen.default_padding));
        }
        if (j13 != 0) {
            this.f75201Z.mo28745p0(collectionItemView);
        }
        if (j11 != 0) {
            this.f75201Z.mo28746q0(interfaceC11571R0);
        }
        if (j14 != 0) {
            this.f75201Z.getClass();
        }
        if (j12 != 0) {
            this.f75201Z.getClass();
        }
        this.f75201Z.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75202a0 != 0) {
                    return true;
                }
                return this.f75201Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75202a0 = 16L;
        }
        this.f75201Z.mo11697x();
        m11684b0();
    }
}
