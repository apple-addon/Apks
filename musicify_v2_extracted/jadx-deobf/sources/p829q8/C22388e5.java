package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.e5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22388e5 extends AbstractC22370d5 {

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f73936p0;

    /* JADX INFO: renamed from: o0 */
    public long f73937o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73936p0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_list, 7);
        sparseIntArray.put(R.id.close_button, 8);
        sparseIntArray.put(R.id.insert_dynamic_interactive_view, 9);
        sparseIntArray.put(R.id.optional_viewstub, 10);
        sparseIntArray.put(R.id.connecting_loader, 11);
        sparseIntArray.put(R.id.loader_progress, 12);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (318 == i10) {
            mo28868r0((String) obj);
            return true;
        }
        if (276 == i10) {
            mo28866p0((String) obj);
            return true;
        }
        if (159 == i10) {
            return true;
        }
        if (317 == i10) {
            mo28867q0((String) obj);
            return true;
        }
        if (62 == i10) {
            mo28865o0((String) obj);
            return true;
        }
        if (461 == i10) {
            mo28870t0((String) obj);
            return true;
        }
        if (445 != i10) {
            return false;
        }
        mo28869s0((Integer) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r2
      0x003a: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x0021, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        int i11;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f73937o0;
            this.f73937o0 = 0L;
        }
        String str = this.f73839j0;
        String str2 = this.f73843n0;
        String str3 = this.f73840k0;
        String str4 = this.f73841l0;
        String str5 = this.f73842m0;
        Integer num = this.f73838i0;
        long j12 = j10 & 144;
        int i12 = 8;
        if (j12 == 0) {
            i10 = 0;
        } else {
            boolean z10 = str4 == null;
            if (j12 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j13 = j10 & 160;
        if (j13 != 0) {
            boolean z11 = str5 == null;
            if (j13 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            i11 = z11 ? 8 : 0;
            j11 = 0;
        } else {
            j11 = 0;
            i11 = 0;
        }
        long j14 = j10 & 192;
        if (j14 != j11) {
            iM11674e0 = ViewDataBinding.m11674e0(num);
            boolean z12 = iM11674e0 == 0;
            if (j14 != j11) {
                j10 |= z12 ? 8192L : 4096L;
            }
            if (!z12) {
                i12 = 0;
            }
        } else {
            iM11674e0 = 0;
            i12 = 0;
        }
        if ((128 & j10) != j11) {
            CustomTextButton customTextButton = this.f73830a0;
            C22014I8.m28656z(customTextButton, customTextButton.getResources().getDimension(R.dimen.light_identity_cta_button_margin));
            CustomTextButton customTextButton2 = this.f73830a0;
            C22014I8.m28655y(customTextButton2, customTextButton2.getResources().getDimension(R.dimen.light_identity_cta_button_margin));
        }
        if ((j10 & 144) != j11) {
            this.f73830a0.setVisibility(i10);
            C2177e.m3548a(this.f73830a0, str4);
        }
        if ((130 & j10) != j11) {
            C2177e.m3548a(this.f73832c0, str2);
        }
        if ((136 & j10) != j11) {
            C2177e.m3548a(this.f73834e0, str3);
        }
        if ((129 & j10) != j11) {
            C2177e.m3548a(this.f73835f0, str);
        }
        if ((j10 & 192) != j11) {
            this.f73836g0.setVisibility(i12);
            this.f73836g0.setImageResource(iM11674e0);
        }
        if ((j10 & 160) != j11) {
            C2177e.m3548a(this.f73837h0, str5);
            this.f73837h0.setVisibility(i11);
        }
        ViewDataBinding viewDataBinding = this.f73831b0.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
        ViewDataBinding viewDataBinding2 = this.f73833d0.f31049b;
        if (viewDataBinding2 != null) {
            viewDataBinding2.m11692m();
        }
    }

    @Override // p829q8.AbstractC22370d5
    /* JADX INFO: renamed from: o0 */
    public final void mo28865o0(String str) {
        this.f73841l0 = str;
        synchronized (this) {
            this.f73937o0 |= 16;
        }
        notifyPropertyChanged(62);
        m11684b0();
    }

    @Override // p829q8.AbstractC22370d5
    /* JADX INFO: renamed from: p0 */
    public final void mo28866p0(String str) {
        this.f73843n0 = str;
        synchronized (this) {
            this.f73937o0 |= 2;
        }
        notifyPropertyChanged(C13449BR.loaderMessage);
        m11684b0();
    }

    @Override // p829q8.AbstractC22370d5
    /* JADX INFO: renamed from: q0 */
    public final void mo28867q0(String str) {
        this.f73840k0 = str;
        synchronized (this) {
            this.f73937o0 |= 8;
        }
        notifyPropertyChanged(317);
        m11684b0();
    }

    @Override // p829q8.AbstractC22370d5
    /* JADX INFO: renamed from: r0 */
    public final void mo28868r0(String str) {
        this.f73839j0 = str;
        synchronized (this) {
            this.f73937o0 |= 1;
        }
        notifyPropertyChanged(318);
        m11684b0();
    }

    @Override // p829q8.AbstractC22370d5
    /* JADX INFO: renamed from: s0 */
    public final void mo28869s0(Integer num) {
        this.f73838i0 = num;
        synchronized (this) {
            this.f73937o0 |= 64;
        }
        notifyPropertyChanged(C13449BR.topImage);
        m11684b0();
    }

    @Override // p829q8.AbstractC22370d5
    /* JADX INFO: renamed from: t0 */
    public final void mo28870t0(String str) {
        this.f73842m0 = str;
        synchronized (this) {
            this.f73937o0 |= 32;
        }
        notifyPropertyChanged(C13449BR.warningMessage);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73937o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73937o0 = 128L;
        }
        m11684b0();
    }
}
