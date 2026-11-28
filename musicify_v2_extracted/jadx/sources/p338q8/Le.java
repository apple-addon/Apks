package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Le extends Ke {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final SparseIntArray f70454s0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final LinearLayout f70455p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final CustomTextView f70456q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f70457r0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70454s0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon_layout, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Le(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, null, f70454s0);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        CustomTextView customTextView2 = (CustomTextView) objArrC[4];
        CustomTextView customTextView3 = (CustomTextView) objArrC[6];
        super(fVar, view, customTextView, customTextView2, customTextView3, (CustomTextView) objArrC[5], (CustomImageView) objArrC[1]);
        this.f70457r0 = -1L;
        this.f70381X.setTag(null);
        this.f70382Y.setTag(null);
        this.f70383Z.setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[2];
        this.f70455p0 = linearLayout;
        linearLayout.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[7];
        this.f70456q0 = customTextView4;
        customTextView4.setTag(null);
        this.f70384a0.setTag(null);
        this.f70385b0.setTag(null);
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
            this.f70395l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f70457r0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70392i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70457r0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70394k0 = (String) obj;
            synchronized (this) {
                this.f70457r0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f70391h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70457r0 |= 8;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (93 == i10) {
            this.f70393j0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70457r0 |= 16;
            }
            notifyPropertyChanged(93);
            b0();
            return true;
        }
        if (70 == i10) {
            this.f70390g0 = (String) obj;
            synchronized (this) {
                this.f70457r0 |= 32;
            }
            notifyPropertyChanged(70);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f70388e0 = (String) obj;
            synchronized (this) {
                this.f70457r0 |= 64;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70387d0 = (String) obj;
            synchronized (this) {
                this.f70457r0 |= 128;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70396m0 = (String) obj;
            synchronized (this) {
                this.f70457r0 |= 256;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f70398o0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f70457r0 |= 512;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70397n0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70457r0 |= 1024;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70386c0 = (String) obj;
            synchronized (this) {
                this.f70457r0 |= 2048;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (69 != i10) {
            return false;
        }
        this.f70389f0 = (String) obj;
        synchronized (this) {
            this.f70457r0 |= 4096;
        }
        notifyPropertyChanged(69);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1 A[PHI: r25
      0x00c1: PHI (r25v4 long) = (r25v3 long), (r25v19 long) binds: [B:44:0x00a8, B:51:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        boolean z12;
        Spanned spannedFromHtml;
        int i13;
        synchronized (this) {
            j10 = this.f70457r0;
            this.f70457r0 = 0L;
        }
        float f10 = this.f70395l0;
        boolean z13 = this.f70392i0;
        String str = this.f70394k0;
        boolean z14 = this.f70391h0;
        int i14 = this.f70393j0;
        String str2 = this.f70390g0;
        String str3 = this.f70388e0;
        String str4 = this.f70387d0;
        String str5 = this.f70396m0;
        EnumC3607i0 enumC3607i0 = this.f70398o0;
        int i15 = this.f70397n0;
        String str6 = this.f70386c0;
        String str7 = this.f70389f0;
        if ((j10 & 10250) != 0) {
            long j12 = j10 & 10240;
            if (j12 != 0) {
                boolean zIsEmpty = TextUtils.isEmpty(str6);
                if (j12 != 0) {
                    j10 |= zIsEmpty ? 33554432L : 16777216L;
                }
                int i16 = zIsEmpty ? 8 : 0;
                j11 = j10;
                i10 = i16;
            } else {
                j11 = j10;
                i10 = 0;
            }
        } else {
            j11 = j10;
            i10 = 0;
        }
        long j13 = j11 & 12304;
        if (j13 != 0) {
            z10 = i14 == 12;
            if (j13 != 0) {
                j11 = z10 ? j11 | 131072 : j11 | 65536;
            }
        } else {
            z10 = false;
        }
        long j14 = j11 & 8224;
        if (j14 != 0) {
            z11 = str2 == null;
            if (j14 != 0) {
                j11 |= z11 ? 134217728L : 67108864L;
            }
        } else {
            z11 = false;
        }
        long j15 = j11 & 8256;
        if (j15 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str3);
            if (j15 != 0) {
                j11 |= zIsEmpty2 ? 8388608L : 4194304L;
            }
            if (zIsEmpty2) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        long j16 = j11 & 8320;
        if (j16 != 0) {
            boolean zIsEmpty3 = TextUtils.isEmpty(str4);
            if (j16 != 0) {
                j11 |= zIsEmpty3 ? 524288L : 262144L;
            }
            i12 = zIsEmpty3 ? 8 : 0;
        } else {
            i12 = 0;
        }
        long j17 = j11 & 12288;
        if (j17 != 0) {
            z12 = str7 == null;
            if (j17 != 0) {
                j11 = z12 ? j11 | 2097152 : j11 | 1048576;
            }
        } else {
            z12 = false;
        }
        Spanned spannedFromHtml2 = null;
        if ((j11 & 8224) != 0) {
            if (z11) {
                str2 = "";
            }
            spannedFromHtml = Html.fromHtml(str2);
        } else {
            spannedFromHtml = null;
        }
        if ((j11 & 131072) != 0) {
            boolean z15 = str7 == null;
            if ((j11 & 12288) != 0) {
                j11 = z15 ? j11 | 2097152 : j11 | 1048576;
            }
            z12 = z15;
        }
        long j18 = j11 & 12304;
        if (j18 != 0) {
            boolean z16 = z10 ? z12 : false;
            if (j18 != 0) {
                j11 |= z16 ? 32768L : 16384L;
            }
            i13 = z16 ? 8 : 0;
        } else {
            i13 = 0;
        }
        long j19 = j11 & 12288;
        if (j19 != 0) {
            if (z12) {
                str7 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str7);
        }
        Spanned spanned = spannedFromHtml2;
        if (j19 != 0) {
            e.a(this.f70381X, spanned);
        }
        if ((j11 & 8224) != 0) {
            e.a(this.f70382Y, spannedFromHtml);
        }
        if ((j11 & 8320) != 0) {
            this.f70383Z.setVisibility(i12);
            e.a(this.f70383Z, str4);
        }
        if ((j11 & 12304) != 0) {
            this.f70455p0.setVisibility(i13);
        }
        if ((j11 & 8256) != 0) {
            this.f70456q0.setVisibility(i11);
            e.a(this.f70456q0, str3);
        }
        if ((j11 & 10240) != 0) {
            e.a(this.f70384a0, str6);
            this.f70384a0.setVisibility(i10);
        }
        if ((j11 & 10250) != 0) {
            T1.a(this.f70384a0, z14, z13, str6);
        }
        if ((j11 & 8448) != 0) {
            this.f70385b0.setBackgroundColor(str5);
        }
        if ((j11 & 8193) != 0) {
            this.f70385b0.setAspectRatio(f10);
        }
        if ((j11 & 9732) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70385b0, str, null, null, false, a.SPECIFIC_RECTANGLE, enumC3607i0, null, i15, false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70457r0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70457r0 = 8192L;
        }
        b0();
    }
}
