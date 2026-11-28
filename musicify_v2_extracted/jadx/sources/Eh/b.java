package Eh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Ah.b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b DISPOSED;

    static {
        b bVar = new b("DISPOSED", 0);
        DISPOSED = bVar;
        $VALUES = new b[]{bVar};
    }

    public b() {
        throw null;
    }

    public static void a(AtomicReference atomicReference) {
        Ah.b bVar;
        Ah.b bVar2 = (Ah.b) atomicReference.get();
        b bVar3 = DISPOSED;
        if (bVar2 == bVar3 || (bVar = (Ah.b) atomicReference.getAndSet(bVar3)) == bVar3 || bVar == null) {
            return;
        }
        bVar.dispose();
    }

    public static boolean g(Ah.b bVar) {
        return bVar == DISPOSED;
    }

    public static boolean n(AtomicReference<Ah.b> atomicReference, Ah.b bVar) {
        while (true) {
            Ah.b bVar2 = atomicReference.get();
            if (bVar2 != DISPOSED) {
                while (!atomicReference.compareAndSet(bVar2, bVar)) {
                    if (atomicReference.get() != bVar2) {
                    }
                }
                return true;
            }
            if (bVar == null) {
                return false;
            }
            bVar.dispose();
            return false;
        }
    }

    public static boolean o(AtomicReference<Ah.b> atomicReference, Ah.b bVar) {
        Objects.requireNonNull(bVar, "d is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() == DISPOSED) {
                    return false;
                }
                Vh.a.a(new Bh.e("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean p(Ah.b bVar, Ah.b bVar2) {
        if (bVar2 == null) {
            Vh.a.a(new NullPointerException("next is null"));
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        Vh.a.a(new Bh.e("Disposable already set!"));
        return false;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @Override // Ah.b
    public final boolean e() {
        return true;
    }

    @Override // Ah.b
    public final void dispose() {
    }
}
