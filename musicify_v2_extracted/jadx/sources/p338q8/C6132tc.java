package p338q8;

import I2.e;
import U8.b;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.tc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6132tc extends AbstractC6115sc implements b.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f73577q0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f73578o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73579p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73577q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 6);
        sparseIntArray.put(R.id.bottom_guideline, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6132tc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, f73577q0);
        ImageView imageView = (ImageView) objArrC[5];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        ImageView imageView2 = (ImageView) objArrC[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        super(fVar, view, imageView, customImageView, imageView2, constraintLayout, customTextView, customTextView2);
        this.f73579p0 = -1L;
        this.f73469X.setTag(null);
        this.f73470Y.setTag(null);
        this.f73471Z.setTag(null);
        this.f73472a0.setTag(null);
        this.f73473b0.setTag(null);
        this.f73474c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73578o0 = new b(this, 1);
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
            this.f73579p0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener = this.f73483l0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (224 == i10) {
            this.f73485n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73579p0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (80 == i10) {
            this.f73478g0 = (String) obj;
            synchronized (this) {
                this.f73579p0 |= 4;
            }
            notifyPropertyChanged(80);
            b0();
            return true;
        }
        if (209 == i10) {
            this.f73479h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73579p0 |= 8;
            }
            notifyPropertyChanged(BR.isCloudIdUniversal);
            b0();
            return true;
        }
        if (155 == i10) {
            this.f73484m0 = (Boolean) obj;
            synchronized (this) {
                this.f73579p0 |= 16;
            }
            notifyPropertyChanged(BR.hasCollab);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f73482k0 = (String) obj;
            synchronized (this) {
                this.f73579p0 |= 32;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f73477f0 = (Integer) obj;
            synchronized (this) {
                this.f73579p0 |= 64;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73476e0 = (String) obj;
            synchronized (this) {
                this.f73579p0 |= 128;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f73480i0 = (Integer) obj;
            synchronized (this) {
                this.f73579p0 |= 256;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (79 == i10) {
            this.f73483l0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f73579p0 |= 512;
            }
            notifyPropertyChanged(79);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f73481j0 = (String) obj;
            synchronized (this) {
                this.f73579p0 |= 1024;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h3 = (H) obj;
        m0(0, h3);
        this.f73475d0 = h3;
        synchronized (this) {
            this.f73579p0 |= 1;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b A[PHI: r2
      0x003b: PHI (r2v1 long) = (r2v0 long), (r2v19 long) binds: [B:7:0x0026, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6 A[PHI: r2
      0x00b6: PHI (r2v4 long) = (r2v3 long), (r2v12 long) binds: [B:47:0x009d, B:54:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        boolean z10;
        int i11;
        boolean z11;
        String[] value;
        int i12;
        int i13;
        synchronized (this) {
            j10 = this.f73579p0;
            this.f73579p0 = 0L;
        }
        boolean z12 = this.f73485n0;
        String str = this.f73478g0;
        boolean z13 = this.f73479h0;
        Boolean bool = this.f73484m0;
        String str2 = this.f73482k0;
        Integer num = this.f73477f0;
        String str3 = this.f73476e0;
        Integer num2 = this.f73480i0;
        String str4 = this.f73481j0;
        H<String[]> h3 = this.f73475d0;
        long j12 = j10 & 2050;
        int i14 = 0;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                j10 |= z12 ? 131072L : 65536L;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = 4;
            }
        }
        long j13 = j10 & 2381;
        String str5 = null;
        if (j13 != 0) {
            int iE0 = ViewDataBinding.e0(num2);
            value = h3 != null ? h3.getValue() : null;
            j11 = 0;
            int length = value != null ? value.length : 0;
            z11 = length > 1;
            z10 = length == 1;
            if (j13 != 0) {
                j10 |= z11 ? 8192L : 4096L;
            }
            if ((j10 & 2381) != 0) {
                j10 = z10 ? j10 | 524288 : j10 | 262144;
            }
            i11 = iE0;
        } else {
            j11 = 0;
            z10 = false;
            i11 = 0;
            z11 = false;
            value = null;
        }
        long j14 = j10 & 2064;
        if (j14 != j11) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j14 != j11) {
                j10 |= zF0 ? 2097152L : 1048576L;
            }
            if (zF0) {
                i12 = 0;
            } else {
                i12 = 8;
            }
        } else {
            i12 = 0;
        }
        long j15 = j10 & 2080;
        if (j15 != j11) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (j15 != j11) {
                j10 |= zIsEmpty ? 32768L : 16384L;
            }
            if (zIsEmpty) {
                i14 = 8;
            }
        }
        long j16 = j10 & 2176;
        long j17 = j10 & 3072;
        long j18 = j10 & 2381;
        String[] strArr = (j18 == j11 || !z11) ? null : value;
        String str6 = ((j10 & 524288) == j11 || value == null) ? null : (String) ViewDataBinding.r(value);
        if (j18 != j11 && z10) {
            str5 = str6;
        }
        if ((j10 & 2064) != j11) {
            this.f73469X.setVisibility(i12);
        }
        if (j16 != j11) {
            this.f73470Y.setBackgroundColor(str3);
        }
        if (j18 != j11) {
            i13 = i14;
            G0.n((InterfaceC6171w0) this.f30570k, this.f73470Y, str5, strArr, str, z13, null, null, num, i11, false);
        } else {
            i13 = i14;
        }
        if ((j10 & 2050) != j11) {
            this.f73471Z.setVisibility(i10);
        }
        if ((j10 & 2048) != j11) {
            ConstraintLayout constraintLayout = this.f73472a0;
            I2.f.e(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.playlist_item_margin_horizontal) - this.f73472a0.getResources().getDimension(R.dimen.favorite_icon_width_16));
            this.f73472a0.setOnClickListener(this.f73578o0);
        }
        if ((j10 & 2080) != j11) {
            e.a(this.f73473b0, str2);
            this.f73473b0.setVisibility(i13);
        }
        if (j17 != j11) {
            e.a(this.f73474c0, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73579p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73579p0 = 2048L;
        }
        b0();
    }
}
