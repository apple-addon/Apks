package p292Nj;

import com.apple.android.music.library3.C12957W;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p104Eg.C1097b;
import p436Uj.C6881h;
import p436Uj.C6894u;

/* JADX INFO: renamed from: Nj.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4081V<T> extends C6894u<T> {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13764e = AtomicIntegerFieldUpdater.newUpdater(C4081V.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public C4081V() {
        throw null;
    }

    @Override // p436Uj.C6894u, p292Nj.C4136x0
    /* JADX INFO: renamed from: K */
    public final void mo6192K(Object obj) {
        mo6191M(obj);
    }

    @Override // p436Uj.C6894u, p292Nj.C4136x0
    /* JADX INFO: renamed from: M */
    public final void mo6191M(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f13764e;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                C6881h.m9249a(C1097b.m1806f(obj), C12957W.m16698c(this.f23252d));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
