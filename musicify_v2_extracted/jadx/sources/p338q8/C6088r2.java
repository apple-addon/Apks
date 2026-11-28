package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.connect.view.ConnectPostView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6088r2 extends AbstractC6072q2 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ConnectPostView f73351Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73352a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6088r2(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f73352a0 = -1L;
        ConnectPostView connectPostView = (ConnectPostView) objArrC[0];
        this.f73351Z = connectPostView;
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
            this.f73352a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73242Y = (R0) obj;
            synchronized (this) {
                this.f73352a0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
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
        n0(0, collectionItemView);
        this.f73241X = collectionItemView;
        synchronized (this) {
            this.f73352a0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73352a0;
            this.f73352a0 = 0L;
        }
        R0 r10 = this.f73242Y;
        CollectionItemView collectionItemView = this.f73241X;
        long j11 = 10 & j10;
        long j12 = j10 & 9;
        if (j11 != 0) {
            this.f73351Z.setController(r10);
        }
        if (j12 != 0) {
            this.f73351Z.setPostCollectionItem(collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73352a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73352a0 = 8L;
        }
        b0();
    }
}
