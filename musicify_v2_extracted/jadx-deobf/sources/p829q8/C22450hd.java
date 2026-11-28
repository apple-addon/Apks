package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.hd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22450hd extends AbstractC22414fd implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: A0 */
    public static final ViewDataBinding.C8869f f74263A0;

    /* JADX INFO: renamed from: v0 */
    public final AbstractC22726xd f74264v0;

    /* JADX INFO: renamed from: w0 */
    public final AbstractC22641sd f74265w0;

    /* JADX INFO: renamed from: x0 */
    public final ViewOnClickListenerC6669b f74266x0;

    /* JADX INFO: renamed from: y0 */
    public final ViewOnLongClickListenerC6670c f74267y0;

    /* JADX INFO: renamed from: z0 */
    public long f74268z0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(8);
        f74263A0 = c8869f;
        c8869f.m11700a(1, new String[]{"small_list_d_item_end"}, new int[]{7}, new int[]{R.layout.small_list_d_item_end});
        c8869f.m11700a(4, new String[]{"small_list_d_start", "small_list_d_mid"}, new int[]{5, 6}, new int[]{R.layout.small_list_d_start, R.layout.small_list_d_mid});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22450hd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, f74263A0, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[4], null, (View) objArrM11671C[2], (AbstractC22556nd) objArrM11671C[7], null, null, null, (ImageView) objArrM11671C[3], null, null, (FrameLayout) objArrM11671C[0], null);
        this.f74268z0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74058X.setTag(null);
        this.f74060Z.setTag(null);
        AbstractC22556nd abstractC22556nd = this.f74061a0;
        if (abstractC22556nd != null) {
            abstractC22556nd.f31024l = this;
        }
        this.f74065e0.setTag(null);
        ((RelativeLayout) objArrM11671C[1]).setTag(null);
        AbstractC22726xd abstractC22726xd = (AbstractC22726xd) objArrM11671C[5];
        this.f74264v0 = abstractC22726xd;
        if (abstractC22726xd != null) {
            abstractC22726xd.f31024l = this;
        }
        AbstractC22641sd abstractC22641sd = (AbstractC22641sd) objArrM11671C[6];
        this.f74265w0 = abstractC22641sd;
        if (abstractC22641sd != null) {
            abstractC22641sd.f31024l = this;
        }
        this.f74068h0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74266x0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74267y0 = new ViewOnLongClickListenerC6670c(this, 2);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74268z0 |= 1;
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
            this.f74268z0 |= 2;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74071k0;
        int i11 = this.f74072l0;
        CollectionItemView collectionItemView = this.f74070j0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74071k0;
        int i10 = this.f74072l0;
        CollectionItemView collectionItemView = this.f74070j0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (45 == i10) {
            mo28903q0((InterfaceC22696w0) obj);
            return true;
        }
        if (92 == i10) {
            mo28904r0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            mo28907u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (37 == i10) {
            mo28902p0(((Integer) obj).intValue());
            return true;
        }
        if (219 == i10) {
            mo28908v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (254 == i10) {
            mo28910x0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28901o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            mo28909w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (196 == i10) {
            mo28906t0(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            mo28905s0((InterfaceC11571R0) obj);
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f74080t0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f74268z0 |= 4096;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0092 A[PHI: r2
      0x0092: PHI (r2v3 long) = (r2v2 long), (r2v46 long) binds: [B:29:0x0079, B:38:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c5 A[PHI: r2
      0x00c5: PHI (r2v5 long) = (r2v4 long), (r2v44 long) binds: [B:47:0x00ac, B:54:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean zM15430a;
        boolean z10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f74268z0;
            this.f74268z0 = 0L;
        }
        InterfaceC22696w0 interfaceC22696w0 = this.f74076p0;
        CollectionItemView collectionItemView = this.f74070j0;
        boolean z11 = this.f74081u0;
        int iM11677p = this.f74078r0;
        boolean z12 = this.f74074n0;
        boolean z13 = this.f74079s0;
        boolean z14 = this.f74075o0;
        int i12 = this.f74072l0;
        boolean z15 = this.f74073m0;
        float f10 = this.f74077q0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74071k0;
        int i13 = this.f74080t0;
        long j11 = j10 & 8193;
        int i14 = 0;
        if (j11 != 0) {
            zM15430a = C10746b.c.m15430a(Integer.valueOf(collectionItemView != null ? collectionItemView.getContentType() : 0));
            if (j11 != 0) {
                j10 = zM15430a ? j10 | 524288 : j10 | 262144;
            }
        } else {
            zM15430a = false;
        }
        long j12 = j10 & 8208;
        if (j12 != 0) {
            z10 = iM11677p == 0;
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
            iM11677p = 0;
        } else if (z10) {
            iM11677p = ViewDataBinding.m11677p(this.f74068h0, android.R.color.transparent);
        }
        long j14 = j10 & 524288;
        if (j14 != 0) {
            boolean zM15414p = C10746b.m15414p(collectionItemView);
            if (j14 != 0) {
                j10 |= zM15414p ? 2097152L : 1048576L;
            }
            if (zM15414p) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j15 = j10 & 8193;
        if (j15 != 0) {
            i14 = zM15430a ? i11 : 8;
        }
        int i15 = i14;
        if ((j10 & 12544) != 0) {
            this.f74060Z.setVisibility(i10);
        }
        if ((j10 & 8320) != 0) {
            this.f74061a0.mo28999o0(z14);
            this.f74264v0.mo29083o0(z14);
        }
        if ((j10 & 8256) != 0) {
            this.f74061a0.mo29006v0(z13);
        }
        if ((j10 & 8196) != 0) {
            this.f74061a0.mo29000p0(interfaceC22696w0);
            this.f74264v0.mo29084p0(interfaceC22696w0);
        }
        if (j15 != 0) {
            this.f74061a0.mo29001q0(collectionItemView);
            this.f74065e0.setVisibility(i15);
            this.f74264v0.mo29085q0(collectionItemView);
            this.f74265w0.mo29042o0(collectionItemView);
        }
        if ((j10 & 10240) != 0) {
            this.f74061a0.mo29002r0(interfaceC11571R0);
            this.f74264v0.mo29086r0(interfaceC11571R0);
        }
        if ((j10 & 8224) != 0) {
            this.f74061a0.mo29004t0(z12);
            this.f74264v0.mo29088t0(z12);
        }
        if ((j10 & 8704) != 0) {
            this.f74061a0.mo29005u0(z15);
            this.f74264v0.mo29089u0(z15);
        }
        if ((j10 & 8200) != 0) {
            this.f74061a0.mo29003s0(z11);
            this.f74264v0.mo29087s0(z11);
        }
        if ((j10 & 8448) != 0) {
            this.f74061a0.setPosition(i12);
            this.f74264v0.setPosition(i12);
        }
        if ((j10 & 9216) != 0) {
            this.f74264v0.getClass();
            C21972G0.m28635z(this.f74068h0, f10);
            C21972G0.m28634y(this.f74068h0, f10);
        }
        if ((j10 & 8192) != 0) {
            C2178f.m3553e(this.f74068h0, C21972G0.m28612c(this.f74068h0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f31017d.getContext()));
            this.f74068h0.setOnClickListener(this.f74266x0);
            this.f74068h0.setOnLongClickListener(this.f74267y0);
            this.f74076p0.mo11711p().mo17205u(this.f74068h0, 0.0f, 0.0f, null, 0);
        }
        if ((j10 & 8208) != 0) {
            this.f74068h0.setBackground(new ColorDrawable(iM11677p));
        }
        this.f74264v0.m11692m();
        this.f74265w0.m11692m();
        this.f74061a0.m11692m();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: o0 */
    public final void mo28901o0(boolean z10) {
        this.f74075o0 = z10;
        synchronized (this) {
            this.f74268z0 |= 128;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: p0 */
    public final void mo28902p0(int i10) {
        this.f74078r0 = i10;
        synchronized (this) {
            this.f74268z0 |= 16;
        }
        notifyPropertyChanged(37);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: q0 */
    public final void mo28903q0(InterfaceC22696w0 interfaceC22696w0) {
        this.f74076p0 = interfaceC22696w0;
        synchronized (this) {
            this.f74268z0 |= 4;
        }
        notifyPropertyChanged(45);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: r0 */
    public final void mo28904r0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f74070j0 = collectionItemView;
        synchronized (this) {
            this.f74268z0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: s0 */
    public final void mo28905s0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74071k0 = interfaceC11571R0;
        synchronized (this) {
            this.f74268z0 |= 2048;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    public final void setPosition(int i10) {
        this.f74072l0 = i10;
        synchronized (this) {
            this.f74268z0 |= 256;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: t0 */
    public final void mo28906t0(float f10) {
        this.f74077q0 = f10;
        synchronized (this) {
            this.f74268z0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.includedLayoutMargins);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: u0 */
    public final void mo28907u0(boolean z10) {
        this.f74081u0 = z10;
        synchronized (this) {
            this.f74268z0 |= 8;
        }
        notifyPropertyChanged(C13449BR.isAvailable);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74268z0 != 0) {
                    return true;
                }
                return this.f74264v0.mo11696v() || this.f74265w0.mo11696v() || this.f74061a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: v0 */
    public final void mo28908v0(boolean z10) {
        this.f74074n0 = z10;
        synchronized (this) {
            this.f74268z0 |= 32;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: w0 */
    public final void mo28909w0(boolean z10) {
        this.f74073m0 = z10;
        synchronized (this) {
            this.f74268z0 |= 512;
        }
        notifyPropertyChanged(C13449BR.isItemSelected);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74268z0 = 8192L;
        }
        this.f74264v0.mo11697x();
        this.f74265w0.mo11697x();
        this.f74061a0.mo11697x();
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: x0 */
    public final void mo28910x0(boolean z10) {
        this.f74079s0 = z10;
        synchronized (this) {
            this.f74268z0 |= 64;
        }
        notifyPropertyChanged(C13449BR.isShowOffYourPlaylistMode);
        m11684b0();
    }
}
