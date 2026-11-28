package p353Qh;

import p1003zk.InterfaceC25950b;
import p415Th.InterfaceC6488d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Qh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4807d implements InterfaceC6488d<Object> {
    private static final /* synthetic */ EnumC4807d[] $VALUES;
    public static final EnumC4807d INSTANCE;

    static {
        EnumC4807d enumC4807d = new EnumC4807d("INSTANCE", 0);
        INSTANCE = enumC4807d;
        $VALUES = new EnumC4807d[]{enumC4807d};
    }

    public EnumC4807d() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static void m7085a(Throwable th2, InterfaceC25950b<?> interfaceC25950b) {
        interfaceC25950b.mo3781d(INSTANCE);
        interfaceC25950b.onError(th2);
    }

    public static EnumC4807d valueOf(String str) {
        return (EnumC4807d) Enum.valueOf(EnumC4807d.class, str);
    }

    public static EnumC4807d[] values() {
        return (EnumC4807d[]) $VALUES.clone();
    }

    @Override // p415Th.InterfaceC6487c
    /* JADX INFO: renamed from: g */
    public final int mo1814g(int i10) {
        return 2;
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean isEmpty() {
        return true;
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p415Th.InterfaceC6491g
    public final Object poll() {
        return null;
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        EnumC4810g.m7090g(j10);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "EmptySubscription";
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
    }
}
