package p338Q2;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import de.AbstractC18125f;
import java.util.ArrayList;

/* JADX INFO: renamed from: Q2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4723d extends AbstractC4721b<C4723d> {

    /* JADX INFO: renamed from: s */
    public C4724e f15839s;

    /* JADX INFO: renamed from: t */
    public float f15840t;

    /* JADX INFO: renamed from: u */
    public boolean f15841u;

    public C4723d(C4722c c4722c) {
        super(c4722c);
        this.f15839s = null;
        this.f15840t = Float.MAX_VALUE;
        this.f15841u = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m7018e() {
        if (this.f15839s.f15843b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f15828f) {
            this.f15841u = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7019f() {
        C4724e c4724e = this.f15839s;
        if (c4724e == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d10 = (float) c4724e.f15850i;
        if (d10 > this.f15829g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d10 < this.f15830h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f15832j * 0.75f);
        c4724e.f15845d = dAbs;
        c4724e.f15846e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z10 = this.f15828f;
        if (z10 || z10) {
            return;
        }
        this.f15828f = true;
        if (!this.f15825c) {
            this.f15824b = this.f15827e.mo7015W0(this.f15826d);
        }
        float f10 = this.f15824b;
        if (f10 > this.f15829g || f10 < this.f15830h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal<C4720a> threadLocal = C4720a.f15806f;
        if (threadLocal.get() == null) {
            threadLocal.set(new C4720a());
        }
        C4720a c4720a = threadLocal.get();
        ArrayList<C4720a.b> arrayList = c4720a.f15808b;
        if (arrayList.size() == 0) {
            if (c4720a.f15810d == null) {
                c4720a.f15810d = new C4720a.d(c4720a.f15809c);
            }
            C4720a.d dVar = c4720a.f15810d;
            dVar.f15814b.postFrameCallback(dVar.f15815c);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public C4723d(AbstractC18125f abstractC18125f, Object obj) {
        super(abstractC18125f, obj);
        this.f15839s = null;
        this.f15840t = Float.MAX_VALUE;
        this.f15841u = false;
    }
}
