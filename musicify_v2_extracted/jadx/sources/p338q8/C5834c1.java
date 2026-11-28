package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5834c1 extends AbstractC5817b1 implements b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f71965a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextButton f71966b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final b f71967c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71968d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5834c1(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        this.f71968d0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f71965a0 = linearLayout;
        linearLayout.setTag(null);
        CustomTextButton customTextButton = (CustomTextButton) objArrC[1];
        this.f71966b0 = customTextButton;
        customTextButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71967c0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71968d0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71968d0 |= 8;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71885Y;
        int i11 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f71968d0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71968d0 |= 4;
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
            this.f71968d0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71968d0;
            this.f71968d0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
        long j11 = 25 & j10;
        String title = (j11 == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        if ((j10 & 16) != 0) {
            this.f71965a0.setOnClickListener(this.f71967c0);
        }
        if (j11 != 0) {
            e.a(this.f71966b0, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71968d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71968d0 = 16L;
        }
        b0();
    }
}
