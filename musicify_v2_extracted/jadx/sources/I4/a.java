package I4;

import C3.K;
import Z3.C2802j;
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
    public final K f7193a = new K(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f7194b = new H(-1, -1, "image/webp");

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f7194b.a(interfaceC2808p);
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        K k10 = this.f7193a;
        k10.K(4);
        C2802j c2802j = (C2802j) interfaceC2807o;
        c2802j.peekFully(k10.f1638a, 0, 4, false);
        if (k10.C() == 1380533830) {
            c2802j.c(4, false);
            k10.K(4);
            c2802j.peekFully(k10.f1638a, 0, 4, false);
            if (k10.C() == 1464156752) {
                return true;
            }
        }
        return false;
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        return this.f7194b.c(interfaceC2807o, e10);
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f7194b.seek(j10, j11);
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
