package p338q8;

import I2.e;
import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.z8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6230z8 extends AbstractC6213y8 implements b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f74048h0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f74049f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f74050g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74048h0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.btn_back, 5);
        sparseIntArray.put(R.id.btn_check, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6230z8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, null, f74048h0);
        super(fVar, view, (View) objArrC[4], (CustomTextView) objArrC[3], (ConstraintLayout) objArrC[0], (RelativeLayout) objArrC[1], (CustomSearchView) objArrC[2]);
        this.f74050g0 = -1L;
        ((CustomTextView) this.f73940a0).setTag(null);
        ((ConstraintLayout) this.f73941b0).setTag(null);
        ((RelativeLayout) this.f73942c0).setTag(null);
        ((CustomSearchView) this.f73943d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74049f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74050g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74050g0 |= 8;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f74050g0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f73937X;
        int i11 = this.f73938Y;
        CollectionItemView collectionItemView = this.f73944e0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73938Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74050g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f73937X = (R0) obj;
            synchronized (this) {
                this.f74050g0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f73944e0 = collectionItemView;
        synchronized (this) {
            this.f74050g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f74050g0;
            this.f74050g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73944e0;
        String title = null;
        if ((57 & j10) != 0) {
            String description = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getDescription();
            if ((j10 & 41) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            str = title;
            title = description;
        } else {
            str = null;
        }
        if ((49 & j10) != 0 && ViewDataBinding.f30553L >= 4) {
            ((CustomTextView) this.f73940a0).setContentDescription(title);
        }
        if ((j10 & 41) != 0) {
            e.a((CustomTextView) this.f73940a0, str);
            ((CustomSearchView) this.f73943d0).setQueryHint(str);
        }
        if ((j10 & 32) != 0) {
            ((CustomTextView) this.f73940a0).setOnClickListener(this.f74049f0);
            RelativeLayout relativeLayout = (RelativeLayout) this.f73942c0;
            G0.q(relativeLayout, relativeLayout.getResources().getDimension(R.dimen.endMargin));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f74050g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74050g0 = 32L;
        }
        b0();
    }
}
