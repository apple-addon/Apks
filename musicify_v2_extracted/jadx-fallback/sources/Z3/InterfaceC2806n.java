package Z3;

/* JADX INFO: renamed from: Z3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2806n {
    void a(Z3.InterfaceC2808p r1);

    boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException;

    int c(Z3.InterfaceC2807o r1, Z3.E r2) throws java.io.IOException;

    default Z3.InterfaceC2806n d() {
            r0 = this;
            return r0
    }

    default java.util.List<Z3.J> e() {
            r0 = this;
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
            return r0
    }

    void release();

    void seek(long r1, long r3);
}
