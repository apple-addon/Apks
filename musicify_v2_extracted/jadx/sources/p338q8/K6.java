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
public final class K6 extends J6 implements b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f70338h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f70339i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70340j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public K6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (View) objArrC[1], (CustomTextView) objArrC[3], (CustomTextView) objArrC[4], (RelativeLayout) objArrC[0], (CustomTextView) objArrC[5], (LinearLayout) objArrC[2]);
        this.f70340j0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70254X.setTag(null);
        this.f70255Y.setTag(null);
        this.f70256Z.setTag(null);
        this.f70257a0.setTag(null);
        this.f70258b0.setTag(null);
        this.f70259c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70338h0 = new b(this, 2);
        this.f70339i0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70340j0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70340j0 |= 16;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f70340j0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f70263g0;
            CollectionItemView collectionItemView = this.f70260d0;
            if (r10 != null) {
                r10.x(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = this.f70263g0;
        CollectionItemView collectionItemView2 = this.f70260d0;
        if (r11 != null) {
            r11.x(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (250 != i10) {
            if (95 != i10) {
                return false;
            }
            p0((R0) obj);
            return true;
        }
        this.f70261e0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f70340j0 |= 4;
        }
        notifyPropertyChanged(BR.isSeeAllInvisible);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        String string;
        int i10;
        boolean zJ;
        boolean z10;
        synchronized (this) {
            j10 = this.f70340j0;
            this.f70340j0 = 0L;
        }
        int i11 = this.f70262f0;
        CollectionItemView collectionItemView = this.f70260d0;
        boolean z11 = this.f70261e0;
        int i12 = 0;
        if ((83 & j10) != 0) {
            long j13 = j10 & 81;
            if (j13 != 0) {
                String title = collectionItemView != null ? collectionItemView.getTitle() : null;
                j11 = 0;
                j12 = 65;
                string = this.f70255Y.getResources().getString(R.string.ax_section_title_heading, title);
                boolean z12 = title == null;
                if (j13 != 0) {
                    j10 |= z12 ? 1024L : 512L;
                }
                if (z12) {
                    i10 = 8;
                }
                if ((j10 & j12) != j11) {
                    zJ = G0.j(collectionItemView);
                } else {
                    zJ = false;
                }
            } else {
                j11 = 0;
                j12 = 65;
                string = null;
            }
            i10 = 0;
            if ((j10 & j12) != j11) {
                zJ = G0.j(collectionItemView);
            } else {
                zJ = false;
            }
        } else {
            j11 = 0;
            j12 = 65;
            string = null;
            i10 = 0;
            zJ = false;
        }
        long j14 = j10 & 101;
        if (j14 != j11 && j14 != j11) {
            j10 = z11 ? j10 | 4096 : j10 | 2048;
        }
        if ((j10 & 2048) == j11) {
            z10 = false;
        } else {
            if ((collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        long j15 = j10 & 101;
        if (j15 != j11) {
            boolean z13 = z11 ? true : z10;
            if (j15 != j11) {
                j10 |= z13 ? 256L : 128L;
            }
            if (z13) {
                i12 = 8;
            }
        }
        int i13 = i12;
        if ((67 & j10) != j11) {
            this.f30570k.p().a(i11, this.f70254X, collectionItemView);
        }
        if ((j10 & 81) != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f70255Y.setContentDescription(string);
            }
            this.f70257a0.setVisibility(i10);
            this.f70259c0.setVisibility(i10);
        }
        if ((j10 & j12) != j11) {
            this.f30570k.p().G(this.f70255Y, collectionItemView, zJ);
            I2.f.b(this.f70255Y, this.f70339i0, zJ);
            this.f30570k.p().L(this.f70256Z, collectionItemView);
            W2 w2P = this.f30570k.p();
            RelativeLayout relativeLayout = this.f70257a0;
            w2P.u(relativeLayout, relativeLayout.getResources().getDimension(R.dimen.endMargin), 0.0f, collectionItemView, 0);
            this.f30570k.p().l(this.f70258b0, collectionItemView);
        }
        if ((j10 & 101) != j11) {
            this.f70256Z.setVisibility(i13);
        }
        if ((j10 & 64) != j11) {
            this.f70258b0.setOnClickListener(this.f70338h0);
            this.f70258b0.setVisibility(8);
            W2 w2P2 = this.f30570k.p();
            LinearLayout linearLayout = this.f70259c0;
            w2P2.u(linearLayout, 0.0f, linearLayout.getResources().getDimension(R.dimen.endMargin), null, 0);
        }
    }

    @Override // p338q8.J6
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f70260d0 = collectionItemView;
        synchronized (this) {
            this.f70340j0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.J6
    public final void p0(R0 r10) {
        this.f70263g0 = r10;
        synchronized (this) {
            this.f70340j0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.J6
    public final void setPosition(int i10) {
        this.f70262f0 = i10;
        synchronized (this) {
            this.f70340j0 |= 2;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70340j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70340j0 = 64L;
        }
        b0();
    }
}
