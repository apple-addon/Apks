package p338q8;

import I2.e;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6228z6 extends AbstractC6211y6 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f74031q0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final ImageView f74032n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final CustomTextView f74033o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f74034p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74031q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_legibility_gradient, 8);
        sparseIntArray.put(R.id.bottom_legibility_gradient, 9);
        sparseIntArray.put(R.id.header_play_button, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6228z6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f74031q0);
        super(fVar, view, (MaterialCardView) objArrC[4], (View) objArrC[9], (FrameLayout) objArrC[0], (FrameLayout) objArrC[1], (CustomTextView) objArrC[7], (ImageButton) objArrC[10], (CustomImageView) objArrC[2], (View) objArrC[8], (TextureView) objArrC[3]);
        this.f74034p0 = -1L;
        this.f73918X.setTag(null);
        this.f73920Z.setTag(null);
        this.f73921a0.setTag(null);
        this.f73922b0.setTag(null);
        ImageView imageView = (ImageView) objArrC[5];
        this.f74032n0 = imageView;
        imageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[6];
        this.f74033o0 = customTextView;
        customTextView.setTag(null);
        this.f73924d0.setTag(null);
        this.f73926f0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f73928h0 = (String) obj;
            synchronized (this) {
                this.f74034p0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (460 == i10) {
            this.f73929i0 = (String) obj;
            synchronized (this) {
                this.f74034p0 |= 2;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (431 == i10) {
            this.f73931k0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74034p0 |= 4;
            }
            notifyPropertyChanged(BR.textColor);
            b0();
            return true;
        }
        if (20 == i10) {
            this.f73933m0 = (String) obj;
            synchronized (this) {
                this.f74034p0 |= 8;
            }
            notifyPropertyChanged(20);
            b0();
            return true;
        }
        if (192 == i10) {
            this.f73932l0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74034p0 |= 16;
            }
            notifyPropertyChanged(192);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73930j0 = (String) obj;
            synchronized (this) {
                this.f74034p0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73927g0 = (String) obj;
        synchronized (this) {
            this.f74034p0 |= 64;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:7:0x0021, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[PHI: r2
      0x0052: PHI (r2v3 long) = (r2v2 long), (r2v7 long) binds: [B:18:0x003d, B:25:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f74034p0;
            this.f74034p0 = 0L;
        }
        String str = this.f73928h0;
        String str2 = this.f73929i0;
        int i12 = this.f73931k0;
        String str3 = this.f73933m0;
        int i13 = this.f73932l0;
        String str4 = this.f73930j0;
        String str5 = this.f73927g0;
        long j11 = j10 & 130;
        if (j11 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 2048L : 1024L;
            }
            if (zIsEmpty) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j12 = j10 & 136;
        if (j12 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str3);
            if (j12 != 0) {
                j10 |= zIsEmpty2 ? 512L : 256L;
            }
            i11 = zIsEmpty2 ? 8 : 0;
        }
        long j13 = j10 & 144;
        long j14 = j10 & 160;
        int iO = j14 != 0 ? F.o(str4) : 0;
        long j15 = j10 & 192;
        if ((136 & j10) != 0) {
            this.f73918X.setVisibility(i11);
            e.a(this.f74033o0, str3);
        }
        if (j13 != 0) {
            this.f73921a0.setVisibility(i13);
        }
        if (j15 != 0) {
            e.a(this.f73922b0, str5);
            if (ViewDataBinding.f30553L >= 4) {
                this.f73924d0.setContentDescription(str5);
            }
        }
        if ((132 & j10) != 0) {
            this.f73922b0.setTextColor(i12);
            this.f74033o0.setTextColor(i12);
            if (ViewDataBinding.f30553L >= 21) {
                this.f74032n0.setImageTintList(ColorStateList.valueOf(i12));
            }
        }
        if (j14 != 0) {
            this.f73924d0.setBackground(new ColorDrawable(iO));
        }
        if ((128 & j10) != 0) {
            this.f73924d0.setDefaultBackgroundVisible(false);
        }
        if ((129 & j10) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73924d0, str, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 130) != 0) {
            this.f73926f0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f74034p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74034p0 = 128L;
        }
        b0();
    }
}
