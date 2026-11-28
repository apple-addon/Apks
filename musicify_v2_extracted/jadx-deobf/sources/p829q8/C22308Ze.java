package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.SwipingGridViewExpanded;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Ze */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22308Ze extends AbstractC22559o {

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f73481b0;

    /* JADX INFO: renamed from: c0 */
    public final SwipingGridViewExpanded f73482c0;

    /* JADX INFO: renamed from: d0 */
    public long f73483d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22308Ze(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        this.f73483d0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f73481b0 = customTextView;
        customTextView.setTag(null);
        SwipingGridViewExpanded swipingGridViewExpanded = (SwipingGridViewExpanded) objArrM11671C[2];
        this.f73482c0 = swipingGridViewExpanded;
        swipingGridViewExpanded.setTag(null);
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
                this.f73483d0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73483d0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (85 == i10) {
            this.f74800X = (List) obj;
            synchronized (this) {
                this.f73483d0 |= 2;
            }
            notifyPropertyChanged(85);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74802Z = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73483d0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f74801Y = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f73483d0 |= 8;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74803a0 = collectionItemView;
        synchronized (this) {
            this.f73483d0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b A[PHI: r2
      0x004b: PHI (r2v4 long) = (r2v0 long), (r2v8 long) binds: [B:9:0x0030, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f73483d0;
            this.f73483d0 = 0L;
        }
        List<CollectionItemView> list = (List) this.f74800X;
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f74802Z;
        InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f74801Y;
        CollectionItemView collectionItemView = (CollectionItemView) this.f74803a0;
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
            C2177e.m3548a(this.f73481b0, str2);
        }
        if ((j10 & 33) != 0) {
            this.f73481b0.setVisibility(i10);
            this.f73482c0.setGroupItem(collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f73482c0.setBindingComponent(interfaceC22696w0);
        }
        if ((36 & j10) != 0) {
            this.f73482c0.setController(interfaceC11571R0);
        }
        if ((j10 & 34) != 0) {
            this.f73482c0.setGroupItemList(list);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73483d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73483d0 = 32L;
        }
        m11684b0();
    }
}
