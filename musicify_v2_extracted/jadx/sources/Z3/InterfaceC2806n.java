package Z3;

import Uf.l0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: Z3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2806n {
    void a(InterfaceC2808p interfaceC2808p);

    boolean b(InterfaceC2807o interfaceC2807o) throws IOException;

    int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException;

    default List<J> e() {
        Uf.E.b bVar = Uf.E.f22670b;
        return l0.f22820e;
    }

    void release();

    void seek(long j10, long j11);

    default InterfaceC2806n d() {
        return this;
    }
}
