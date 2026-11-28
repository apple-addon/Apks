package U;

import I.C1250l0;
import W.C2645i;
import p506z0.A0;

/* JADX INFO: renamed from: U.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2405e implements InterfaceC2404d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A0 f21657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A0 f21658b;

    @Override // U.InterfaceC2404d
    public final O0.i a() {
        return new P(null, this.f21658b, 2);
    }

    @Override // U.InterfaceC2404d
    public final O0.i c(O0.i iVar, C1250l0 c1250l0, C1250l0 c1250l1, C1250l0 c1250l2) {
        return iVar.d1(new C2645i(c1250l0, c1250l1, c1250l2));
    }

    @Override // U.InterfaceC2404d
    public final O0.i d() {
        return new P(this.f21657a, null, 4);
    }
}
