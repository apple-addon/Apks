package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Qa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22152Qa extends AbstractC22135Pa {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f72630d0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22168Ra f72631b0;

    /* JADX INFO: renamed from: c0 */
    public long f72632c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f72630d0 = c8869f;
        c8869f.m11700a(0, new String[]{"paragraph_a2_body"}, new int[]{2}, new int[]{R.layout.paragraph_a2_body});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22152Qa(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f72630d0, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[1], 0);
        this.f72632c0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        AbstractC22168Ra abstractC22168Ra = (AbstractC22168Ra) objArrM11671C[2];
        this.f72631b0 = abstractC22168Ra;
        if (abstractC22168Ra != null) {
            abstractC22168Ra.f31024l = this;
        }
        this.f72544X.setTag(null);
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
        if (170 == i10) {
            this.f72545Y = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72632c0 |= 1;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f72546Z = (String) obj;
            synchronized (this) {
                this.f72632c0 |= 2;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (108 != i10) {
            return false;
        }
        this.f72547a0 = (String) obj;
        synchronized (this) {
            this.f72632c0 |= 4;
        }
        notifyPropertyChanged(108);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72632c0;
            this.f72632c0 = 0L;
        }
        boolean z10 = this.f72545Y;
        String str = (String) this.f72546Z;
        String str2 = (String) this.f72547a0;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        if ((j10 & 12) != 0) {
            this.f72631b0.setText(str2);
        }
        if (j11 != 0) {
            this.f72631b0.mo28732p0(z10);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f72544X, str);
        }
        this.f72631b0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72632c0 != 0) {
                    return true;
                }
                return this.f72631b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72632c0 = 8L;
        }
        this.f72631b0.mo11697x();
        m11684b0();
    }
}
