package p931wb;

import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.C4128t0;
import p292Nj.InterfaceC4124r0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;
import p952xb.C25081a;
import p974yb.C25371c;
import p974yb.C25372d;

/* JADX INFO: renamed from: wb.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24649C implements InterfaceC21233l<C25372d, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24647A f84062a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4124r0 f84063b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25081a f84064c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4111l f84065d;

    public C24649C(C24647A c24647a, InterfaceC4124r0 interfaceC4124r0, C25081a c25081a, C4111l c4111l) {
        this.f84062a = c24647a;
        this.f84063b = interfaceC4124r0;
        this.f84064c = c25081a;
        this.f84065d = c4111l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C25372d c25372d) {
        C25372d it = c25372d;
        C19981l.m26525g(it, "it");
        C24647A c24647a = this.f84062a;
        String str = c24647a.f84055b;
        C25371c.b bVar = c24647a.f84054a.f87084a;
        if (bVar == null) {
            bVar = C25371c.b.Unknown;
        }
        Objects.toString(bVar);
        C4128t0 c4128t0 = new C4128t0(this.f84063b);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b.plus(c4128t0)), null, null, new C24648B(it, this.f84064c, this.f84065d, this.f84062a, c4128t0, null), 3);
        return Unit.f64582a;
    }
}
