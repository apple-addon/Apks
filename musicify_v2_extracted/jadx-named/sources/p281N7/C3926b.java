package p281N7;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p338Q2.AbstractC4721b;
import p338Q2.C4723d;

/* JADX INFO: renamed from: N7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3926b extends Animator implements InterfaceC3927c {

    /* JADX INFO: renamed from: a */
    public final C4723d f13375a;

    /* JADX INFO: renamed from: b */
    public final String f13376b;

    public C3926b(C4723d c4723d, String str) {
        this.f13375a = c4723d;
        this.f13376b = str;
        C3925a c3925a = new C3925a(this);
        ArrayList<AbstractC4721b.i> arrayList = c4723d.f15833k;
        if (arrayList.contains(c3925a)) {
            return;
        }
        arrayList.add(c3925a);
    }

    @Override // android.animation.Animator
    public final void cancel() {
        C4723d c4723d = this.f13375a;
        if (c4723d.f15828f) {
            if (getListeners() != null) {
                Object objClone = getListeners().clone();
                ArrayList arrayList = objClone instanceof ArrayList ? (ArrayList) objClone : null;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    C19981l.m26524f(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next = it.next();
                        C19981l.m26524f(next, "next(...)");
                        ((Animator.AnimatorListener) next).onAnimationCancel(this);
                    }
                }
            }
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
            }
            if (c4723d.f15828f) {
                c4723d.m7013c(true);
            }
        }
    }

    @Override // android.animation.Animator
    public final void end() {
        C4723d c4723d = this.f13375a;
        if (c4723d.f15828f) {
            c4723d.m7018e();
            c4723d.mo7011a(SystemClock.uptimeMillis());
        }
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        return this.f13375a.f15839s.f15843b > 0.0d ? 0L : -1L;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        return 0L;
    }

    @Override // p281N7.InterfaceC3927c
    public final Object getTag() {
        return this.f13376b;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        return this.f13375a.f15828f;
    }

    @Override // android.animation.Animator
    public final void start() {
        C4723d c4723d = this.f13375a;
        if (c4723d.f15828f) {
            return;
        }
        c4723d.m7019f();
        if (getListeners() != null) {
            Object objClone = getListeners().clone();
            ArrayList arrayList = objClone instanceof ArrayList ? (ArrayList) objClone : null;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                C19981l.m26524f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    C19981l.m26524f(next, "next(...)");
                    ((Animator.AnimatorListener) next).onAnimationStart(this);
                }
            }
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long j10) {
        return this;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long j10) {
    }
}
