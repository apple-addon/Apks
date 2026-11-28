package p136g4;

import Z3.C2802j;
import Z3.E;
import Z3.H;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2806n f58607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58608b;

    public b(int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f58608b = z10;
        if (z10) {
            this.f58607a = new H(-1, -1, "image/heif");
        } else {
            this.f58607a = new a();
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f58607a.a(interfaceC2808p);
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return this.f58608b ? c.a((C2802j) interfaceC2807o, false) : this.f58607a.b(interfaceC2807o);
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        return this.f58607a.c(interfaceC2807o, e10);
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
        this.f58607a.release();
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f58607a.seek(j10, j11);
    }
}
