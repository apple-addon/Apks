package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.ae */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22325ae extends AbstractC22455i0 {

    /* JADX INFO: renamed from: c0 */
    public static final ViewDataBinding.C8869f f73563c0;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC21900Bd f73564a0;

    /* JADX INFO: renamed from: b0 */
    public long f73565b0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f73563c0 = c8869f;
        c8869f.m11700a(0, new String[]{"small_list_d_upnext_item"}, new int[]{1}, new int[]{R.layout.small_list_d_upnext_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22325ae(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 2);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f73563c0, null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f74282X = frameLayout;
        this.f73565b0 = -1L;
        ((FrameLayout) this.f74282X).setTag(null);
        AbstractC21900Bd abstractC21900Bd = (AbstractC21900Bd) objArrM11671C[1];
        this.f73564a0 = abstractC21900Bd;
        if (abstractC21900Bd != null) {
            abstractC21900Bd.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73565b0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73565b0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (213 == i10) {
            AbstractC9138H abstractC9138H = (AbstractC9138H) obj;
            m11693m0(0, abstractC9138H);
            this.f74283Y = abstractC9138H;
            synchronized (this) {
                this.f73565b0 |= 1;
            }
            notifyPropertyChanged(C13449BR.isDarkBackground);
            m11684b0();
            return true;
        }
        if (410 != i10) {
            return false;
        }
        AbstractC9138H abstractC9138H2 = (AbstractC9138H) obj;
        m11693m0(1, abstractC9138H2);
        this.f74284Z = abstractC9138H2;
        synchronized (this) {
            this.f73565b0 |= 2;
        }
        notifyPropertyChanged(410);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11677p;
        FrameLayout frameLayout;
        int i10;
        synchronized (this) {
            j10 = this.f73565b0;
            this.f73565b0 = 0L;
        }
        AbstractC9138H abstractC9138H = (AbstractC9138H) this.f74283Y;
        AbstractC9138H abstractC9138H2 = (AbstractC9138H) this.f74284Z;
        long j11 = j10 & 5;
        int iM11674e0 = 0;
        if (j11 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(abstractC9138H != null ? (Boolean) abstractC9138H.getValue() : null);
            if (j11 != 0) {
                j10 |= zM11675f0 ? 16L : 8L;
            }
            if (zM11675f0) {
                frameLayout = (FrameLayout) this.f74282X;
                i10 = R.color.black_alpha_14;
            } else {
                frameLayout = (FrameLayout) this.f74282X;
                i10 = R.color.queue_bg;
            }
            iM11677p = ViewDataBinding.m11677p(frameLayout, i10);
        } else {
            iM11677p = 0;
        }
        long j12 = 6 & j10;
        if (j12 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H2 != null ? (Integer) abstractC9138H2.getValue() : null);
        }
        if (j12 != 0) {
            C2178f.m3551c((FrameLayout) this.f74282X, iM11674e0);
        }
        if ((j10 & 5) != 0) {
            ((FrameLayout) this.f74282X).setBackground(new ColorDrawable(iM11677p));
        }
        this.f73564a0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73565b0 != 0) {
                    return true;
                }
                return this.f73564a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73565b0 = 4L;
        }
        this.f73564a0.mo11697x();
        m11684b0();
    }
}
