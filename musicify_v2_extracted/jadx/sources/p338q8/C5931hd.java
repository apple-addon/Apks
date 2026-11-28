package p338q8;

import U8.b;
import U8.c;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.hd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5931hd extends AbstractC5897fd implements b.a, c.a {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final ViewDataBinding.f f72555A0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final AbstractC6201xd f72556v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final AbstractC6116sd f72557w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final b f72558x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final c f72559y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f72560z0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(8);
        f72555A0 = fVar;
        fVar.a(1, new String[]{"small_list_d_item_end"}, new int[]{7}, new int[]{R.layout.small_list_d_item_end});
        fVar.a(4, new String[]{"small_list_d_start", "small_list_d_mid"}, new int[]{5, 6}, new int[]{R.layout.small_list_d_start, R.layout.small_list_d_mid});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5931hd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, f72555A0, null);
        super(fVar, view, (LinearLayout) objArrC[4], null, (View) objArrC[2], (AbstractC6032nd) objArrC[7], null, null, null, (ImageView) objArrC[3], null, null, (FrameLayout) objArrC[0], null);
        this.f72560z0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72350X.setTag(null);
        this.f72352Z.setTag(null);
        AbstractC6032nd abstractC6032nd = this.f72353a0;
        if (abstractC6032nd != null) {
            abstractC6032nd.l = this;
        }
        this.f72357e0.setTag(null);
        ((RelativeLayout) objArrC[1]).setTag(null);
        AbstractC6201xd abstractC6201xd = (AbstractC6201xd) objArrC[5];
        this.f72556v0 = abstractC6201xd;
        if (abstractC6201xd != null) {
            abstractC6201xd.l = this;
        }
        AbstractC6116sd abstractC6116sd = (AbstractC6116sd) objArrC[6];
        this.f72557w0 = abstractC6116sd;
        if (abstractC6116sd != null) {
            abstractC6116sd.l = this;
        }
        this.f72360h0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72558x0 = new b(this, 1);
        this.f72559y0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72560z0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72560z0 |= 2;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72363k0;
        int i11 = this.f72364l0;
        CollectionItemView collectionItemView = this.f72362j0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72363k0;
        int i10 = this.f72364l0;
        CollectionItemView collectionItemView = this.f72362j0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (45 == i10) {
            q0((InterfaceC6171w0) obj);
            return true;
        }
        if (92 == i10) {
            r0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (37 == i10) {
            p0(((Integer) obj).intValue());
            return true;
        }
        if (219 == i10) {
            v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (254 == i10) {
            x0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (196 == i10) {
            t0(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            s0((R0) obj);
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f72372t0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f72560z0 |= 4096;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0092 A[PHI: r2
      0x0092: PHI (r2v3 long) = (r2v2 long), (r2v46 long) binds: [B:29:0x0079, B:38:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c5 A[PHI: r2
      0x00c5: PHI (r2v5 long) = (r2v4 long), (r2v44 long) binds: [B:47:0x00ac, B:54:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean zA;
        boolean z10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f72560z0;
            this.f72560z0 = 0L;
        }
        InterfaceC6171w0 interfaceC6171w0 = this.f72368p0;
        CollectionItemView collectionItemView = this.f72362j0;
        boolean z11 = this.f72373u0;
        int iP = this.f72370r0;
        boolean z12 = this.f72366n0;
        boolean z13 = this.f72371s0;
        boolean z14 = this.f72367o0;
        int i12 = this.f72364l0;
        boolean z15 = this.f72365m0;
        float f10 = this.f72369q0;
        R0 r10 = this.f72363k0;
        int i13 = this.f72372t0;
        long j11 = j10 & 8193;
        int i14 = 0;
        if (j11 != 0) {
            zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(collectionItemView != null ? collectionItemView.getContentType() : 0));
            if (j11 != 0) {
                j10 = zA ? j10 | 524288 : j10 | 262144;
            }
        } else {
            zA = false;
        }
        long j12 = j10 & 8208;
        if (j12 != 0) {
            z10 = iP == 0;
            if (j12 != 0) {
                j10 |= z10 ? 32768L : 16384L;
            }
        } else {
            z10 = false;
        }
        long j13 = j10 & 12544;
        if (j13 == 0) {
            i10 = 0;
        } else {
            boolean z16 = i12 == i13;
            if (j13 != 0) {
                j10 |= z16 ? 131072L : 65536L;
            }
            if (z16) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        if ((j10 & 8208) == 0) {
            iP = 0;
        } else if (z10) {
            iP = ViewDataBinding.p(this.f72360h0, android.R.color.transparent);
        }
        long j14 = j10 & 524288;
        if (j14 != 0) {
            boolean zP = com.apple.android.music.collection.mediaapi.controller.b.p(collectionItemView);
            if (j14 != 0) {
                j10 |= zP ? 2097152L : 1048576L;
            }
            if (zP) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j15 = j10 & 8193;
        if (j15 != 0) {
            i14 = zA ? i11 : 8;
        }
        int i15 = i14;
        if ((j10 & 12544) != 0) {
            this.f72352Z.setVisibility(i10);
        }
        if ((j10 & 8320) != 0) {
            this.f72353a0.o0(z14);
            this.f72556v0.o0(z14);
        }
        if ((j10 & 8256) != 0) {
            this.f72353a0.v0(z13);
        }
        if ((j10 & 8196) != 0) {
            this.f72353a0.p0(interfaceC6171w0);
            this.f72556v0.p0(interfaceC6171w0);
        }
        if (j15 != 0) {
            this.f72353a0.q0(collectionItemView);
            this.f72357e0.setVisibility(i15);
            this.f72556v0.q0(collectionItemView);
            this.f72557w0.o0(collectionItemView);
        }
        if ((j10 & 10240) != 0) {
            this.f72353a0.r0(r10);
            this.f72556v0.r0(r10);
        }
        if ((j10 & 8224) != 0) {
            this.f72353a0.t0(z12);
            this.f72556v0.t0(z12);
        }
        if ((j10 & 8704) != 0) {
            this.f72353a0.u0(z15);
            this.f72556v0.u0(z15);
        }
        if ((j10 & 8200) != 0) {
            this.f72353a0.s0(z11);
            this.f72556v0.s0(z11);
        }
        if ((j10 & 8448) != 0) {
            this.f72353a0.setPosition(i12);
            this.f72556v0.setPosition(i12);
        }
        if ((j10 & 9216) != 0) {
            this.f72556v0.getClass();
            G0.z(this.f72360h0, f10);
            G0.y(this.f72360h0, f10);
        }
        if ((j10 & 8192) != 0) {
            I2.f.e(this.f72360h0, G0.c(this.f72360h0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f30564d.getContext()));
            this.f72360h0.setOnClickListener(this.f72558x0);
            this.f72360h0.setOnLongClickListener(this.f72559y0);
            this.f72368p0.p().u(this.f72360h0, 0.0f, 0.0f, null, 0);
        }
        if ((j10 & 8208) != 0) {
            this.f72360h0.setBackground(new ColorDrawable(iP));
        }
        this.f72556v0.m();
        this.f72557w0.m();
        this.f72353a0.m();
    }

    @Override // p338q8.AbstractC5897fd
    public final void o0(boolean z10) {
        this.f72367o0 = z10;
        synchronized (this) {
            this.f72560z0 |= 128;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void p0(int i10) {
        this.f72370r0 = i10;
        synchronized (this) {
            this.f72560z0 |= 16;
        }
        notifyPropertyChanged(37);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void q0(InterfaceC6171w0 interfaceC6171w0) {
        this.f72368p0 = interfaceC6171w0;
        synchronized (this) {
            this.f72560z0 |= 4;
        }
        notifyPropertyChanged(45);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void r0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f72362j0 = collectionItemView;
        synchronized (this) {
            this.f72560z0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void s0(R0 r10) {
        this.f72363k0 = r10;
        synchronized (this) {
            this.f72560z0 |= 2048;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void setPosition(int i10) {
        this.f72364l0 = i10;
        synchronized (this) {
            this.f72560z0 |= 256;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void t0(float f10) {
        this.f72369q0 = f10;
        synchronized (this) {
            this.f72560z0 |= 1024;
        }
        notifyPropertyChanged(BR.includedLayoutMargins);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void u0(boolean z10) {
        this.f72373u0 = z10;
        synchronized (this) {
            this.f72560z0 |= 8;
        }
        notifyPropertyChanged(BR.isAvailable);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72560z0 != 0) {
                    return true;
                }
                return this.f72556v0.v() || this.f72557w0.v() || this.f72353a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC5897fd
    public final void v0(boolean z10) {
        this.f72366n0 = z10;
        synchronized (this) {
            this.f72560z0 |= 32;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void w0(boolean z10) {
        this.f72365m0 = z10;
        synchronized (this) {
            this.f72560z0 |= 512;
        }
        notifyPropertyChanged(BR.isItemSelected);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72560z0 = 8192L;
        }
        this.f72556v0.x();
        this.f72557w0.x();
        this.f72353a0.x();
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void x0(boolean z10) {
        this.f72371s0 = z10;
        synchronized (this) {
            this.f72560z0 |= 64;
        }
        notifyPropertyChanged(BR.isShowOffYourPlaylistMode);
        b0();
    }
}
