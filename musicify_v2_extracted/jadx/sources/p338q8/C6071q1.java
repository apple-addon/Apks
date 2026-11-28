package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6071q1 extends AbstractC6054p1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ViewDataBinding.f f73237e0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final View f73238b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AbstractC6121t1 f73239c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73240d0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f73237e0 = fVar;
        fVar.a(2, new String[]{"button_group_play_shuffle_buttons"}, new int[]{3}, new int[]{R.layout.button_group_play_shuffle_buttons});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6071q1(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f73237e0, null);
        this.f73240d0 = -1L;
        k(InterfaceC6171w0.class);
        ((LinearLayout) objArrC[0]).setTag(null);
        View view2 = (View) objArrC[1];
        this.f73238b0 = view2;
        view2.setTag(null);
        ((FrameLayout) objArrC[2]).setTag(null);
        AbstractC6121t1 abstractC6121t1 = (AbstractC6121t1) objArrC[3];
        this.f73239c0 = abstractC6121t1;
        if (abstractC6121t1 != null) {
            abstractC6121t1.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            o0((R0) obj);
            return true;
        }
        if (211 == i10) {
            this.f73172Z = (Boolean) obj;
            synchronized (this) {
                this.f73240d0 |= 2;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (263 != i10) {
            return false;
        }
        this.f73173a0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f73240d0 |= 8;
        }
        notifyPropertyChanged(BR.isUberHeader);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73240d0;
            this.f73240d0 = 0L;
        }
        R0 r10 = this.f73170X;
        Boolean bool = this.f73172Z;
        int i10 = this.f73171Y;
        boolean z10 = this.f73173a0;
        long j11 = j10 & 20;
        int i11 = 0;
        if (j11 != 0) {
            boolean z11 = i10 == 0;
            if (j11 != 0) {
                j10 |= z11 ? 64L : 32L;
            }
            if (z11) {
                i11 = 8;
            }
        }
        long j12 = 24 & j10;
        if ((16 & j10) != 0) {
            this.f30570k.p().x(this.f73238b0);
        }
        if ((20 & j10) != 0) {
            this.f73238b0.setVisibility(i11);
            this.f73239c0.getClass();
        }
        if ((17 & j10) != 0) {
            this.f73239c0.o0(r10);
        }
        if ((j10 & 18) != 0) {
            this.f73239c0.p0(bool);
        }
        if (j12 != 0) {
            this.f73239c0.q0(z10);
        }
        this.f73239c0.m();
    }

    @Override // p338q8.AbstractC6054p1
    public final void o0(R0 r10) {
        this.f73170X = r10;
        synchronized (this) {
            this.f73240d0 |= 1;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6054p1
    public final void setPosition(int i10) {
        this.f73171Y = i10;
        synchronized (this) {
            this.f73240d0 |= 4;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73240d0 != 0) {
                    return true;
                }
                return this.f73239c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73240d0 = 16L;
        }
        this.f73239c0.x();
        b0();
    }
}
