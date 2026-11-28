package p338q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.uf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6152uf extends AbstractC6135tf {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final ViewDataBinding.f f73664h0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final FrameLayout f73665e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final R9 f73666f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73667g0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f73664h0 = fVar;
        fVar.a(0, new String[]{"medium_list_item"}, new int[]{1}, new int[]{R.layout.medium_list_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6152uf(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f73664h0, null);
        this.f73667g0 = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f73665e0 = frameLayout;
        frameLayout.setTag(null);
        R9 r10 = (R9) objArrC[1];
        this.f73666f0 = r10;
        if (r10 != null) {
            r10.l = this;
        }
        view.setTag(R.id.dataBinding, this);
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
            this.f73667g0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73588a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73667g0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f73589b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73667g0 |= 4;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f73587Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73667g0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (37 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f73586Y = (R0) obj;
            synchronized (this) {
                this.f73667g0 |= 32;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f73590c0 = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f73667g0 |= 64;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f73591d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73667g0 |= 128;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 != i10) {
            if (280 != i10) {
                return false;
            }
            ((Integer) obj).getClass();
            return true;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f73585X = collectionItemView;
        synchronized (this) {
            this.f73667g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73667g0;
            this.f73667g0 = 0L;
        }
        boolean z10 = this.f73588a0;
        boolean z11 = this.f73589b0;
        int i10 = this.f73587Z;
        R0 r10 = this.f73586Y;
        InterfaceC6171w0 interfaceC6171w0 = this.f73590c0;
        boolean z12 = this.f73591d0;
        CollectionItemView collectionItemView = this.f73585X;
        long j11 = 514 & j10;
        long j12 = 516 & j10;
        long j13 = 520 & j10;
        long j14 = 544 & j10;
        long j15 = j10 & 576;
        long j16 = j10 & 640;
        long j17 = j10 & 513;
        if ((j10 & 512) != 0) {
            FrameLayout frameLayout = this.f73665e0;
            frameLayout.setBackground(new ColorDrawable(ViewDataBinding.p(frameLayout, R.color.secondary_background_color)));
            this.f73666f0.u0(this.f30564d.getResources().getDimension(R.dimen.default_padding));
        }
        if (j12 != 0) {
            this.f73666f0.o0(z11);
        }
        if (j15 != 0) {
            this.f73666f0.p0(interfaceC6171w0);
        }
        if (j17 != 0) {
            this.f73666f0.q0(collectionItemView);
        }
        if (j14 != 0) {
            this.f73666f0.r0(r10);
        }
        if (j11 != 0) {
            this.f73666f0.s0(z10);
        }
        if (j16 != 0) {
            this.f73666f0.t0(z12);
        }
        if (j13 != 0) {
            this.f73666f0.setPosition(i10);
        }
        this.f73666f0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73667g0 != 0) {
                    return true;
                }
                return this.f73666f0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73667g0 = 512L;
        }
        this.f73666f0.x();
        b0();
    }
}
