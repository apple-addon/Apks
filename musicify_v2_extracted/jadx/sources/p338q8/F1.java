package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F1 extends E1 implements b.a, c.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f69902f0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final b f69903c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final c f69904d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f69905e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69902f0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, f69902f0);
        super(fVar, view, (View) objArrC[2], (CustomTextView) objArrC[1]);
        this.f69905e0 = -1L;
        ((CustomTextView) this.f69831X).setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69903c0 = new b(this, 1);
        this.f69904d0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f69905e0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f69905e0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = (R0) this.f69832Y;
        int i11 = this.f69833Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = (R0) this.f69832Y;
        int i10 = this.f69833Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f69832Y = (R0) obj;
            synchronized (this) {
                this.f69905e0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (219 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f69833Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f69905e0 |= 8;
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
        this.f69835b0 = collectionItemView;
        synchronized (this) {
            this.f69905e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69905e0;
            this.f69905e0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        long j11 = 49 & j10;
        String title = (j11 == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        if ((j10 & 32) != 0) {
            ((CustomTextView) this.f69831X).setOnClickListener(this.f69903c0);
            ((CustomTextView) this.f69831X).setOnLongClickListener(this.f69904d0);
        }
        if (j11 != 0) {
            e.a((CustomTextView) this.f69831X, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69905e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69905e0 = 32L;
        }
        b0();
    }
}
