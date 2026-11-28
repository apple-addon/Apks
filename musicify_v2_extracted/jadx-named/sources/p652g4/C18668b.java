package p652g4;

import java.io.IOException;
import p521Z3.C8175E;
import p521Z3.C8178H;
import p521Z3.C8196j;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: g4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18668b implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8200n f60162a;

    /* JADX INFO: renamed from: b */
    public final boolean f60163b;

    public C18668b(int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f60163b = z10;
        if (z10) {
            this.f60162a = new C8178H(-1, -1, "image/heif");
        } else {
            this.f60162a = new C18667a();
        }
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f60162a.mo2597a(interfaceC8202p);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        return this.f60163b ? C18669c.m24792a((C8196j) interfaceC8201o, false) : this.f60162a.mo2598b(interfaceC8201o);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        return this.f60162a.mo2599c(interfaceC8201o, c8175e);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
        this.f60162a.release();
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f60162a.seek(j10, j11);
    }
}
