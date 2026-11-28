package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5968k0 extends N {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f72761d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f72762e0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Vf f72763b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72764c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(9);
        f72761d0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{5}, new int[]{R.layout.view_loader_include});
        fVar.a(1, new String[]{"button_a"}, new int[]{4}, new int[]{R.layout.button_a});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72762e0 = sparseIntArray;
        sparseIntArray.put(R.id.error_view, 3);
        sparseIntArray.put(R.id.toolbar_actionbar, 6);
        sparseIntArray.put(R.id.container, 7);
        sparseIntArray.put(R.id.playlist_recyclerview, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5968k0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, f72761d0, f72762e0);
        V0 v9 = (V0) objArrC[4];
        View view2 = (View) objArrC[3];
        super(fVar, view, v9, view2);
        this.f72764c0 = -1L;
        V0 v10 = this.f70610X;
        if (v10 != null) {
            v10.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
        Vf vf2 = (Vf) objArrC[5];
        this.f72763b0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        ((RelativeLayout) objArrC[1]).setTag(null);
        ((FrameLayout) objArrC[2]).setTag(null);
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
                this.f72764c0 |= 1;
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
            this.f72764c0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f70613a0 = (R0) obj;
            synchronized (this) {
                this.f72764c0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (400 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(1, collectionItemView);
        this.f70612Z = collectionItemView;
        synchronized (this) {
            this.f72764c0 |= 2;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72764c0;
            this.f72764c0 = 0L;
        }
        R0 r10 = this.f70613a0;
        CollectionItemView collectionItemView = this.f70612Z;
        long j11 = 36 & j10;
        if ((34 & j10) != 0) {
            this.f70610X.o0(collectionItemView);
        }
        if (j11 != 0) {
            this.f70610X.p0(r10);
        }
        if ((j10 & 32) != 0) {
            this.f70610X.q0(this.f30564d.getResources().getDimension(R.dimen.margin_24));
        }
        this.f70610X.m();
        this.f72763b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72764c0 != 0) {
                    return true;
                }
                return this.f70610X.v() || this.f72763b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72764c0 = 32L;
        }
        this.f70610X.x();
        this.f72763b0.x();
        b0();
    }
}
