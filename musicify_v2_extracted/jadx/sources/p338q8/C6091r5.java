package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.r5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6091r5 extends AbstractC6058p5 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f73356d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f73357e0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Vf f73358b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73359c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f73356d0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73357e0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 4);
        sparseIntArray.put(R.id.progress_loader, 5);
        sparseIntArray.put(R.id.library_progress_bar, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6091r5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f73356d0, f73357e0);
        LinearLayout linearLayout = (LinearLayout) objArrC[2];
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        super(fVar, view, linearLayout, relativeLayout, (RecyclerView) objArrC[1]);
        this.f73359c0 = -1L;
        this.f73180X.setTag(null);
        this.f73181Y.setTag(null);
        Vf vf2 = (Vf) objArrC[3];
        this.f73358b0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        this.f73182Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (181 != i10) {
            return false;
        }
        o0((Float) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[PHI: r0 r8
      0x0028: PHI (r0v2 long) = (r0v1 long), (r0v12 long) binds: [B:6:0x0012, B:14:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:6:0x0012, B:14:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float f10;
        float dimension;
        float dimension2;
        synchronized (this) {
            j10 = this.f73359c0;
            this.f73359c0 = 0L;
        }
        Float f11 = this.f73183a0;
        long j11 = j10 & 3;
        boolean z10 = false;
        float fFloatValue = 0.0f;
        if (j11 == 0) {
            f10 = 0.0f;
        } else {
            z10 = f11 == null;
            if (j11 != 0) {
                j10 |= z10 ? 680L : 340L;
            }
            if (z10) {
                f10 = 0.0f;
            } else {
                f10 = -1.0f;
            }
        }
        long j12 = j10 & 3;
        if (j12 != 0) {
            fFloatValue = z10 ? 0.0f : f11.floatValue();
            dimension2 = z10 ? this.f73182Z.getResources().getDimension(R.dimen.search_fragment_end_margin) - this.f73182Z.getResources().getDimension(R.dimen.favorite_icon_width_16) : f11.floatValue();
            dimension = z10 ? this.f73182Z.getResources().getDimension(R.dimen.search_fragment_start_margin) - this.f73182Z.getResources().getDimension(R.dimen.favorite_icon_width_16) : f11.floatValue();
        } else {
            dimension = 0.0f;
            dimension2 = 0.0f;
        }
        if (j12 != 0) {
            I8.z(this.f73180X, fFloatValue);
            I8.y(this.f73180X, fFloatValue);
            G0.p(this.f73180X, f10);
            G0.z(this.f73182Z, dimension);
            G0.y(this.f73182Z, dimension2);
            G0.p(this.f73182Z, f10);
        }
        this.f73358b0.m();
    }

    @Override // p338q8.AbstractC6058p5
    public final void o0(Float f10) {
        this.f73183a0 = f10;
        synchronized (this) {
            this.f73359c0 |= 1;
        }
        notifyPropertyChanged(BR.horizontalMarginOverride);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73359c0 != 0) {
                    return true;
                }
                return this.f73358b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73359c0 = 2L;
        }
        this.f73358b0.x();
        b0();
    }
}
