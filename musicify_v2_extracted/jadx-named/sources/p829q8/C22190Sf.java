package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.Sf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22190Sf extends AbstractC22173Rf {

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f72847h0;

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f72848f0;

    /* JADX INFO: renamed from: g0 */
    public long f72849g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72847h0 = sparseIntArray;
        sparseIntArray.put(R.id.download_progress, 1);
        sparseIntArray.put(R.id.default_waiting_ring, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22190Sf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, f72847h0);
        super(interfaceC8877f, view, new C8889p((ViewStub) objArrM11671C[2]), new C8889p((ViewStub) objArrM11671C[1]));
        this.f72849g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72747X.f31052e = this;
        this.f72748Y.f31052e = this;
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f72848f0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
            this.f72849g0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72751b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72849g0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f72752c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72849g0 |= 4;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (343 == i10) {
            this.f72753d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72849g0 |= 16;
            }
            notifyPropertyChanged(C13449BR.progress);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 == i10) {
            BaseContentItem baseContentItem = (BaseContentItem) obj;
            m11695n0(0, baseContentItem);
            this.f72749Z = baseContentItem;
            synchronized (this) {
                this.f72849g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (202 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (262 == i10) {
            this.f72754e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72849g0 |= 128;
            }
            notifyPropertyChanged(C13449BR.isTrackActionVisible);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72750a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72849g0 |= 256;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073 A[PHI: r2
      0x0073: PHI (r2v2 long) = (r2v1 long), (r2v6 long) binds: [B:29:0x0063, B:35:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        int i11;
        int i12;
        synchronized (this) {
            j10 = this.f72849g0;
            this.f72849g0 = 0L;
        }
        boolean z10 = this.f72751b0;
        boolean z11 = this.f72752c0;
        float f10 = this.f72753d0;
        BaseContentItem baseContentItem = this.f72749Z;
        boolean z12 = this.f72754e0;
        InterfaceC11571R0 interfaceC11571R0 = this.f72750a0;
        long j12 = j10 & 535;
        if (j12 != 0) {
            boolean zM15878j = TrackActionButton.m15878j(baseContentItem, z10, z11, f10);
            boolean zM15879k = TrackActionButton.m15879k(baseContentItem, z10, z11, f10);
            if (j12 != 0) {
                j10 |= zM15878j ? 32768L : 16384L;
            }
            if ((j10 & 535) != 0) {
                j10 |= zM15879k ? 8192L : 4096L;
            }
            i11 = zM15878j ? 0 : 8;
            i10 = zM15879k ? 0 : 8;
            j11 = 0;
        } else {
            j11 = 0;
            i10 = 0;
            i11 = 0;
        }
        long j13 = j10 & 640;
        if (j13 != j11) {
            if (j13 != j11) {
                j10 |= z12 ? 2048L : 1024L;
            }
            i12 = z12 ? 0 : 8;
        }
        long j14 = j10 & 768;
        if ((535 & j10) != j11) {
            if (!this.f72747X.m11719a()) {
                this.f72747X.f31048a.setVisibility(i10);
            }
            if (!this.f72748Y.m11719a()) {
                this.f72748Y.f31048a.setVisibility(i11);
            }
        }
        if ((513 & j10) != j11) {
            if (this.f72747X.m11719a()) {
                this.f72747X.f31049b.mo11688j0(C13449BR.progressContentItem, baseContentItem);
            }
            if (this.f72748Y.m11719a()) {
                this.f72748Y.f31049b.mo11688j0(C13449BR.progressContentItem, baseContentItem);
            }
        }
        if (j14 != j11) {
            if (this.f72747X.m11719a()) {
                this.f72747X.f31049b.mo11688j0(95, interfaceC11571R0);
            }
            if (this.f72748Y.m11719a()) {
                this.f72748Y.f31049b.mo11688j0(95, interfaceC11571R0);
            }
        }
        if ((514 & j10) != j11) {
            if (this.f72747X.m11719a()) {
                this.f72747X.f31049b.mo11688j0(219, Boolean.valueOf(z10));
            }
            if (this.f72748Y.m11719a()) {
                this.f72748Y.f31049b.mo11688j0(219, Boolean.valueOf(z10));
            }
        }
        if ((516 & j10) != j11) {
            if (this.f72747X.m11719a()) {
                this.f72747X.f31049b.mo11688j0(13, Boolean.valueOf(z11));
            }
            if (this.f72748Y.m11719a()) {
                this.f72748Y.f31049b.mo11688j0(13, Boolean.valueOf(z11));
            }
        }
        if ((528 & j10) != j11) {
            if (this.f72747X.m11719a()) {
                this.f72747X.f31049b.mo11688j0(C13449BR.progress, Float.valueOf(f10));
            }
            if (this.f72748Y.m11719a()) {
                this.f72748Y.f31049b.mo11688j0(C13449BR.progress, Float.valueOf(f10));
            }
        }
        if ((512 & j10) != j11) {
            this.f72848f0.setClickable(false);
        }
        if ((j10 & 640) != j11) {
            this.f72848f0.setVisibility(i12);
        }
        if ((j10 & 517) != j11) {
            this.f31023k.mo11711p().mo15908h(this.f72848f0, baseContentItem);
        }
        ViewDataBinding viewDataBinding = this.f72747X.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
        ViewDataBinding viewDataBinding2 = this.f72748Y.f31049b;
        if (viewDataBinding2 != null) {
            viewDataBinding2.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72849g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72849g0 = 512L;
        }
        m11684b0();
    }
}
