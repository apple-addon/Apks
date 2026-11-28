package p457wb;

import Nj.C1699g;
import Nj.C1709l;
import Nj.C1725t0;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Xj.b;
import java.util.Objects;
import kotlin.Unit;
import p308oi.l;
import p476xb.a;
import p496yb.c;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements l<d, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f82218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1721r0 f82219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f82220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1709l f82221d;

    public C(A a10, InterfaceC1721r0 interfaceC1721r0, a aVar, C1709l c1709l) {
        this.f82218a = a10;
        this.f82219b = interfaceC1721r0;
        this.f82220c = aVar;
        this.f82221d = c1709l;
    }

    @Override // p308oi.l
    public final Unit invoke(d dVar) {
        d it = dVar;
        kotlin.jvm.internal.l.g(it, "it");
        A a10 = this.f82218a;
        String str = a10.f82211b;
        c.b bVar = a10.f82210a.f85191a;
        if (bVar == null) {
            bVar = c.b.Unknown;
        }
        Objects.toString(bVar);
        C1725t0 c1725t0 = new C1725t0(this.f82219b);
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(b.f26480b.plus(c1725t0)), null, null, new B(it, this.f82220c, this.f82221d, this.f82218a, c1725t0, null), 3);
        return Unit.f62964a;
    }
}
