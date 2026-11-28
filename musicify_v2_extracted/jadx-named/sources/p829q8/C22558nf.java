package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.playback.C13449BR;
import p881t8.C23304e;

/* JADX INFO: renamed from: q8.nf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22558nf extends AbstractC22541mf {

    /* JADX INFO: renamed from: o0 */
    public static final ViewDataBinding.C8869f f74796o0;

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f74797p0;

    /* JADX INFO: renamed from: m0 */
    public final FrameLayout f74798m0;

    /* JADX INFO: renamed from: n0 */
    public long f74799n0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f74796o0 = c8869f;
        c8869f.m11700a(0, new String[]{"swiping_download_progress_button", "swiping_view_waiting_ring"}, new int[]{3, 4}, new int[]{R.layout.swiping_download_progress_button, R.layout.swiping_view_waiting_ring});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74797p0 = sparseIntArray;
        sparseIntArray.put(R.id.action_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22558nf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f74796o0, f74797p0);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[1], new C8889p((ViewStub) objArrM11671C[2]), (AbstractC22575of) objArrM11671C[4], (AbstractC21884Ae) objArrM11671C[3]);
        this.f74799n0 = -1L;
        this.f74696X.setTag(null);
        this.f74697Y.f31052e = this;
        AbstractC22575of abstractC22575of = this.f74698Z;
        if (abstractC22575of != null) {
            abstractC22575of.f31024l = this;
        }
        AbstractC21884Ae abstractC21884Ae = this.f74699a0;
        if (abstractC21884Ae != null) {
            abstractC21884Ae.f31024l = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f74798m0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74799n0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74799n0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f74701c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74799n0 |= 4;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (254 == i10) {
            this.f74707i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74799n0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isShowOffYourPlaylistMode);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f74702d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74799n0 |= 16;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74704f0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74799n0 |= 32;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (320 == i10) {
            this.f74709k0 = ((Long) obj).longValue();
            synchronized (this) {
                this.f74799n0 |= 64;
            }
            notifyPropertyChanged(320);
            m11684b0();
            return true;
        }
        if (343 == i10) {
            this.f74703e0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74799n0 |= 128;
            }
            notifyPropertyChanged(C13449BR.progress);
            m11684b0();
            return true;
        }
        if (93 == i10) {
            this.f74710l0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74799n0 |= 256;
            }
            notifyPropertyChanged(93);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f74705g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74799n0 |= 512;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (257 == i10) {
            ((Boolean) obj).getClass();
            synchronized (this) {
                this.f74799n0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.isSwipingActionSupported);
            m11684b0();
            return true;
        }
        if (202 == i10) {
            this.f74706h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74799n0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.isActionDisabled);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74700b0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74799n0 |= 4096;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (56 != i10) {
            return false;
        }
        this.f74708j0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f74799n0 |= 8192;
        }
        notifyPropertyChanged(56);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0139  */
    /* JADX WARN: Code duplicated, block: B:102:0x0141  */
    /* JADX WARN: Code duplicated, block: B:116:0x0196  */
    /* JADX WARN: Code duplicated, block: B:118:0x019e  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:135:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:138:0x020a  */
    /* JADX WARN: Code duplicated, block: B:141:0x021a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0229  */
    /* JADX WARN: Code duplicated, block: B:147:0x0239  */
    /* JADX WARN: Code duplicated, block: B:150:0x024e  */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0081 A[PHI: r2
      0x0081: PHI (r2v11 long) = (r2v1 long), (r2v15 long) binds: [B:15:0x0051, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:97:0x012c  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        long j11;
        int i13;
        ViewDataBinding viewDataBinding;
        boolean z12;
        long j12;
        int i14;
        synchronized (this) {
            j10 = this.f74799n0;
            this.f74799n0 = 0L;
        }
        boolean z13 = this.f74701c0;
        boolean z14 = this.f74707i0;
        boolean z15 = this.f74702d0;
        int i15 = this.f74704f0;
        long j13 = this.f74709k0;
        float f10 = this.f74703e0;
        int i16 = this.f74710l0;
        boolean z16 = this.f74705g0;
        boolean z17 = this.f74706h0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74700b0;
        int i17 = this.f74708j0;
        long j14 = j10 & 16664;
        if (j14 != 0 && j14 != 0) {
            j10 = z14 ? j10 | 65536 : j10 | 32768;
        }
        int i18 = 0;
        if ((j10 & 24788) != 0) {
            long j15 = j10 & 24724;
            if (j15 != 0) {
                int i19 = SwipingTrackActionButton.f41887Q;
                boolean z18 = (z13 || z15 || (i17 != 4 && (i17 == 3 || f10 <= 0.0f))) ? false : true;
                if (j15 != 0) {
                    j10 |= z18 ? 262144L : 131072L;
                }
                if (z18) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
            } else {
                i14 = 0;
            }
            boolean zM15876r = SwipingTrackActionButton.m15876r(j13, z13, z15, f10, i17);
            if ((j10 & 24788) != 0) {
                j10 |= zM15876r ? 1048576L : 524288L;
            }
            i10 = zM15876r ? 0 : 8;
            i11 = i14;
        } else {
            i10 = 0;
            i11 = 0;
        }
        long j16 = j10 & 25684;
        if (j16 != 0) {
            int i20 = SwipingTrackActionButton.f41887Q;
            z10 = z14;
            boolean z19 = i17 == 3 || C23304e.f77909b.m29612a().m29609c(String.valueOf(j13));
            if (j16 != 0) {
                j10 |= z19 ? 4194304L : 2097152L;
            }
            if (!z19) {
                i12 = 8;
            }
            if ((j10 & 32768) != 0) {
                int i21 = SwipingTrackActionButton.f41887Q;
                if (z15 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 33 || i16 == 35) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            } else {
                z11 = false;
            }
            j11 = j10 & 16664;
            if (j11 != 0) {
                z12 = z10 ? true : z11;
                if (j11 != 0) {
                    if (z12) {
                        j12 = 16777216;
                    } else {
                        j12 = 8388608;
                    }
                    j10 |= j12;
                }
                if (!z12) {
                    i18 = 8;
                }
            }
            i13 = i18;
            if ((j10 & 25684) != 0) {
                this.f74696X.setVisibility(i12);
            }
            if ((j10 & 16400) != 0) {
                if (this.f74697Y.m11719a()) {
                    this.f74697Y.f31049b.mo11688j0(13, Boolean.valueOf(z15));
                }
                this.f74698Z.mo29014o0(z15);
                this.f74699a0.mo28572o0(z15);
            }
            if ((j10 & 16416) != 0 && this.f74697Y.m11719a()) {
                this.f74697Y.f31049b.mo11688j0(76, Integer.valueOf(i15));
            }
            if ((20480 & j10) != 0 && this.f74697Y.m11719a()) {
                this.f74697Y.f31049b.mo11688j0(95, interfaceC11571R0);
            }
            if ((16388 & j10) != 0) {
                if (this.f74697Y.m11719a()) {
                    this.f74697Y.f31049b.mo11688j0(219, Boolean.valueOf(z13));
                }
                this.f74698Z.mo29016q0(z13);
                this.f74699a0.mo28574q0(z13);
            }
            if ((16896 & j10) != 0 && this.f74697Y.m11719a()) {
                this.f74697Y.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z16));
            }
            if ((j10 & 16664) != 0 && !this.f74697Y.m11719a()) {
                this.f74697Y.f31048a.setVisibility(i13);
            }
            if ((16512 & j10) != 0) {
                this.f74698Z.setProgress(f10);
                this.f74699a0.setProgress(f10);
            }
            if ((16448 & j10) != 0) {
                this.f74698Z.setPersistentId(j13);
            }
            if ((24576 & j10) != 0) {
                this.f74698Z.mo29015p0(i17);
                this.f74699a0.mo28573p0(i17);
            }
            if ((j10 & 24788) != 0) {
                this.f74698Z.f31017d.setVisibility(i10);
            }
            if ((j10 & 24724) != 0) {
                this.f74699a0.f31017d.setVisibility(i11);
            }
            if ((j10 & 18432) != 0) {
                this.f74798m0.setClickable(z17);
            }
            this.f74699a0.m11692m();
            this.f74698Z.m11692m();
            viewDataBinding = this.f74697Y.f31049b;
            if (viewDataBinding != null) {
                viewDataBinding.m11692m();
            }
        }
        z10 = z14;
        i12 = 0;
        if ((j10 & 32768) != 0) {
            int i22 = SwipingTrackActionButton.f41887Q;
            if (z15) {
                z11 = false;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        j11 = j10 & 16664;
        if (j11 != 0) {
            if (z10) {
            }
            if (j11 != 0) {
                if (z12) {
                    j12 = 16777216;
                } else {
                    j12 = 8388608;
                }
                j10 |= j12;
            }
            if (!z12) {
                i18 = 8;
            }
        }
        i13 = i18;
        if ((j10 & 25684) != 0) {
            this.f74696X.setVisibility(i12);
        }
        if ((j10 & 16400) != 0) {
            if (this.f74697Y.m11719a()) {
                this.f74697Y.f31049b.mo11688j0(13, Boolean.valueOf(z15));
            }
            this.f74698Z.mo29014o0(z15);
            this.f74699a0.mo28572o0(z15);
        }
        if ((j10 & 16416) != 0) {
            this.f74697Y.f31049b.mo11688j0(76, Integer.valueOf(i15));
        }
        if ((20480 & j10) != 0) {
            this.f74697Y.f31049b.mo11688j0(95, interfaceC11571R0);
        }
        if ((16388 & j10) != 0) {
            if (this.f74697Y.m11719a()) {
                this.f74697Y.f31049b.mo11688j0(219, Boolean.valueOf(z13));
            }
            this.f74698Z.mo29016q0(z13);
            this.f74699a0.mo28574q0(z13);
        }
        if ((16896 & j10) != 0) {
            this.f74697Y.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z16));
        }
        if ((j10 & 16664) != 0) {
            this.f74697Y.f31048a.setVisibility(i13);
        }
        if ((16512 & j10) != 0) {
            this.f74698Z.setProgress(f10);
            this.f74699a0.setProgress(f10);
        }
        if ((16448 & j10) != 0) {
            this.f74698Z.setPersistentId(j13);
        }
        if ((24576 & j10) != 0) {
            this.f74698Z.mo29015p0(i17);
            this.f74699a0.mo28573p0(i17);
        }
        if ((j10 & 24788) != 0) {
            this.f74698Z.f31017d.setVisibility(i10);
        }
        if ((j10 & 24724) != 0) {
            this.f74699a0.f31017d.setVisibility(i11);
        }
        if ((j10 & 18432) != 0) {
            this.f74798m0.setClickable(z17);
        }
        this.f74699a0.m11692m();
        this.f74698Z.m11692m();
        viewDataBinding = this.f74697Y.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74799n0 != 0) {
                    return true;
                }
                return this.f74699a0.mo11696v() || this.f74698Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74799n0 = 16384L;
        }
        this.f74699a0.mo11697x();
        this.f74698Z.mo11697x();
        m11684b0();
    }
}
