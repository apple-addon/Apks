package p829q8;

import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;
import p427U8.ViewOnTouchListenerC6671d;
import p881t8.C23304e;

/* JADX INFO: renamed from: q8.dg */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22381dg extends AbstractC22363cg implements ViewOnTouchListenerC6671d.a {

    /* JADX INFO: renamed from: p0 */
    public static final ViewDataBinding.C8869f f73893p0;

    /* JADX INFO: renamed from: q0 */
    public static final SparseIntArray f73894q0;

    /* JADX INFO: renamed from: m0 */
    public final FrameLayout f73895m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnTouchListenerC6671d f73896n0;

    /* JADX INFO: renamed from: o0 */
    public long f73897o0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f73893p0 = c8869f;
        c8869f.m11700a(0, new String[]{"download_progress_button", "view_waiting_ring"}, new int[]{3, 4}, new int[]{R.layout.download_progress_button, R.layout.view_waiting_ring});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73894q0 = sparseIntArray;
        sparseIntArray.put(R.id.action_checkbox, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22381dg(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f73893p0, f73894q0);
        super(interfaceC8877f, view, (TintableImageView) objArrM11671C[1], new C8889p((ViewStub) objArrM11671C[2]), (AbstractC22435gg) objArrM11671C[4], (AbstractC22332b3) objArrM11671C[3]);
        this.f73897o0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f73787X.setTag(null);
        this.f73788Y.f31052e = this;
        AbstractC22435gg abstractC22435gg = this.f73789Z;
        if (abstractC22435gg != null) {
            abstractC22435gg.f31024l = this;
        }
        AbstractC22332b3 abstractC22332b3 = this.f73790a0;
        if (abstractC22332b3 != null) {
            abstractC22332b3.f31024l = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f73895m0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73896n0 = new ViewOnTouchListenerC6671d(this);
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
                this.f73897o0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73897o0 |= 2;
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
            this.f73897o0 |= 4;
        }
        return true;
    }

    @Override // p427U8.ViewOnTouchListenerC6671d.a
    /* JADX INFO: renamed from: h */
    public final boolean mo9032h(View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73793d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73897o0 |= 8;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (254 == i10) {
            this.f73799j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73897o0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isShowOffYourPlaylistMode);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f73794e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73897o0 |= 32;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73796g0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73897o0 |= 64;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (343 == i10) {
            this.f73795f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73897o0 |= 128;
            }
            notifyPropertyChanged(C13449BR.progress);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f73797h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73897o0 |= 256;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            BaseContentItem baseContentItem = (BaseContentItem) obj;
            m11695n0(1, baseContentItem);
            this.f73791b0 = baseContentItem;
            synchronized (this) {
                this.f73897o0 |= 2;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (206 == i10) {
            this.f73801l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73897o0 |= 512;
            }
            notifyPropertyChanged(C13449BR.isAvailable);
            m11684b0();
            return true;
        }
        if (257 == i10) {
            this.f73800k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73897o0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.isSwipingActionSupported);
            m11684b0();
            return true;
        }
        if (202 == i10) {
            this.f73798i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73897o0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.isActionDisabled);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73792c0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73897o0 |= 4096;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0157  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f73897o0;
            this.f73897o0 = 0L;
        }
        boolean z12 = this.f73793d0;
        boolean z13 = this.f73799j0;
        boolean z14 = this.f73794e0;
        int i14 = this.f73796g0;
        float f10 = this.f73795f0;
        boolean z15 = this.f73797h0;
        BaseContentItem baseContentItem = this.f73791b0;
        boolean z16 = this.f73801l0;
        boolean z17 = this.f73800k0;
        boolean z18 = this.f73798i0;
        InterfaceC11571R0 interfaceC11571R0 = this.f73792c0;
        long j15 = j10 & 8242;
        if (j15 != 0 && j15 != 0) {
            j10 = z13 ? j10 | 32768 : j10 | 16384;
        }
        long j16 = j10 & 8362;
        if (j16 != 0) {
            boolean zM15878j = TrackActionButton.m15878j(baseContentItem, z12, z14, f10);
            boolean zM15879k = TrackActionButton.m15879k(baseContentItem, z12, z14, f10);
            if (j16 != 0) {
                j10 |= zM15878j ? 8388608L : 4194304L;
            }
            if ((j10 & 8362) != 0) {
                j10 |= zM15879k ? 524288L : 262144L;
            }
            i10 = zM15878j ? 0 : 8;
            i11 = zM15879k ? 0 : 8;
        } else {
            i10 = 0;
            i11 = 0;
        }
        long j17 = j10 & 9258;
        if (j17 != 0) {
            int i15 = TrackActionButton.f41893x;
            if (z17) {
                if (baseContentItem != null) {
                    j13 = j10;
                    if (!C23304e.m29607a().m29608b(Long.toString(baseContentItem.getPersistentId())) && ((!baseContentItem.isDownloading() || !C12357a.m16317m()) && !baseContentItem.isDownloaded() && ((baseContentItem.getContentType() == 0 || baseContentItem.isLoading() || baseContentItem.isDownloading() || z14 || (baseContentItem.isDownloaded() && baseContentItem.isInLibrary())) && !z12))) {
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
                z11 = baseContentItem != null && (baseContentItem.isDownloaded() || ((baseContentItem == null || (baseContentItem.getPersistentId() > 0L ? 1 : (baseContentItem.getPersistentId() == 0L ? 0 : -1)) <= 0) ? false : C23304e.m29607a().m29609c(Long.toString(baseContentItem.getPersistentId()))));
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
            int i16 = TrackActionButton.f41893x;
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
            this.f73787X.setOnTouchListener(this.f73896n0);
        }
        if ((j12 & 9258) != 0) {
            this.f73787X.setVisibility(i12);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            TintableImageView tintableImageView = this.f73787X;
            if (z14) {
                tintableImageView.setVisibility(8);
            } else {
                c22245w2Mo11711p.mo15907K(tintableImageView, baseContentItem, z12, z17);
            }
        }
        if ((j12 & 8224) != 0) {
            if (this.f73788Y.m11719a()) {
                this.f73788Y.f31049b.mo11688j0(13, Boolean.valueOf(z14));
            }
            this.f73789Z.mo28916o0(z14);
            this.f73790a0.mo28858o0(z14);
        }
        if ((j12 & 8194) != 0) {
            if (this.f73788Y.m11719a()) {
                this.f73788Y.f31049b.mo11688j0(75, baseContentItem);
            }
            this.f73789Z.mo28919r0(baseContentItem);
            this.f73790a0.mo28861r0(baseContentItem);
        }
        if ((j12 & 8256) != 0 && this.f73788Y.m11719a()) {
            this.f73788Y.f31049b.mo11688j0(76, Integer.valueOf(i14));
        }
        if ((j12 & 12288) != 0) {
            if (this.f73788Y.m11719a()) {
                this.f73788Y.f31049b.mo11688j0(95, interfaceC11571R0);
            }
            this.f73789Z.mo28917p0(interfaceC11571R0);
            this.f73790a0.mo28859p0(interfaceC11571R0);
        }
        if ((j12 & 8200) != 0) {
            if (this.f73788Y.m11719a()) {
                this.f73788Y.f31049b.mo11688j0(219, Boolean.valueOf(z12));
            }
            this.f73789Z.mo28918q0(z12);
            this.f73790a0.mo28860q0(z12);
        }
        if ((j12 & 8448) != 0 && this.f73788Y.m11719a()) {
            this.f73788Y.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z15));
        }
        if ((j12 & 8704) != 0 && this.f73788Y.m11719a()) {
            this.f73788Y.f31049b.mo11688j0(C13449BR.isAvailable, Boolean.valueOf(z16));
        }
        if ((j12 & 8242) != 0 && !this.f73788Y.m11719a()) {
            this.f73788Y.f31048a.setVisibility(i13);
        }
        if ((j12 & 8320) != 0) {
            this.f73789Z.setProgress(f10);
            this.f73790a0.setProgress(f10);
        }
        if ((j12 & 8362) != 0) {
            this.f73789Z.f31017d.setVisibility(i11);
            this.f73790a0.f31017d.setVisibility(i10);
        }
        if ((j12 & 10240) != 0) {
            this.f73895m0.setClickable(z18);
        }
        if ((j12 & 8226) != 0) {
            this.f31023k.mo11711p().mo15908h(this.f73895m0, baseContentItem);
        }
        this.f73790a0.m11692m();
        this.f73789Z.m11692m();
        ViewDataBinding viewDataBinding = this.f73788Y.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73897o0 != 0) {
                    return true;
                }
                return this.f73790a0.mo11696v() || this.f73789Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73897o0 = 8192L;
        }
        this.f73790a0.mo11697x();
        this.f73789Z.mo11697x();
        m11684b0();
    }
}
