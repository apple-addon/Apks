package p829q8;

import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Xa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22270Xa extends AbstractC22253Wa {

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f73261b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73262c0;

    /* JADX INFO: renamed from: d0 */
    public final Space f73263d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f73264e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f73265f0;

    /* JADX INFO: renamed from: g0 */
    public final Space f73266g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f73267h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f73268i0;

    /* JADX INFO: renamed from: j0 */
    public long f73269j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22270Xa(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, null);
        this.f73269j0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f73261b0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f73262c0 = customTextView2;
        customTextView2.setTag(null);
        Space space = (Space) objArrM11671C[3];
        this.f73263d0 = space;
        space.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f73264e0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[5];
        this.f73265f0 = customTextView4;
        customTextView4.setTag(null);
        Space space2 = (Space) objArrM11671C[6];
        this.f73266g0 = space2;
        space2.setTag(null);
        CustomTextView customTextView5 = (CustomTextView) objArrM11671C[7];
        this.f73267h0 = customTextView5;
        customTextView5.setTag(null);
        CustomTextView customTextView6 = (CustomTextView) objArrM11671C[8];
        this.f73268i0 = customTextView6;
        customTextView6.setTag(null);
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
        if (170 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (229 == i10) {
            mo28839r0((Boolean) obj);
            return true;
        }
        if (179 == i10) {
            mo28838q0((String) obj);
            return true;
        }
        if (152 == i10) {
            mo28837p0((String) obj);
            return true;
        }
        if (47 == i10) {
            mo28836o0((String) obj);
            return true;
        }
        if (174 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a A[PHI: r2
      0x006a: PHI (r2v2 long) = (r2v1 long), (r2v12 long) binds: [B:20:0x0050, B:29:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4 A[PHI: r2
      0x00b4: PHI (r2v5 long) = (r2v4 long), (r2v8 long) binds: [B:49:0x009f, B:58:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        int i10;
        long j11;
        int i11;
        int i12;
        Resources resources;
        int i13;
        synchronized (this) {
            j10 = this.f73269j0;
            this.f73269j0 = 0L;
        }
        Boolean bool = this.f73155Y;
        String str = this.f73157a0;
        String str2 = this.f73154X;
        String str3 = this.f73156Z;
        long j12 = j10 & 132;
        if (j12 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j12 != 0) {
                j10 |= zM11675f0 ? 32768L : 16384L;
            }
            if (zM11675f0) {
                resources = this.f73264e0.getResources();
                i13 = R.string.formed;
            } else {
                resources = this.f73264e0.getResources();
                i13 = R.string.born;
            }
            string = resources.getString(i13);
        } else {
            string = null;
        }
        long j13 = j10 & 136;
        if (j13 == 0) {
            i10 = 0;
        } else {
            boolean z10 = str != null;
            if (j13 != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j14 = j10 & 144;
        if (j14 != 0) {
            boolean z11 = str2 != null;
            if (j14 != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            i11 = z11 ? 0 : 8;
            j11 = 0;
        } else {
            j11 = 0;
            i11 = 0;
        }
        long j15 = j10 & 160;
        if (j15 != j11) {
            boolean z12 = str3 != null;
            if (j15 != j11) {
                j10 |= z12 ? 8192L : 4096L;
            }
            i12 = z12 ? 0 : 8;
        }
        if ((136 & j10) != j11) {
            this.f73261b0.setVisibility(i10);
            C2177e.m3548a(this.f73262c0, str);
            this.f73262c0.setVisibility(i10);
        }
        if ((j10 & 160) != j11) {
            this.f73263d0.setVisibility(i12);
            this.f73264e0.setVisibility(i12);
            C2177e.m3548a(this.f73265f0, str3);
            this.f73265f0.setVisibility(i12);
        }
        if ((j10 & 132) != j11) {
            C2177e.m3548a(this.f73264e0, string);
        }
        if ((j10 & 144) != j11) {
            this.f73266g0.setVisibility(i11);
            this.f73267h0.setVisibility(i11);
            C2177e.m3548a(this.f73268i0, str2);
            this.f73268i0.setVisibility(i11);
        }
    }

    @Override // p829q8.AbstractC22253Wa
    /* JADX INFO: renamed from: o0 */
    public final void mo28836o0(String str) {
        this.f73156Z = str;
        synchronized (this) {
            this.f73269j0 |= 32;
        }
        notifyPropertyChanged(47);
        m11684b0();
    }

    @Override // p829q8.AbstractC22253Wa
    /* JADX INFO: renamed from: p0 */
    public final void mo28837p0(String str) {
        this.f73154X = str;
        synchronized (this) {
            this.f73269j0 |= 16;
        }
        notifyPropertyChanged(C13449BR.genre);
        m11684b0();
    }

    @Override // p829q8.AbstractC22253Wa
    /* JADX INFO: renamed from: q0 */
    public final void mo28838q0(String str) {
        this.f73157a0 = str;
        synchronized (this) {
            this.f73269j0 |= 8;
        }
        notifyPropertyChanged(C13449BR.hometown);
        m11684b0();
    }

    @Override // p829q8.AbstractC22253Wa
    /* JADX INFO: renamed from: r0 */
    public final void mo28839r0(Boolean bool) {
        this.f73155Y = bool;
        synchronized (this) {
            this.f73269j0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isGroup);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73269j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73269j0 = 128L;
        }
        m11684b0();
    }
}
