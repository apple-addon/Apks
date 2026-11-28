package p338q8;

import I2.e;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Jc extends Ic {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final SparseIntArray f70286s0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final View f70287q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f70288r0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70286s0 = sparseIntArray;
        sparseIntArray.put(R.id.expandable_space, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Jc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, null, f70286s0);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        super(fVar, view, customTextView, (CustomTextView) objArrC[7], (CustomImageView) objArrC[8], (ConstraintLayout) objArrC[0], (CustomImageView) objArrC[5], (CustomTextView) objArrC[4], (CustomTextView) objArrC[3], (CustomTextView) objArrC[2]);
        this.f70288r0 = -1L;
        this.f70172X.setTag(null);
        View view2 = (View) objArrC[6];
        this.f70287q0 = view2;
        view2.setTag(null);
        this.f70173Y.setTag(null);
        this.f70174Z.setTag(null);
        this.f70175a0.setTag(null);
        this.f70176b0.setTag(null);
        this.f70177c0.setTag(null);
        this.f70178d0.setTag(null);
        this.f70179e0.setTag(null);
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
            this.f70187m0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f70288r0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (395 == i10) {
            this.f70189o0 = (String) obj;
            synchronized (this) {
                this.f70288r0 |= 2;
            }
            notifyPropertyChanged(BR.showcaseFootnote);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70180f0 = (String) obj;
            synchronized (this) {
                this.f70288r0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (370 == i10) {
            return true;
        }
        if (429 == i10) {
            this.f70183i0 = (String) obj;
            synchronized (this) {
                this.f70288r0 |= 16;
            }
            notifyPropertyChanged(BR.tagline);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70184j0 = (String) obj;
            synchronized (this) {
                this.f70288r0 |= 32;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (368 == i10) {
            this.f70190p0 = (String) obj;
            synchronized (this) {
                this.f70288r0 |= 64;
            }
            notifyPropertyChanged(368);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f70185k0 = (String) obj;
            synchronized (this) {
                this.f70288r0 |= 128;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (323 == i10) {
            return true;
        }
        if (26 == i10) {
            this.f70181g0 = (String) obj;
            synchronized (this) {
                this.f70288r0 |= 512;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (396 == i10) {
            this.f70188n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70288r0 |= 1024;
            }
            notifyPropertyChanged(BR.showcaseFootnoteVisibility);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70186l0 = (Integer) obj;
            synchronized (this) {
                this.f70288r0 |= 2048;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f70182h0 = (String) obj;
        synchronized (this) {
            this.f70288r0 |= 4096;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f70288r0;
            this.f70288r0 = 0L;
        }
        float f11 = this.f70187m0;
        String str2 = this.f70189o0;
        String str3 = this.f70180f0;
        String str4 = this.f70183i0;
        String str5 = this.f70184j0;
        String str6 = this.f70190p0;
        String str7 = this.f70185k0;
        String str8 = this.f70181g0;
        boolean z11 = this.f70188n0;
        Integer num = this.f70186l0;
        String str9 = this.f70182h0;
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
            int iE0 = ViewDataBinding.e0(num);
            j11 = j10;
            boolean z16 = iE0 == 30;
            if (j18 != r4) {
                j11 = z16 ? j11 | 134217728 : j11 | 67108864;
            }
            z10 = z16;
            i15 = iE0;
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
            e.a(this.f70172X, str7);
        }
        if ((j12 & 9216) != r4) {
            this.f70287q0.setVisibility(i14);
        }
        if ((8194 & j12) != r4) {
            e.a(this.f70173Y, str2);
        }
        if ((j12 & 8256) != r4) {
            this.f70174Z.setVisibility(i13);
            long j21 = j12;
            f10 = f11;
            j13 = j21;
            G0.m((InterfaceC6171w0) this.f30570k, this.f70174Z, str6, null, null, null, null, null, null, 0.0f, null);
        } else {
            j13 = j12;
            f10 = f11;
        }
        if (j20 != r4) {
            this.f70174Z.setAspectRatio(f10);
        }
        if ((j13 & 8704) != r4) {
            this.f70176b0.setBackgroundColor(str8);
        }
        if ((j13 & 8196) != r4) {
            str = str4;
            G0.m((InterfaceC6171w0) this.f30570k, this.f70176b0, str3, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str4;
        }
        if ((j13 & 8224) != r4) {
            e.a(this.f70177c0, str5);
            this.f70177c0.setVisibility(i11);
            this.f70179e0.setMaxLines(i12);
        }
        if ((j13 & 8208) != r4) {
            e.a(this.f70178d0, str);
            this.f70178d0.setVisibility(i10);
        }
        if ((j13 & 12288) != 0) {
            e.a(this.f70179e0, str9);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70288r0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70288r0 = 8192L;
        }
        b0();
    }
}
