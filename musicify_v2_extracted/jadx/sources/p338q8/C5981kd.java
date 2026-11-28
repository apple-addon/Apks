package p338q8;

import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.kd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5981kd extends AbstractC5948id implements c.a, b.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final ViewDataBinding.f f72809o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f72810p0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final AbstractC6235zd f72811j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final AbstractC6167vd f72812k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final c f72813l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f72814m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f72815n0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f72809o0 = fVar;
        fVar.a(1, new String[]{"small_list_d_item_end"}, new int[]{5}, new int[]{R.layout.small_list_d_item_end});
        fVar.a(2, new String[]{"small_list_d_start_collection", "small_list_d_mid_collection"}, new int[]{3, 4}, new int[]{R.layout.small_list_d_start_collection, R.layout.small_list_d_mid_collection});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72810p0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5981kd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f72809o0, f72810p0);
        super(fVar, view, (LinearLayout) objArrC[2], (View) objArrC[6], (AbstractC6032nd) objArrC[5], (FrameLayout) objArrC[0]);
        this.f72815n0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72640X.setTag(null);
        AbstractC6032nd abstractC6032nd = this.f72642Z;
        if (abstractC6032nd != null) {
            abstractC6032nd.l = this;
        }
        ((RelativeLayout) objArrC[1]).setTag(null);
        AbstractC6235zd abstractC6235zd = (AbstractC6235zd) objArrC[3];
        this.f72811j0 = abstractC6235zd;
        if (abstractC6235zd != null) {
            abstractC6235zd.l = this;
        }
        AbstractC6167vd abstractC6167vd = (AbstractC6167vd) objArrC[4];
        this.f72812k0 = abstractC6167vd;
        if (abstractC6167vd != null) {
            abstractC6167vd.l = this;
        }
        this.f72643a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72813l0 = new c(this, 2);
        this.f72814m0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72815n0 |= 1;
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
            this.f72815n0 |= 2;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72645c0;
        int i11 = this.f72646d0;
        CollectionItemView collectionItemView = this.f72644b0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72645c0;
        int i10 = this.f72646d0;
        CollectionItemView collectionItemView = this.f72644b0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72648f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72815n0 |= 4;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (196 == i10) {
            this.f72651i0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72815n0 |= 8;
            }
            notifyPropertyChanged(BR.includedLayoutMargins);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f72649g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72815n0 |= 16;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72646d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72815n0 |= 32;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72645c0 = (R0) obj;
            synchronized (this) {
                this.f72815n0 |= 64;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f72650h0 = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f72815n0 |= 128;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f72647e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72815n0 |= 256;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(1, collectionItemView);
        this.f72644b0 = collectionItemView;
        synchronized (this) {
            this.f72815n0 |= 2;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72815n0;
            this.f72815n0 = 0L;
        }
        boolean z10 = this.f72648f0;
        float f10 = this.f72651i0;
        boolean z11 = this.f72649g0;
        int i10 = this.f72646d0;
        R0 r10 = this.f72645c0;
        InterfaceC6171w0 interfaceC6171w0 = this.f72650h0;
        boolean z12 = this.f72647e0;
        CollectionItemView collectionItemView = this.f72644b0;
        long j11 = 516 & j10;
        long j12 = 520 & j10;
        long j13 = j10 & 544;
        long j14 = j10 & 576;
        long j15 = j10 & 640;
        long j16 = j10 & 768;
        long j17 = j10 & 514;
        if ((528 & j10) != 0) {
            this.f72642Z.o0(z11);
            this.f72811j0.o0(z11);
        }
        if (j15 != 0) {
            this.f72642Z.p0(interfaceC6171w0);
            this.f72811j0.p0(interfaceC6171w0);
        }
        if (j17 != 0) {
            this.f72642Z.q0(collectionItemView);
            this.f72811j0.q0(collectionItemView);
            this.f72812k0.o0(collectionItemView);
        }
        if (j14 != 0) {
            this.f72642Z.r0(r10);
            this.f72811j0.r0(r10);
        }
        if (j11 != 0) {
            this.f72642Z.t0(z10);
            this.f72811j0.s0(z10);
        }
        if (j16 != 0) {
            this.f72642Z.u0(z12);
            this.f72811j0.t0(z12);
        }
        if (j13 != 0) {
            this.f72642Z.setPosition(i10);
            this.f72811j0.setPosition(i10);
        }
        if (j12 != 0) {
            this.f72811j0.getClass();
            G0.z(this.f72643a0, f10);
            G0.y(this.f72643a0, f10);
        }
        if ((j10 & 512) != 0) {
            this.f72643a0.setOnClickListener(this.f72814m0);
            this.f72643a0.setOnLongClickListener(this.f72813l0);
            this.f72650h0.p().u(this.f72643a0, 0.0f, 0.0f, null, 0);
        }
        this.f72811j0.m();
        this.f72812k0.m();
        this.f72642Z.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72815n0 != 0) {
                    return true;
                }
                return this.f72811j0.v() || this.f72812k0.v() || this.f72642Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72815n0 = 512L;
        }
        this.f72811j0.x();
        this.f72812k0.x();
        this.f72642Z.x();
        b0();
    }
}
