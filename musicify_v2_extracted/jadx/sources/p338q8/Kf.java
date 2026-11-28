package p338q8;

import I2.e;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Kf extends AbstractC5935i0 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f70399c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f70400a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70401b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70399c0 = sparseIntArray;
        sparseIntArray.put(R.id.btn_cancel, 3);
        sparseIntArray.put(R.id.btn_disconnect, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Kf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, f70399c0);
        super(fVar, view, (CustomTextView) objArrC[1]);
        this.f70401b0 = -1L;
        ((CustomTextView) this.f72574X).setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f70400a0 = customTextView;
        customTextView.setTag(null);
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
                this.f70401b0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f70401b0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f72576Z = (R0) obj;
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f72575Y = collectionItemView;
        synchronized (this) {
            this.f70401b0 |= 1;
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
            j10 = this.f70401b0;
            this.f70401b0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f72575Y;
        long j11 = j10 & 25;
        String title = null;
        if (j11 != 0) {
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            str = String.format(this.f70400a0.getResources().getString(R.string.account_social_network_deauth_confirmation), title);
        } else {
            str = null;
        }
        if (j11 != 0) {
            e.a((CustomTextView) this.f72574X, title);
            e.a(this.f70400a0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70401b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70401b0 = 16L;
        }
        b0();
    }
}
