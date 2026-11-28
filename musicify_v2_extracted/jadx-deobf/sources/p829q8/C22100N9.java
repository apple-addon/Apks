package p829q8;

import android.text.SpannableString;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.N9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22100N9 extends AbstractC22083M9 {

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f72365k0;

    /* JADX INFO: renamed from: j0 */
    public long f72366j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72365k0 = sparseIntArray;
        sparseIntArray.put(R.id.image_view_shadow_container, 6);
        sparseIntArray.put(R.id.link_expiry_loader, 7);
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
            this.f72366j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (393 == i10) {
            this.f72269i0 = (Boolean) obj;
            synchronized (this) {
                this.f72366j0 |= 2;
            }
            notifyPropertyChanged(C13449BR.showShareButtons);
            m11684b0();
            return true;
        }
        if (80 == i10) {
            this.f72266f0 = (String) obj;
            synchronized (this) {
                this.f72366j0 |= 4;
            }
            notifyPropertyChanged(80);
            m11684b0();
            return true;
        }
        if (208 == i10) {
            this.f72268h0 = (Boolean) obj;
            synchronized (this) {
                this.f72366j0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isButtonEnabled);
            m11684b0();
            return true;
        }
        if (135 == i10) {
            this.f72267g0 = (SpannableString) obj;
            synchronized (this) {
                this.f72366j0 |= 16;
            }
            notifyPropertyChanged(135);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72265e0 = (Integer) obj;
            synchronized (this) {
                this.f72366j0 |= 32;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f72264d0 = (String) obj;
            synchronized (this) {
                this.f72366j0 |= 64;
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
        this.f72263c0 = abstractC9138H;
        synchronized (this) {
            this.f72366j0 |= 1;
        }
        notifyPropertyChanged(C13449BR.imageUrls);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037 A[PHI: r2
      0x0037: PHI (r2v1 long) = (r2v0 long), (r2v14 long) binds: [B:7:0x0021, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        int iM11674e0;
        boolean z11;
        String[] value;
        int i11;
        long j11;
        boolean z12;
        SpannableString spannableString;
        String str;
        synchronized (this) {
            j10 = this.f72366j0;
            this.f72366j0 = 0L;
        }
        Boolean bool = this.f72269i0;
        String str2 = this.f72266f0;
        Boolean bool2 = this.f72268h0;
        SpannableString spannableString2 = this.f72267g0;
        Integer num = this.f72265e0;
        String str3 = this.f72264d0;
        AbstractC9138H<String[]> abstractC9138H = this.f72263c0;
        long j12 = j10 & 130;
        if (j12 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j12 != 0) {
                j10 |= zM11675f0 ? 8192L : 4096L;
            }
            if (zM11675f0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        long j13 = j10 & 165;
        if (j13 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(num);
            value = abstractC9138H != null ? abstractC9138H.getValue() : null;
            int length = value != null ? value.length : 0;
            z11 = length > 1;
            z10 = length == 1;
            if (j13 != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            if ((j10 & 165) != 0) {
                j10 = z10 ? j10 | 32768 : j10 | 16384;
            }
        } else {
            z10 = false;
            iM11674e0 = 0;
            z11 = false;
            value = null;
        }
        boolean zM11675f1 = (j10 & 136) != 0 ? ViewDataBinding.m11675f0(bool2) : false;
        long j14 = j10 & 144;
        if (j14 != 0) {
            boolean z13 = spannableString2 == null;
            if (j14 != 0) {
                j10 |= z13 ? 2048L : 1024L;
            }
            i11 = z13 ? 8 : 0;
        } else {
            i11 = 0;
        }
        long j15 = 192 & j10;
        long j16 = j10 & 165;
        String[] strArr = (j16 == 0 || !z11) ? null : value;
        String str4 = (j16 == 0 || !z10) ? null : ((j10 & 32768) == 0 || value == null) ? null : (String) ViewDataBinding.m11678r(value);
        if (j16 != 0) {
            int i12 = iM11674e0;
            String str5 = str4;
            spannableString = spannableString2;
            long j17 = j10;
            str = str3;
            z12 = zM11675f1;
            j11 = j17;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72258X, str5, strArr, str2, false, EnumC19326a.BOUNDED_BOX, EnumC12444i0.SQUARE, null, i12, false);
        } else {
            j11 = j10;
            z12 = zM11675f1;
            spannableString = spannableString2;
            str = str3;
        }
        if ((j11 & 136) != 0) {
            this.f72259Y.setEnabled(z12);
            this.f72260Z.setEnabled(z12);
        }
        if ((j11 & 130) != 0) {
            this.f72259Y.setVisibility(i10);
            this.f72260Z.setVisibility(i10);
        }
        if ((j11 & 144) != 0) {
            C2177e.m3548a(this.f72261a0, spannableString);
            this.f72261a0.setVisibility(i11);
        }
        if (j15 != 0) {
            C2177e.m3548a(this.f72262b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72366j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72366j0 = 128L;
        }
        m11684b0();
    }
}
