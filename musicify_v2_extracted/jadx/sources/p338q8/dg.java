package p338q8;

import U8.d;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.controller.a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;
import p398t8.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class dg extends cg implements d.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final ViewDataBinding.f f72185p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f72186q0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final FrameLayout f72187m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final d f72188n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f72189o0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f72185p0 = fVar;
        fVar.a(0, new String[]{"download_progress_button", "view_waiting_ring"}, new int[]{3, 4}, new int[]{R.layout.download_progress_button, R.layout.view_waiting_ring});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72186q0 = sparseIntArray;
        sparseIntArray.put(R.id.action_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dg(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f72185p0, f72186q0);
        super(fVar, view, (TintableImageView) objArrC[1], new p((ViewStub) objArrC[2]), (gg) objArrC[4], (AbstractC5819b3) objArrC[3]);
        this.f72189o0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72079X.setTag(null);
        this.f72080Y.f30598e = this;
        gg ggVar = this.f72081Z;
        if (ggVar != null) {
            ggVar.l = this;
        }
        AbstractC5819b3 abstractC5819b3 = this.f72082a0;
        if (abstractC5819b3 != null) {
            abstractC5819b3.l = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f72187m0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72188n0 = new d(this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72189o0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72189o0 |= 2;
            }
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72189o0 |= 4;
        }
        return true;
    }

    @Override // U8.d.a
    public final boolean h(View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72085d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72189o0 |= 8;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (254 == i10) {
            this.f72091j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72189o0 |= 16;
            }
            notifyPropertyChanged(BR.isShowOffYourPlaylistMode);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f72086e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72189o0 |= 32;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72088g0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72189o0 |= 64;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (343 == i10) {
            this.f72087f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72189o0 |= 128;
            }
            notifyPropertyChanged(BR.progress);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f72089h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72189o0 |= 256;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 == i10) {
            BaseContentItem baseContentItem = (BaseContentItem) obj;
            n0(1, baseContentItem);
            this.f72083b0 = baseContentItem;
            synchronized (this) {
                this.f72189o0 |= 2;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (206 == i10) {
            this.f72093l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72189o0 |= 512;
            }
            notifyPropertyChanged(BR.isAvailable);
            b0();
            return true;
        }
        if (257 == i10) {
            this.f72092k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72189o0 |= 1024;
            }
            notifyPropertyChanged(BR.isSwipingActionSupported);
            b0();
            return true;
        }
        if (202 == i10) {
            this.f72090i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72189o0 |= 2048;
            }
            notifyPropertyChanged(BR.isActionDisabled);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72084c0 = (R0) obj;
        synchronized (this) {
            this.f72189o0 |= 4096;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0157  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        int i12;
        long j11;
        boolean z10;
        long j12;
        int i13;
        long j13;
        boolean z11;
        long j14;
        synchronized (this) {
            j10 = this.f72189o0;
            this.f72189o0 = 0L;
        }
        boolean z12 = this.f72085d0;
        boolean z13 = this.f72091j0;
        boolean z14 = this.f72086e0;
        int i14 = this.f72088g0;
        float f10 = this.f72087f0;
        boolean z15 = this.f72089h0;
        BaseContentItem baseContentItem = this.f72083b0;
        boolean z16 = this.f72093l0;
        boolean z17 = this.f72092k0;
        boolean z18 = this.f72090i0;
        R0 r10 = this.f72084c0;
        long j15 = j10 & 8242;
        if (j15 != 0 && j15 != 0) {
            j10 = z13 ? j10 | 32768 : j10 | 16384;
        }
        long j16 = j10 & 8362;
        if (j16 != 0) {
            boolean zJ = TrackActionButton.j(baseContentItem, z12, z14, f10);
            boolean zK = TrackActionButton.k(baseContentItem, z12, z14, f10);
            if (j16 != 0) {
                j10 |= zJ ? 8388608L : 4194304L;
            }
            if ((j10 & 8362) != 0) {
                j10 |= zK ? 524288L : 262144L;
            }
            i10 = zJ ? 0 : 8;
            i11 = zK ? 0 : 8;
        } else {
            i10 = 0;
            i11 = 0;
        }
        long j17 = j10 & 9258;
        if (j17 != 0) {
            int i15 = TrackActionButton.f40705x;
            if (z17) {
                if (baseContentItem != null) {
                    j13 = j10;
                    if (!e.a().b(Long.toString(baseContentItem.getPersistentId())) && ((!baseContentItem.isDownloading() || !a.m()) && !baseContentItem.isDownloaded() && ((baseContentItem.getContentType() == 0 || baseContentItem.isLoading() || baseContentItem.isDownloading() || z14 || (baseContentItem.isDownloaded() && baseContentItem.isInLibrary())) && !z12))) {
                        z11 = false;
                    }
                    baseContentItem.getTitle();
                    baseContentItem.getPersistentId();
                } else {
                    j13 = j10;
                }
                z11 = true;
                baseContentItem.getTitle();
                baseContentItem.getPersistentId();
            } else {
                j13 = j10;
                z11 = baseContentItem != null && (baseContentItem.isDownloaded() || ((baseContentItem == null || (baseContentItem.getPersistentId() > 0L ? 1 : (baseContentItem.getPersistentId() == 0L ? 0 : -1)) <= 0) ? false : e.a().c(Long.toString(baseContentItem.getPersistentId()))));
            }
            if (j17 != 0) {
                j14 = j13 | (z11 ? 131072L : 65536L);
            } else {
                j14 = j13;
            }
            i12 = z11 ? 0 : 8;
            j10 = j14;
        } else {
            i12 = 0;
        }
        if ((j10 & 16384) != 0) {
            int i16 = TrackActionButton.f40705x;
            if (z14) {
                j11 = j10;
                int contentType = baseContentItem.getContentType();
                if (contentType != 3 && contentType != 4 && contentType != 5 && contentType != 33 && contentType != 35) {
                    z10 = true;
                }
            } else {
                j11 = j10;
            }
            z10 = false;
        } else {
            j11 = j10;
            z10 = false;
        }
        long j18 = j11 & 8242;
        if (j18 != 0) {
            boolean z19 = z13 ? true : z10;
            if (j18 != 0) {
                j12 = j11 | (z19 ? 2097152L : 1048576L);
            } else {
                j12 = j11;
            }
            i13 = z19 ? 0 : 8;
        } else {
            j12 = j11;
            i13 = 0;
        }
        if ((j12 & 8192) != 0) {
            this.f72079X.setOnTouchListener(this.f72188n0);
        }
        if ((j12 & 9258) != 0) {
            this.f72079X.setVisibility(i12);
            W2 w2P = this.f30570k.p();
            TintableImageView tintableImageView = this.f72079X;
            if (z14) {
                tintableImageView.setVisibility(8);
            } else {
                w2P.K(tintableImageView, baseContentItem, z12, z17);
            }
        }
        if ((j12 & 8224) != 0) {
            if (this.f72080Y.a()) {
                this.f72080Y.f30595b.j0(13, Boolean.valueOf(z14));
            }
            this.f72081Z.o0(z14);
            this.f72082a0.o0(z14);
        }
        if ((j12 & 8194) != 0) {
            if (this.f72080Y.a()) {
                this.f72080Y.f30595b.j0(75, baseContentItem);
            }
            this.f72081Z.r0(baseContentItem);
            this.f72082a0.r0(baseContentItem);
        }
        if ((j12 & 8256) != 0 && this.f72080Y.a()) {
            this.f72080Y.f30595b.j0(76, Integer.valueOf(i14));
        }
        if ((j12 & 12288) != 0) {
            if (this.f72080Y.a()) {
                this.f72080Y.f30595b.j0(95, r10);
            }
            this.f72081Z.p0(r10);
            this.f72082a0.p0(r10);
        }
        if ((j12 & 8200) != 0) {
            if (this.f72080Y.a()) {
                this.f72080Y.f30595b.j0(219, Boolean.valueOf(z12));
            }
            this.f72081Z.q0(z12);
            this.f72082a0.q0(z12);
        }
        if ((j12 & 8448) != 0 && this.f72080Y.a()) {
            this.f72080Y.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z15));
        }
        if ((j12 & 8704) != 0 && this.f72080Y.a()) {
            this.f72080Y.f30595b.j0(BR.isAvailable, Boolean.valueOf(z16));
        }
        if ((j12 & 8242) != 0 && !this.f72080Y.a()) {
            this.f72080Y.f30594a.setVisibility(i13);
        }
        if ((j12 & 8320) != 0) {
            this.f72081Z.setProgress(f10);
            this.f72082a0.setProgress(f10);
        }
        if ((j12 & 8362) != 0) {
            this.f72081Z.f30564d.setVisibility(i11);
            this.f72082a0.f30564d.setVisibility(i10);
        }
        if ((j12 & 10240) != 0) {
            this.f72187m0.setClickable(z18);
        }
        if ((j12 & 8226) != 0) {
            this.f30570k.p().h(this.f72187m0, baseContentItem);
        }
        this.f72082a0.m();
        this.f72081Z.m();
        ViewDataBinding viewDataBinding = this.f72080Y.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72189o0 != 0) {
                    return true;
                }
                return this.f72082a0.v() || this.f72081Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72189o0 = 8192L;
        }
        this.f72082a0.x();
        this.f72081Z.x();
        b0();
    }
}
