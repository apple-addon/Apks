package p338q8;

import I2.e;
import U8.b;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.za, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6232za extends AbstractC6215ya implements b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final ViewDataBinding.f f74052l0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ConstraintLayout f74053i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f74054j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f74055k0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f74052l0 = fVar;
        fVar.a(0, new String[]{"header_swiping_button_b"}, new int[]{4}, new int[]{R.layout.header_swiping_button_b});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6232za(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f74052l0, null);
        super(fVar, view, (AbstractC5857d7) objArrC[4], (LinearLayoutCompat) objArrC[1], (CustomTextView) objArrC[3], (CustomTextView) objArrC[2]);
        this.f74055k0 = -1L;
        AbstractC5857d7 abstractC5857d7 = this.f73946X;
        if (abstractC5857d7 != null) {
            abstractC5857d7.l = this;
        }
        this.f73947Y.setTag(null);
        this.f73948Z.setTag(null);
        this.f73949a0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f74053i0 = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74054j0 = new b(this, 1);
        x();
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
            this.f74055k0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener = this.f73954f0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (207 == i10) {
            this.f73952d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74055k0 |= 2;
            }
            notifyPropertyChanged(207);
            b0();
            return true;
        }
        if (181 == i10) {
            this.f73953e0 = (Float) obj;
            synchronized (this) {
                this.f74055k0 |= 4;
            }
            notifyPropertyChanged(BR.horizontalMarginOverride);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f73951c0 = (String) obj;
            synchronized (this) {
                this.f74055k0 |= 8;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (60 == i10) {
            this.f73956h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74055k0 |= 16;
            }
            notifyPropertyChanged(60);
            b0();
            return true;
        }
        if (312 == i10) {
            this.f73954f0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f74055k0 |= 32;
            }
            notifyPropertyChanged(BR.onHeaderClickListener);
            b0();
            return true;
        }
        if (101 == i10) {
            this.f73955g0 = (String) obj;
            synchronized (this) {
                this.f74055k0 |= 64;
            }
            notifyPropertyChanged(101);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73950b0 = (SpannableString) obj;
        synchronized (this) {
            this.f74055k0 |= 128;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c7 A[PHI: r2
      0x00c7: PHI (r2v4 long) = (r2v3 long), (r2v12 long) binds: [B:42:0x00ae, B:51:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        boolean z10;
        long j11;
        int i10;
        String string;
        int i11;
        float dimension2;
        Resources resources;
        int i12;
        synchronized (this) {
            j10 = this.f74055k0;
            this.f74055k0 = 0L;
        }
        boolean z11 = this.f73952d0;
        Float f10 = this.f73953e0;
        String str = this.f73951c0;
        int i13 = this.f73956h0;
        View.OnClickListener onClickListener = this.f73954f0;
        String str2 = this.f73955g0;
        SpannableString spannableString = this.f73950b0;
        long j12 = j10 & 258;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 4096L : 2048L;
            }
            if (z11) {
                resources = this.f74053i0.getResources();
                i12 = R.dimen.listen_now_header_with_subtitle_margin_bottom;
            } else {
                resources = this.f74053i0.getResources();
                i12 = R.dimen.padding_14;
            }
            dimension = resources.getDimension(i12);
        } else {
            dimension = 0.0f;
        }
        long j13 = j10 & 260;
        int i14 = 0;
        if (j13 != 0) {
            z10 = f10 == null;
            if (j13 != 0) {
                j10 |= z10 ? 262144L : 131072L;
            }
        } else {
            z10 = false;
        }
        long j14 = j10 & 264;
        if (j14 != 0) {
            j11 = 258;
            string = this.f73948Z.getResources().getString(R.string.ax_section_subtitle_subheading, str);
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (j14 != 0) {
                j10 |= zIsEmpty ? 1024L : 512L;
            }
            i10 = zIsEmpty ? 8 : 0;
        } else {
            j11 = 258;
            i10 = 0;
            string = null;
        }
        long j15 = j10 & 288;
        if (j15 == 0) {
            i11 = 0;
        } else {
            boolean z12 = onClickListener == null;
            if (j15 != 0) {
                j10 |= z12 ? 65536L : 32768L;
            }
            if (z12) {
                i11 = 2;
            } else {
                i11 = 0;
            }
        }
        long j16 = j10 & 320;
        if (j16 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str2);
            if (j16 != 0) {
                j10 |= zIsEmpty2 ? 16384L : 8192L;
            }
            if (zIsEmpty2) {
                i14 = 8;
            }
        }
        int i15 = i14;
        long j17 = j10 & 384;
        String string2 = j17 != 0 ? this.f73949a0.getResources().getString(R.string.ax_section_title_heading, spannableString) : null;
        long j18 = j10 & 260;
        if (j18 != 0) {
            dimension2 = z10 ? this.f74053i0.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension2 = 0.0f;
        }
        if ((j10 & 320) != 0) {
            this.f73946X.f30564d.setVisibility(i15);
            this.f73946X.q0(str2);
            this.f73946X.o0(str2);
        }
        if ((j10 & 272) != 0) {
            this.f73946X.p0(i13);
        }
        if ((j10 & 256) != 0) {
            this.f73946X.r0(Boolean.FALSE);
            this.f73947Y.setOnClickListener(this.f74054j0);
        }
        if ((j10 & 288) != 0 && ViewDataBinding.f30553L >= 16) {
            this.f73947Y.setImportantForAccessibility(i11);
        }
        if ((j10 & 264) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f73948Z.setContentDescription(string);
            }
            e.a(this.f73948Z, str);
            this.f73948Z.setVisibility(i10);
        }
        if (j17 != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f73949a0.setContentDescription(string2);
            }
            e.a(this.f73949a0, spannableString);
        }
        if (j18 != 0) {
            I8.z(this.f74053i0, dimension2);
            I8.y(this.f74053i0, dimension2);
        }
        if ((j10 & j11) != 0) {
            I2.f.c(this.f74053i0, dimension);
        }
        this.f73946X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f74055k0 != 0) {
                    return true;
                }
                return this.f73946X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74055k0 = 256L;
        }
        this.f73946X.x();
        b0();
    }
}
