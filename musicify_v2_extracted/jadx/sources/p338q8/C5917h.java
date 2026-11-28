package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: q8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5917h extends AbstractC5900g {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final ViewDataBinding.f f72493k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f72494l0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72495j0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(8);
        f72493k0 = fVar;
        fVar.a(1, new String[]{"small_list_h_item_centered", "small_list_h_item_centered"}, new int[]{2, 3}, new int[]{R.layout.small_list_h_item_centered, R.layout.small_list_h_item_centered});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72494l0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_outside, 4);
        sparseIntArray.put(R.id.action_sheet_list, 5);
        sparseIntArray.put(R.id.action_sheet_bottom, 6);
        sparseIntArray.put(R.id.action_sheet_bottom_shadow, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72495j0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72495j0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72495j0 |= 4;
            }
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72495j0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (322 == i10) {
            q0(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            o0((R0) obj);
            return true;
        }
        if (321 != i10) {
            return false;
        }
        p0((List) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        CollectionItemView collectionItemView;
        CollectionItemView collectionItemView2;
        synchronized (this) {
            j10 = this.f72495j0;
            this.f72495j0 = 0L;
        }
        int i10 = this.f72399g0;
        R0 r10 = this.f72400h0;
        List<CollectionItemView> list = this.f72398f0;
        long j11 = 144 & j10;
        int i11 = j11 != 0 ? i10 + 1 : 0;
        long j12 = 160 & j10;
        if ((197 & j10) != 0) {
            if ((j10 & 193) != 0) {
                collectionItemView2 = list != null ? (CollectionItemView) ViewDataBinding.t(1, list) : null;
                n0(0, collectionItemView2);
            } else {
                collectionItemView2 = null;
            }
            if ((j10 & 196) != 0) {
                collectionItemView = list != null ? (CollectionItemView) ViewDataBinding.t(0, list) : null;
                n0(2, collectionItemView);
            } else {
                collectionItemView = null;
            }
        } else {
            collectionItemView = null;
            collectionItemView2 = null;
        }
        if ((196 & j10) != 0) {
            this.f72392Z.o0(collectionItemView);
        }
        if (j12 != 0) {
            this.f72392Z.p0(r10);
            this.f72393a0.p0(r10);
        }
        if (j11 != 0) {
            this.f72392Z.setPosition(i10);
            this.f72393a0.setPosition(i11);
        }
        if ((j10 & 193) != 0) {
            this.f72393a0.o0(collectionItemView2);
        }
        this.f72392Z.m();
        this.f72393a0.m();
    }

    @Override // p338q8.AbstractC5900g
    public final void o0(R0 r10) {
        this.f72400h0 = r10;
        synchronized (this) {
            this.f72495j0 |= 32;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5900g
    public final void p0(List<CollectionItemView> list) {
        this.f72398f0 = list;
        synchronized (this) {
            this.f72495j0 |= 64;
        }
        notifyPropertyChanged(321);
        b0();
    }

    @Override // p338q8.AbstractC5900g
    public final void q0(int i10) {
        this.f72399g0 = i10;
        synchronized (this) {
            this.f72495j0 |= 16;
        }
        notifyPropertyChanged(322);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72495j0 != 0) {
                    return true;
                }
                return this.f72392Z.v() || this.f72393a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72495j0 = 128L;
        }
        this.f72392Z.x();
        this.f72393a0.x();
        b0();
    }
}
