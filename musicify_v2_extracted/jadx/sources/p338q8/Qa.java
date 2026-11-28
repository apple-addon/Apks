package p338q8;

import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Qa extends Pa {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f70922d0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Ra f70923b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70924c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f70922d0 = fVar;
        fVar.a(0, new String[]{"paragraph_a2_body"}, new int[]{2}, new int[]{R.layout.paragraph_a2_body});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Qa(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f70922d0, null);
        super(fVar, view, (CustomTextView) objArrC[1], 0);
        this.f70924c0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        Ra ra2 = (Ra) objArrC[2];
        this.f70923b0 = ra2;
        if (ra2 != null) {
            ra2.l = this;
        }
        this.f70836X.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            this.f70837Y = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70924c0 |= 1;
            }
            notifyPropertyChanged(BR.hideEllipse);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70838Z = (String) obj;
            synchronized (this) {
                this.f70924c0 |= 2;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (108 != i10) {
            return false;
        }
        this.f70839a0 = (String) obj;
        synchronized (this) {
            this.f70924c0 |= 4;
        }
        notifyPropertyChanged(108);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70924c0;
            this.f70924c0 = 0L;
        }
        boolean z10 = this.f70837Y;
        String str = (String) this.f70838Z;
        String str2 = (String) this.f70839a0;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        if ((j10 & 12) != 0) {
            this.f70923b0.setText(str2);
        }
        if (j11 != 0) {
            this.f70923b0.p0(z10);
        }
        if (j12 != 0) {
            e.a(this.f70836X, str);
        }
        this.f70923b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70924c0 != 0) {
                    return true;
                }
                return this.f70923b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70924c0 = 8L;
        }
        this.f70923b0.x();
        b0();
    }
}
