package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22107O extends AbstractC22090N {

    /* JADX INFO: renamed from: c0 */
    public static final ViewDataBinding.C8869f f72388c0;

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f72389d0;

    /* JADX INFO: renamed from: b0 */
    public long f72390b0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(11);
        f72388c0 = c8869f;
        c8869f.m11700a(1, new String[]{"button_a"}, new int[]{4}, new int[]{R.layout.button_a});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72389d0 = sparseIntArray;
        sparseIntArray.put(R.id.error_view, 3);
        sparseIntArray.put(R.id.toolbar_actionbar, 5);
        sparseIntArray.put(R.id.container, 6);
        sparseIntArray.put(R.id.playlist_recyclerview, 7);
        sparseIntArray.put(R.id.no_contacts, 8);
        sparseIntArray.put(R.id.fuse_progress_indicator, 9);
        sparseIntArray.put(R.id.error_container, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72390b0 |= 1;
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
            this.f72390b0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f72321a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f72390b0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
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
        m11695n0(1, collectionItemView);
        this.f72320Z = collectionItemView;
        synchronized (this) {
            this.f72390b0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72390b0;
            this.f72390b0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f72321a0;
        CollectionItemView collectionItemView = this.f72320Z;
        long j11 = 40 & j10;
        if ((34 & j10) != 0) {
            this.f72318X.mo28796o0(collectionItemView);
        }
        if (j11 != 0) {
            this.f72318X.mo28797p0(interfaceC11571R0);
        }
        if ((j10 & 32) != 0) {
            this.f72318X.mo28798q0(this.f31017d.getResources().getDimension(R.dimen.margin_24));
        }
        this.f72318X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72390b0 != 0) {
                    return true;
                }
                return this.f72318X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72390b0 = 32L;
        }
        this.f72318X.mo11697x();
        m11684b0();
    }
}
