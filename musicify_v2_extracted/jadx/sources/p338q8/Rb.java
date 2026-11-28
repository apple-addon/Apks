package p338q8;

import I.H0;
import I2.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.model.PreviewProgressView;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player2.A0;
import java.text.DateFormat;
import kotlin.jvm.internal.l;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Rb extends Qb {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f71023q0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ConstraintLayout f71024o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71025p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71023q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 6);
        sparseIntArray.put(R.id.bottom_guideline, 7);
        sparseIntArray.put(R.id.mid_guideline, 8);
        sparseIntArray.put(R.id.artwork_area, 9);
        sparseIntArray.put(R.id.image_text_horizontal_space, 10);
        sparseIntArray.put(R.id.buttons_barrier, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Rb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 12, null, f71023q0);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        PreviewProgressView previewProgressView = (PreviewProgressView) objArrC[2];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrC[5];
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        super(fVar, view, customImageView, previewProgressView, customCheckBox, customTextView, customTextView2);
        this.f71025p0 = -1L;
        this.f70925X.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f71024o0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f70926Y.setTag(null);
        this.f70927Z.setTag(null);
        this.f70928a0.setTag(null);
        this.f70929b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (253 == i10) {
            this.f70938k0 = (Boolean) obj;
            synchronized (this) {
                this.f71025p0 |= 1;
            }
            notifyPropertyChanged(BR.isSelected);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70930c0 = (String) obj;
            synchronized (this) {
                this.f71025p0 |= 2;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f70941n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71025p0 |= 4;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (247 == i10) {
            this.f70939l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71025p0 |= 8;
            }
            notifyPropertyChanged(BR.isPreviewPlaying);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70936i0 = (String) obj;
            synchronized (this) {
                this.f71025p0 |= 16;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70934g0 = (Integer) obj;
            synchronized (this) {
                this.f71025p0 |= 32;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70931d0 = (String) obj;
            synchronized (this) {
                this.f71025p0 |= 64;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70937j0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71025p0 |= 128;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (211 == i10) {
            this.f70933f0 = (Boolean) obj;
            synchronized (this) {
                this.f71025p0 |= 256;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70935h0 = (String) obj;
            synchronized (this) {
                this.f71025p0 |= 512;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (338 == i10) {
            this.f70940m0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71025p0 |= 1024;
            }
            notifyPropertyChanged(338);
            b0();
            return true;
        }
        if (84 != i10) {
            return false;
        }
        this.f70932e0 = (Integer) obj;
        synchronized (this) {
            this.f71025p0 |= 2048;
        }
        notifyPropertyChanged(84);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053 A[PHI: r2
      0x0053: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:11:0x003d, B:17:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        Spanned spannedFromHtml;
        long j11;
        boolean z10;
        int i12;
        Spanned spanned;
        Boolean bool;
        String str;
        Boolean bool2;
        synchronized (this) {
            j10 = this.f71025p0;
            this.f71025p0 = 0L;
        }
        Boolean bool3 = this.f70938k0;
        String str2 = this.f70930c0;
        boolean z11 = this.f70941n0;
        boolean z12 = this.f70939l0;
        String str3 = this.f70936i0;
        Integer num = this.f70934g0;
        String str4 = this.f70931d0;
        int i13 = this.f70937j0;
        Boolean bool4 = this.f70933f0;
        String str5 = this.f70935h0;
        float f10 = this.f70940m0;
        Integer num2 = this.f70932e0;
        int i14 = 0;
        boolean zF0 = (j10 & 4097) != 0 ? ViewDataBinding.f0(bool3) : false;
        long j12 = j10 & 4104;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                j10 |= z12 ? 262144L : 131072L;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j13 = j10 & 4112;
        if (j13 != 0) {
            int i15 = str3 == null ? 1 : 0;
            if (j13 != 0) {
                j10 |= i15 != 0 ? 81920L : 40960L;
            }
            i11 = i15 != 0 ? 8 : 0;
            i14 = i15;
        } else {
            i11 = 0;
        }
        long j14 = j10 & 4160;
        long j15 = j10 & 6400;
        long j16 = j10 & 5120;
        long j17 = j10 & 4112;
        if (j17 != 0) {
            if (i14 != 0) {
                str3 = "";
            }
            spannedFromHtml = Html.fromHtml(str3);
        } else {
            spannedFromHtml = null;
        }
        if (j14 != 0) {
            this.f70925X.setBackgroundColor(str4);
        }
        if ((j10 & 4258) != 0) {
            bool = bool4;
            z10 = z11;
            i12 = i10;
            j11 = j10;
            str = str5;
            spanned = spannedFromHtml;
            G0.n((InterfaceC6171w0) this.f30570k, this.f70925X, str2, null, null, false, a.SPECIFIC_RECTANGLE, null, num, i13, false);
        } else {
            j11 = j10;
            z10 = z11;
            i12 = i10;
            spanned = spannedFromHtml;
            bool = bool4;
            str = str5;
        }
        if (j15 != 0) {
            ConstraintLayout view = this.f71024o0;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            Context context = view.getContext();
            l.f(context, "getContext(...)");
            Boolean bool5 = bool;
            bool2 = bool5;
            view.setBackgroundColor(T1.e(context, bool5, R.color.quaternary_fill_color, num2, new H0(7), 16));
            T1.k(this.f70928a0, bool2, num2);
            T1.o(this.f70929b0, bool2, num2);
        } else {
            bool2 = bool;
        }
        if ((j11 & 4104) != 0) {
            this.f70926Y.setVisibility(i12);
        }
        if (j16 != 0) {
            PreviewProgressView previewProgressView = this.f70926Y;
            DateFormat dateFormat = G0.f69971a;
            previewProgressView.setPreviewProgress(f10);
        }
        if ((j11 & 4352) != 0) {
            CustomCheckBox view2 = this.f70927Z;
            PathInterpolator pathInterpolator2 = T1.f71163a;
            l.g(view2, "view");
            Context context2 = view2.getContext();
            l.f(context2, "getContext(...)");
            view2.setButtonTintList(ColorStateList.valueOf(T1.e(context2, bool2, R.color.label_color, null, new A0(7), 24)));
            T1.j(this.f70929b0, bool2);
        }
        if ((j11 & 4097) != 0) {
            I2.a.a(this.f70927Z, zF0);
        }
        if (j17 != 0) {
            e.a(this.f70928a0, spanned);
            this.f70928a0.setVisibility(i11);
        }
        if ((j11 & 4608) != 0) {
            e.a(this.f70929b0, str);
        }
        if ((j11 & 4612) != 0) {
            T1.b(this.f70929b0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71025p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71025p0 = 4096L;
        }
        b0();
    }
}
