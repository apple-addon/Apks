package p084Di;

import kotlin.jvm.internal.C19981l;
import p168Hi.C1990N;
import p803oi.InterfaceC21222a;
import tj.C23360c;

/* JADX INFO: renamed from: Di.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0885h implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C0888k f2931a;

    /* JADX INFO: renamed from: b */
    public final C23360c f2932b;

    public C0885h(C0888k c0888k, C23360c c23360c) {
        this.f2931a = c0888k;
        this.f2932b = c23360c;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C0888k c0888k = this.f2931a;
        C1990N c1990nM780l = c0888k.m780l();
        C19981l.m26524f(c1990nM780l, "getBuiltInsModule(...)");
        return new C0897t(c1990nM780l, this.f2932b, new C0887j(c0888k, 0));
    }
}
