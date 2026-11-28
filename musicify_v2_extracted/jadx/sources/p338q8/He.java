package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.util.List;
import p020ai.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class He extends Ge {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final ViewDataBinding.f f70123s0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final Rd f70124q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f70125r0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f70123s0 = fVar;
        fVar.a(0, new String[]{"social_badges"}, new int[]{6}, new int[]{R.layout.social_badges});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public He(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f70123s0, null);
        super(fVar, view, (CustomImageView) objArrC[2], (FrameLayout) objArrC[1], (CustomTextView) objArrC[5], (CustomTextView) objArrC[4], (ConstraintLayout) objArrC[0], (CustomTextView) objArrC[3]);
        this.f70125r0 = -1L;
        this.f70039X.setTag(null);
        this.f70040Y.setTag(null);
        Rd rd2 = (Rd) objArrC[6];
        this.f70124q0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f70041Z.setTag(null);
        this.f70042a0.setTag(null);
        this.f70043b0.setTag(null);
        this.f70044c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f70053l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f70125r0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70056o0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70125r0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f70055n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70125r0 |= 4;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (181 == i10) {
            this.f70057p0 = (Float) obj;
            synchronized (this) {
                this.f70125r0 |= 8;
            }
            notifyPropertyChanged(BR.horizontalMarginOverride);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f70054m0 = (List) obj;
            synchronized (this) {
                this.f70125r0 |= 16;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70046e0 = (String) obj;
            synchronized (this) {
                this.f70125r0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (425 == i10) {
            this.f70051j0 = (String) obj;
            synchronized (this) {
                this.f70125r0 |= 64;
            }
            notifyPropertyChanged(BR.subtitle2);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70045d0 = (String) obj;
            synchronized (this) {
                this.f70125r0 |= 128;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70050i0 = (String) obj;
            synchronized (this) {
                this.f70125r0 |= 256;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70047f0 = (Integer) obj;
            synchronized (this) {
                this.f70125r0 |= 512;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f70048g0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f70125r0 |= 1024;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70052k0 = (Integer) obj;
            synchronized (this) {
                this.f70125r0 |= 2048;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f70049h0 = (String) obj;
        synchronized (this) {
            this.f70125r0 |= 4096;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String string;
        int i10;
        boolean z10;
        boolean z11;
        int iE0;
        int i11;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f70125r0;
            this.f70125r0 = 0L;
        }
        float f10 = this.f70053l0;
        boolean z12 = this.f70056o0;
        boolean z13 = this.f70055n0;
        Float f11 = this.f70057p0;
        List<u<String, String, String>> list = this.f70054m0;
        String str = this.f70046e0;
        String str2 = this.f70051j0;
        String str3 = this.f70045d0;
        String str4 = this.f70050i0;
        Integer num = this.f70047f0;
        EnumC3607i0 enumC3607i0 = this.f70048g0;
        Integer num2 = this.f70052k0;
        String str5 = this.f70049h0;
        long j12 = j10 & 8193;
        Spanned spannedFromHtml2 = null;
        int i12 = 0;
        if (j12 != 0) {
            boolean z14 = f10 > 1.0f;
            if (j12 != 0) {
                j10 |= z14 ? 131072L : 65536L;
            }
            j11 = j10;
            string = this.f70040Y.getResources().getString(z14 ? R.string.widescreen_dimension_ratio : R.string.square_dimension_ratio);
        } else {
            j11 = j10;
            string = null;
        }
        float fC0 = (j11 & 8200) != 0 ? ViewDataBinding.c0(f11) : 0.0f;
        long j13 = j11 & 8256;
        if (j13 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            z10 = str2 == null;
            if (j13 != 0) {
                j11 |= zIsEmpty ? 32768L : 16384L;
            }
            if ((j11 & 8256) != 0) {
                j11 |= z10 ? 33554432L : 16777216L;
            }
            i10 = zIsEmpty ? 8 : 0;
        } else {
            i10 = 0;
            z10 = false;
        }
        if ((j11 & 11904) != 0) {
            long j14 = j11 & 9216;
            if (j14 != 0) {
                z11 = enumC3607i0 == EnumC3607i0.CIRCLE;
                if (j14 != 0) {
                    j11 |= z11 ? 8388608L : 4194304L;
                }
            } else {
                z11 = false;
            }
            iE0 = ViewDataBinding.e0(num2);
        } else {
            z11 = false;
            iE0 = 0;
        }
        long j15 = j11 & 8448;
        if (j15 != 0) {
            int i13 = str4 != null ? 0 : 1;
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j15 != 0) {
                j11 |= i13 != 0 ? 524288L : 262144L;
            }
            if ((j11 & 8448) != 0) {
                j11 |= zIsEmpty2 ? 2097152L : 1048576L;
            }
            i11 = zIsEmpty2 ? 8 : 0;
            i12 = i13;
        } else {
            i11 = 0;
        }
        long j16 = j11 & 8448;
        if (j16 != 0) {
            if (i12 != 0) {
                str4 = "";
            }
            spannedFromHtml = Html.fromHtml(str4);
        } else {
            spannedFromHtml = null;
        }
        long j17 = j11 & 8256;
        if (j17 != 0) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str2);
        }
        Spanned spanned = spannedFromHtml2;
        if ((j11 & 8193) != 0) {
            this.f70039X.setAspectRatio(f10);
            G0.a(this.f70040Y, string);
        }
        if ((j11 & 9216) != 0) {
            this.f70039X.setCircularImage(z11);
        }
        if ((j11 & 8224) != 0) {
            this.f70039X.setBackgroundColor(str);
        }
        if ((j11 & 11904) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70039X, str3, null, null, false, null, enumC3607i0, num, iE0, false);
        }
        if ((j11 & 8208) != 0) {
            this.f70124q0.q0(list);
        }
        if (j17 != 0) {
            e.a(this.f70041Z, spanned);
            this.f70041Z.setVisibility(i10);
        }
        if (j16 != 0) {
            e.a(this.f70042a0, spannedFromHtml);
            this.f70042a0.setVisibility(i11);
        }
        if ((j11 & 8200) != 0) {
            G0.z(this.f70043b0, fC0);
            G0.y(this.f70043b0, fC0);
        }
        if ((j11 & 12288) != 0) {
            e.a(this.f70044c0, str5);
        }
        if ((j11 & 12294) != 0) {
            T1.a(this.f70044c0, z13, z12, str5);
        }
        this.f70124q0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70125r0 != 0) {
                    return true;
                }
                return this.f70124q0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70125r0 = 8192L;
        }
        this.f70124q0.x();
        b0();
    }
}
