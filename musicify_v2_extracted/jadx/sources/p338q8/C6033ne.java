package p338q8;

import Cc.a;
import I2.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.playback.BR;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: q8.ne, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6033ne extends AbstractC6016me {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f73086g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73087f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73086g0 = sparseIntArray;
        sparseIntArray.put(R.id.right_arrow_container, 5);
        sparseIntArray.put(R.id.right_arrow_platter, 6);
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
            this.f73087f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) obj;
            n0(0, baseCollectionItemView);
            this.f72985c0 = baseCollectionItemView;
            synchronized (this) {
                this.f73087f0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (455 == i10) {
            this.f72986d0 = (String) obj;
            synchronized (this) {
                this.f73087f0 |= 2;
            }
            notifyPropertyChanged(BR.upsellTitle);
            b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f72987e0 = (Boolean) obj;
        synchronized (this) {
            this.f73087f0 |= 4;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        String title;
        boolean z11;
        long j11;
        long j12;
        int iP;
        int iP2;
        int iP3;
        int iP4;
        int i10;
        synchronized (this) {
            j10 = this.f73087f0;
            this.f73087f0 = 0L;
        }
        BaseCollectionItemView baseCollectionItemView = this.f72985c0;
        String str = this.f72986d0;
        Boolean bool = this.f72987e0;
        long j13 = j10 & 11;
        if (j13 != 0) {
            title = baseCollectionItemView != null ? baseCollectionItemView.getTitle() : null;
            z10 = title == null;
            if (j13 != 0) {
                j10 |= z10 ? 131072L : 65536L;
            }
        } else {
            z10 = false;
            title = null;
        }
        long j14 = j10 & 12;
        if (j14 != 0) {
            z11 = bool != null;
            if (j14 != 0) {
                j10 = z11 ? j10 | 557600 : j10 | 278800;
            }
        } else {
            z11 = false;
        }
        if ((j10 & 557600) != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if ((j10 & 32) != 0) {
                j10 |= zF0 ? 128L : 64L;
            }
            if ((j10 & 512) != 0) {
                j10 |= zF0 ? 2048L : 1024L;
            }
            if ((j10 & 524288) != 0) {
                j10 |= zF0 ? 8192L : 4096L;
            }
            if ((j10 & 32768) != 0) {
                j10 |= zF0 ? 2097152L : 1048576L;
            }
            j11 = 0;
            if ((j10 & 32) != 0) {
                j12 = 11;
                ImageView imageView = this.f72982Z;
                iP2 = zF0 ? ViewDataBinding.p(imageView, android.R.color.black) : ViewDataBinding.p(imageView, android.R.color.white);
            } else {
                j12 = 11;
                iP2 = 0;
            }
            if ((j10 & 512) != 0) {
                CustomTextView customTextView = this.f72984b0;
                iP3 = zF0 ? ViewDataBinding.p(customTextView, android.R.color.black) : ViewDataBinding.p(customTextView, android.R.color.white);
            } else {
                iP3 = 0;
            }
            if ((j10 & 524288) != 0) {
                ImageView imageView2 = this.f72981Y;
                iP4 = zF0 ? ViewDataBinding.p(imageView2, android.R.color.black) : ViewDataBinding.p(imageView2, android.R.color.white);
            } else {
                iP4 = 0;
            }
            if ((j10 & 32768) != 0) {
                iP = zF0 ? ViewDataBinding.p(this.f72980X, android.R.color.black) : ViewDataBinding.p(this.f72980X, android.R.color.white);
            } else {
                iP = 0;
            }
        } else {
            j11 = 0;
            j12 = 11;
            iP = 0;
            iP2 = 0;
            iP3 = 0;
            iP4 = 0;
        }
        long j15 = 12 & j10;
        if (j15 != j11) {
            if (!z11) {
                iP2 = ViewDataBinding.p(this.f72982Z, R.color.background_color);
            }
            if (!z11) {
                iP3 = ViewDataBinding.p(this.f72984b0, R.color.background_color);
            }
            if (!z11) {
                iP = ViewDataBinding.p(this.f72980X, R.color.background_color);
            }
            if (!z11) {
                iP4 = ViewDataBinding.p(this.f72981Y, R.color.background_color);
            }
            i10 = iP3;
        } else {
            iP = 0;
            iP2 = 0;
            iP4 = 0;
            i10 = 0;
        }
        long j16 = j10 & j12;
        if (j16 == j11) {
            str = null;
        } else if (!z10) {
            str = title;
        }
        if (j15 != j11) {
            if (ViewDataBinding.f30553L >= 21) {
                this.f72980X.setImageTintList(ColorStateList.valueOf(iP));
                this.f72981Y.setImageTintList(ColorStateList.valueOf(iP4));
                this.f72982Z.setImageTintList(ColorStateList.valueOf(iP2));
            }
            ConstraintLayout view = this.f72983a0;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            Context context = view.getContext();
            l.f(context, "getContext(...)");
            int iE = T1.e(context, bool, R.color.key_color, null, new a(12), 24);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(iE);
            gradientDrawable.setCornerRadius(view.getContext().getResources().getDimension(R.dimen.corner_radius_pill));
            view.setBackground(gradientDrawable);
            this.f72984b0.setTextColor(i10);
        }
        if (j16 != j11) {
            e.a(this.f72984b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73087f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73087f0 = 8L;
        }
        b0();
    }
}
