package p338q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.ae, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5813ae extends AbstractC5935i0 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f71855c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Bd f71856a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71857b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f71855c0 = fVar;
        fVar.a(0, new String[]{"small_list_d_upnext_item"}, new int[]{1}, new int[]{R.layout.small_list_d_upnext_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5813ae(f fVar, View view) {
        super(fVar, view, 2);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f71855c0, null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f72574X = frameLayout;
        this.f71857b0 = -1L;
        ((FrameLayout) this.f72574X).setTag(null);
        Bd bd2 = (Bd) objArrC[1];
        this.f71856a0 = bd2;
        if (bd2 != null) {
            bd2.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71857b0 |= 1;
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
            this.f71857b0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (213 == i10) {
            H h3 = (H) obj;
            m0(0, h3);
            this.f72575Y = h3;
            synchronized (this) {
                this.f71857b0 |= 1;
            }
            notifyPropertyChanged(BR.isDarkBackground);
            b0();
            return true;
        }
        if (410 != i10) {
            return false;
        }
        H h10 = (H) obj;
        m0(1, h10);
        this.f72576Z = h10;
        synchronized (this) {
            this.f71857b0 |= 2;
        }
        notifyPropertyChanged(410);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iP;
        FrameLayout frameLayout;
        int i10;
        synchronized (this) {
            j10 = this.f71857b0;
            this.f71857b0 = 0L;
        }
        H h3 = (H) this.f72575Y;
        H h10 = (H) this.f72576Z;
        long j11 = j10 & 5;
        int iE0 = 0;
        if (j11 != 0) {
            boolean zF0 = ViewDataBinding.f0(h3 != null ? (Boolean) h3.getValue() : null);
            if (j11 != 0) {
                j10 |= zF0 ? 16L : 8L;
            }
            if (zF0) {
                frameLayout = (FrameLayout) this.f72574X;
                i10 = R.color.black_alpha_14;
            } else {
                frameLayout = (FrameLayout) this.f72574X;
                i10 = R.color.queue_bg;
            }
            iP = ViewDataBinding.p(frameLayout, i10);
        } else {
            iP = 0;
        }
        long j12 = 6 & j10;
        if (j12 != 0) {
            iE0 = ViewDataBinding.e0(h10 != null ? (Integer) h10.getValue() : null);
        }
        if (j12 != 0) {
            I2.f.c((FrameLayout) this.f72574X, iE0);
        }
        if ((j10 & 5) != 0) {
            ((FrameLayout) this.f72574X).setBackground(new ColorDrawable(iP));
        }
        this.f71856a0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71857b0 != 0) {
                    return true;
                }
                return this.f71856a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71857b0 = 4L;
        }
        this.f71856a0.x();
        b0();
    }
}
