package p156h4;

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
    public final InterfaceC2806n f59036a;

    public a(int i10) {
        if ((i10 & 1) != 0) {
            this.f59036a = new H(65496, 2, "image/jpeg");
        } else {
            this.f59036a = new b();
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f59036a.a(interfaceC2808p);
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return this.f59036a.b(interfaceC2807o);
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        return this.f59036a.c(interfaceC2807o, e10);
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
        this.f59036a.release();
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f59036a.seek(j10, j11);
    }
}
