package p338q8;

import Nj.C1727u0;
import O1.e;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import kotlin.jvm.internal.l;
import p347qi.a;
import p446w0.k6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Xc extends Wc {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f71575Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71575Z;
            this.f71575Z = 0L;
        }
        String str = this.f71453Y;
        long j11 = 3 & j10;
        if ((j10 & 2) != 0) {
            CustomTextView view = this.f71452X;
            Context context = this.f30564d.getContext();
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            l.g(context, "context");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            C4153i c4153i = C4153i.f51285a;
            e eVarB = C1727u0.b(context);
            layoutParams.height = a.b(eVarB.f14394a * k6.f79333a);
            view.setLayoutParams(layoutParams);
        }
        if (j11 != 0) {
            I2.e.a(this.f71452X, str);
        }
    }

    @Override // p338q8.Wc
    public final void setTitle(String str) {
        this.f71453Y = str;
        synchronized (this) {
            this.f71575Z |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71575Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71575Z = 2L;
        }
        b0();
    }
}
