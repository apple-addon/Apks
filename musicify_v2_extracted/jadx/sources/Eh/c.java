package Eh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Th.b<Object> {
    private static final /* synthetic */ c[] $VALUES;
    public static final c INSTANCE;
    public static final c NEVER;

    static {
        c cVar = new c("INSTANCE", 0);
        INSTANCE = cVar;
        c cVar2 = new c("NEVER", 1);
        NEVER = cVar2;
        $VALUES = new c[]{cVar, cVar2};
    }

    public c() {
        throw null;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @Override // Ah.b
    public final boolean e() {
        return this == INSTANCE;
    }

    @Override // Th.c
    public final int g(int i10) {
        return 2;
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return true;
    }

    @Override // Th.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Th.g
    public final Object poll() {
        return null;
    }

    @Override // Th.g
    public final void clear() {
    }

    @Override // Ah.b
    public final void dispose() {
    }
}
