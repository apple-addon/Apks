package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.playback.BR;
import p398t8.e;

/* JADX INFO: renamed from: q8.nf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6034nf extends AbstractC6017mf {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final ViewDataBinding.f f73088o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f73089p0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final FrameLayout f73090m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f73091n0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f73088o0 = fVar;
        fVar.a(0, new String[]{"swiping_download_progress_button", "swiping_view_waiting_ring"}, new int[]{3, 4}, new int[]{R.layout.swiping_download_progress_button, R.layout.swiping_view_waiting_ring});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73089p0 = sparseIntArray;
        sparseIntArray.put(R.id.action_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6034nf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f73088o0, f73089p0);
        super(fVar, view, (ImageView) objArrC[1], new p((ViewStub) objArrC[2]), (AbstractC6051of) objArrC[4], (Ae) objArrC[3]);
        this.f73091n0 = -1L;
        this.f72988X.setTag(null);
        this.f72989Y.f30598e = this;
        AbstractC6051of abstractC6051of = this.f72990Z;
        if (abstractC6051of != null) {
            abstractC6051of.l = this;
        }
        Ae ae2 = this.f72991a0;
        if (ae2 != null) {
            ae2.l = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f73090m0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73091n0 |= 1;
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
            this.f73091n0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72993c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73091n0 |= 4;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (254 == i10) {
            this.f72999i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73091n0 |= 8;
            }
            notifyPropertyChanged(BR.isShowOffYourPlaylistMode);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f72994d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73091n0 |= 16;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72996f0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73091n0 |= 32;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (320 == i10) {
            this.f73001k0 = ((Long) obj).longValue();
            synchronized (this) {
                this.f73091n0 |= 64;
            }
            notifyPropertyChanged(320);
            b0();
            return true;
        }
        if (343 == i10) {
            this.f72995e0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73091n0 |= 128;
            }
            notifyPropertyChanged(BR.progress);
            b0();
            return true;
        }
        if (93 == i10) {
            this.f73002l0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73091n0 |= 256;
            }
            notifyPropertyChanged(93);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f72997g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73091n0 |= 512;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (257 == i10) {
            ((Boolean) obj).getClass();
            synchronized (this) {
                this.f73091n0 |= 1024;
            }
            notifyPropertyChanged(BR.isSwipingActionSupported);
            b0();
            return true;
        }
        if (202 == i10) {
            this.f72998h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73091n0 |= 2048;
            }
            notifyPropertyChanged(BR.isActionDisabled);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72992b0 = (R0) obj;
            synchronized (this) {
                this.f73091n0 |= 4096;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (56 != i10) {
            return false;
        }
        this.f73000j0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f73091n0 |= 8192;
        }
        notifyPropertyChanged(56);
        b0();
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
    public final void l() {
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
            j10 = this.f73091n0;
            this.f73091n0 = 0L;
        }
        boolean z13 = this.f72993c0;
        boolean z14 = this.f72999i0;
        boolean z15 = this.f72994d0;
        int i15 = this.f72996f0;
        long j13 = this.f73001k0;
        float f10 = this.f72995e0;
        int i16 = this.f73002l0;
        boolean z16 = this.f72997g0;
        boolean z17 = this.f72998h0;
        R0 r10 = this.f72992b0;
        int i17 = this.f73000j0;
        long j14 = j10 & 16664;
        if (j14 != 0 && j14 != 0) {
            j10 = z14 ? j10 | 65536 : j10 | 32768;
        }
        int i18 = 0;
        if ((j10 & 24788) != 0) {
            long j15 = j10 & 24724;
            if (j15 != 0) {
                int i19 = SwipingTrackActionButton.f40699Q;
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
            boolean zR = SwipingTrackActionButton.r(j13, z13, z15, f10, i17);
            if ((j10 & 24788) != 0) {
                j10 |= zR ? 1048576L : 524288L;
            }
            i10 = zR ? 0 : 8;
            i11 = i14;
        } else {
            i10 = 0;
            i11 = 0;
        }
        long j16 = j10 & 25684;
        if (j16 != 0) {
            int i20 = SwipingTrackActionButton.f40699Q;
            z10 = z14;
            boolean z19 = i17 == 3 || e.f76164b.a().c(String.valueOf(j13));
            if (j16 != 0) {
                j10 |= z19 ? 4194304L : 2097152L;
            }
            if (!z19) {
                i12 = 8;
            }
            if ((j10 & 32768) != 0) {
                int i21 = SwipingTrackActionButton.f40699Q;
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
                this.f72988X.setVisibility(i12);
            }
            if ((j10 & 16400) != 0) {
                if (this.f72989Y.a()) {
                    this.f72989Y.f30595b.j0(13, Boolean.valueOf(z15));
                }
                this.f72990Z.o0(z15);
                this.f72991a0.o0(z15);
            }
            if ((j10 & 16416) != 0 && this.f72989Y.a()) {
                this.f72989Y.f30595b.j0(76, Integer.valueOf(i15));
            }
            if ((20480 & j10) != 0 && this.f72989Y.a()) {
                this.f72989Y.f30595b.j0(95, r10);
            }
            if ((16388 & j10) != 0) {
                if (this.f72989Y.a()) {
                    this.f72989Y.f30595b.j0(219, Boolean.valueOf(z13));
                }
                this.f72990Z.q0(z13);
                this.f72991a0.q0(z13);
            }
            if ((16896 & j10) != 0 && this.f72989Y.a()) {
                this.f72989Y.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z16));
            }
            if ((j10 & 16664) != 0 && !this.f72989Y.a()) {
                this.f72989Y.f30594a.setVisibility(i13);
            }
            if ((16512 & j10) != 0) {
                this.f72990Z.setProgress(f10);
                this.f72991a0.setProgress(f10);
            }
            if ((16448 & j10) != 0) {
                this.f72990Z.setPersistentId(j13);
            }
            if ((24576 & j10) != 0) {
                this.f72990Z.p0(i17);
                this.f72991a0.p0(i17);
            }
            if ((j10 & 24788) != 0) {
                this.f72990Z.f30564d.setVisibility(i10);
            }
            if ((j10 & 24724) != 0) {
                this.f72991a0.f30564d.setVisibility(i11);
            }
            if ((j10 & 18432) != 0) {
                this.f73090m0.setClickable(z17);
            }
            this.f72991a0.m();
            this.f72990Z.m();
            viewDataBinding = this.f72989Y.f30595b;
            if (viewDataBinding != null) {
                viewDataBinding.m();
            }
        }
        z10 = z14;
        i12 = 0;
        if ((j10 & 32768) != 0) {
            int i22 = SwipingTrackActionButton.f40699Q;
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
            this.f72988X.setVisibility(i12);
        }
        if ((j10 & 16400) != 0) {
            if (this.f72989Y.a()) {
                this.f72989Y.f30595b.j0(13, Boolean.valueOf(z15));
            }
            this.f72990Z.o0(z15);
            this.f72991a0.o0(z15);
        }
        if ((j10 & 16416) != 0) {
            this.f72989Y.f30595b.j0(76, Integer.valueOf(i15));
        }
        if ((20480 & j10) != 0) {
            this.f72989Y.f30595b.j0(95, r10);
        }
        if ((16388 & j10) != 0) {
            if (this.f72989Y.a()) {
                this.f72989Y.f30595b.j0(219, Boolean.valueOf(z13));
            }
            this.f72990Z.q0(z13);
            this.f72991a0.q0(z13);
        }
        if ((16896 & j10) != 0) {
            this.f72989Y.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z16));
        }
        if ((j10 & 16664) != 0) {
            this.f72989Y.f30594a.setVisibility(i13);
        }
        if ((16512 & j10) != 0) {
            this.f72990Z.setProgress(f10);
            this.f72991a0.setProgress(f10);
        }
        if ((16448 & j10) != 0) {
            this.f72990Z.setPersistentId(j13);
        }
        if ((24576 & j10) != 0) {
            this.f72990Z.p0(i17);
            this.f72991a0.p0(i17);
        }
        if ((j10 & 24788) != 0) {
            this.f72990Z.f30564d.setVisibility(i10);
        }
        if ((j10 & 24724) != 0) {
            this.f72991a0.f30564d.setVisibility(i11);
        }
        if ((j10 & 18432) != 0) {
            this.f73090m0.setClickable(z17);
        }
        this.f72991a0.m();
        this.f72990Z.m();
        viewDataBinding = this.f72989Y.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73091n0 != 0) {
                    return true;
                }
                return this.f72991a0.v() || this.f72990Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73091n0 = 16384L;
        }
        this.f72991a0.x();
        this.f72990Z.x();
        b0();
    }
}
