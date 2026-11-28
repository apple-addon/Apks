package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.La */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22067La extends AbstractC22329b0 {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f72149b0;

    /* JADX INFO: renamed from: Z */
    public final AutosizeTextView f72150Z;

    /* JADX INFO: renamed from: a0 */
    public long f72151a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72149b0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22067La(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, f72149b0);
        super(interfaceC8877f, view, (View) objArrM11671C[2]);
        this.f72151a0 = -1L;
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        AutosizeTextView autosizeTextView = (AutosizeTextView) objArrM11671C[1];
        this.f72150Z = autosizeTextView;
        autosizeTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72151a0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f72151a0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f73591Y = collectionItemView;
        synchronized (this) {
            this.f72151a0 |= 1;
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
            j10 = this.f72151a0;
            this.f72151a0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f73591Y;
        long j11 = j10 & 7;
        String title = (j11 == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        if (j11 != 0) {
            C2177e.m3548a(this.f72150Z, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72151a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72151a0 = 4L;
        }
        m11684b0();
    }
}
