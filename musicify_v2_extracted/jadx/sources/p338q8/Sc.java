package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.utils.C4153i;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Sc extends S7 implements b.a, c.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final FrameLayout f71114c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomImageView f71115d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f71116e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final c f71117f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71118g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Sc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (CustomTextView) objArrC[2]);
        this.f71118g0 = -1L;
        ((CustomTextView) this.f71087b0).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f71114c0 = frameLayout;
        frameLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f71115d0 = customImageView;
        customImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71116e0 = new b(this, 1);
        this.f71117f0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71118g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71118g0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f71118g0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71084Y;
        int i11 = this.f71085Z;
        CollectionItemView collectionItemView = this.f71083X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71084Y;
        int i10 = this.f71085Z;
        CollectionItemView collectionItemView = this.f71083X;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (224 == i10) {
            this.f71086a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71118g0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71085Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71118g0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71084Y = (R0) obj;
            synchronized (this) {
                this.f71118g0 |= 8;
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
        this.f71083X = collectionItemView;
        synchronized (this) {
            this.f71118g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String imageUrlWithEditorialType;
        String str;
        boolean z10;
        synchronized (this) {
            j10 = this.f71118g0;
            this.f71118g0 = 0L;
        }
        boolean z11 = this.f71086a0;
        CollectionItemView collectionItemView = this.f71083X;
        long j11 = 115 & j10;
        String title = null;
        boolean zIsExplicit = false;
        if (j11 != 0) {
            imageUrlWithEditorialType = ((j10 & 65) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrlWithEditorialType(EditorialImageType.BROWSE_COVER);
            if (collectionItemView != null) {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
        } else {
            imageUrlWithEditorialType = null;
        }
        if ((81 & j10) != 0) {
            e.a((CustomTextView) this.f71087b0, title);
        }
        if ((65 & j10) != 0) {
            G0.t((CustomTextView) this.f71087b0, collectionItemView);
            str = title;
            z10 = zIsExplicit;
            G0.m((InterfaceC6171w0) this.f30570k, this.f71115d0, imageUrlWithEditorialType, collectionItemView, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            str = title;
            z10 = zIsExplicit;
        }
        if ((j10 & 64) != 0) {
            if (ViewDataBinding.f30553L >= 14) {
                CustomTextView customTextView = (CustomTextView) this.f71087b0;
                this.f30564d.getContext();
                customTextView.setAllCaps(C4153i.e());
            }
            this.f71114c0.setOnClickListener(this.f71116e0);
            this.f71114c0.setOnLongClickListener(this.f71117f0);
        }
        if (j11 != 0) {
            T1.a((CustomTextView) this.f71087b0, z10, z11, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71118g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71118g0 = 64L;
        }
        b0();
    }
}
