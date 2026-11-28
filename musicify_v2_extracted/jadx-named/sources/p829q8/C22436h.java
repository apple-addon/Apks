package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: q8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22436h extends AbstractC22418g {

    /* JADX INFO: renamed from: k0 */
    public static final ViewDataBinding.C8869f f74201k0;

    /* JADX INFO: renamed from: l0 */
    public static final SparseIntArray f74202l0;

    /* JADX INFO: renamed from: j0 */
    public long f74203j0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(8);
        f74201k0 = c8869f;
        c8869f.m11700a(1, new String[]{"small_list_h_item_centered", "small_list_h_item_centered"}, new int[]{2, 3}, new int[]{R.layout.small_list_h_item_centered, R.layout.small_list_h_item_centered});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74202l0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_outside, 4);
        sparseIntArray.put(R.id.action_sheet_list, 5);
        sparseIntArray.put(R.id.action_sheet_bottom, 6);
        sparseIntArray.put(R.id.action_sheet_bottom_shadow, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74203j0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74203j0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74203j0 |= 4;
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
            this.f74203j0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (322 == i10) {
            mo28913q0(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            mo28911o0((InterfaceC11571R0) obj);
            return true;
        }
        if (321 != i10) {
            return false;
        }
        mo28912p0((List) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        CollectionItemView collectionItemView;
        CollectionItemView collectionItemView2;
        synchronized (this) {
            j10 = this.f74203j0;
            this.f74203j0 = 0L;
        }
        int i10 = this.f74107g0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74108h0;
        List<CollectionItemView> list = this.f74106f0;
        long j11 = 144 & j10;
        int i11 = j11 != 0 ? i10 + 1 : 0;
        long j12 = 160 & j10;
        if ((197 & j10) != 0) {
            if ((j10 & 193) != 0) {
                collectionItemView2 = list != null ? (CollectionItemView) ViewDataBinding.m11679t(1, list) : null;
                m11695n0(0, collectionItemView2);
            } else {
                collectionItemView2 = null;
            }
            if ((j10 & 196) != 0) {
                collectionItemView = list != null ? (CollectionItemView) ViewDataBinding.m11679t(0, list) : null;
                m11695n0(2, collectionItemView);
            } else {
                collectionItemView = null;
            }
        } else {
            collectionItemView = null;
            collectionItemView2 = null;
        }
        if ((196 & j10) != 0) {
            this.f74100Z.mo28671o0(collectionItemView);
        }
        if (j12 != 0) {
            this.f74100Z.mo28672p0(interfaceC11571R0);
            this.f74101a0.mo28672p0(interfaceC11571R0);
        }
        if (j11 != 0) {
            this.f74100Z.setPosition(i10);
            this.f74101a0.setPosition(i11);
        }
        if ((j10 & 193) != 0) {
            this.f74101a0.mo28671o0(collectionItemView2);
        }
        this.f74100Z.m11692m();
        this.f74101a0.m11692m();
    }

    @Override // p829q8.AbstractC22418g
    /* JADX INFO: renamed from: o0 */
    public final void mo28911o0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74108h0 = interfaceC11571R0;
        synchronized (this) {
            this.f74203j0 |= 32;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22418g
    /* JADX INFO: renamed from: p0 */
    public final void mo28912p0(List<CollectionItemView> list) {
        this.f74106f0 = list;
        synchronized (this) {
            this.f74203j0 |= 64;
        }
        notifyPropertyChanged(321);
        m11684b0();
    }

    @Override // p829q8.AbstractC22418g
    /* JADX INFO: renamed from: q0 */
    public final void mo28913q0(int i10) {
        this.f74107g0 = i10;
        synchronized (this) {
            this.f74203j0 |= 16;
        }
        notifyPropertyChanged(322);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74203j0 != 0) {
                    return true;
                }
                return this.f74100Z.mo11696v() || this.f74101a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74203j0 = 128L;
        }
        this.f74100Z.mo11697x();
        this.f74101a0.mo11697x();
        m11684b0();
    }
}
