package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.SwipingListView;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: q8.if */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22470if extends AbstractC22455i0 {

    /* JADX INFO: renamed from: a0 */
    public final SwipingListView f74369a0;

    /* JADX INFO: renamed from: b0 */
    public long f74370b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22470if(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f74370b0 = -1L;
        SwipingListView swipingListView = (SwipingListView) objArrM11671C[0];
        this.f74369a0 = swipingListView;
        swipingListView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f74283Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74370b0 |= 1;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f74284Z = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f74370b0 |= 2;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (85 != i10) {
            return false;
        }
        this.f74282X = (List) obj;
        synchronized (this) {
            this.f74370b0 |= 4;
        }
        notifyPropertyChanged(85);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74370b0;
            this.f74370b0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f74283Y;
        InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f74284Z;
        List<CollectionItemView> list = (List) this.f74282X;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j12 != 0) {
            this.f74369a0.setBindingComponent(interfaceC22696w0);
        }
        if (j11 != 0) {
            this.f74369a0.setController(interfaceC11571R0);
        }
        if (j13 != 0) {
            this.f74369a0.setChartGroupItem(list);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74370b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74370b0 = 8L;
        }
        m11684b0();
    }
}
