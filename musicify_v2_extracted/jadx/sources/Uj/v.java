package Uj;

import Nj.E0;
import Uj.v;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v<S extends v<S>> extends AbstractC2504c<S> implements E0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f22961d = AtomicIntegerFieldUpdater.newUpdater(v.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22962c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public v(long j10, S s10, int i10) {
        super(s10);
        this.f22962c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // Uj.AbstractC2504c
    public final boolean d() {
        return f22961d.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return f22961d.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i10, p108ei.e eVar);

    public final void i() {
        if (f22961d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f22961d;
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE + i10));
        return true;
    }
}
