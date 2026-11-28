package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ud extends AbstractC6043o7 implements b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f71265b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71266c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f71267d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71268e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Ud(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomTextButton) objArrC[3]);
        this.f71268e0 = -1L;
        ((CustomTextButton) this.f73125a0).setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f71265b0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        this.f71266c0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71267d0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71268e0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71268e0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f71268e0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f73123Y;
        int i11 = this.f73124Z;
        CollectionItemView collectionItemView = this.f73122X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73123Y = (R0) obj;
            synchronized (this) {
                this.f71268e0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f73124Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71268e0 |= 4;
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
        this.f73122X = collectionItemView;
        synchronized (this) {
            this.f71268e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        String subTitle;
        String label;
        synchronized (this) {
            j10 = this.f71268e0;
            this.f71268e0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73122X;
        String title = null;
        boolean zIsHiddenOnSocialProfile = false;
        if ((57 & j10) != 0) {
            if ((j10 & 33) == 0 || collectionItemView == null) {
                label = null;
            } else {
                label = collectionItemView.getLabel();
                zIsHiddenOnSocialProfile = collectionItemView.isHiddenOnSocialProfile();
            }
            subTitle = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            if ((j10 & 41) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            str = title;
            title = label;
        } else {
            str = null;
            subTitle = null;
        }
        if ((j10 & 32) != 0) {
            ((CustomTextButton) this.f73125a0).setOnClickListener(this.f71267d0);
        }
        if ((j10 & 33) != r4) {
            e.a((CustomTextButton) this.f73125a0, title);
            ((CustomTextButton) this.f73125a0).setEnabled(zIsHiddenOnSocialProfile);
        }
        if ((j10 & 41) != r4) {
            e.a(this.f71265b0, str);
        }
        if ((j10 & 49) != 0) {
            e.a(this.f71266c0, subTitle);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71268e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71268e0 = 32L;
        }
        b0();
    }
}
