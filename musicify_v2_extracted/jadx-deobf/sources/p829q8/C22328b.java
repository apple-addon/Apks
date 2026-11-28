package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22328b extends AbstractC22310a {

    /* JADX INFO: renamed from: m0 */
    public static final ViewDataBinding.C8869f f73587m0;

    /* JADX INFO: renamed from: k0 */
    public final AbstractC22253Wa f73588k0;

    /* JADX INFO: renamed from: l0 */
    public long f73589l0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f73587m0 = c8869f;
        c8869f.m11700a(2, new String[]{"paragraph_a2_body"}, new int[]{4}, new int[]{R.layout.paragraph_a2_body});
        c8869f.m11700a(3, new String[]{"paragraph_a2_description"}, new int[]{5}, new int[]{R.layout.paragraph_a2_description});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22328b(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f73587m0, null);
        super(interfaceC8877f, view, (AbstractC22168Ra) objArrM11671C[4], (FrameLayout) objArrM11671C[2], (CustomTextView) objArrM11671C[1]);
        this.f73589l0 = -1L;
        AbstractC22168Ra abstractC22168Ra = this.f73486X;
        if (abstractC22168Ra != null) {
            abstractC22168Ra.f31024l = this;
        }
        this.f73487Y.setTag(null);
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        ((FrameLayout) objArrM11671C[3]).setTag(null);
        AbstractC22253Wa abstractC22253Wa = (AbstractC22253Wa) objArrM11671C[5];
        this.f73588k0 = abstractC22253Wa;
        if (abstractC22253Wa != null) {
            abstractC22253Wa.f31024l = this;
        }
        this.f73488Z.setTag(null);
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
            this.f73589l0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (170 == i10) {
            this.f73491c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73589l0 |= 2;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (134 == i10) {
            this.f73498j0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f73589l0 |= 4;
            }
            notifyPropertyChanged(134);
            m11684b0();
            return true;
        }
        if (229 == i10) {
            this.f73493e0 = (Boolean) obj;
            synchronized (this) {
                this.f73589l0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isGroup);
            m11684b0();
            return true;
        }
        if (221 == i10) {
            this.f73497i0 = (Boolean) obj;
            synchronized (this) {
                this.f73589l0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isExpanded);
            m11684b0();
            return true;
        }
        if (179 == i10) {
            this.f73492d0 = (String) obj;
            synchronized (this) {
                this.f73589l0 |= 32;
            }
            notifyPropertyChanged(C13449BR.hometown);
            m11684b0();
            return true;
        }
        if (47 == i10) {
            this.f73494f0 = (String) obj;
            synchronized (this) {
                this.f73589l0 |= 64;
            }
            notifyPropertyChanged(47);
            m11684b0();
            return true;
        }
        if (152 == i10) {
            this.f73495g0 = (String) obj;
            synchronized (this) {
                this.f73589l0 |= 128;
            }
            notifyPropertyChanged(C13449BR.genre);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73489a0 = (String) obj;
            synchronized (this) {
                this.f73589l0 |= 256;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f73490b0 = (String) obj;
            synchronized (this) {
                this.f73589l0 |= 512;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (462 != i10) {
            return false;
        }
        this.f73496h0 = ((Float) obj).floatValue();
        synchronized (this) {
            this.f73589l0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.widthPercent);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73589l0;
            this.f73589l0 = 0L;
        }
        boolean z10 = this.f73491c0;
        View.OnClickListener onClickListener = this.f73498j0;
        Boolean bool = this.f73493e0;
        Boolean bool2 = this.f73497i0;
        String str = this.f73492d0;
        String str2 = this.f73494f0;
        String str3 = this.f73495g0;
        String str4 = this.f73489a0;
        String str5 = this.f73490b0;
        float f10 = this.f73496h0;
        long j11 = 2050 & j10;
        long j12 = j10 & 2052;
        long j13 = j10 & 2056;
        long j14 = j10 & 2064;
        long j15 = j10 & 2080;
        long j16 = j10 & 2112;
        long j17 = j10 & 2176;
        long j18 = j10 & 2304;
        long j19 = j10 & 2560;
        long j20 = j10 & 3072;
        if (j12 != 0) {
            this.f73486X.mo28731o0(onClickListener);
        }
        if (j11 != 0) {
            this.f73486X.mo28732p0(z10);
            this.f73588k0.getClass();
        }
        if (j14 != 0) {
            this.f73486X.mo28733q0(bool2);
        }
        if (j19 != 0) {
            this.f73486X.setText(str5);
        }
        if (j20 != 0) {
            FrameLayout frameLayout = this.f73487Y;
            DateFormat dateFormat = C21972G0.f71679a;
            ((ConstraintLayout.C8835b) frameLayout.getLayoutParams()).f30656R = f10;
            frameLayout.requestLayout();
            CustomTextView customTextView = this.f73488Z;
            ((ConstraintLayout.C8835b) customTextView.getLayoutParams()).f30656R = f10;
            customTextView.requestLayout();
        }
        if (j13 != 0) {
            this.f73588k0.mo28839r0(bool);
        }
        if (j16 != 0) {
            this.f73588k0.mo28836o0(str2);
        }
        if (j17 != 0) {
            this.f73588k0.mo28837p0(str3);
        }
        if (j15 != 0) {
            this.f73588k0.mo28838q0(str);
        }
        if (j18 != 0) {
            C2177e.m3548a(this.f73488Z, str4);
        }
        this.f73486X.m11692m();
        this.f73588k0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73589l0 != 0) {
                    return true;
                }
                return this.f73486X.mo11696v() || this.f73588k0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73589l0 = 2048L;
        }
        this.f73486X.mo11697x();
        this.f73588k0.mo11697x();
        m11684b0();
    }
}
