package p829q8;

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
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p056Cc.C0620a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.ne */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22557ne extends AbstractC22540me {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f74794g0;

    /* JADX INFO: renamed from: f0 */
    public long f74795f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74794g0 = sparseIntArray;
        sparseIntArray.put(R.id.right_arrow_container, 5);
        sparseIntArray.put(R.id.right_arrow_platter, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74795f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) obj;
            m11695n0(0, baseCollectionItemView);
            this.f74693c0 = baseCollectionItemView;
            synchronized (this) {
                this.f74795f0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (455 == i10) {
            this.f74694d0 = (String) obj;
            synchronized (this) {
                this.f74795f0 |= 2;
            }
            notifyPropertyChanged(C13449BR.upsellTitle);
            m11684b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f74695e0 = (Boolean) obj;
        synchronized (this) {
            this.f74795f0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        String title;
        boolean z11;
        long j11;
        long j12;
        int iM11677p;
        int iM11677p2;
        int iM11677p3;
        int iM11677p4;
        int i10;
        synchronized (this) {
            j10 = this.f74795f0;
            this.f74795f0 = 0L;
        }
        BaseCollectionItemView baseCollectionItemView = this.f74693c0;
        String str = this.f74694d0;
        Boolean bool = this.f74695e0;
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
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if ((j10 & 32) != 0) {
                j10 |= zM11675f0 ? 128L : 64L;
            }
            if ((j10 & 512) != 0) {
                j10 |= zM11675f0 ? 2048L : 1024L;
            }
            if ((j10 & 524288) != 0) {
                j10 |= zM11675f0 ? 8192L : 4096L;
            }
            if ((j10 & 32768) != 0) {
                j10 |= zM11675f0 ? 2097152L : 1048576L;
            }
            j11 = 0;
            if ((j10 & 32) != 0) {
                j12 = 11;
                ImageView imageView = this.f74690Z;
                iM11677p2 = zM11675f0 ? ViewDataBinding.m11677p(imageView, android.R.color.black) : ViewDataBinding.m11677p(imageView, android.R.color.white);
            } else {
                j12 = 11;
                iM11677p2 = 0;
            }
            if ((j10 & 512) != 0) {
                CustomTextView customTextView = this.f74692b0;
                iM11677p3 = zM11675f0 ? ViewDataBinding.m11677p(customTextView, android.R.color.black) : ViewDataBinding.m11677p(customTextView, android.R.color.white);
            } else {
                iM11677p3 = 0;
            }
            if ((j10 & 524288) != 0) {
                ImageView imageView2 = this.f74689Y;
                iM11677p4 = zM11675f0 ? ViewDataBinding.m11677p(imageView2, android.R.color.black) : ViewDataBinding.m11677p(imageView2, android.R.color.white);
            } else {
                iM11677p4 = 0;
            }
            if ((j10 & 32768) != 0) {
                iM11677p = zM11675f0 ? ViewDataBinding.m11677p(this.f74688X, android.R.color.black) : ViewDataBinding.m11677p(this.f74688X, android.R.color.white);
            } else {
                iM11677p = 0;
            }
        } else {
            j11 = 0;
            j12 = 11;
            iM11677p = 0;
            iM11677p2 = 0;
            iM11677p3 = 0;
            iM11677p4 = 0;
        }
        long j15 = 12 & j10;
        if (j15 != j11) {
            if (!z11) {
                iM11677p2 = ViewDataBinding.m11677p(this.f74690Z, R.color.background_color);
            }
            if (!z11) {
                iM11677p3 = ViewDataBinding.m11677p(this.f74692b0, R.color.background_color);
            }
            if (!z11) {
                iM11677p = ViewDataBinding.m11677p(this.f74688X, R.color.background_color);
            }
            if (!z11) {
                iM11677p4 = ViewDataBinding.m11677p(this.f74689Y, R.color.background_color);
            }
            i10 = iM11677p3;
        } else {
            iM11677p = 0;
            iM11677p2 = 0;
            iM11677p4 = 0;
            i10 = 0;
        }
        long j16 = j10 & j12;
        if (j16 == j11) {
            str = null;
        } else if (!z10) {
            str = title;
        }
        if (j15 != j11) {
            if (ViewDataBinding.f31006L >= 21) {
                this.f74688X.setImageTintList(ColorStateList.valueOf(iM11677p));
                this.f74689Y.setImageTintList(ColorStateList.valueOf(iM11677p4));
                this.f74690Z.setImageTintList(ColorStateList.valueOf(iM11677p2));
            }
            ConstraintLayout view = this.f74691a0;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            Context context = view.getContext();
            C19981l.m26524f(context, "getContext(...)");
            int iM28767e = C22193T1.m28767e(context, bool, R.color.key_color, null, new C0620a(12), 24);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(iM28767e);
            gradientDrawable.setCornerRadius(view.getContext().getResources().getDimension(R.dimen.corner_radius_pill));
            view.setBackground(gradientDrawable);
            this.f74692b0.setTextColor(i10);
        }
        if (j16 != j11) {
            C2177e.m3548a(this.f74692b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74795f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74795f0 = 8L;
        }
        m11684b0();
    }
}
