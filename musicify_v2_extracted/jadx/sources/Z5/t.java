package Z5;

import java.io.File;
import wk.InterfaceC6718h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p.a f28187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC6718h f28189c;

    public t(InterfaceC6718h interfaceC6718h, p308oi.a<? extends File> aVar, p.a aVar2) {
        this.f28187a = aVar2;
        this.f28189c = interfaceC6718h;
    }

    @Override // Z5.p
    public final p.a a() {
        return this.f28187a;
    }

    @Override // Z5.p
    public final synchronized InterfaceC6718h b() {
        InterfaceC6718h interfaceC6718h;
        try {
            if (this.f28188b) {
                throw new IllegalStateException("closed");
            }
            interfaceC6718h = this.f28189c;
            if (interfaceC6718h == null) {
                wk.t tVar = wk.l.f82434a;
                kotlin.jvm.internal.l.d(null);
                tVar.i(null);
                throw null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return interfaceC6718h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f28188b = true;
        InterfaceC6718h interfaceC6718h = this.f28189c;
        if (interfaceC6718h != null) {
            p276n6.g.a(interfaceC6718h);
        }
    }
}
