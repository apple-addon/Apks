package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.SwipingListView;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: q8.if, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Cif extends AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final SwipingListView f72661a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72662b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f72662b0 = -1L;
        SwipingListView swipingListView = (SwipingListView) objArrC[0];
        this.f72661a0 = swipingListView;
        swipingListView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f72575Y = (R0) obj;
            synchronized (this) {
                this.f72662b0 |= 1;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f72576Z = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f72662b0 |= 2;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (85 != i10) {
            return false;
        }
        this.f72574X = (List) obj;
        synchronized (this) {
            this.f72662b0 |= 4;
        }
        notifyPropertyChanged(85);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72662b0;
            this.f72662b0 = 0L;
        }
        R0 r10 = (R0) this.f72575Y;
        InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f72576Z;
        List<CollectionItemView> list = (List) this.f72574X;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j12 != 0) {
            this.f72661a0.setBindingComponent(interfaceC6171w0);
        }
        if (j11 != 0) {
            this.f72661a0.setController(r10);
        }
        if (j13 != 0) {
            this.f72661a0.setChartGroupItem(list);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72662b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72662b0 = 8L;
        }
        b0();
    }
}
