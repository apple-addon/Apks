package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.kd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22504kd extends AbstractC22468id implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: o0 */
    public static final ViewDataBinding.C8869f f74517o0;

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f74518p0;

    /* JADX INFO: renamed from: j0 */
    public final AbstractC22760zd f74519j0;

    /* JADX INFO: renamed from: k0 */
    public final AbstractC22692vd f74520k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnLongClickListenerC6670c f74521l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnClickListenerC6669b f74522m0;

    /* JADX INFO: renamed from: n0 */
    public long f74523n0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f74517o0 = c8869f;
        c8869f.m11700a(1, new String[]{"small_list_d_item_end"}, new int[]{5}, new int[]{R.layout.small_list_d_item_end});
        c8869f.m11700a(2, new String[]{"small_list_d_start_collection", "small_list_d_mid_collection"}, new int[]{3, 4}, new int[]{R.layout.small_list_d_start_collection, R.layout.small_list_d_mid_collection});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74518p0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22504kd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f74517o0, f74518p0);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[2], (View) objArrM11671C[6], (AbstractC22556nd) objArrM11671C[5], (FrameLayout) objArrM11671C[0]);
        this.f74523n0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74348X.setTag(null);
        AbstractC22556nd abstractC22556nd = this.f74350Z;
        if (abstractC22556nd != null) {
            abstractC22556nd.f31024l = this;
        }
        ((RelativeLayout) objArrM11671C[1]).setTag(null);
        AbstractC22760zd abstractC22760zd = (AbstractC22760zd) objArrM11671C[3];
        this.f74519j0 = abstractC22760zd;
        if (abstractC22760zd != null) {
            abstractC22760zd.f31024l = this;
        }
        AbstractC22692vd abstractC22692vd = (AbstractC22692vd) objArrM11671C[4];
        this.f74520k0 = abstractC22692vd;
        if (abstractC22692vd != null) {
            abstractC22692vd.f31024l = this;
        }
        this.f74351a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74521l0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f74522m0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f74523n0 |= 1;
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
            this.f74523n0 |= 2;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74353c0;
        int i11 = this.f74354d0;
        CollectionItemView collectionItemView = this.f74352b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74353c0;
        int i10 = this.f74354d0;
        CollectionItemView collectionItemView = this.f74352b0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f74356f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74523n0 |= 4;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (196 == i10) {
            this.f74359i0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74523n0 |= 8;
            }
            notifyPropertyChanged(C13449BR.includedLayoutMargins);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f74357g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74523n0 |= 16;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74354d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74523n0 |= 32;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74353c0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74523n0 |= 64;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f74358h0 = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f74523n0 |= 128;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f74355e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74523n0 |= 256;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(1, collectionItemView);
        this.f74352b0 = collectionItemView;
        synchronized (this) {
            this.f74523n0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74523n0;
            this.f74523n0 = 0L;
        }
        boolean z10 = this.f74356f0;
        float f10 = this.f74359i0;
        boolean z11 = this.f74357g0;
        int i10 = this.f74354d0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74353c0;
        InterfaceC22696w0 interfaceC22696w0 = this.f74358h0;
        boolean z12 = this.f74355e0;
        CollectionItemView collectionItemView = this.f74352b0;
        long j11 = 516 & j10;
        long j12 = 520 & j10;
        long j13 = j10 & 544;
        long j14 = j10 & 576;
        long j15 = j10 & 640;
        long j16 = j10 & 768;
        long j17 = j10 & 514;
        if ((528 & j10) != 0) {
            this.f74350Z.mo28999o0(z11);
            this.f74519j0.mo28566o0(z11);
        }
        if (j15 != 0) {
            this.f74350Z.mo29000p0(interfaceC22696w0);
            this.f74519j0.mo28567p0(interfaceC22696w0);
        }
        if (j17 != 0) {
            this.f74350Z.mo29001q0(collectionItemView);
            this.f74519j0.mo28568q0(collectionItemView);
            this.f74520k0.mo29067o0(collectionItemView);
        }
        if (j14 != 0) {
            this.f74350Z.mo29002r0(interfaceC11571R0);
            this.f74519j0.mo28569r0(interfaceC11571R0);
        }
        if (j11 != 0) {
            this.f74350Z.mo29004t0(z10);
            this.f74519j0.mo28570s0(z10);
        }
        if (j16 != 0) {
            this.f74350Z.mo29005u0(z12);
            this.f74519j0.mo28571t0(z12);
        }
        if (j13 != 0) {
            this.f74350Z.setPosition(i10);
            this.f74519j0.setPosition(i10);
        }
        if (j12 != 0) {
            this.f74519j0.getClass();
            C21972G0.m28635z(this.f74351a0, f10);
            C21972G0.m28634y(this.f74351a0, f10);
        }
        if ((j10 & 512) != 0) {
            this.f74351a0.setOnClickListener(this.f74522m0);
            this.f74351a0.setOnLongClickListener(this.f74521l0);
            this.f74358h0.mo11711p().mo17205u(this.f74351a0, 0.0f, 0.0f, null, 0);
        }
        this.f74519j0.m11692m();
        this.f74520k0.m11692m();
        this.f74350Z.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74523n0 != 0) {
                    return true;
                }
                return this.f74519j0.mo11696v() || this.f74520k0.mo11696v() || this.f74350Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74523n0 = 512L;
        }
        this.f74519j0.mo11697x();
        this.f74520k0.mo11697x();
        this.f74350Z.mo11697x();
        m11684b0();
    }
}
