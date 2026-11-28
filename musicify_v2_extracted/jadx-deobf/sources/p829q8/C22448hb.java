package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.hb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22448hb extends AbstractC22430gb implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f74258i0;

    /* JADX INFO: renamed from: j0 */
    public long f74259j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22448hb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (ExpandCollapseTextView) objArrM11671C[3], (ExpandCollapseTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[2]);
        this.f74259j0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74151X.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        this.f74152Y.setTag(null);
        this.f74153Z.setTag(null);
        this.f74154a0.setTag(null);
        this.f74155b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74258i0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f74259j0 |= 1;
            }
            return true;
        }
        if (i11 == 108) {
            synchronized (this) {
                this.f74259j0 |= 64;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f74259j0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74157d0;
        int i11 = this.f74158e0;
        CollectionItemView collectionItemView = this.f74156c0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74158e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74259j0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74156c0 = collectionItemView;
            synchronized (this) {
                this.f74259j0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (272 == i10) {
            this.f74161h0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74259j0 |= 4;
            }
            notifyPropertyChanged(C13449BR.lineSpacing);
            m11684b0();
            return true;
        }
        if (170 == i10) {
            this.f74159f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74259j0 |= 8;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74157d0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74259j0 |= 16;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (174 != i10) {
            return false;
        }
        this.f74160g0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f74259j0 |= 32;
        }
        notifyPropertyChanged(C13449BR.hideSeparator);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f74259j0;
            this.f74259j0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74156c0;
        float dimension = this.f74161h0;
        boolean z11 = this.f74159f0;
        boolean z12 = this.f74160g0;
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
        int iM28611b = (j10 & 8192) != j11 ? C21972G0.m28611b(collectionItemView) : 0;
        long j16 = j10 & 260;
        if (j16 == j11) {
            dimension = 0.0f;
        } else if (z10) {
            dimension = this.f74155b0.getResources().getDimension(R.dimen.smaller_margin_10);
        }
        long j17 = j10 & 289;
        if (j17 != j11) {
            i13 = z12 ? 8 : iM28611b;
        } else {
            i13 = 0;
        }
        if (j17 != j11) {
            this.f74151X.setVisibility(i13);
        }
        if ((j10 & 321) != j11) {
            C2177e.m3548a(this.f74152Y, str);
            C2177e.m3548a(this.f74153Z, str);
        }
        if ((j10 & 257) != j11) {
            this.f74152Y.setVisibility(i10);
            this.f74153Z.setVisibility(i11);
            this.f31023k.mo11711p().mo17204c(this.f74155b0, collectionItemView);
        }
        if ((j10 & 264) != j11) {
            this.f74152Y.setEllipsizeEnabled(z14);
            this.f74153Z.setEllipsizeEnabled(z14);
        }
        if ((256 & j10) != j11) {
            this.f74154a0.setOnClickListener(this.f74258i0);
        }
        if ((j10 & 385) != j11) {
            C2177e.m3548a(this.f74154a0, str2);
            this.f74154a0.setVisibility(i12);
        }
        if (j16 != j11) {
            CustomTextView customTextView = this.f74155b0;
            customTextView.setLineSpacing(dimension, customTextView.getLineSpacingMultiplier());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74259j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74259j0 = 256L;
        }
        m11684b0();
    }
}
