package p338q8;

import I2.e;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5815b extends AbstractC5798a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final ViewDataBinding.f f71879m0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Wa f71880k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f71881l0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f71879m0 = fVar;
        fVar.a(2, new String[]{"paragraph_a2_body"}, new int[]{4}, new int[]{R.layout.paragraph_a2_body});
        fVar.a(3, new String[]{"paragraph_a2_description"}, new int[]{5}, new int[]{R.layout.paragraph_a2_description});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5815b(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f71879m0, null);
        super(fVar, view, (Ra) objArrC[4], (FrameLayout) objArrC[2], (CustomTextView) objArrC[1]);
        this.f71881l0 = -1L;
        Ra ra2 = this.f71778X;
        if (ra2 != null) {
            ra2.l = this;
        }
        this.f71779Y.setTag(null);
        ((ConstraintLayout) objArrC[0]).setTag(null);
        ((FrameLayout) objArrC[3]).setTag(null);
        Wa wa2 = (Wa) objArrC[5];
        this.f71880k0 = wa2;
        if (wa2 != null) {
            wa2.l = this;
        }
        this.f71780Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71881l0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            this.f71783c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71881l0 |= 2;
            }
            notifyPropertyChanged(BR.hideEllipse);
            b0();
            return true;
        }
        if (134 == i10) {
            this.f71790j0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f71881l0 |= 4;
            }
            notifyPropertyChanged(134);
            b0();
            return true;
        }
        if (229 == i10) {
            this.f71785e0 = (Boolean) obj;
            synchronized (this) {
                this.f71881l0 |= 8;
            }
            notifyPropertyChanged(BR.isGroup);
            b0();
            return true;
        }
        if (221 == i10) {
            this.f71789i0 = (Boolean) obj;
            synchronized (this) {
                this.f71881l0 |= 16;
            }
            notifyPropertyChanged(BR.isExpanded);
            b0();
            return true;
        }
        if (179 == i10) {
            this.f71784d0 = (String) obj;
            synchronized (this) {
                this.f71881l0 |= 32;
            }
            notifyPropertyChanged(BR.hometown);
            b0();
            return true;
        }
        if (47 == i10) {
            this.f71786f0 = (String) obj;
            synchronized (this) {
                this.f71881l0 |= 64;
            }
            notifyPropertyChanged(47);
            b0();
            return true;
        }
        if (152 == i10) {
            this.f71787g0 = (String) obj;
            synchronized (this) {
                this.f71881l0 |= 128;
            }
            notifyPropertyChanged(BR.genre);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71781a0 = (String) obj;
            synchronized (this) {
                this.f71881l0 |= 256;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f71782b0 = (String) obj;
            synchronized (this) {
                this.f71881l0 |= 512;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (462 != i10) {
            return false;
        }
        this.f71788h0 = ((Float) obj).floatValue();
        synchronized (this) {
            this.f71881l0 |= 1024;
        }
        notifyPropertyChanged(BR.widthPercent);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71881l0;
            this.f71881l0 = 0L;
        }
        boolean z10 = this.f71783c0;
        View.OnClickListener onClickListener = this.f71790j0;
        Boolean bool = this.f71785e0;
        Boolean bool2 = this.f71789i0;
        String str = this.f71784d0;
        String str2 = this.f71786f0;
        String str3 = this.f71787g0;
        String str4 = this.f71781a0;
        String str5 = this.f71782b0;
        float f10 = this.f71788h0;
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
            this.f71778X.o0(onClickListener);
        }
        if (j11 != 0) {
            this.f71778X.p0(z10);
            this.f71880k0.getClass();
        }
        if (j14 != 0) {
            this.f71778X.q0(bool2);
        }
        if (j19 != 0) {
            this.f71778X.setText(str5);
        }
        if (j20 != 0) {
            FrameLayout frameLayout = this.f71779Y;
            DateFormat dateFormat = G0.f69971a;
            ((ConstraintLayout.b) frameLayout.getLayoutParams()).f30213R = f10;
            frameLayout.requestLayout();
            CustomTextView customTextView = this.f71780Z;
            ((ConstraintLayout.b) customTextView.getLayoutParams()).f30213R = f10;
            customTextView.requestLayout();
        }
        if (j13 != 0) {
            this.f71880k0.r0(bool);
        }
        if (j16 != 0) {
            this.f71880k0.o0(str2);
        }
        if (j17 != 0) {
            this.f71880k0.p0(str3);
        }
        if (j15 != 0) {
            this.f71880k0.q0(str);
        }
        if (j18 != 0) {
            e.a(this.f71780Z, str4);
        }
        this.f71778X.m();
        this.f71880k0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71881l0 != 0) {
                    return true;
                }
                return this.f71778X.v() || this.f71880k0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71881l0 = 2048L;
        }
        this.f71778X.x();
        this.f71880k0.x();
        b0();
    }
}
