package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.connect.view.ConnectPostView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6055p2 extends AbstractC5817b1 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConnectPostView f73174a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73175b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6055p2(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        this.f73175b0 = -1L;
        k(InterfaceC6171w0.class);
        ((FrameLayout) objArrC[0]).setTag(null);
        ConnectPostView connectPostView = (ConnectPostView) objArrC[1];
        this.f73174a0 = connectPostView;
        connectPostView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73175b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f73175b0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73175b0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f71884X = collectionItemView;
        synchronized (this) {
            this.f73175b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73175b0;
            this.f73175b0 = 0L;
        }
        R0 r10 = this.f71885Y;
        int i10 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        long j11 = 10 & j10;
        long j12 = 12 & j10;
        long j13 = j10 & 9;
        if (j11 != 0) {
            this.f73174a0.setController(r10);
        }
        if (j13 != 0) {
            this.f73174a0.setPostCollectionItem(collectionItemView);
        }
        if (j12 != 0) {
            this.f30570k.p().u(this.f73174a0, 0.0f, 0.0f, null, i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73175b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73175b0 = 8L;
        }
        b0();
    }
}
