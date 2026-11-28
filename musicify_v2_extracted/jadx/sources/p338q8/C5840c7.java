package p338q8;

import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.c7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5840c7 extends AbstractC6225z3 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f71999Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72000Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72001a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5840c7(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        this.f72001a0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f71999Y = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        this.f72000Z = customTextView2;
        customTextView2.setTag(null);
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
                this.f72001a0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72001a0 |= 2;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72001a0 |= 4;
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
        this.f74023X = collectionItemView;
        synchronized (this) {
            this.f72001a0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String subTitle;
        synchronized (this) {
            j10 = this.f72001a0;
            this.f72001a0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74023X;
        String title = null;
        int i10 = 0;
        if ((15 & j10) != 0) {
            long j11 = j10 & 13;
            if (j11 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z10 = subTitle == null;
                if (j11 != 0) {
                    j10 |= z10 ? 32L : 16L;
                }
                if (z10) {
                    i10 = 8;
                }
            } else {
                subTitle = null;
            }
            if ((j10 & 11) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
        } else {
            subTitle = null;
        }
        if ((j10 & 11) != 0) {
            e.a(this.f71999Y, title);
        }
        if ((j10 & 13) != 0) {
            e.a(this.f72000Z, subTitle);
            this.f72000Z.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72001a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72001a0 = 8L;
        }
        b0();
    }
}
