package p829q8;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.SparseIntArray;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22331b2 extends AbstractC22313a2 {

    /* JADX INFO: renamed from: l0 */
    public static final SparseIntArray f73595l0;

    /* JADX INFO: renamed from: k0 */
    public long f73596k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73595l0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 6);
        sparseIntArray.put(R.id.top_guide, 7);
        sparseIntArray.put(R.id.bottom_guide, 8);
        sparseIntArray.put(R.id.start_guide, 9);
        sparseIntArray.put(R.id.end_guide, 10);
        sparseIntArray.put(R.id.bottom_barrier, 11);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (383 == i10) {
            this.f73515i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73596k0 |= 1;
            }
            notifyPropertyChanged(383);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f73513g0 = (String) obj;
            synchronized (this) {
                this.f73596k0 |= 2;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (189 == i10) {
            this.f73511e0 = (Integer) obj;
            synchronized (this) {
                this.f73596k0 |= 4;
            }
            notifyPropertyChanged(189);
            m11684b0();
            return true;
        }
        if (428 == i10) {
            this.f73516j0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73596k0 |= 8;
            }
            notifyPropertyChanged(C13449BR.symbolImageRes);
            m11684b0();
            return true;
        }
        if (180 == i10) {
            this.f73510d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73596k0 |= 16;
            }
            notifyPropertyChanged(C13449BR.horizontalMargin);
            m11684b0();
            return true;
        }
        if (12 == i10) {
            this.f73514h0 = (String) obj;
            synchronized (this) {
                this.f73596k0 |= 32;
            }
            notifyPropertyChanged(12);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73512f0 = (String) obj;
            synchronized (this) {
                this.f73596k0 |= 64;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (8 == i10) {
            return true;
        }
        if (188 != i10) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 long) = (r2v0 long), (r2v13 long) binds: [B:7:0x0021, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        PorterDuff.Mode mode;
        boolean z10;
        int i11;
        synchronized (this) {
            j10 = this.f73596k0;
            this.f73596k0 = 0L;
        }
        boolean z11 = this.f73515i0;
        String str = this.f73513g0;
        Integer num = this.f73511e0;
        int i12 = this.f73516j0;
        float f10 = this.f73510d0;
        String str2 = this.f73514h0;
        String str3 = this.f73512f0;
        long j11 = j10 & 513;
        int iIntValue = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z11 ? 131072L : 65536L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 4;
            }
        }
        long j12 = j10 & 516;
        if (j12 != 0) {
            z10 = num == null;
            boolean z12 = num != null;
            if (j12 != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
            if ((j10 & 516) != 0) {
                j10 |= z12 ? 32768L : 16384L;
            }
            mode = z12 ? PorterDuff.Mode.SRC_IN : PorterDuff.Mode.SRC_ATOP;
        } else {
            mode = null;
            z10 = false;
        }
        long j13 = j10 & 520;
        if (j13 != 0) {
            boolean z13 = i12 > 0;
            if (j13 != 0) {
                j10 |= z13 ? 8192L : 4096L;
            }
            i11 = z13 ? 0 : 8;
        } else {
            i11 = 0;
        }
        long j14 = j10 & 528;
        long j15 = j10 & 544;
        long j16 = j10 & 576;
        long j17 = j10 & 516;
        if (j17 != r4 && !z10) {
            iIntValue = num.intValue();
        }
        if (j14 != r4) {
            C22014I8.m28656z(this.f73504X, f10);
            C22014I8.m28655y(this.f73504X, f10);
        }
        if ((j10 & 514) != r4) {
            C2177e.m3548a(this.f73505Y, str);
        }
        if ((j10 & 520) != r4) {
            ImageView imageView = this.f73506Z;
            DateFormat dateFormat = C21972G0.f71679a;
            imageView.setImageResource(i12);
            this.f73506Z.setVisibility(i11);
        }
        if (j17 != r4) {
            if (ViewDataBinding.f31006L >= 21) {
                this.f73506Z.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
            this.f73506Z.setImageTintMode(mode);
        }
        if (j16 != r4) {
            C2177e.m3548a(this.f73507a0, str3);
        }
        if (j15 != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f73508b0.setContentDescription(str2);
            }
            C2177e.m3548a(this.f73508b0, str2);
        }
        if ((j10 & 513) != 0) {
            this.f73509c0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73596k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73596k0 = 512L;
        }
        m11684b0();
    }
}
