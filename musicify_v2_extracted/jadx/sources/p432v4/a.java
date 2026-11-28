package p432v4;

import Z3.E;
import Z3.H;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f77233a = new H(35152, 2, "image/png");

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f77233a.a(interfaceC2808p);
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return this.f77233a.b(interfaceC2807o);
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        return this.f77233a.c(interfaceC2807o, e10);
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f77233a.seek(j10, j11);
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
