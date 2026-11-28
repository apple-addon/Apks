package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.playback.BR;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B8 extends A8 implements b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f69617h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f69618i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69619j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public B8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (ImageView) objArrC[4], (AutosizeTextView) objArrC[3], (ConstraintLayout) objArrC[0], (LinearProgressIndicator) objArrC[2], (AutosizeTextView) objArrC[1]);
        this.f69619j0 = -1L;
        this.f69546X.setTag(null);
        this.f69547Y.setTag(null);
        this.f69548Z.setTag(null);
        this.f69549a0.setTag(null);
        this.f69550b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69617h0 = new b(this, 2);
        this.f69618i0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener;
        if (i10 != 1) {
            if (i10 == 2 && (onClickListener = this.f69555g0) != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.f69554f0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (343 == i10) {
            this.f69552d0 = (Float) obj;
            synchronized (this) {
                this.f69619j0 |= 1;
            }
            notifyPropertyChanged(BR.progress);
            b0();
            return true;
        }
        if (132 == i10) {
            this.f69553e0 = (String) obj;
            synchronized (this) {
                this.f69619j0 |= 2;
            }
            notifyPropertyChanged(132);
            b0();
            return true;
        }
        if (419 == i10) {
            this.f69551c0 = (String) obj;
            synchronized (this) {
                this.f69619j0 |= 4;
            }
            notifyPropertyChanged(BR.statusMessage);
            b0();
            return true;
        }
        if (361 == i10) {
            this.f69554f0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f69619j0 |= 8;
            }
            notifyPropertyChanged(BR.retryClickListener);
            b0();
            return true;
        }
        if (112 != i10) {
            return false;
        }
        this.f69555g0 = (View.OnClickListener) obj;
        synchronized (this) {
            this.f69619j0 |= 16;
        }
        notifyPropertyChanged(112);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iRound;
        int i10;
        boolean z10;
        synchronized (this) {
            j10 = this.f69619j0;
            this.f69619j0 = 0L;
        }
        Float f10 = this.f69552d0;
        String str = this.f69553e0;
        String str2 = this.f69551c0;
        long j11 = j10 & 33;
        int i11 = 0;
        if (j11 != 0) {
            boolean z11 = f10 != null;
            float fC0 = ViewDataBinding.c0(f10);
            if (j11 != 0) {
                j10 |= z11 ? 128L : 64L;
            }
            i10 = z11 ? 0 : 8;
            z10 = fC0 <= 0.0f;
            iRound = Math.round(fC0);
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
            this.f69546X.setOnClickListener(this.f69617h0);
            this.f69547Y.setOnClickListener(this.f69618i0);
        }
        if ((j10 & 34) != r4) {
            e.a(this.f69547Y, str);
            this.f69547Y.setVisibility(i11);
        }
        if ((j10 & 33) != 0) {
            this.f69549a0.setIndeterminate(z10);
            this.f69549a0.setVisibility(i10);
            Q0.a(this.f69549a0, iRound);
        }
        if (j13 != 0) {
            e.a(this.f69550b0, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69619j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69619j0 = 32L;
        }
        b0();
    }
}
