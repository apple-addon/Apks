package Wi;

import Ei.InterfaceC1072e;
import Ei.b0;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends j.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<p087dj.f, p190ij.g<?>> f25118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f25119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1072e f25120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p087dj.b f25121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<Fi.b> f25122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f25123g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar, InterfaceC1072e interfaceC1072e, p087dj.b bVar, List<Fi.b> list, b0 b0Var) {
        super();
        this.f25119c = jVar;
        this.f25120d = interfaceC1072e;
        this.f25121e = bVar;
        this.f25122f = list;
        this.f25123g = b0Var;
        this.f25118b = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Wi.u.a
    public final void a() {
        HashMap<p087dj.f, p190ij.g<?>> arguments = this.f25118b;
        j jVar = this.f25119c;
        jVar.getClass();
        p087dj.b bVar = this.f25121e;
        kotlin.jvm.internal.l.g(arguments, "arguments");
        boolean zO = false;
        if (bVar.equals(Ai.b.f495b)) {
            p190ij.g<?> gVar = arguments.get(p087dj.f.o("value"));
            p190ij.t tVar = gVar instanceof p190ij.t ? (p190ij.t) gVar : null;
            if (tVar != null) {
                T t9 = tVar.f59905a;
                ij.t.a.b bVar2 = t9 instanceof ij.t.a.b ? (ij.t.a.b) t9 : null;
                if (bVar2 != null) {
                    zO = jVar.o(bVar2.f59915a.f59903a);
                }
            }
        }
        if (zO || jVar.o(bVar)) {
            return;
        }
        this.f25122f.add(new Fi.c(this.f25120d.m(), arguments, this.f25123g));
    }
}
