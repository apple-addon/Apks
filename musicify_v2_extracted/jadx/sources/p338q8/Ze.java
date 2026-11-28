package p338q8;

import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.SwipingGridViewExpanded;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ze extends AbstractC6035o {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f71773b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final SwipingGridViewExpanded f71774c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71775d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ze(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        this.f71775d0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f71773b0 = customTextView;
        customTextView.setTag(null);
        SwipingGridViewExpanded swipingGridViewExpanded = (SwipingGridViewExpanded) objArrC[2];
        this.f71774c0 = swipingGridViewExpanded;
        swipingGridViewExpanded.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71775d0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71775d0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (85 == i10) {
            this.f73092X = (List) obj;
            synchronized (this) {
                this.f71775d0 |= 2;
            }
            notifyPropertyChanged(85);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f73094Z = (R0) obj;
            synchronized (this) {
                this.f71775d0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f73093Y = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f71775d0 |= 8;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f73095a0 = collectionItemView;
        synchronized (this) {
            this.f71775d0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b A[PHI: r2
      0x004b: PHI (r2v4 long) = (r2v0 long), (r2v8 long) binds: [B:9:0x0030, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f71775d0;
            this.f71775d0 = 0L;
        }
        List<CollectionItemView> list = (List) this.f73092X;
        R0 r10 = (R0) this.f73094Z;
        InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f73093Y;
        CollectionItemView collectionItemView = (CollectionItemView) this.f73095a0;
        String str = null;
        boolean z10 = false;
        if ((j10 & 49) != 0) {
            long j11 = j10 & 33;
            if (j11 == 0) {
                i10 = 0;
            } else {
                boolean z11 = collectionItemView != null;
                if (j11 != 0) {
                    j10 |= z11 ? 128L : 64L;
                }
                if (z11) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
            }
            z10 = (collectionItemView != null ? collectionItemView.getTitle() : null) == null;
            if ((j10 & 49) != 0) {
                j10 = z10 ? j10 | 512 : j10 | 256;
            }
        } else {
            i10 = 0;
        }
        String reason = ((512 & j10) == 0 || collectionItemView == null) ? null : collectionItemView.getReason();
        long j12 = 49 & j10;
        if (j12 != 0 && z10) {
            str = reason;
        }
        String str2 = str;
        if (j12 != 0) {
            e.a(this.f71773b0, str2);
        }
        if ((j10 & 33) != 0) {
            this.f71773b0.setVisibility(i10);
            this.f71774c0.setGroupItem(collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f71774c0.setBindingComponent(interfaceC6171w0);
        }
        if ((36 & j10) != 0) {
            this.f71774c0.setController(r10);
        }
        if ((j10 & 34) != 0) {
            this.f71774c0.setGroupItemList(list);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71775d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71775d0 = 32L;
        }
        b0();
    }
}
