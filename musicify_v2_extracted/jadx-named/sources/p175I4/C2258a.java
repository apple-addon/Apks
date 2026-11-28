package p175I4;

import java.io.IOException;
import p047C3.C0497K;
import p521Z3.C8175E;
import p521Z3.C8178H;
import p521Z3.C8196j;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: I4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2258a implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final C0497K f7267a = new C0497K(4);

    /* JADX INFO: renamed from: b */
    public final C8178H f7268b = new C8178H(-1, -1, "image/webp");

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f7268b.mo2597a(interfaceC8202p);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C0497K c0497k = this.f7267a;
        c0497k.m880K(4);
        C8196j c8196j = (C8196j) interfaceC8201o;
        c8196j.peekFully(c0497k.f1631a, 0, 4, false);
        if (c0497k.m872C() == 1380533830) {
            c8196j.m10725c(4, false);
            c0497k.m880K(4);
            c8196j.peekFully(c0497k.f1631a, 0, 4, false);
            if (c0497k.m872C() == 1464156752) {
                return true;
            }
        }
        return false;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        return this.f7268b.mo2599c(interfaceC8201o, c8175e);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f7268b.seek(j10, j11);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
