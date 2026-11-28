package p338q8;

import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M6 extends L6 implements b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f70524h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f70525i0;

    /* JADX WARN: Illegal instructions before constructor call */
    public M6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (View) objArrC[1], (CustomTextView) objArrC[3], (CustomTextView) objArrC[4], (RelativeLayout) objArrC[0], (LinearLayout) objArrC[2]);
        this.f70525i0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70423X.setTag(null);
        this.f70424Y.setTag(null);
        this.f70425Z.setTag(null);
        this.f70426a0.setTag(null);
        this.f70427b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70524h0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70525i0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70525i0 |= 32;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f70525i0 |= 64;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70431f0;
        CollectionItemView collectionItemView = this.f70428c0;
        if (r10 != null) {
            r10.x(view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f70430e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70525i0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f70428c0 = collectionItemView;
            synchronized (this) {
                this.f70525i0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (250 == i10) {
            this.f70429d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70525i0 |= 4;
            }
            notifyPropertyChanged(BR.isSeeAllInvisible);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f70431f0 = (R0) obj;
            synchronized (this) {
                this.f70525i0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f70432g0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f70525i0 |= 16;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[PHI: r2
      0x0032: PHI (r2v1 long) = (r2v0 long), (r2v15 long) binds: [B:7:0x001c, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        int i11;
        boolean zJ;
        String string;
        boolean z10;
        long j12;
        int i12;
        int i13;
        synchronized (this) {
            j10 = this.f70525i0;
            this.f70525i0 = 0L;
        }
        int i14 = this.f70430e0;
        CollectionItemView collectionItemView = this.f70428c0;
        boolean z11 = this.f70429d0;
        int i15 = this.f70432g0;
        long j13 = j10 & 146;
        int i16 = 0;
        if (j13 == 0) {
            i10 = 0;
        } else {
            boolean z12 = i14 == i15;
            if (j13 != 0) {
                j10 |= z12 ? 512L : 256L;
            }
            if (z12) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j14 = j10 & 161;
        if (j14 != 0) {
            zJ = (j10 & 129) != 0 ? G0.j(collectionItemView) : false;
            String title = collectionItemView != null ? collectionItemView.getTitle() : null;
            j11 = 0;
            string = this.f70424Y.getResources().getString(R.string.ax_section_title_heading, title);
            boolean z13 = title == null;
            if (j14 != 0) {
                j10 |= z13 ? 8192L : 4096L;
            }
            i11 = z13 ? 8 : 0;
        } else {
            j11 = 0;
            i11 = 0;
            zJ = false;
            string = null;
        }
        long j15 = j10 & 197;
        if (j15 != j11 && j15 != j11) {
            j10 = z11 ? j10 | 32768 : j10 | 16384;
        }
        if ((j10 & 16384) == j11) {
            z10 = false;
        } else {
            if ((collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        long j16 = j10 & 197;
        if (j16 != j11) {
            boolean z14 = z11 ? true : z10;
            if (j16 != j11) {
                j10 |= z14 ? 2048L : 1024L;
            }
            i16 = z14 ? 8 : 0;
        }
        if ((j10 & 146) != j11) {
            this.f70423X.setVisibility(i10);
        }
        if ((j10 & 129) != j11) {
            InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f30570k;
            View view = this.f70423X;
            boolean z15 = zJ;
            long j17 = j10;
            i12 = R.dimen.endMargin;
            i13 = i16;
            j12 = j17;
            G0.m(interfaceC6171w0, view, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f30570k.p().G(this.f70424Y, collectionItemView, z15);
            I2.f.b(this.f70424Y, this.f70524h0, z15);
            this.f30570k.p().L(this.f70425Z, collectionItemView);
            W2 w2P = this.f30570k.p();
            RelativeLayout relativeLayout = this.f70426a0;
            w2P.u(relativeLayout, relativeLayout.getResources().getDimension(i12), 0.0f, collectionItemView, 0);
        } else {
            j12 = j10;
            i12 = R.dimen.endMargin;
            i13 = i16;
        }
        if ((j12 & 161) != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f70424Y.setContentDescription(string);
            }
            this.f70426a0.setVisibility(i11);
            this.f70427b0.setVisibility(i11);
        }
        if ((j12 & 197) != j11) {
            this.f70425Z.setVisibility(i13);
        }
        if ((j12 & 128) != j11) {
            W2 w2P2 = this.f30570k.p();
            LinearLayout linearLayout = this.f70427b0;
            w2P2.u(linearLayout, 0.0f, linearLayout.getResources().getDimension(i12), null, 0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70525i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70525i0 = 128L;
        }
        b0();
    }
}
