package Q2;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b<d> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e f15643s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f15644t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f15645u;

    public d(c cVar) {
        super(cVar);
        this.f15643s = null;
        this.f15644t = Float.MAX_VALUE;
        this.f15645u = false;
    }

    public final void e() {
        if (this.f15643s.f15647b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f15633f) {
            this.f15645u = true;
        }
    }

    public final void f() {
        e eVar = this.f15643s;
        if (eVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d10 = (float) eVar.f15654i;
        if (d10 > this.f15634g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d10 < this.f15635h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f15637j * 0.75f);
        eVar.f15649d = dAbs;
        eVar.f15650e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z10 = this.f15633f;
        if (z10 || z10) {
            return;
        }
        this.f15633f = true;
        if (!this.f15630c) {
            this.f15629b = this.f15632e.W0(this.f15631d);
        }
        float f10 = this.f15629b;
        if (f10 > this.f15634g || f10 < this.f15635h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal<a> threadLocal = a.f15611f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = threadLocal.get();
        ArrayList<a.b> arrayList = aVar.f15613b;
        if (arrayList.size() == 0) {
            if (aVar.f15615d == null) {
                aVar.f15615d = new a.d(aVar.f15614c);
            }
            a.d dVar = aVar.f15615d;
            dVar.f15619b.postFrameCallback(dVar.f15620c);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public d(AbstractC4927f abstractC4927f, Object obj) {
        super(abstractC4927f, obj);
        this.f15643s = null;
        this.f15644t = Float.MAX_VALUE;
        this.f15645u = false;
    }
}
