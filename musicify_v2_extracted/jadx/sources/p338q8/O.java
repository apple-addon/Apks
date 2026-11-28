package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O extends N {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f70680c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f70681d0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70682b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(11);
        f70680c0 = fVar;
        fVar.a(1, new String[]{"button_a"}, new int[]{4}, new int[]{R.layout.button_a});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70681d0 = sparseIntArray;
        sparseIntArray.put(R.id.error_view, 3);
        sparseIntArray.put(R.id.toolbar_actionbar, 5);
        sparseIntArray.put(R.id.container, 6);
        sparseIntArray.put(R.id.playlist_recyclerview, 7);
        sparseIntArray.put(R.id.no_contacts, 8);
        sparseIntArray.put(R.id.fuse_progress_indicator, 9);
        sparseIntArray.put(R.id.error_container, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70682b0 |= 1;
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
            this.f70682b0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f70613a0 = (R0) obj;
            synchronized (this) {
                this.f70682b0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (400 == i10) {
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
            this.f70682b0 |= 2;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70682b0;
            this.f70682b0 = 0L;
        }
        R0 r10 = this.f70613a0;
        CollectionItemView collectionItemView = this.f70612Z;
        long j11 = 40 & j10;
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
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70682b0 != 0) {
                    return true;
                }
                return this.f70610X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70682b0 = 32L;
        }
        this.f70610X.x();
        b0();
    }
}
