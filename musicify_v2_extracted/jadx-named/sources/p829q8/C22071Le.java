package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Le */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22071Le extends AbstractC22054Ke {

    /* JADX INFO: renamed from: s0 */
    public static final SparseIntArray f72162s0;

    /* JADX INFO: renamed from: p0 */
    public final LinearLayout f72163p0;

    /* JADX INFO: renamed from: q0 */
    public final CustomTextView f72164q0;

    /* JADX INFO: renamed from: r0 */
    public long f72165r0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72162s0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon_layout, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22071Le(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, f72162s0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[6];
        super(interfaceC8877f, view, customTextView, customTextView2, customTextView3, (CustomTextView) objArrM11671C[5], (CustomImageView) objArrM11671C[1]);
        this.f72165r0 = -1L;
        this.f72089X.setTag(null);
        this.f72090Y.setTag(null);
        this.f72091Z.setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[2];
        this.f72163p0 = linearLayout;
        linearLayout.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[7];
        this.f72164q0 = customTextView4;
        customTextView4.setTag(null);
        this.f72092a0.setTag(null);
        this.f72093b0.setTag(null);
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
        if (186 == i10) {
            this.f72103l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72165r0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f72100i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72165r0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72102k0 = (String) obj;
            synchronized (this) {
                this.f72165r0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72099h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72165r0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (93 == i10) {
            this.f72101j0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72165r0 |= 16;
            }
            notifyPropertyChanged(93);
            m11684b0();
            return true;
        }
        if (70 == i10) {
            this.f72098g0 = (String) obj;
            synchronized (this) {
                this.f72165r0 |= 32;
            }
            notifyPropertyChanged(70);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f72096e0 = (String) obj;
            synchronized (this) {
                this.f72165r0 |= 64;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72095d0 = (String) obj;
            synchronized (this) {
                this.f72165r0 |= 128;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72104m0 = (String) obj;
            synchronized (this) {
                this.f72165r0 |= 256;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f72106o0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f72165r0 |= 512;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72105n0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72165r0 |= 1024;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f72094c0 = (String) obj;
            synchronized (this) {
                this.f72165r0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (69 != i10) {
            return false;
        }
        this.f72097f0 = (String) obj;
        synchronized (this) {
            this.f72165r0 |= 4096;
        }
        notifyPropertyChanged(69);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1 A[PHI: r25
      0x00c1: PHI (r25v4 long) = (r25v3 long), (r25v19 long) binds: [B:44:0x00a8, B:51:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f72165r0;
            this.f72165r0 = 0L;
        }
        float f10 = this.f72103l0;
        boolean z13 = this.f72100i0;
        String str = this.f72102k0;
        boolean z14 = this.f72099h0;
        int i14 = this.f72101j0;
        String str2 = this.f72098g0;
        String str3 = this.f72096e0;
        String str4 = this.f72095d0;
        String str5 = this.f72104m0;
        EnumC12444i0 enumC12444i0 = this.f72106o0;
        int i15 = this.f72105n0;
        String str6 = this.f72094c0;
        String str7 = this.f72097f0;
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
            C2177e.m3548a(this.f72089X, spanned);
        }
        if ((j11 & 8224) != 0) {
            C2177e.m3548a(this.f72090Y, spannedFromHtml);
        }
        if ((j11 & 8320) != 0) {
            this.f72091Z.setVisibility(i12);
            C2177e.m3548a(this.f72091Z, str4);
        }
        if ((j11 & 12304) != 0) {
            this.f72163p0.setVisibility(i13);
        }
        if ((j11 & 8256) != 0) {
            this.f72164q0.setVisibility(i11);
            C2177e.m3548a(this.f72164q0, str3);
        }
        if ((j11 & 10240) != 0) {
            C2177e.m3548a(this.f72092a0, str6);
            this.f72092a0.setVisibility(i10);
        }
        if ((j11 & 10250) != 0) {
            C22193T1.m28763a(this.f72092a0, z14, z13, str6);
        }
        if ((j11 & 8448) != 0) {
            this.f72093b0.setBackgroundColor(str5);
        }
        if ((j11 & 8193) != 0) {
            this.f72093b0.setAspectRatio(f10);
        }
        if ((j11 & 9732) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72093b0, str, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, enumC12444i0, null, i15, false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72165r0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72165r0 = 8192L;
        }
        m11684b0();
    }
}
