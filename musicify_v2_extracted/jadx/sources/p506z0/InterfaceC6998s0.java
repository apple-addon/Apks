package p506z0;

/* JADX INFO: renamed from: z0.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6998s0 extends InterfaceC7000t0<Long>, D1<Long> {
    default void i(long j10) {
        r(j10);
    }

    long m();

    void r(long j10);

    @Override // p506z0.InterfaceC7000t0
    /* bridge */ /* synthetic */ default void setValue(Long l) {
        i(l.longValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p506z0.D1
    default Long getValue() {
        return Long.valueOf(m());
    }
}
