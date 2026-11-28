package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.hb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5929hb extends AbstractC5912gb implements b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f72550i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72551j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5929hb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (View) objArrC[1], (ExpandCollapseTextView) objArrC[3], (ExpandCollapseTextView) objArrC[4], (CustomTextView) objArrC[5], (CustomTextView) objArrC[2]);
        this.f72551j0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72443X.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        this.f72444Y.setTag(null);
        this.f72445Z.setTag(null);
        this.f72446a0.setTag(null);
        this.f72447b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72550i0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72551j0 |= 1;
            }
            return true;
        }
        if (i11 == 108) {
            synchronized (this) {
                this.f72551j0 |= 64;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72551j0 |= 128;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72449d0;
        int i11 = this.f72450e0;
        CollectionItemView collectionItemView = this.f72448c0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72450e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72551j0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f72448c0 = collectionItemView;
            synchronized (this) {
                this.f72551j0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (272 == i10) {
            this.f72453h0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72551j0 |= 4;
            }
            notifyPropertyChanged(BR.lineSpacing);
            b0();
            return true;
        }
        if (170 == i10) {
            this.f72451f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72551j0 |= 8;
            }
            notifyPropertyChanged(BR.hideEllipse);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72449d0 = (R0) obj;
            synchronized (this) {
                this.f72551j0 |= 16;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (174 != i10) {
            return false;
        }
        this.f72452g0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72551j0 |= 32;
        }
        notifyPropertyChanged(BR.hideSeparator);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String str;
        String str2;
        int i10;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        String secondarySubTitle;
        int i15;
        synchronized (this) {
            j10 = this.f72551j0;
            this.f72551j0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72448c0;
        float dimension = this.f72453h0;
        boolean z11 = this.f72451f0;
        boolean z12 = this.f72452g0;
        String description = null;
        if ((449 & j10) != 0) {
            long j12 = j10 & 257;
            if (j12 != 0) {
                boolean zIsCompact = collectionItemView != null ? collectionItemView.isCompact() : false;
                if (j12 != 0) {
                    j10 |= zIsCompact ? 263168L : 131584L;
                }
                i10 = zIsCompact ? 8 : 0;
                i14 = zIsCompact ? 0 : 8;
            } else {
                i10 = 0;
                i14 = 0;
            }
            long j13 = j10 & 385;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                boolean z13 = secondarySubTitle != null;
                if (j13 != 0) {
                    j10 |= z13 ? 4096L : 2048L;
                }
                if (!z13) {
                    i15 = 8;
                }
                if ((j10 & 321) != 0 && collectionItemView != null) {
                    description = collectionItemView.getDescription();
                }
                str = description;
                str2 = secondarySubTitle;
                i11 = i14;
                i12 = i15;
                j11 = 0;
            } else {
                secondarySubTitle = null;
            }
            i15 = 0;
            if ((j10 & 321) != 0) {
                description = collectionItemView.getDescription();
            }
            str = description;
            str2 = secondarySubTitle;
            i11 = i14;
            i12 = i15;
            j11 = 0;
        } else {
            j11 = 0;
            str = null;
            str2 = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        long j14 = j10 & 260;
        if (j14 != j11) {
            z10 = dimension == 0.0f;
            if (j14 != j11) {
                j10 |= z10 ? 65536L : 32768L;
            }
        } else {
            z10 = false;
        }
        boolean z14 = (j10 & 264) != j11 ? !z11 : false;
        long j15 = j10 & 289;
        if (j15 != j11 && j15 != j11) {
            j10 = z12 ? j10 | 16384 : j10 | 8192;
        }
        int iB = (j10 & 8192) != j11 ? G0.b(collectionItemView) : 0;
        long j16 = j10 & 260;
        if (j16 == j11) {
            dimension = 0.0f;
        } else if (z10) {
            dimension = this.f72447b0.getResources().getDimension(R.dimen.smaller_margin_10);
        }
        long j17 = j10 & 289;
        if (j17 != j11) {
            i13 = z12 ? 8 : iB;
        } else {
            i13 = 0;
        }
        if (j17 != j11) {
            this.f72443X.setVisibility(i13);
        }
        if ((j10 & 321) != j11) {
            e.a(this.f72444Y, str);
            e.a(this.f72445Z, str);
        }
        if ((j10 & 257) != j11) {
            this.f72444Y.setVisibility(i10);
            this.f72445Z.setVisibility(i11);
            this.f30570k.p().c(this.f72447b0, collectionItemView);
        }
        if ((j10 & 264) != j11) {
            this.f72444Y.setEllipsizeEnabled(z14);
            this.f72445Z.setEllipsizeEnabled(z14);
        }
        if ((256 & j10) != j11) {
            this.f72446a0.setOnClickListener(this.f72550i0);
        }
        if ((j10 & 385) != j11) {
            e.a(this.f72446a0, str2);
            this.f72446a0.setVisibility(i12);
        }
        if (j16 != j11) {
            CustomTextView customTextView = this.f72447b0;
            customTextView.setLineSpacing(dimension, customTextView.getLineSpacingMultiplier());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72551j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72551j0 = 256L;
        }
        b0();
    }
}
