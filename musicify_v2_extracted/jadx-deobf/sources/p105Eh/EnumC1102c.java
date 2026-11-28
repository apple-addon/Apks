package p105Eh;

import p415Th.InterfaceC6486b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Eh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1102c implements InterfaceC6486b<Object> {
    private static final /* synthetic */ EnumC1102c[] $VALUES;
    public static final EnumC1102c INSTANCE;
    public static final EnumC1102c NEVER;

    static {
        EnumC1102c enumC1102c = new EnumC1102c("INSTANCE", 0);
        INSTANCE = enumC1102c;
        EnumC1102c enumC1102c2 = new EnumC1102c("NEVER", 1);
        NEVER = enumC1102c2;
        $VALUES = new EnumC1102c[]{enumC1102c, enumC1102c2};
    }

    public EnumC1102c() {
        throw null;
    }

    public static EnumC1102c valueOf(String str) {
        return (EnumC1102c) Enum.valueOf(EnumC1102c.class, str);
    }

    public static EnumC1102c[] values() {
        return (EnumC1102c[]) $VALUES.clone();
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this == INSTANCE;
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

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
    }
}
