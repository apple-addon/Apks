package p105Eh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0407e;
import p455Vh.C7220a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Eh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1101b implements InterfaceC0136b {
    private static final /* synthetic */ EnumC1101b[] $VALUES;
    public static final EnumC1101b DISPOSED;

    static {
        EnumC1101b enumC1101b = new EnumC1101b("DISPOSED", 0);
        DISPOSED = enumC1101b;
        $VALUES = new EnumC1101b[]{enumC1101b};
    }

    public EnumC1101b() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static void m1809a(AtomicReference atomicReference) {
        InterfaceC0136b interfaceC0136b;
        InterfaceC0136b interfaceC0136b2 = (InterfaceC0136b) atomicReference.get();
        EnumC1101b enumC1101b = DISPOSED;
        if (interfaceC0136b2 == enumC1101b || (interfaceC0136b = (InterfaceC0136b) atomicReference.getAndSet(enumC1101b)) == enumC1101b || interfaceC0136b == null) {
            return;
        }
        interfaceC0136b.dispose();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m1810g(InterfaceC0136b interfaceC0136b) {
        return interfaceC0136b == DISPOSED;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m1811n(AtomicReference<InterfaceC0136b> atomicReference, InterfaceC0136b interfaceC0136b) {
        while (true) {
            InterfaceC0136b interfaceC0136b2 = atomicReference.get();
            if (interfaceC0136b2 != DISPOSED) {
                while (!atomicReference.compareAndSet(interfaceC0136b2, interfaceC0136b)) {
                    if (atomicReference.get() != interfaceC0136b2) {
                    }
                }
                return true;
            }
            if (interfaceC0136b == null) {
                return false;
            }
            interfaceC0136b.dispose();
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m1812o(AtomicReference<InterfaceC0136b> atomicReference, InterfaceC0136b interfaceC0136b) {
        Objects.requireNonNull(interfaceC0136b, "d is null");
        while (!atomicReference.compareAndSet(null, interfaceC0136b)) {
            if (atomicReference.get() != null) {
                interfaceC0136b.dispose();
                if (atomicReference.get() == DISPOSED) {
                    return false;
                }
                C7220a.m9702a(new C0407e("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m1813p(InterfaceC0136b interfaceC0136b, InterfaceC0136b interfaceC0136b2) {
        if (interfaceC0136b2 == null) {
            C7220a.m9702a(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC0136b == null) {
            return true;
        }
        interfaceC0136b2.dispose();
        C7220a.m9702a(new C0407e("Disposable already set!"));
        return false;
    }

    public static EnumC1101b valueOf(String str) {
        return (EnumC1101b) Enum.valueOf(EnumC1101b.class, str);
    }

    public static EnumC1101b[] values() {
        return (EnumC1101b[]) $VALUES.clone();
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return true;
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
    }
}
