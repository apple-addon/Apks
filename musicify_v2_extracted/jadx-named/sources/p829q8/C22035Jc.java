package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Jc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22035Jc extends AbstractC22018Ic {

    /* JADX INFO: renamed from: s0 */
    public static final SparseIntArray f71994s0;

    /* JADX INFO: renamed from: q0 */
    public final View f71995q0;

    /* JADX INFO: renamed from: r0 */
    public long f71996r0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71994s0 = sparseIntArray;
        sparseIntArray.put(R.id.expandable_space, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22035Jc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, f71994s0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        super(interfaceC8877f, view, customTextView, (CustomTextView) objArrM11671C[7], (CustomImageView) objArrM11671C[8], (ConstraintLayout) objArrM11671C[0], (CustomImageView) objArrM11671C[5], (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[2]);
        this.f71996r0 = -1L;
        this.f71880X.setTag(null);
        View view2 = (View) objArrM11671C[6];
        this.f71995q0 = view2;
        view2.setTag(null);
        this.f71881Y.setTag(null);
        this.f71882Z.setTag(null);
        this.f71883a0.setTag(null);
        this.f71884b0.setTag(null);
        this.f71885c0.setTag(null);
        this.f71886d0.setTag(null);
        this.f71887e0.setTag(null);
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
            this.f71895m0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71996r0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (395 == i10) {
            this.f71897o0 = (String) obj;
            synchronized (this) {
                this.f71996r0 |= 2;
            }
            notifyPropertyChanged(C13449BR.showcaseFootnote);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f71888f0 = (String) obj;
            synchronized (this) {
                this.f71996r0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (370 == i10) {
            return true;
        }
        if (429 == i10) {
            this.f71891i0 = (String) obj;
            synchronized (this) {
                this.f71996r0 |= 16;
            }
            notifyPropertyChanged(C13449BR.tagline);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f71892j0 = (String) obj;
            synchronized (this) {
                this.f71996r0 |= 32;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (368 == i10) {
            this.f71898p0 = (String) obj;
            synchronized (this) {
                this.f71996r0 |= 64;
            }
            notifyPropertyChanged(368);
            m11684b0();
            return true;
        }
        if (68 == i10) {
            this.f71893k0 = (String) obj;
            synchronized (this) {
                this.f71996r0 |= 128;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            return true;
        }
        if (26 == i10) {
            this.f71889g0 = (String) obj;
            synchronized (this) {
                this.f71996r0 |= 512;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (396 == i10) {
            this.f71896n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71996r0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.showcaseFootnoteVisibility);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f71894l0 = (Integer) obj;
            synchronized (this) {
                this.f71996r0 |= 2048;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71890h0 = (String) obj;
        synchronized (this) {
            this.f71996r0 |= 4096;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j11;
        int i15;
        boolean z10;
        long j12;
        long j13;
        float f10;
        String str;
        synchronized (this) {
            j10 = this.f71996r0;
            this.f71996r0 = 0L;
        }
        float f11 = this.f71895m0;
        String str2 = this.f71897o0;
        String str3 = this.f71888f0;
        String str4 = this.f71891i0;
        String str5 = this.f71892j0;
        String str6 = this.f71898p0;
        String str7 = this.f71893k0;
        String str8 = this.f71889g0;
        boolean z11 = this.f71896n0;
        Integer num = this.f71894l0;
        String str9 = this.f71890h0;
        long j14 = j10 & 8208;
        boolean z12 = false;
        if (j14 != 0) {
            boolean z13 = str4 == null;
            if (j14 != 0) {
                j10 |= z13 ? 8388608L : 4194304L;
            }
            i10 = z13 ? 8 : 0;
        } else {
            i10 = 0;
        }
        long j15 = j10 & 8224;
        if (j15 != r4) {
            boolean z14 = str5 == null;
            if (j15 != r4) {
                j10 |= z14 ? 33587200L : 16793600L;
            }
            i11 = z14 ? 8 : 0;
            i12 = z14 ? 2 : 1;
        } else {
            i11 = 0;
            i12 = 0;
        }
        long j16 = j10 & 8256;
        if (j16 != r4) {
            boolean z15 = str6 == null;
            if (j16 != r4) {
                j10 |= z15 ? 131072L : 65536L;
            }
            i13 = z15 ? 8 : 0;
        } else {
            i13 = 0;
        }
        long j17 = j10 & 9216;
        if (j17 != r4) {
            if (j17 != r4) {
                j10 |= z11 ? 2097152L : 1048576L;
            }
            i14 = z11 ? 0 : 8;
        } else {
            i14 = 0;
        }
        long j18 = j10 & 10241;
        if (j18 != r4) {
            int iM11674e0 = ViewDataBinding.m11674e0(num);
            j11 = j10;
            boolean z16 = iM11674e0 == 30;
            if (j18 != r4) {
                j11 = z16 ? j11 | 134217728 : j11 | 67108864;
            }
            z10 = z16;
            i15 = iM11674e0;
        } else {
            j11 = j10;
            i15 = 0;
            z10 = false;
        }
        boolean z17 = (j11 & 67108864) != r4 && i15 == 27;
        long j19 = j11 & 10241;
        if (j19 == r4) {
            j12 = j11;
        } else {
            boolean z18 = z10 ? true : z17;
            if (j19 != r4) {
                j12 = j11 | (z18 ? 524288L : 262144L);
                z12 = z18;
            } else {
                z12 = z18;
                j12 = j11;
            }
        }
        long j20 = j12 & 10241;
        if (j20 == r4) {
            f11 = 0.0f;
        } else if (z12) {
            f11 = 1.0f;
        }
        if ((j12 & 8320) != r4) {
            C2177e.m3548a(this.f71880X, str7);
        }
        if ((j12 & 9216) != r4) {
            this.f71995q0.setVisibility(i14);
        }
        if ((8194 & j12) != r4) {
            C2177e.m3548a(this.f71881Y, str2);
        }
        if ((j12 & 8256) != r4) {
            this.f71882Z.setVisibility(i13);
            long j21 = j12;
            f10 = f11;
            j13 = j21;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71882Z, str6, null, null, null, null, null, null, 0.0f, null);
        } else {
            j13 = j12;
            f10 = f11;
        }
        if (j20 != r4) {
            this.f71882Z.setAspectRatio(f10);
        }
        if ((j13 & 8704) != r4) {
            this.f71884b0.setBackgroundColor(str8);
        }
        if ((j13 & 8196) != r4) {
            str = str4;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71884b0, str3, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str4;
        }
        if ((j13 & 8224) != r4) {
            C2177e.m3548a(this.f71885c0, str5);
            this.f71885c0.setVisibility(i11);
            this.f71887e0.setMaxLines(i12);
        }
        if ((j13 & 8208) != r4) {
            C2177e.m3548a(this.f71886d0, str);
            this.f71886d0.setVisibility(i10);
        }
        if ((j13 & 12288) != 0) {
            C2177e.m3548a(this.f71887e0, str9);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71996r0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71996r0 = 8192L;
        }
        m11684b0();
    }
}
