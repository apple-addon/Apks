package p829q8;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.kf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22506kf extends AbstractC22488jf {

    /* JADX INFO: renamed from: h0 */
    public final CustomImageView f74526h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f74527i0;

    /* JADX INFO: renamed from: j0 */
    public long f74528j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22506kf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[4]);
        this.f74528j0 = -1L;
        this.f74449X.setTag(null);
        this.f74450Y.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f74526h0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f74527i0 = customTextView;
        customTextView.setTag(null);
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
            this.f74451Z = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74528j0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (138 == i10) {
            this.f74454c0 = (String) obj;
            synchronized (this) {
                this.f74528j0 |= 2;
            }
            notifyPropertyChanged(138);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f74458g0 = (String) obj;
            synchronized (this) {
                this.f74528j0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (137 == i10) {
            this.f74453b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74528j0 |= 8;
            }
            notifyPropertyChanged(C13449BR.explicit);
            m11684b0();
            return true;
        }
        if (93 == i10) {
            this.f74457f0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74528j0 |= 16;
            }
            notifyPropertyChanged(93);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f74456e0 = (String) obj;
            synchronized (this) {
                this.f74528j0 |= 32;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f74455d0 = (String) obj;
            synchronized (this) {
                this.f74528j0 |= 64;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f74452a0 = (String) obj;
        synchronized (this) {
            this.f74528j0 |= 128;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[PHI: r2
      0x0060: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:22:0x004a, B:29:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        EnumC12444i0 enumC12444i0;
        int i10;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f74528j0;
            this.f74528j0 = 0L;
        }
        float f10 = this.f74451Z;
        String str2 = this.f74454c0;
        String str3 = this.f74458g0;
        boolean z11 = this.f74453b0;
        int i11 = this.f74457f0;
        String str4 = this.f74456e0;
        String str5 = this.f74455d0;
        String str6 = this.f74452a0;
        long j11 = j10 & 276;
        int i12 = 0;
        if (j11 != 0) {
            boolean z12 = i11 == 6;
            if (j11 != 0) {
                j10 |= z12 ? 16384L : 8192L;
            }
            enumC12444i0 = z12 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
        } else {
            enumC12444i0 = null;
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
            C2177e.m3548a(this.f74449X, str5);
            this.f74449X.setVisibility(i13);
        }
        if ((j10 & 288) != 0) {
            C2177e.m3548a(this.f74450Y, str4);
            this.f74450Y.setVisibility(i10);
        }
        if ((257 & j10) != 0) {
            this.f74526h0.setAspectRatio(f10);
        }
        if ((j10 & 276) != 0) {
            z10 = z11;
            EnumC12444i0 enumC12444i1 = enumC12444i0;
            str = str6;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74526h0, str3, null, null, enumC12444i1, null, null, null, 0.0f, null);
        } else {
            z10 = z11;
            str = str6;
        }
        if ((384 & j10) != 0) {
            C2177e.m3548a(this.f74527i0, str);
        }
        if ((258 & j10) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f74527i0.setContentDescription(str2);
        }
        if ((j10 & 392) != 0) {
            C22193T1.m28764b(this.f74527i0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74528j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74528j0 = 256L;
        }
        m11684b0();
    }
}
