package Sh;

import Qh.g;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p522zh.f;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements o, Ah.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f20648b;

    public b(int i10) {
        this.f20647a = i10;
        switch (i10) {
            case 1:
                this.f20648b = new AtomicReference();
                break;
            default:
                this.f20648b = new AtomicReference();
                break;
        }
    }

    @Override // p522zh.o
    public void a(Ah.b bVar) {
        p229kg.b.d(this.f20648b, bVar, getClass());
    }

    @Override // zk.b
    public void d(zk.c cVar) {
        AtomicReference atomicReference = this.f20648b;
        Class<?> cls = getClass();
        Objects.requireNonNull(cVar, "next is null");
        while (!atomicReference.compareAndSet(null, cVar)) {
            if (atomicReference.get() != null) {
                cVar.cancel();
                if (atomicReference.get() != g.CANCELLED) {
                    p229kg.b.c(cls);
                    return;
                }
                return;
            }
        }
        ((zk.c) atomicReference.get()).s(Long.MAX_VALUE);
    }

    @Override // Ah.b
    public final void dispose() {
        switch (this.f20647a) {
            case 0:
                Eh.b.a(this.f20648b);
                break;
            default:
                g.a(this.f20648b);
                break;
        }
    }

    @Override // Ah.b
    public final boolean e() {
        switch (this.f20647a) {
            case 0:
                return this.f20648b.get() == Eh.b.DISPOSED;
            default:
                return this.f20648b.get() == g.CANCELLED;
        }
    }
}
