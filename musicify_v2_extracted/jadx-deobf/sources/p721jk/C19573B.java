package p721jk;

import java.io.IOException;
import p939wk.InterfaceC24743g;

/* JADX INFO: renamed from: jk.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19573B extends AbstractC19574C {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19602w f62878a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f62879b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte[] f62880c;

    public C19573B(int i10, C19602w c19602w, byte[] bArr) {
        this.f62878a = c19602w;
        this.f62879b = i10;
        this.f62880c = bArr;
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: a */
    public final long mo345a() {
        return this.f62879b;
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: b */
    public final C19602w mo346b() {
        return this.f62878a;
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: c */
    public final void mo347c(InterfaceC24743g interfaceC24743g) throws IOException {
        interfaceC24743g.mo30728t0(this.f62879b, this.f62880c);
    }
}
