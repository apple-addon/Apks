package p338q8;

import I2.a;
import I2.e;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N8 extends M8 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f70654o0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final View f70655m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f70656n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70654o0 = sparseIntArray;
        sparseIntArray.put(R.id.buttons_barrier, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public N8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, null, f70654o0);
        ImageButton imageButton = (ImageButton) objArrC[6];
        super(fVar, view, imageButton, (ImageButton) objArrC[7], (CustomTextToggleButton) objArrC[8], (Monogram) objArrC[2], (CustomImageView) objArrC[3], (CustomTextView) objArrC[5], (CustomTextView) objArrC[4]);
        this.f70656n0 = -1L;
        this.f70535X.setTag(null);
        this.f70536Y.setTag(null);
        this.f70537Z.setTag(null);
        ((ConstraintLayout) objArrC[0]).setTag(null);
        View view2 = (View) objArrC[1];
        this.f70655m0 = view2;
        view2.setTag(null);
        this.f70538a0.setTag(null);
        this.f70539b0.setTag(null);
        this.f70540c0.setTag(null);
        this.f70541d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (386 == i10) {
            this.f70546i0 = (Boolean) obj;
            synchronized (this) {
                this.f70656n0 |= 2;
            }
            notifyPropertyChanged(386);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70544g0 = (String) obj;
            synchronized (this) {
                this.f70656n0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (405 == i10) {
            return true;
        }
        if (424 == i10) {
            this.f70543f0 = (String) obj;
            synchronized (this) {
                this.f70656n0 |= 16;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (385 == i10) {
            this.f70547j0 = (Boolean) obj;
            synchronized (this) {
                this.f70656n0 |= 32;
            }
            notifyPropertyChanged(385);
            b0();
            return true;
        }
        if (65 == i10) {
            this.f70548k0 = (String) obj;
            synchronized (this) {
                this.f70656n0 |= 64;
            }
            notifyPropertyChanged(65);
            b0();
            return true;
        }
        if (382 == i10) {
            this.f70545h0 = (Boolean) obj;
            synchronized (this) {
                this.f70656n0 |= 128;
            }
            notifyPropertyChanged(382);
            b0();
            return true;
        }
        if (227 == i10) {
            this.f70549l0 = (Boolean) obj;
            synchronized (this) {
                this.f70656n0 |= 256;
            }
            notifyPropertyChanged(BR.isFollowButtonInactive);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f70542e0 = (String) obj;
        synchronized (this) {
            this.f70656n0 |= 512;
        }
        notifyPropertyChanged(BR.title);
        b0();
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
    public final void l() {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str;
        int i15;
        synchronized (this) {
            j10 = this.f70656n0;
            this.f70656n0 = 0L;
        }
        Boolean bool = this.f70546i0;
        String str2 = this.f70544g0;
        String str3 = this.f70543f0;
        Boolean bool2 = this.f70547j0;
        String str4 = this.f70548k0;
        Boolean bool3 = this.f70545h0;
        Boolean bool4 = this.f70549l0;
        String str5 = this.f70542e0;
        long j11 = j10 & 1026;
        if (j11 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j11 != 0) {
                j10 |= zF0 ? 16384L : 8192L;
            }
            if (zF0) {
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
            boolean z12 = ViewDataBinding.f0(bool2);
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
            boolean zF1 = ViewDataBinding.f0(bool3);
            if (j15 != 0) {
                j10 |= zF1 ? 65536L : 32768L;
            }
            i14 = zF1 ? 0 : 8;
        } else {
            i14 = 0;
        }
        long j16 = j10 & 1280;
        boolean zF2 = j16 != 0 ? ViewDataBinding.f0(bool4) : false;
        long j17 = j10 & 1536;
        if ((j10 & 1152) != 0) {
            this.f70535X.setVisibility(i14);
            this.f70536Y.setVisibility(i14);
        }
        if (j16 != 0) {
            a.a(this.f70537Z, zF2);
        }
        if ((1088 & j10) != 0) {
            e.a(this.f70537Z, str4);
        }
        if ((j10 & 1026) != 0) {
            this.f70537Z.setVisibility(i10);
        }
        if ((j10 & 1056) != 0) {
            this.f70655m0.setVisibility(i13);
        }
        if (j17 != 0) {
            this.f70538a0.setUserName(str5);
            e.a(this.f70541d0, str5);
        }
        if ((j10 & 1028) != 0) {
            this.f70539b0.setVisibility(i11);
            str = str3;
            i15 = i12;
            G0.m((InterfaceC6171w0) this.f30570k, this.f70539b0, str2, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str3;
            i15 = i12;
        }
        if ((j10 & 1040) != 0) {
            e.a(this.f70540c0, str);
            this.f70540c0.setVisibility(i15);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70656n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70656n0 = 1024L;
        }
        b0();
    }
}
