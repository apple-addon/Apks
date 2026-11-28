package p984z0;

/* JADX INFO: renamed from: z0.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC25620s0 extends InterfaceC25623t0<Long>, InterfaceC25516D1<Long> {
    /* JADX INFO: renamed from: i */
    default void m31954i(long j10) {
        mo31953r(j10);
    }

    /* JADX INFO: renamed from: m */
    long mo31952m();

    /* JADX INFO: renamed from: r */
    void mo31953r(long j10);

    @Override // p984z0.InterfaceC25623t0
    /* bridge */ /* synthetic */ default void setValue(Long l) {
        m31954i(l.longValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p984z0.InterfaceC25516D1
    default Long getValue() {
        return Long.valueOf(mo31952m());
    }
}
