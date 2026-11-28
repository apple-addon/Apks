package p436Uj;

import com.google.android.exoplayer2.C16311C;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p292Nj.InterfaceC4049E0;
import p436Uj.AbstractC6895v;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6895v<S extends AbstractC6895v<S>> extends AbstractC6876c<S> implements InterfaceC4049E0 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23253d = AtomicIntegerFieldUpdater.newUpdater(AbstractC6895v.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c */
    public final long f23254c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC6895v(long j10, S s10, int i10) {
        super(s10);
        this.f23254c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // p436Uj.AbstractC6876c
    /* JADX INFO: renamed from: d */
    public final boolean mo9247d() {
        return f23253d.get(this) == mo6974g() && m9246c() != null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9271f() {
        return f23253d.addAndGet(this, -65536) == mo6974g() && m9246c() != null;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo6974g();

    /* JADX INFO: renamed from: h */
    public abstract void mo6975h(int i10, InterfaceC18310e interfaceC18310e);

    /* JADX INFO: renamed from: i */
    public final void m9272i() {
        if (f23253d.incrementAndGet(this) == mo6974g()) {
            m9248e();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9273j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f23253d;
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == mo6974g() && m9246c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE + i10));
        return true;
    }
}
