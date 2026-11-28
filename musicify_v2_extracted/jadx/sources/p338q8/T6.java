package p338q8;

import I2.e;
import U8.b;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T6 extends S6 implements b.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f71172e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71173f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public T6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (AutosizeTextView) objArrC[2], (CustomTextView) objArrC[1], (LinearLayout) objArrC[0]);
        this.f71173f0 = -1L;
        this.f71076X.setTag(null);
        this.f71077Y.setTag(null);
        this.f71078Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71172e0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71173f0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71173f0 |= 64;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f71173f0 |= 128;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71080b0;
        CollectionItemView collectionItemView = this.f71079a0;
        if (r10 != null) {
            r10.x(view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            p0((CollectionItemView) obj);
            return true;
        }
        if (250 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (37 == i10) {
            o0(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            q0((R0) obj);
            return true;
        }
        if (280 != i10) {
            return false;
        }
        r0(((Float) obj).floatValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f71173f0;
            this.f71173f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71079a0;
        int iP = this.f71082d0;
        float dimension = this.f71081c0;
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
                int i12 = I8.f70159b;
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
                string = this.f71077Y.getResources().getString(R.string.ax_section_title_heading, title);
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
            z11 = iP == 0;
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
            dimension = this.f71078Z.getResources().getDimension(R.dimen.endMargin);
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
            iP = 0;
        } else if (z11) {
            iP = ViewDataBinding.p(this.f71078Z, R.color.secondary_background_color);
        }
        if ((256 & j10) != r4) {
            this.f71076X.setOnClickListener(this.f71172e0);
        }
        if (j16 != r4) {
            e.a(this.f71076X, spanned);
        }
        if ((j10 & 257) != r4) {
            this.f71076X.setVisibility(i11);
        }
        if ((j10 & 321) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f71077Y.setContentDescription(string);
            }
            e.a(this.f71077Y, title);
            this.f71078Z.setVisibility(i10);
        }
        if (j15 != r4) {
            I2.f.d(this.f71078Z, dimension);
            I2.f.e(this.f71078Z, dimension);
        }
        if (j17 != r4) {
            this.f71078Z.setBackground(new ColorDrawable(iP));
        }
    }

    @Override // p338q8.S6
    public final void o0(int i10) {
        this.f71082d0 = i10;
        synchronized (this) {
            this.f71173f0 |= 8;
        }
        notifyPropertyChanged(37);
        b0();
    }

    @Override // p338q8.S6
    public final void p0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71079a0 = collectionItemView;
        synchronized (this) {
            this.f71173f0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.S6
    public final void q0(R0 r10) {
        this.f71080b0 = r10;
        synchronized (this) {
            this.f71173f0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.S6
    public final void r0(float f10) {
        this.f71081c0 = f10;
        synchronized (this) {
            this.f71173f0 |= 32;
        }
        notifyPropertyChanged(BR.margin);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71173f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71173f0 = 256L;
        }
        b0();
    }
}
