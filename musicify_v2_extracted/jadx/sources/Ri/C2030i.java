package Ri;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.b0;
import Ei.g0;
import Ei.n0;
import Ui.InterfaceC2500a;
import Ui.InterfaceC2501b;
import com.apple.android.music.library3.X0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p190ij.C5078a;
import p426uj.AbstractC6333z;
import p426uj.d0;
import p426uj.l0;
import p426uj.p0;

/* JADX INFO: renamed from: Ri.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2030i implements Pi.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f18387i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qi.i f18388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2500a f18389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.j f18390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i f18391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ti.a f18392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.i f18393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f18395h;

    static {
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(C2030i.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        f18387i = new p445vi.l[]{h3.g(xVar), H4.a.c(C2030i.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, h3), H4.a.c(C2030i.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, h3)};
    }

    public C2030i(Qi.i c10, InterfaceC2500a javaAnnotation, boolean z10) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(javaAnnotation, "javaAnnotation");
        this.f18388a = c10;
        this.f18389b = javaAnnotation;
        Qi.c cVar = c10.f15907a;
        p408tj.c cVar2 = cVar.f15874a;
        C2027f c2027f = new C2027f(this, 0);
        cVar2.getClass();
        this.f18390c = new tj.c.f(cVar2, c2027f);
        C2028g c2028g = new C2028g(this, 0);
        cVar2.getClass();
        this.f18391d = new tj.c.h(cVar2, c2028g);
        this.f18392e = cVar.f15883j.a(javaAnnotation);
        C2029h c2029h = new C2029h(this, 0);
        cVar2.getClass();
        this.f18393f = new tj.c.h(cVar2, c2029h);
        this.f18394g = false;
        this.f18395h = z10;
    }

    @Override // Fi.b
    public final Map<p087dj.f, p190ij.g<?>> a() {
        return (Map) D1.v.f(this.f18393f, f18387i[2]);
    }

    @Override // Pi.g
    public final boolean b() {
        return this.f18394g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Fi.b
    public final p087dj.c c() {
        p445vi.l<Object> p8 = f18387i[0];
        p408tj.j jVar = this.f18390c;
        kotlin.jvm.internal.l.g(jVar, "<this>");
        kotlin.jvm.internal.l.g(p8, "p");
        return (p087dj.c) jVar.invoke();
    }

    public final p190ij.g<?> d(InterfaceC2501b interfaceC2501b) {
        AbstractC6333z abstractC6333zI;
        if (interfaceC2501b instanceof Ui.o) {
            return p190ij.h.f59906a.b(null, ((Ui.o) interfaceC2501b).getValue());
        }
        if (interfaceC2501b instanceof Ui.m) {
            Ui.m mVar = (Ui.m) interfaceC2501b;
            return new p190ij.j(mVar.c(), mVar.d());
        }
        boolean z10 = interfaceC2501b instanceof Ui.e;
        Qi.i iVar = this.f18388a;
        if (z10) {
            Ui.e eVar = (Ui.e) interfaceC2501b;
            p087dj.f name = eVar.getName();
            if (name == null) {
                name = Ni.B.f13454b;
            }
            kotlin.jvm.internal.l.d(name);
            ArrayList arrayListB = eVar.b();
            if (!p133g1.c.l((p426uj.H) D1.v.f(this.f18391d, f18387i[1]))) {
                InterfaceC1072e interfaceC1072eD = p232kj.d.d(this);
                kotlin.jvm.internal.l.d(interfaceC1072eD);
                n0 n0VarL = L0.a.l(name, interfaceC1072eD);
                if (n0VarL == null || (abstractC6333zI = n0VarL.getType()) == null) {
                    abstractC6333zI = iVar.f15907a.f15887o.f6405d.i(p0.INVARIANT, wj.l.c(wj.k.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
                }
                ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListB, 10));
                Iterator it = arrayListB.iterator();
                while (it.hasNext()) {
                    p190ij.g<?> gVarD = d((InterfaceC2501b) it.next());
                    if (gVarD == null) {
                        gVarD = new p190ij.v(null);
                    }
                    arrayList.add(gVarD);
                }
                return new p190ij.y(arrayList, abstractC6333zI);
            }
        } else {
            if (interfaceC2501b instanceof Ui.c) {
                return new C5078a(new C2030i(iVar, ((Ui.c) interfaceC2501b).getAnnotation(), false));
            }
            if (interfaceC2501b instanceof Ui.h) {
                AbstractC6333z abstractC6333zD = iVar.f15910d.d(((Ui.h) interfaceC2501b).a(), X0.h(l0.COMMON, false, null, 7));
                if (!p133g1.c.l(abstractC6333zD)) {
                    AbstractC6333z type = abstractC6333zD;
                    int i10 = 0;
                    while (Bi.m.z(type)) {
                        type = ((d0) p042bi.v.z0(type.y())).getType();
                        i10++;
                    }
                    InterfaceC1075h interfaceC1075hD = type.n0().d();
                    if (interfaceC1075hD instanceof InterfaceC1072e) {
                        p087dj.b bVarF = p232kj.d.f(interfaceC1075hD);
                        return bVarF == null ? new p190ij.t(new ij.t.a.C0711a(abstractC6333zD)) : new p190ij.t(bVarF, i10);
                    }
                    if (interfaceC1075hD instanceof g0) {
                        p087dj.c cVarG = Bi.s.a.f1519a.g();
                        return new p190ij.t(new p087dj.b(cVarG.b(), cVarG.f56897a.f()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // Fi.b
    public final AbstractC6333z getType() {
        return (p426uj.H) D1.v.f(this.f18391d, f18387i[1]);
    }

    @Override // Fi.b
    public final b0 h() {
        return this.f18392e;
    }

    public final String toString() {
        return p130fj.n.f58189a.x(this, null);
    }
}
