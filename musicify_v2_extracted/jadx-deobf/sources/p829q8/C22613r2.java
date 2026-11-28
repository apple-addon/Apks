package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.connect.view.ConnectPostView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.r2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22613r2 extends AbstractC22596q2 {

    /* JADX INFO: renamed from: Z */
    public final ConnectPostView f75059Z;

    /* JADX INFO: renamed from: a0 */
    public long f75060a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22613r2(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f75060a0 = -1L;
        ConnectPostView connectPostView = (ConnectPostView) objArrM11671C[0];
        this.f75059Z = connectPostView;
        connectPostView.setTag(null);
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
            this.f75060a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f74950Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75060a0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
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
        m11695n0(0, collectionItemView);
        this.f74949X = collectionItemView;
        synchronized (this) {
            this.f75060a0 |= 1;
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
            j10 = this.f75060a0;
            this.f75060a0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f74950Y;
        CollectionItemView collectionItemView = this.f74949X;
        long j11 = 10 & j10;
        long j12 = j10 & 9;
        if (j11 != 0) {
            this.f75059Z.setController(interfaceC11571R0);
        }
        if (j12 != 0) {
            this.f75059Z.setPostCollectionItem(collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75060a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75060a0 = 8L;
        }
        m11684b0();
    }
}
