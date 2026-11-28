package p595d4;

import java.io.IOException;
import p521Z3.C8175E;
import p521Z3.C8178H;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: d4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18049a implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final C8178H f58073a = new C8178H(16973, 2, "image/bmp");

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f58073a.mo2597a(interfaceC8202p);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        return this.f58073a.mo2598b(interfaceC8201o);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        return this.f58073a.mo2599c(interfaceC8201o, c8175e);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f58073a.seek(j10, j11);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
