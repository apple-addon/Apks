package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.B8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21895B8 extends AbstractC21878A8 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f71325h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f71326i0;

    /* JADX INFO: renamed from: j0 */
    public long f71327j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21895B8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[4], (AutosizeTextView) objArrM11671C[3], (ConstraintLayout) objArrM11671C[0], (LinearProgressIndicator) objArrM11671C[2], (AutosizeTextView) objArrM11671C[1]);
        this.f71327j0 = -1L;
        this.f71254X.setTag(null);
        this.f71255Y.setTag(null);
        this.f71256Z.setTag(null);
        this.f71257a0.setTag(null);
        this.f71258b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71325h0 = new ViewOnClickListenerC6669b(this, 2);
        this.f71326i0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View.OnClickListener onClickListener;
        if (i10 != 1) {
            if (i10 == 2 && (onClickListener = this.f71263g0) != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.f71262f0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (343 == i10) {
            this.f71260d0 = (Float) obj;
            synchronized (this) {
                this.f71327j0 |= 1;
            }
            notifyPropertyChanged(C13449BR.progress);
            m11684b0();
            return true;
        }
        if (132 == i10) {
            this.f71261e0 = (String) obj;
            synchronized (this) {
                this.f71327j0 |= 2;
            }
            notifyPropertyChanged(132);
            m11684b0();
            return true;
        }
        if (419 == i10) {
            this.f71259c0 = (String) obj;
            synchronized (this) {
                this.f71327j0 |= 4;
            }
            notifyPropertyChanged(C13449BR.statusMessage);
            m11684b0();
            return true;
        }
        if (361 == i10) {
            this.f71262f0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f71327j0 |= 8;
            }
            notifyPropertyChanged(C13449BR.retryClickListener);
            m11684b0();
            return true;
        }
        if (112 != i10) {
            return false;
        }
        this.f71263g0 = (View.OnClickListener) obj;
        synchronized (this) {
            this.f71327j0 |= 16;
        }
        notifyPropertyChanged(112);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iRound;
        int i10;
        boolean z10;
        synchronized (this) {
            j10 = this.f71327j0;
            this.f71327j0 = 0L;
        }
        Float f10 = this.f71260d0;
        String str = this.f71261e0;
        String str2 = this.f71259c0;
        long j11 = j10 & 33;
        int i11 = 0;
        if (j11 != 0) {
            boolean z11 = f10 != null;
            float fM11673c0 = ViewDataBinding.m11673c0(f10);
            if (j11 != 0) {
                j10 |= z11 ? 128L : 64L;
            }
            i10 = z11 ? 0 : 8;
            z10 = fM11673c0 <= 0.0f;
            iRound = Math.round(fM11673c0);
        } else {
            iRound = 0;
            i10 = 0;
            z10 = false;
        }
        long j12 = j10 & 34;
        if (j12 != 0) {
            boolean z12 = str != null;
            if (j12 != 0) {
                j10 |= z12 ? 512L : 256L;
            }
            i11 = z12 ? 0 : 8;
        }
        long j13 = 36 & j10;
        if ((j10 & 32) != 0) {
            this.f71254X.setOnClickListener(this.f71325h0);
            this.f71255Y.setOnClickListener(this.f71326i0);
        }
        if ((j10 & 34) != r4) {
            C2177e.m3548a(this.f71255Y, str);
            this.f71255Y.setVisibility(i11);
        }
        if ((j10 & 33) != 0) {
            this.f71257a0.setIndeterminate(z10);
            this.f71257a0.setVisibility(i10);
            C22142Q0.m28708a(this.f71257a0, iRound);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f71258b0, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71327j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71327j0 = 32L;
        }
        m11684b0();
    }
}
