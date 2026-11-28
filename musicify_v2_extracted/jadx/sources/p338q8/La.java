package p338q8;

import I2.e;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class La extends AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f70441b0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AutosizeTextView f70442Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70443a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70441b0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public La(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, f70441b0);
        super(fVar, view, (View) objArrC[2]);
        this.f70443a0 = -1L;
        ((FrameLayout) objArrC[0]).setTag(null);
        AutosizeTextView autosizeTextView = (AutosizeTextView) objArrC[1];
        this.f70442Z = autosizeTextView;
        autosizeTextView.setTag(null);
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
                this.f70443a0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f70443a0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f71883Y = collectionItemView;
        synchronized (this) {
            this.f70443a0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70443a0;
            this.f70443a0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f71883Y;
        long j11 = j10 & 7;
        String title = (j11 == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        if (j11 != 0) {
            e.a(this.f70442Z, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70443a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70443a0 = 4L;
        }
        b0();
    }
}
