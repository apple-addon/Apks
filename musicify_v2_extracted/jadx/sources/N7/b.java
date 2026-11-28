package N7;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends Animator implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q2.d f13208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13209b;

    public b(Q2.d dVar, String str) {
        this.f13208a = dVar;
        this.f13209b = str;
        a aVar = new a(this);
        ArrayList<Q2.b.i> arrayList = dVar.f15638k;
        if (arrayList.contains(aVar)) {
            return;
        }
        arrayList.add(aVar);
    }

    @Override // android.animation.Animator
    public final void cancel() {
        Q2.d dVar = this.f13208a;
        if (dVar.f15633f) {
            if (getListeners() != null) {
                Object objClone = getListeners().clone();
                ArrayList arrayList = objClone instanceof ArrayList ? (ArrayList) objClone : null;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    l.f(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next = it.next();
                        l.f(next, "next(...)");
                        ((Animator.AnimatorListener) next).onAnimationCancel(this);
                    }
                }
            }
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
            }
            if (dVar.f15633f) {
                dVar.c(true);
            }
        }
    }

    @Override // android.animation.Animator
    public final void end() {
        Q2.d dVar = this.f13208a;
        if (dVar.f15633f) {
            dVar.e();
            dVar.a(SystemClock.uptimeMillis());
        }
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        return this.f13208a.f15643s.f15647b > 0.0d ? 0L : -1L;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        return 0L;
    }

    @Override // N7.c
    public final Object getTag() {
        return this.f13209b;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        return this.f13208a.f15633f;
    }

    @Override // android.animation.Animator
    public final void start() {
        Q2.d dVar = this.f13208a;
        if (dVar.f15633f) {
            return;
        }
        dVar.f();
        if (getListeners() != null) {
            Object objClone = getListeners().clone();
            ArrayList arrayList = objClone instanceof ArrayList ? (ArrayList) objClone : null;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                l.f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    l.f(next, "next(...)");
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
