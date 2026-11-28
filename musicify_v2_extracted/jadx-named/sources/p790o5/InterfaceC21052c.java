package p790o5;

/* JADX INFO: renamed from: o5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21052c extends AutoCloseable {
    /* JADX INFO: renamed from: A */
    void mo13837A(int i10, byte[] bArr);

    /* JADX INFO: renamed from: B */
    void mo13838B(int i10);

    /* JADX INFO: renamed from: H0 */
    boolean mo13839H0();

    /* JADX INFO: renamed from: J */
    void mo13840J(int i10, String str);

    /* JADX INFO: renamed from: N */
    boolean mo13841N(int i10);

    /* JADX INFO: renamed from: R */
    int mo13842R();

    /* JADX INFO: renamed from: f */
    void mo13843f(int i10, double d10);

    /* JADX INFO: renamed from: i0 */
    byte[] mo13844i0(int i10);

    /* JADX INFO: renamed from: n0 */
    long mo13845n0(int i10);

    /* JADX INFO: renamed from: p0 */
    default boolean mo13846p0() {
        return mo13845n0(0) != 0;
    }

    void reset();

    /* JADX INFO: renamed from: s0 */
    String mo13847s0(int i10);

    /* JADX INFO: renamed from: y */
    void mo13848y(int i10, long j10);

    /* JADX INFO: renamed from: y0 */
    String mo13849y0(int i10);
}
