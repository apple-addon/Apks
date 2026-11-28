package Oi;

import Bi.s;
import D1.v;
import Ui.InterfaceC2500a;
import java.util.Map;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f15182h = {G.f62970a.g(new x(k.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.i f15183g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(InterfaceC2500a annotation, Qi.i c10) {
        super(c10, annotation, s.a.w);
        kotlin.jvm.internal.l.g(annotation, "annotation");
        kotlin.jvm.internal.l.g(c10, "c");
        p408tj.c cVar = c10.f15907a.f15874a;
        Hi.G g10 = new Hi.G(this, 1);
        cVar.getClass();
        this.f15183g = new tj.c.h(cVar, g10);
    }

    @Override // Oi.c, Fi.b
    public final Map<p087dj.f, p190ij.g<?>> a() {
        return (Map) v.f(this.f15183g, f15182h[0]);
    }
}
