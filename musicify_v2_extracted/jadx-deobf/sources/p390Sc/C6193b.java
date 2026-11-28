package p390Sc;

import p225Kc.InterfaceC3281v;
import p315P0.C4569o;

/* JADX INFO: renamed from: Sc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6193b implements InterfaceC3281v<byte[]> {

    /* JADX INFO: renamed from: a */
    public final byte[] f20884a;

    public C6193b(byte[] bArr) {
        C4569o.m6867h(bArr, "Argument must not be null");
        this.f20884a = bArr;
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<byte[]> mo5163c() {
        return byte[].class;
    }

    @Override // p225Kc.InterfaceC3281v
    public final byte[] get() {
        return this.f20884a;
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        return this.f20884a.length;
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final void mo5162b() {
    }
}
