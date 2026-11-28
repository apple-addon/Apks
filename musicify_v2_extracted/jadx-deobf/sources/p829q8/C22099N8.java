package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2173a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.N8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22099N8 extends AbstractC22082M8 {

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f72362o0;

    /* JADX INFO: renamed from: m0 */
    public final View f72363m0;

    /* JADX INFO: renamed from: n0 */
    public long f72364n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72362o0 = sparseIntArray;
        sparseIntArray.put(R.id.buttons_barrier, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22099N8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, f72362o0);
        ImageButton imageButton = (ImageButton) objArrM11671C[6];
        super(interfaceC8877f, view, imageButton, (ImageButton) objArrM11671C[7], (CustomTextToggleButton) objArrM11671C[8], (Monogram) objArrM11671C[2], (CustomImageView) objArrM11671C[3], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[4]);
        this.f72364n0 = -1L;
        this.f72243X.setTag(null);
        this.f72244Y.setTag(null);
        this.f72245Z.setTag(null);
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        View view2 = (View) objArrM11671C[1];
        this.f72363m0 = view2;
        view2.setTag(null);
        this.f72246a0.setTag(null);
        this.f72247b0.setTag(null);
        this.f72248c0.setTag(null);
        this.f72249d0.setTag(null);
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
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (386 == i10) {
            this.f72254i0 = (Boolean) obj;
            synchronized (this) {
                this.f72364n0 |= 2;
            }
            notifyPropertyChanged(386);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72252g0 = (String) obj;
            synchronized (this) {
                this.f72364n0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (405 == i10) {
            return true;
        }
        if (424 == i10) {
            this.f72251f0 = (String) obj;
            synchronized (this) {
                this.f72364n0 |= 16;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (385 == i10) {
            this.f72255j0 = (Boolean) obj;
            synchronized (this) {
                this.f72364n0 |= 32;
            }
            notifyPropertyChanged(385);
            m11684b0();
            return true;
        }
        if (65 == i10) {
            this.f72256k0 = (String) obj;
            synchronized (this) {
                this.f72364n0 |= 64;
            }
            notifyPropertyChanged(65);
            m11684b0();
            return true;
        }
        if (382 == i10) {
            this.f72253h0 = (Boolean) obj;
            synchronized (this) {
                this.f72364n0 |= 128;
            }
            notifyPropertyChanged(382);
            m11684b0();
            return true;
        }
        if (227 == i10) {
            this.f72257l0 = (Boolean) obj;
            synchronized (this) {
                this.f72364n0 |= 256;
            }
            notifyPropertyChanged(C13449BR.isFollowButtonInactive);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72250e0 = (String) obj;
        synchronized (this) {
            this.f72364n0 |= 512;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c A[PHI: r2
      0x003c: PHI (r2v1 long) = (r2v0 long), (r2v21 long) binds: [B:7:0x0024, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[PHI: r2
      0x0063: PHI (r2v3 long) = (r2v2 long), (r2v19 long) binds: [B:19:0x0047, B:28:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0085 A[PHI: r2
      0x0085: PHI (r2v5 long) = (r2v4 long), (r2v17 long) binds: [B:33:0x006b, B:42:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac A[PHI: r2
      0x00ac: PHI (r2v7 long) = (r2v6 long), (r2v15 long) binds: [B:46:0x008d, B:56:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str;
        int i15;
        synchronized (this) {
            j10 = this.f72364n0;
            this.f72364n0 = 0L;
        }
        Boolean bool = this.f72254i0;
        String str2 = this.f72252g0;
        String str3 = this.f72251f0;
        Boolean bool2 = this.f72255j0;
        String str4 = this.f72256k0;
        Boolean bool3 = this.f72253h0;
        Boolean bool4 = this.f72257l0;
        String str5 = this.f72250e0;
        long j11 = j10 & 1026;
        if (j11 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j11 != 0) {
                j10 |= zM11675f0 ? 16384L : 8192L;
            }
            if (zM11675f0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        long j12 = j10 & 1028;
        if (j12 == 0) {
            i11 = 0;
        } else {
            boolean z10 = str2 != null;
            if (j12 != 0) {
                j10 |= z10 ? 1048576L : 524288L;
            }
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        long j13 = j10 & 1040;
        if (j13 == 0) {
            i12 = 0;
        } else {
            boolean z11 = str3 == null;
            if (j13 != 0) {
                j10 |= z11 ? 4096L : 2048L;
            }
            if (z11) {
                i12 = 8;
            } else {
                i12 = 0;
            }
        }
        long j14 = j10 & 1056;
        if (j14 == 0) {
            i13 = 0;
        } else {
            boolean z12 = ViewDataBinding.m11675f0(bool2);
            if (j14 != 0) {
                j10 |= z12 ? 262144L : 131072L;
            }
            if (z12) {
                i13 = 0;
            } else {
                i13 = 8;
            }
        }
        long j15 = j10 & 1152;
        if (j15 != 0) {
            boolean zM11675f1 = ViewDataBinding.m11675f0(bool3);
            if (j15 != 0) {
                j10 |= zM11675f1 ? 65536L : 32768L;
            }
            i14 = zM11675f1 ? 0 : 8;
        } else {
            i14 = 0;
        }
        long j16 = j10 & 1280;
        boolean zM11675f2 = j16 != 0 ? ViewDataBinding.m11675f0(bool4) : false;
        long j17 = j10 & 1536;
        if ((j10 & 1152) != 0) {
            this.f72243X.setVisibility(i14);
            this.f72244Y.setVisibility(i14);
        }
        if (j16 != 0) {
            C2173a.m3547a(this.f72245Z, zM11675f2);
        }
        if ((1088 & j10) != 0) {
            C2177e.m3548a(this.f72245Z, str4);
        }
        if ((j10 & 1026) != 0) {
            this.f72245Z.setVisibility(i10);
        }
        if ((j10 & 1056) != 0) {
            this.f72363m0.setVisibility(i13);
        }
        if (j17 != 0) {
            this.f72246a0.setUserName(str5);
            C2177e.m3548a(this.f72249d0, str5);
        }
        if ((j10 & 1028) != 0) {
            this.f72247b0.setVisibility(i11);
            str = str3;
            i15 = i12;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72247b0, str2, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str3;
            i15 = i12;
        }
        if ((j10 & 1040) != 0) {
            C2177e.m3548a(this.f72248c0, str);
            this.f72248c0.setVisibility(i15);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72364n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72364n0 = 1024L;
        }
        m11684b0();
    }
}
