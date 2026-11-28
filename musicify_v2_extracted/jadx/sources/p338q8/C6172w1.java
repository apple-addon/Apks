package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;

/* JADX INFO: renamed from: q8.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6172w1 extends AbstractC6155v1 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f73727d0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f73728Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final FrameLayout f73729a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final AbstractC6121t1 f73730b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73731c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f73727d0 = fVar;
        fVar.a(2, new String[]{"button_group_play_shuffle_buttons"}, new int[]{3}, new int[]{R.layout.button_group_play_shuffle_buttons});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6172w1(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f73727d0, null);
        this.f73731c0 = -1L;
        k(InterfaceC6171w0.class);
        ((LinearLayout) objArrC[0]).setTag(null);
        View view2 = (View) objArrC[1];
        this.f73728Z = view2;
        view2.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[2];
        this.f73729a0 = frameLayout;
        frameLayout.setTag(null);
        AbstractC6121t1 abstractC6121t1 = (AbstractC6121t1) objArrC[3];
        this.f73730b0 = abstractC6121t1;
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
            this.f73672X = (R0) obj;
            synchronized (this) {
                this.f73731c0 |= 1;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 != i10) {
            return false;
        }
        this.f73673Y = ((Integer) obj).intValue();
        synchronized (this) {
            this.f73731c0 |= 2;
        }
        notifyPropertyChanged(336);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73731c0;
            this.f73731c0 = 0L;
        }
        R0 r10 = this.f73672X;
        int i10 = this.f73673Y;
        long j11 = j10 & 6;
        int i11 = 0;
        if (j11 != 0) {
            boolean z10 = i10 == 0;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (z10) {
                i11 = 8;
            }
        }
        if ((4 & j10) != 0) {
            this.f30570k.p().x(this.f73728Z);
            FrameLayout frameLayout = this.f73729a0;
            float dimension = frameLayout.getResources().getDimension(R.dimen.endMargin);
            G0.r(frameLayout, dimension, dimension);
        }
        if ((j10 & 6) != 0) {
            this.f73728Z.setVisibility(i11);
            this.f73730b0.getClass();
        }
        if ((j10 & 5) != 0) {
            this.f73730b0.o0(r10);
        }
        this.f73730b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73731c0 != 0) {
                    return true;
                }
                return this.f73730b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73731c0 = 4L;
        }
        this.f73730b0.x();
        b0();
    }
}
