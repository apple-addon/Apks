package jk;

import java.io.IOException;
import wk.InterfaceC6717g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f61289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f61290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f61291c;

    public B(int i10, w wVar, byte[] bArr) {
        this.f61289a = wVar;
        this.f61290b = i10;
        this.f61291c = bArr;
    }

    @Override // jk.C
    public final long a() {
        return this.f61290b;
    }

    @Override // jk.C
    public final w b() {
        return this.f61289a;
    }

    @Override // jk.C
    public final void c(InterfaceC6717g interfaceC6717g) throws IOException {
        interfaceC6717g.t0(this.f61290b, this.f61291c);
    }
}
