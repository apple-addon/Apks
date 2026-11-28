package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.T6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22198T6 extends AbstractC22181S6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f72880e0;

    /* JADX INFO: renamed from: f0 */
    public long f72881f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22198T6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (AutosizeTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[1], (LinearLayout) objArrM11671C[0]);
        this.f72881f0 = -1L;
        this.f72784X.setTag(null);
        this.f72785Y.setTag(null);
        this.f72786Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72880e0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72881f0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72881f0 |= 64;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72881f0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72788b0;
        CollectionItemView collectionItemView = this.f72787a0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2734x(view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            mo28745p0((CollectionItemView) obj);
            return true;
        }
        if (250 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (37 == i10) {
            mo28744o0(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            mo28746q0((InterfaceC11571R0) obj);
            return true;
        }
        if (280 != i10) {
            return false;
        }
        mo28747r0(((Float) obj).floatValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String title;
        String string;
        String subTitle;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j10 = this.f72881f0;
            this.f72881f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72787a0;
        int iM11677p = this.f72790d0;
        float dimension = this.f72789c0;
        Spanned spannedFromHtml = null;
        if ((449 & j10) != 0) {
            long j11 = j10 & 385;
            if (j11 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z10 = subTitle == null;
                if (j11 != 0) {
                    j10 |= z10 ? 4096L : 2048L;
                }
            } else {
                subTitle = null;
                z10 = false;
            }
            if ((j10 & 257) != 0) {
                int i12 = C22014I8.f71867b;
                if (collectionItemView == null || collectionItemView.getSubTitle() != null) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            } else {
                i11 = 0;
            }
            long j12 = j10 & 321;
            if (j12 != 0) {
                title = collectionItemView != null ? collectionItemView.getTitle() : null;
                string = this.f72785Y.getResources().getString(R.string.ax_section_title_heading, title);
                boolean z13 = title == null;
                if (j12 != 0) {
                    j10 |= z13 ? 65536L : 32768L;
                }
                i10 = z13 ? 8 : 0;
            } else {
                title = null;
                string = null;
                i10 = 0;
            }
        } else {
            title = null;
            string = null;
            subTitle = null;
            i10 = 0;
            i11 = 0;
            z10 = false;
        }
        long j13 = j10 & 264;
        if (j13 != r4) {
            z11 = iM11677p == 0;
            if (j13 != r4) {
                j10 |= z11 ? 16384L : 8192L;
            }
        } else {
            z11 = false;
        }
        long j14 = j10 & 288;
        if (j14 != r4) {
            z12 = dimension == 0.0f;
            if (j14 != r4) {
                j10 |= z12 ? 1024L : 512L;
            }
        } else {
            z12 = false;
        }
        long j15 = j10 & 288;
        if (j15 == r4) {
            dimension = 0.0f;
        } else if (z12) {
            dimension = this.f72786Z.getResources().getDimension(R.dimen.endMargin);
        }
        long j16 = j10 & 385;
        if (j16 != r4) {
            if (z10) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        }
        Spanned spanned = spannedFromHtml;
        long j17 = j10 & 264;
        if (j17 == r4) {
            iM11677p = 0;
        } else if (z11) {
            iM11677p = ViewDataBinding.m11677p(this.f72786Z, R.color.secondary_background_color);
        }
        if ((256 & j10) != r4) {
            this.f72784X.setOnClickListener(this.f72880e0);
        }
        if (j16 != r4) {
            C2177e.m3548a(this.f72784X, spanned);
        }
        if ((j10 & 257) != r4) {
            this.f72784X.setVisibility(i11);
        }
        if ((j10 & 321) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72785Y.setContentDescription(string);
            }
            C2177e.m3548a(this.f72785Y, title);
            this.f72786Z.setVisibility(i10);
        }
        if (j15 != r4) {
            C2178f.m3552d(this.f72786Z, dimension);
            C2178f.m3553e(this.f72786Z, dimension);
        }
        if (j17 != r4) {
            this.f72786Z.setBackground(new ColorDrawable(iM11677p));
        }
    }

    @Override // p829q8.AbstractC22181S6
    /* JADX INFO: renamed from: o0 */
    public final void mo28744o0(int i10) {
        this.f72790d0 = i10;
        synchronized (this) {
            this.f72881f0 |= 8;
        }
        notifyPropertyChanged(37);
        m11684b0();
    }

    @Override // p829q8.AbstractC22181S6
    /* JADX INFO: renamed from: p0 */
    public final void mo28745p0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72787a0 = collectionItemView;
        synchronized (this) {
            this.f72881f0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22181S6
    /* JADX INFO: renamed from: q0 */
    public final void mo28746q0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72788b0 = interfaceC11571R0;
        synchronized (this) {
            this.f72881f0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22181S6
    /* JADX INFO: renamed from: r0 */
    public final void mo28747r0(float f10) {
        this.f72789c0 = f10;
        synchronized (this) {
            this.f72881f0 |= 32;
        }
        notifyPropertyChanged(C13449BR.margin);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72881f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72881f0 = 256L;
        }
        m11684b0();
    }
}
