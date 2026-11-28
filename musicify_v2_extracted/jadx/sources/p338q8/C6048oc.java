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

/* JADX INFO: renamed from: q8.oc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6048oc extends AbstractC5987l2 implements b.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f73150d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73151e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6048oc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (View) objArrC[2], (LinearLayout) objArrC[0], (CustomTextButton) objArrC[1]);
        this.f73151e0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72839a0.setTag(null);
        ((LinearLayout) this.f72840b0).setTag(null);
        ((CustomTextButton) this.f72836X).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73150d0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73151e0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73151e0 |= 8;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72837Y;
        int i11 = this.f72838Z;
        CollectionItemView collectionItemView = this.f72841c0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72838Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73151e0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72837Y = (R0) obj;
            synchronized (this) {
                this.f73151e0 |= 4;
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
        this.f72841c0 = collectionItemView;
        synchronized (this) {
            this.f73151e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73151e0;
            this.f73151e0 = 0L;
        }
        int i10 = this.f72838Z;
        CollectionItemView collectionItemView = this.f72841c0;
        int i11 = 0;
        String title = null;
        if ((j10 & 25) != 0) {
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            long j11 = j10 & 17;
            if (j11 != 0) {
                boolean zIsDividerVisible = collectionItemView != null ? collectionItemView.isDividerVisible() : false;
                if (j11 != 0) {
                    j10 |= zIsDividerVisible ? 64L : 32L;
                }
                if (!zIsDividerVisible) {
                    i11 = 8;
                }
            }
        }
        if ((j10 & 17) != 0) {
            this.f72839a0.setVisibility(i11);
        }
        if ((16 & j10) != 0) {
            ((LinearLayout) this.f72840b0).setOnClickListener(this.f73150d0);
        }
        if ((18 & j10) != 0) {
            W2 w2P = this.f30570k.p();
            LinearLayout linearLayout = (LinearLayout) this.f72840b0;
            w2P.u(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin), ((LinearLayout) this.f72840b0).getResources().getDimension(R.dimen.endMargin), null, i10);
        }
        if ((j10 & 25) != 0) {
            e.a((CustomTextButton) this.f72836X, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73151e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73151e0 = 16L;
        }
        b0();
    }
}
