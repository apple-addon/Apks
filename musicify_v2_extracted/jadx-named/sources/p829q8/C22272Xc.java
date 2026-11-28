package p829q8;

import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import kotlin.jvm.internal.C19981l;
import p173I2.C2177e;
import p292Nj.C4130u0;
import p295O1.C4291e;
import p837qi.C22829a;
import p920w0.C24132k6;

/* JADX INFO: renamed from: q8.Xc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22272Xc extends AbstractC22255Wc {

    /* JADX INFO: renamed from: Z */
    public long f73283Z;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73283Z;
            this.f73283Z = 0L;
        }
        String str = this.f73161Y;
        long j11 = 3 & j10;
        if ((j10 & 2) != 0) {
            CustomTextView view = this.f73160X;
            Context context = this.f31017d.getContext();
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            C19981l.m26525g(context, "context");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            C15564i c15564i = C15564i.f52666a;
            C4291e c4291eM6258b = C4130u0.m6258b(context);
            layoutParams.height = C22829a.m29134b(c4291eM6258b.f14577a * C24132k6.f81136a);
            view.setLayoutParams(layoutParams);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f73160X, str);
        }
    }

    @Override // p829q8.AbstractC22255Wc
    public final void setTitle(String str) {
        this.f73161Y = str;
        synchronized (this) {
            this.f73283Z |= 1;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73283Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73283Z = 2L;
        }
        m11684b0();
    }
}
