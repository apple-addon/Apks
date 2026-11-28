package p829q8;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.z6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22753z6 extends AbstractC22736y6 {

    /* JADX INFO: renamed from: q0 */
    public static final SparseIntArray f75739q0;

    /* JADX INFO: renamed from: n0 */
    public final ImageView f75740n0;

    /* JADX INFO: renamed from: o0 */
    public final CustomTextView f75741o0;

    /* JADX INFO: renamed from: p0 */
    public long f75742p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75739q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_legibility_gradient, 8);
        sparseIntArray.put(R.id.bottom_legibility_gradient, 9);
        sparseIntArray.put(R.id.header_play_button, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22753z6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f75739q0);
        super(interfaceC8877f, view, (MaterialCardView) objArrM11671C[4], (View) objArrM11671C[9], (FrameLayout) objArrM11671C[0], (FrameLayout) objArrM11671C[1], (CustomTextView) objArrM11671C[7], (ImageButton) objArrM11671C[10], (CustomImageView) objArrM11671C[2], (View) objArrM11671C[8], (TextureView) objArrM11671C[3]);
        this.f75742p0 = -1L;
        this.f75626X.setTag(null);
        this.f75628Z.setTag(null);
        this.f75629a0.setTag(null);
        this.f75630b0.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[5];
        this.f75740n0 = imageView;
        imageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[6];
        this.f75741o0 = customTextView;
        customTextView.setTag(null);
        this.f75632d0.setTag(null);
        this.f75634f0.setTag(null);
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
        if (190 == i10) {
            this.f75636h0 = (String) obj;
            synchronized (this) {
                this.f75742p0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (460 == i10) {
            this.f75637i0 = (String) obj;
            synchronized (this) {
                this.f75742p0 |= 2;
            }
            notifyPropertyChanged(C13449BR.videoAssetUrl);
            m11684b0();
            return true;
        }
        if (431 == i10) {
            this.f75639k0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75742p0 |= 4;
            }
            notifyPropertyChanged(C13449BR.textColor);
            m11684b0();
            return true;
        }
        if (20 == i10) {
            this.f75641m0 = (String) obj;
            synchronized (this) {
                this.f75742p0 |= 8;
            }
            notifyPropertyChanged(20);
            m11684b0();
            return true;
        }
        if (192 == i10) {
            this.f75640l0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75742p0 |= 16;
            }
            notifyPropertyChanged(192);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75638j0 = (String) obj;
            synchronized (this) {
                this.f75742p0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f75635g0 = (String) obj;
        synchronized (this) {
            this.f75742p0 |= 64;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:7:0x0021, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[PHI: r2
      0x0052: PHI (r2v3 long) = (r2v2 long), (r2v7 long) binds: [B:18:0x003d, B:25:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f75742p0;
            this.f75742p0 = 0L;
        }
        String str = this.f75636h0;
        String str2 = this.f75637i0;
        int i12 = this.f75639k0;
        String str3 = this.f75641m0;
        int i13 = this.f75640l0;
        String str4 = this.f75638j0;
        String str5 = this.f75635g0;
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
        int iM19335o = j14 != 0 ? C15493F.m19335o(str4) : 0;
        long j15 = j10 & 192;
        if ((136 & j10) != 0) {
            this.f75626X.setVisibility(i11);
            C2177e.m3548a(this.f75741o0, str3);
        }
        if (j13 != 0) {
            this.f75629a0.setVisibility(i13);
        }
        if (j15 != 0) {
            C2177e.m3548a(this.f75630b0, str5);
            if (ViewDataBinding.f31006L >= 4) {
                this.f75632d0.setContentDescription(str5);
            }
        }
        if ((132 & j10) != 0) {
            this.f75630b0.setTextColor(i12);
            this.f75741o0.setTextColor(i12);
            if (ViewDataBinding.f31006L >= 21) {
                this.f75740n0.setImageTintList(ColorStateList.valueOf(i12));
            }
        }
        if (j14 != 0) {
            this.f75632d0.setBackground(new ColorDrawable(iM19335o));
        }
        if ((128 & j10) != 0) {
            this.f75632d0.setDefaultBackgroundVisible(false);
        }
        if ((129 & j10) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f75632d0, str, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 130) != 0) {
            this.f75634f0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75742p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75742p0 = 128L;
        }
        m11684b0();
    }
}
