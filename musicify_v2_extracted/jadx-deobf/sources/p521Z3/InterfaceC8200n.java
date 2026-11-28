package p521Z3;

import java.io.IOException;
import java.util.List;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: Z3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8200n {
    /* JADX INFO: renamed from: a */
    void mo2597a(InterfaceC8202p interfaceC8202p);

    /* JADX INFO: renamed from: b */
    boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException;

    /* JADX INFO: renamed from: c */
    int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException;

    /* JADX INFO: renamed from: e */
    default List<InterfaceC8180J> mo10740e() {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        return C6809l0.f23112e;
    }

    void release();

    void seek(long j10, long j11);

    /* JADX INFO: renamed from: d */
    default InterfaceC8200n m10739d() {
        return this;
    }
}
