package p829q8;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.tc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22657tc extends AbstractC22640sc implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: q0 */
    public static final SparseIntArray f75285q0;

    /* JADX INFO: renamed from: o0 */
    public final ViewOnClickListenerC6669b f75286o0;

    /* JADX INFO: renamed from: p0 */
    public long f75287p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75285q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 6);
        sparseIntArray.put(R.id.bottom_guideline, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22657tc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, f75285q0);
        ImageView imageView = (ImageView) objArrM11671C[5];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        ImageView imageView2 = (ImageView) objArrM11671C[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        super(interfaceC8877f, view, imageView, customImageView, imageView2, constraintLayout, customTextView, customTextView2);
        this.f75287p0 = -1L;
        this.f75177X.setTag(null);
        this.f75178Y.setTag(null);
        this.f75179Z.setTag(null);
        this.f75180a0.setTag(null);
        this.f75181b0.setTag(null);
        this.f75182c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75286o0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75287p0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View.OnClickListener onClickListener = this.f75191l0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (224 == i10) {
            this.f75193n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75287p0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (80 == i10) {
            this.f75186g0 = (String) obj;
            synchronized (this) {
                this.f75287p0 |= 4;
            }
            notifyPropertyChanged(80);
            m11684b0();
            return true;
        }
        if (209 == i10) {
            this.f75187h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75287p0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isCloudIdUniversal);
            m11684b0();
            return true;
        }
        if (155 == i10) {
            this.f75192m0 = (Boolean) obj;
            synchronized (this) {
                this.f75287p0 |= 16;
            }
            notifyPropertyChanged(C13449BR.hasCollab);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f75190k0 = (String) obj;
            synchronized (this) {
                this.f75287p0 |= 32;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f75185f0 = (Integer) obj;
            synchronized (this) {
                this.f75287p0 |= 64;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75184e0 = (String) obj;
            synchronized (this) {
                this.f75287p0 |= 128;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f75188i0 = (Integer) obj;
            synchronized (this) {
                this.f75287p0 |= 256;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (79 == i10) {
            this.f75191l0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f75287p0 |= 512;
            }
            notifyPropertyChanged(79);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f75189j0 = (String) obj;
            synchronized (this) {
                this.f75287p0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        AbstractC9138H<String[]> abstractC9138H = (AbstractC9138H) obj;
        m11693m0(0, abstractC9138H);
        this.f75183d0 = abstractC9138H;
        synchronized (this) {
            this.f75287p0 |= 1;
        }
        notifyPropertyChanged(C13449BR.imageUrls);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b A[PHI: r2
      0x003b: PHI (r2v1 long) = (r2v0 long), (r2v19 long) binds: [B:7:0x0026, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6 A[PHI: r2
      0x00b6: PHI (r2v4 long) = (r2v3 long), (r2v12 long) binds: [B:47:0x009d, B:54:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f75287p0;
            this.f75287p0 = 0L;
        }
        boolean z12 = this.f75193n0;
        String str = this.f75186g0;
        boolean z13 = this.f75187h0;
        Boolean bool = this.f75192m0;
        String str2 = this.f75190k0;
        Integer num = this.f75185f0;
        String str3 = this.f75184e0;
        Integer num2 = this.f75188i0;
        String str4 = this.f75189j0;
        AbstractC9138H<String[]> abstractC9138H = this.f75183d0;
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
            int iM11674e0 = ViewDataBinding.m11674e0(num2);
            value = abstractC9138H != null ? abstractC9138H.getValue() : null;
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
            i11 = iM11674e0;
        } else {
            j11 = 0;
            z10 = false;
            i11 = 0;
            z11 = false;
            value = null;
        }
        long j14 = j10 & 2064;
        if (j14 != j11) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j14 != j11) {
                j10 |= zM11675f0 ? 2097152L : 1048576L;
            }
            if (zM11675f0) {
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
        String str6 = ((j10 & 524288) == j11 || value == null) ? null : (String) ViewDataBinding.m11678r(value);
        if (j18 != j11 && z10) {
            str5 = str6;
        }
        if ((j10 & 2064) != j11) {
            this.f75177X.setVisibility(i12);
        }
        if (j16 != j11) {
            this.f75178Y.setBackgroundColor(str3);
        }
        if (j18 != j11) {
            i13 = i14;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f75178Y, str5, strArr, str, z13, null, null, num, i11, false);
        } else {
            i13 = i14;
        }
        if ((j10 & 2050) != j11) {
            this.f75179Z.setVisibility(i10);
        }
        if ((j10 & 2048) != j11) {
            ConstraintLayout constraintLayout = this.f75180a0;
            C2178f.m3553e(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.playlist_item_margin_horizontal) - this.f75180a0.getResources().getDimension(R.dimen.favorite_icon_width_16));
            this.f75180a0.setOnClickListener(this.f75286o0);
        }
        if ((j10 & 2080) != j11) {
            C2177e.m3548a(this.f75181b0, str2);
            this.f75181b0.setVisibility(i13);
        }
        if (j17 != j11) {
            C2177e.m3548a(this.f75182c0, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75287p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75287p0 = 2048L;
        }
        m11684b0();
    }
}
