package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22595q1 extends AbstractC22578p1 {

    /* JADX INFO: renamed from: e0 */
    public static final ViewDataBinding.C8869f f74945e0;

    /* JADX INFO: renamed from: b0 */
    public final View f74946b0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22646t1 f74947c0;

    /* JADX INFO: renamed from: d0 */
    public long f74948d0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f74945e0 = c8869f;
        c8869f.m11700a(2, new String[]{"button_group_play_shuffle_buttons"}, new int[]{3}, new int[]{R.layout.button_group_play_shuffle_buttons});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22595q1(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, f74945e0, null);
        this.f74948d0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        View view2 = (View) objArrM11671C[1];
        this.f74946b0 = view2;
        view2.setTag(null);
        ((FrameLayout) objArrM11671C[2]).setTag(null);
        AbstractC22646t1 abstractC22646t1 = (AbstractC22646t1) objArrM11671C[3];
        this.f74947c0 = abstractC22646t1;
        if (abstractC22646t1 != null) {
            abstractC22646t1.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            mo29017o0((InterfaceC11571R0) obj);
            return true;
        }
        if (211 == i10) {
            this.f74880Z = (Boolean) obj;
            synchronized (this) {
                this.f74948d0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (263 != i10) {
            return false;
        }
        this.f74881a0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f74948d0 |= 8;
        }
        notifyPropertyChanged(C13449BR.isUberHeader);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74948d0;
            this.f74948d0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f74878X;
        Boolean bool = this.f74880Z;
        int i10 = this.f74879Y;
        boolean z10 = this.f74881a0;
        long j11 = j10 & 20;
        int i11 = 0;
        if (j11 != 0) {
            boolean z11 = i10 == 0;
            if (j11 != 0) {
                j10 |= z11 ? 64L : 32L;
            }
            if (z11) {
                i11 = 8;
            }
        }
        long j12 = 24 & j10;
        if ((16 & j10) != 0) {
            this.f31023k.mo11711p().mo24260x(this.f74946b0);
        }
        if ((20 & j10) != 0) {
            this.f74946b0.setVisibility(i11);
            this.f74947c0.getClass();
        }
        if ((17 & j10) != 0) {
            this.f74947c0.mo29046o0(interfaceC11571R0);
        }
        if ((j10 & 18) != 0) {
            this.f74947c0.mo29047p0(bool);
        }
        if (j12 != 0) {
            this.f74947c0.mo29048q0(z10);
        }
        this.f74947c0.m11692m();
    }

    @Override // p829q8.AbstractC22578p1
    /* JADX INFO: renamed from: o0 */
    public final void mo29017o0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74878X = interfaceC11571R0;
        synchronized (this) {
            this.f74948d0 |= 1;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22578p1
    public final void setPosition(int i10) {
        this.f74879Y = i10;
        synchronized (this) {
            this.f74948d0 |= 4;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74948d0 != 0) {
                    return true;
                }
                return this.f74947c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74948d0 = 16L;
        }
        this.f74947c0.mo11697x();
        m11684b0();
    }
}
