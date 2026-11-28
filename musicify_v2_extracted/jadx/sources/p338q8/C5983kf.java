package p338q8;

import I2.e;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.kf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5983kf extends AbstractC5966jf {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomImageView f72818h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f72819i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72820j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5983kf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (CustomTextView) objArrC[3], (CustomTextView) objArrC[4]);
        this.f72820j0 = -1L;
        this.f72741X.setTag(null);
        this.f72742Y.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f72818h0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f72819i0 = customTextView;
        customTextView.setTag(null);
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
            this.f72743Z = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72820j0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (138 == i10) {
            this.f72746c0 = (String) obj;
            synchronized (this) {
                this.f72820j0 |= 2;
            }
            notifyPropertyChanged(138);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f72750g0 = (String) obj;
            synchronized (this) {
                this.f72820j0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (137 == i10) {
            this.f72745b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72820j0 |= 8;
            }
            notifyPropertyChanged(BR.explicit);
            b0();
            return true;
        }
        if (93 == i10) {
            this.f72749f0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72820j0 |= 16;
            }
            notifyPropertyChanged(93);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f72748e0 = (String) obj;
            synchronized (this) {
                this.f72820j0 |= 32;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f72747d0 = (String) obj;
            synchronized (this) {
                this.f72820j0 |= 64;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72744a0 = (String) obj;
        synchronized (this) {
            this.f72820j0 |= 128;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[PHI: r2
      0x0060: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:22:0x004a, B:29:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        EnumC3607i0 enumC3607i0;
        int i10;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f72820j0;
            this.f72820j0 = 0L;
        }
        float f10 = this.f72743Z;
        String str2 = this.f72746c0;
        String str3 = this.f72750g0;
        boolean z11 = this.f72745b0;
        int i11 = this.f72749f0;
        String str4 = this.f72748e0;
        String str5 = this.f72747d0;
        String str6 = this.f72744a0;
        long j11 = j10 & 276;
        int i12 = 0;
        if (j11 != 0) {
            boolean z12 = i11 == 6;
            if (j11 != 0) {
                j10 |= z12 ? 16384L : 8192L;
            }
            enumC3607i0 = z12 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
        } else {
            enumC3607i0 = null;
        }
        long j12 = j10 & 288;
        if (j12 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str4);
            if (j12 != 0) {
                j10 |= zIsEmpty ? 4096L : 2048L;
            }
            if (zIsEmpty) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j13 = j10 & 320;
        if (j13 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str5);
            if (j13 != 0) {
                j10 |= zIsEmpty2 ? 1024L : 512L;
            }
            if (zIsEmpty2) {
                i12 = 8;
            }
        }
        int i13 = i12;
        if ((j10 & 320) != 0) {
            e.a(this.f72741X, str5);
            this.f72741X.setVisibility(i13);
        }
        if ((j10 & 288) != 0) {
            e.a(this.f72742Y, str4);
            this.f72742Y.setVisibility(i10);
        }
        if ((257 & j10) != 0) {
            this.f72818h0.setAspectRatio(f10);
        }
        if ((j10 & 276) != 0) {
            z10 = z11;
            EnumC3607i0 enumC3607i1 = enumC3607i0;
            str = str6;
            G0.m((InterfaceC6171w0) this.f30570k, this.f72818h0, str3, null, null, enumC3607i1, null, null, null, 0.0f, null);
        } else {
            z10 = z11;
            str = str6;
        }
        if ((384 & j10) != 0) {
            e.a(this.f72819i0, str);
        }
        if ((258 & j10) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f72819i0.setContentDescription(str2);
        }
        if ((j10 & 392) != 0) {
            T1.b(this.f72819i0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72820j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72820j0 = 256L;
        }
        b0();
    }
}
