package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Sf extends Rf {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f71139h0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f71140f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71141g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71139h0 = sparseIntArray;
        sparseIntArray.put(R.id.download_progress, 1);
        sparseIntArray.put(R.id.default_waiting_ring, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Sf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, f71139h0);
        super(fVar, view, new p((ViewStub) objArrC[2]), new p((ViewStub) objArrC[1]));
        this.f71141g0 = -1L;
        k(InterfaceC6171w0.class);
        this.f71039X.f30598e = this;
        this.f71040Y.f30598e = this;
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f71140f0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71141g0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f71043b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71141g0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f71044c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71141g0 |= 4;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (343 == i10) {
            this.f71045d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71141g0 |= 16;
            }
            notifyPropertyChanged(BR.progress);
            b0();
            return true;
        }
        if (233 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 == i10) {
            BaseContentItem baseContentItem = (BaseContentItem) obj;
            n0(0, baseContentItem);
            this.f71041Z = baseContentItem;
            synchronized (this) {
                this.f71141g0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (202 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (262 == i10) {
            this.f71046e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71141g0 |= 128;
            }
            notifyPropertyChanged(BR.isTrackActionVisible);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71042a0 = (R0) obj;
        synchronized (this) {
            this.f71141g0 |= 256;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073 A[PHI: r2
      0x0073: PHI (r2v2 long) = (r2v1 long), (r2v6 long) binds: [B:29:0x0063, B:35:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        int i11;
        int i12;
        synchronized (this) {
            j10 = this.f71141g0;
            this.f71141g0 = 0L;
        }
        boolean z10 = this.f71043b0;
        boolean z11 = this.f71044c0;
        float f10 = this.f71045d0;
        BaseContentItem baseContentItem = this.f71041Z;
        boolean z12 = this.f71046e0;
        R0 r10 = this.f71042a0;
        long j12 = j10 & 535;
        if (j12 != 0) {
            boolean zJ = TrackActionButton.j(baseContentItem, z10, z11, f10);
            boolean zK = TrackActionButton.k(baseContentItem, z10, z11, f10);
            if (j12 != 0) {
                j10 |= zJ ? 32768L : 16384L;
            }
            if ((j10 & 535) != 0) {
                j10 |= zK ? 8192L : 4096L;
            }
            i11 = zJ ? 0 : 8;
            i10 = zK ? 0 : 8;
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
            if (!this.f71039X.a()) {
                this.f71039X.f30594a.setVisibility(i10);
            }
            if (!this.f71040Y.a()) {
                this.f71040Y.f30594a.setVisibility(i11);
            }
        }
        if ((513 & j10) != j11) {
            if (this.f71039X.a()) {
                this.f71039X.f30595b.j0(BR.progressContentItem, baseContentItem);
            }
            if (this.f71040Y.a()) {
                this.f71040Y.f30595b.j0(BR.progressContentItem, baseContentItem);
            }
        }
        if (j14 != j11) {
            if (this.f71039X.a()) {
                this.f71039X.f30595b.j0(95, r10);
            }
            if (this.f71040Y.a()) {
                this.f71040Y.f30595b.j0(95, r10);
            }
        }
        if ((514 & j10) != j11) {
            if (this.f71039X.a()) {
                this.f71039X.f30595b.j0(219, Boolean.valueOf(z10));
            }
            if (this.f71040Y.a()) {
                this.f71040Y.f30595b.j0(219, Boolean.valueOf(z10));
            }
        }
        if ((516 & j10) != j11) {
            if (this.f71039X.a()) {
                this.f71039X.f30595b.j0(13, Boolean.valueOf(z11));
            }
            if (this.f71040Y.a()) {
                this.f71040Y.f30595b.j0(13, Boolean.valueOf(z11));
            }
        }
        if ((528 & j10) != j11) {
            if (this.f71039X.a()) {
                this.f71039X.f30595b.j0(BR.progress, Float.valueOf(f10));
            }
            if (this.f71040Y.a()) {
                this.f71040Y.f30595b.j0(BR.progress, Float.valueOf(f10));
            }
        }
        if ((512 & j10) != j11) {
            this.f71140f0.setClickable(false);
        }
        if ((j10 & 640) != j11) {
            this.f71140f0.setVisibility(i12);
        }
        if ((j10 & 517) != j11) {
            this.f30570k.p().h(this.f71140f0, baseContentItem);
        }
        ViewDataBinding viewDataBinding = this.f71039X.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
        ViewDataBinding viewDataBinding2 = this.f71040Y.f30595b;
        if (viewDataBinding2 != null) {
            viewDataBinding2.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71141g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71141g0 = 512L;
        }
        b0();
    }
}
