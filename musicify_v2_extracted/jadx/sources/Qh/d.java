package Qh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Th.d<Object> {
    private static final /* synthetic */ d[] $VALUES;
    public static final d INSTANCE;

    static {
        d dVar = new d("INSTANCE", 0);
        INSTANCE = dVar;
        $VALUES = new d[]{dVar};
    }

    public d() {
        throw null;
    }

    public static void a(Throwable th2, zk.b<?> bVar) {
        bVar.d(INSTANCE);
        bVar.onError(th2);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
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

    @Override // zk.c
    public final void s(long j10) {
        g.g(j10);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "EmptySubscription";
    }

    @Override // zk.c
    public final void cancel() {
    }

    @Override // Th.g
    public final void clear() {
    }
}
