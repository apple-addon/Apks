package p353Qh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p039Bh.C0407e;
import p047C3.C0496J;
import p1003zk.InterfaceC25951c;
import p455Vh.C7220a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Qh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4810g implements InterfaceC25951c {
    private static final /* synthetic */ EnumC4810g[] $VALUES;
    public static final EnumC4810g CANCELLED;

    static {
        EnumC4810g enumC4810g = new EnumC4810g("CANCELLED", 0);
        CANCELLED = enumC4810g;
        $VALUES = new EnumC4810g[]{enumC4810g};
    }

    public EnumC4810g() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static void m7088a(AtomicReference atomicReference) {
        InterfaceC25951c interfaceC25951c;
        InterfaceC25951c interfaceC25951c2 = (InterfaceC25951c) atomicReference.get();
        EnumC4810g enumC4810g = CANCELLED;
        if (interfaceC25951c2 == enumC4810g || (interfaceC25951c = (InterfaceC25951c) atomicReference.getAndSet(enumC4810g)) == enumC4810g || interfaceC25951c == null) {
            return;
        }
        interfaceC25951c.cancel();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m7089e(AtomicReference<InterfaceC25951c> atomicReference, InterfaceC25951c interfaceC25951c) {
        Objects.requireNonNull(interfaceC25951c, "s is null");
        while (!atomicReference.compareAndSet(null, interfaceC25951c)) {
            if (atomicReference.get() != null) {
                interfaceC25951c.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                C7220a.m9702a(new C0407e("Subscription already set!"));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m7090g(long j10) {
        if (j10 > 0) {
            return true;
        }
        C7220a.m9702a(new IllegalArgumentException(C0496J.m865b(j10, "n > 0 required but it was ")));
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m7091n(InterfaceC25951c interfaceC25951c, InterfaceC25951c interfaceC25951c2) {
        if (interfaceC25951c2 == null) {
            C7220a.m9702a(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC25951c == null) {
            return true;
        }
        interfaceC25951c2.cancel();
        C7220a.m9702a(new C0407e("Subscription already set!"));
        return false;
    }

    public static EnumC4810g valueOf(String str) {
        return (EnumC4810g) Enum.valueOf(EnumC4810g.class, str);
    }

    public static EnumC4810g[] values() {
        return (EnumC4810g[]) $VALUES.clone();
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
    }
}
