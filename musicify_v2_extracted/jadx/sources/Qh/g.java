package Qh;

import C3.J;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements zk.c {
    private static final /* synthetic */ g[] $VALUES;
    public static final g CANCELLED;

    static {
        g gVar = new g("CANCELLED", 0);
        CANCELLED = gVar;
        $VALUES = new g[]{gVar};
    }

    public g() {
        throw null;
    }

    public static void a(AtomicReference atomicReference) {
        zk.c cVar;
        zk.c cVar2 = (zk.c) atomicReference.get();
        g gVar = CANCELLED;
        if (cVar2 == gVar || (cVar = (zk.c) atomicReference.getAndSet(gVar)) == gVar || cVar == null) {
            return;
        }
        cVar.cancel();
    }

    public static boolean e(AtomicReference<zk.c> atomicReference, zk.c cVar) {
        Objects.requireNonNull(cVar, "s is null");
        while (!atomicReference.compareAndSet(null, cVar)) {
            if (atomicReference.get() != null) {
                cVar.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                Vh.a.a(new Bh.e("Subscription already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean g(long j10) {
        if (j10 > 0) {
            return true;
        }
        Vh.a.a(new IllegalArgumentException(J.b(j10, "n > 0 required but it was ")));
        return false;
    }

    public static boolean n(zk.c cVar, zk.c cVar2) {
        if (cVar2 == null) {
            Vh.a.a(new NullPointerException("next is null"));
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar2.cancel();
        Vh.a.a(new Bh.e("Subscription already set!"));
        return false;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    @Override // zk.c
    public final void cancel() {
    }

    @Override // zk.c
    public final void s(long j10) {
    }
}
