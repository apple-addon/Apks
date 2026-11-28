package p829q8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.model.PreviewProgressView;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player2.C13908A0;
import java.text.DateFormat;
import kotlin.jvm.internal.C19981l;
import p170I.C2056H0;
import p173I2.C2173a;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Rb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22169Rb extends AbstractC22153Qb {

    /* JADX INFO: renamed from: q0 */
    public static final SparseIntArray f72731q0;

    /* JADX INFO: renamed from: o0 */
    public final ConstraintLayout f72732o0;

    /* JADX INFO: renamed from: p0 */
    public long f72733p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72731q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 6);
        sparseIntArray.put(R.id.bottom_guideline, 7);
        sparseIntArray.put(R.id.mid_guideline, 8);
        sparseIntArray.put(R.id.artwork_area, 9);
        sparseIntArray.put(R.id.image_text_horizontal_space, 10);
        sparseIntArray.put(R.id.buttons_barrier, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22169Rb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 12, null, f72731q0);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        PreviewProgressView previewProgressView = (PreviewProgressView) objArrM11671C[2];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C[5];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        super(interfaceC8877f, view, customImageView, previewProgressView, customCheckBox, customTextView, customTextView2);
        this.f72733p0 = -1L;
        this.f72633X.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f72732o0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f72634Y.setTag(null);
        this.f72635Z.setTag(null);
        this.f72636a0.setTag(null);
        this.f72637b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (253 == i10) {
            this.f72646k0 = (Boolean) obj;
            synchronized (this) {
                this.f72733p0 |= 1;
            }
            notifyPropertyChanged(C13449BR.isSelected);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72638c0 = (String) obj;
            synchronized (this) {
                this.f72733p0 |= 2;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72649n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72733p0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (247 == i10) {
            this.f72647l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72733p0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isPreviewPlaying);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72644i0 = (String) obj;
            synchronized (this) {
                this.f72733p0 |= 16;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72642g0 = (Integer) obj;
            synchronized (this) {
                this.f72733p0 |= 32;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72639d0 = (String) obj;
            synchronized (this) {
                this.f72733p0 |= 64;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72645j0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72733p0 |= 128;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (211 == i10) {
            this.f72641f0 = (Boolean) obj;
            synchronized (this) {
                this.f72733p0 |= 256;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f72643h0 = (String) obj;
            synchronized (this) {
                this.f72733p0 |= 512;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (338 == i10) {
            this.f72648m0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72733p0 |= 1024;
            }
            notifyPropertyChanged(338);
            m11684b0();
            return true;
        }
        if (84 != i10) {
            return false;
        }
        this.f72640e0 = (Integer) obj;
        synchronized (this) {
            this.f72733p0 |= 2048;
        }
        notifyPropertyChanged(84);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053 A[PHI: r2
      0x0053: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:11:0x003d, B:17:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f72733p0;
            this.f72733p0 = 0L;
        }
        Boolean bool3 = this.f72646k0;
        String str2 = this.f72638c0;
        boolean z11 = this.f72649n0;
        boolean z12 = this.f72647l0;
        String str3 = this.f72644i0;
        Integer num = this.f72642g0;
        String str4 = this.f72639d0;
        int i13 = this.f72645j0;
        Boolean bool4 = this.f72641f0;
        String str5 = this.f72643h0;
        float f10 = this.f72648m0;
        Integer num2 = this.f72640e0;
        int i14 = 0;
        boolean zM11675f0 = (j10 & 4097) != 0 ? ViewDataBinding.m11675f0(bool3) : false;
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
            this.f72633X.setBackgroundColor(str4);
        }
        if ((j10 & 4258) != 0) {
            bool = bool4;
            z10 = z11;
            i12 = i10;
            j11 = j10;
            str = str5;
            spanned = spannedFromHtml;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72633X, str2, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, null, num, i13, false);
        } else {
            j11 = j10;
            z10 = z11;
            i12 = i10;
            spanned = spannedFromHtml;
            bool = bool4;
            str = str5;
        }
        if (j15 != 0) {
            ConstraintLayout view = this.f72732o0;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            Context context = view.getContext();
            C19981l.m26524f(context, "getContext(...)");
            Boolean bool5 = bool;
            bool2 = bool5;
            view.setBackgroundColor(C22193T1.m28767e(context, bool5, R.color.quaternary_fill_color, num2, new C2056H0(7), 16));
            C22193T1.m28773k(this.f72636a0, bool2, num2);
            C22193T1.m28777o(this.f72637b0, bool2, num2);
        } else {
            bool2 = bool;
        }
        if ((j11 & 4104) != 0) {
            this.f72634Y.setVisibility(i12);
        }
        if (j16 != 0) {
            PreviewProgressView previewProgressView = this.f72634Y;
            DateFormat dateFormat = C21972G0.f71679a;
            previewProgressView.setPreviewProgress(f10);
        }
        if ((j11 & 4352) != 0) {
            CustomCheckBox view2 = this.f72635Z;
            PathInterpolator pathInterpolator2 = C22193T1.f72871a;
            C19981l.m26525g(view2, "view");
            Context context2 = view2.getContext();
            C19981l.m26524f(context2, "getContext(...)");
            view2.setButtonTintList(ColorStateList.valueOf(C22193T1.m28767e(context2, bool2, R.color.label_color, null, new C13908A0(7), 24)));
            C22193T1.m28772j(this.f72637b0, bool2);
        }
        if ((j11 & 4097) != 0) {
            C2173a.m3547a(this.f72635Z, zM11675f0);
        }
        if (j17 != 0) {
            C2177e.m3548a(this.f72636a0, spanned);
            this.f72636a0.setVisibility(i11);
        }
        if ((j11 & 4608) != 0) {
            C2177e.m3548a(this.f72637b0, str);
        }
        if ((j11 & 4612) != 0) {
            C22193T1.m28764b(this.f72637b0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72733p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72733p0 = 4096L;
        }
        m11684b0();
    }
}
