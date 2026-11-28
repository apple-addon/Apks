package Wi;

import Ei.C1087u;
import Ei.H;
import Ei.b0;
import Ei.n0;
import Hi.N;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p190ij.C5078a;
import p348qj.C6243f;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends e<Fi.b, p190ij.g<?>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f25100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f25101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C6243f f25102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p065cj.e f25103f;

    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements u.a {

        /* JADX INFO: renamed from: Wi.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0263a implements u.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ k f25105a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f25106b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ a f25107c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p087dj.f f25108d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ ArrayList<Fi.b> f25109e;

            public C0263a(k kVar, a aVar, p087dj.f fVar, ArrayList arrayList) {
                this.f25106b = kVar;
                this.f25107c = aVar;
                this.f25108d = fVar;
                this.f25109e = arrayList;
                this.f25105a = kVar;
            }

            @Override // Wi.u.a
            public final void a() {
                this.f25106b.a();
                C5078a c5078a = new C5078a((Fi.b) p042bi.v.z0(this.f25109e));
                ((k) this.f25107c).f25118b.put(this.f25108d, c5078a);
            }

            @Override // Wi.u.a
            public final void b(p087dj.f fVar, p190ij.f fVar2) {
                this.f25105a.b(fVar, fVar2);
            }

            @Override // Wi.u.a
            public final void c(p087dj.f fVar, Object obj) {
                this.f25105a.c(fVar, obj);
            }

            @Override // Wi.u.a
            public final void d(p087dj.f fVar, p087dj.b bVar, p087dj.f fVar2) {
                this.f25105a.d(fVar, bVar, fVar2);
            }

            @Override // Wi.u.a
            public final u.a e(p087dj.b bVar, p087dj.f fVar) {
                return this.f25105a.e(bVar, fVar);
            }

            @Override // Wi.u.a
            public final u.b f(p087dj.f fVar) {
                return this.f25105a.f(fVar);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements u.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<p190ij.g<?>> f25110a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f25111b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p087dj.f f25112c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a f25113d;

            /* JADX INFO: renamed from: Wi.j$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0264a implements u.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ k f25114a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ k f25115b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ b f25116c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ ArrayList<Fi.b> f25117d;

                public C0264a(k kVar, b bVar, ArrayList arrayList) {
                    this.f25115b = kVar;
                    this.f25116c = bVar;
                    this.f25117d = arrayList;
                    this.f25114a = kVar;
                }

                @Override // Wi.u.a
                public final void a() {
                    this.f25115b.a();
                    this.f25116c.f25110a.add(new C5078a((Fi.b) p042bi.v.z0(this.f25117d)));
                }

                @Override // Wi.u.a
                public final void b(p087dj.f fVar, p190ij.f fVar2) {
                    this.f25114a.b(fVar, fVar2);
                }

                @Override // Wi.u.a
                public final void c(p087dj.f fVar, Object obj) {
                    this.f25114a.c(fVar, obj);
                }

                @Override // Wi.u.a
                public final void d(p087dj.f fVar, p087dj.b bVar, p087dj.f fVar2) {
                    this.f25114a.d(fVar, bVar, fVar2);
                }

                @Override // Wi.u.a
                public final u.a e(p087dj.b bVar, p087dj.f fVar) {
                    return this.f25114a.e(bVar, fVar);
                }

                @Override // Wi.u.a
                public final u.b f(p087dj.f fVar) {
                    return this.f25114a.f(fVar);
                }
            }

            public b(j jVar, p087dj.f fVar, a aVar) {
                this.f25111b = jVar;
                this.f25112c = fVar;
                this.f25113d = aVar;
            }

            @Override // Wi.u.b
            public final void a() {
                ArrayList<p190ij.g<?>> elements = this.f25110a;
                k kVar = (k) this.f25113d;
                kVar.getClass();
                kotlin.jvm.internal.l.g(elements, "elements");
                p087dj.f fVar = this.f25112c;
                n0 n0VarL = L0.a.l(fVar, kVar.f25120d);
                if (n0VarL != null) {
                    HashMap<p087dj.f, p190ij.g<?>> map = kVar.f25118b;
                    List listH = B3.h.h(elements);
                    AbstractC6333z type = n0VarL.getType();
                    kotlin.jvm.internal.l.f(type, "getType(...)");
                    map.put(fVar, new p190ij.y(listH, type));
                    return;
                }
                if (kVar.f25119c.o(kVar.f25121e) && kotlin.jvm.internal.l.c(fVar.e(), "value")) {
                    ArrayList arrayList = new ArrayList();
                    for (p190ij.g<?> gVar : elements) {
                        if (gVar instanceof C5078a) {
                            arrayList.add(gVar);
                        }
                    }
                    List<Fi.b> list = kVar.f25122f;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        list.add((Fi.b) ((C5078a) it.next()).f59905a);
                    }
                }
            }

            @Override // Wi.u.b
            public final void b(p190ij.f fVar) {
                this.f25110a.add(new p190ij.t(new ij.t.a.b(fVar)));
            }

            @Override // Wi.u.b
            public final u.a c(p087dj.b bVar) {
                ArrayList arrayList = new ArrayList();
                return new C0264a(this.f25111b.p(bVar, b0.f3431a, arrayList), this, arrayList);
            }

            @Override // Wi.u.b
            public final void d(Object obj) {
                this.f25110a.add(j.t(this.f25111b, this.f25112c, obj));
            }

            @Override // Wi.u.b
            public final void e(p087dj.b bVar, p087dj.f fVar) {
                this.f25110a.add(new p190ij.j(bVar, fVar));
            }
        }

        public a() {
        }

        @Override // Wi.u.a
        public final void b(p087dj.f fVar, p190ij.f fVar2) {
            ((k) this).f25118b.put(fVar, new p190ij.t(new ij.t.a.b(fVar2)));
        }

        @Override // Wi.u.a
        public final void c(p087dj.f fVar, Object obj) {
            ((k) this).f25118b.put(fVar, j.t(j.this, fVar, obj));
        }

        @Override // Wi.u.a
        public final void d(p087dj.f fVar, p087dj.b bVar, p087dj.f fVar2) {
            ((k) this).f25118b.put(fVar, new p190ij.j(bVar, fVar2));
        }

        @Override // Wi.u.a
        public final u.a e(p087dj.b bVar, p087dj.f fVar) {
            ArrayList arrayList = new ArrayList();
            return new C0263a(j.this.p(bVar, b0.f3431a, arrayList), this, fVar, arrayList);
        }

        @Override // Wi.u.a
        public final u.b f(p087dj.f fVar) {
            return new b(j.this, fVar, this);
        }
    }

    public j(N n10, H h3, p408tj.c cVar, Ji.g gVar) {
        super(cVar, gVar);
        this.f25100c = n10;
        this.f25101d = h3;
        this.f25102e = new C6243f(n10, h3);
        this.f25103f = p065cj.e.f37353g;
    }

    public static final p190ij.g t(j jVar, p087dj.f fVar, Object obj) {
        p190ij.g gVarB = p190ij.h.f59906a.b(jVar.f25100c, obj);
        if (gVarB != null) {
            return gVarB;
        }
        String message = "Unsupported annotation argument: " + fVar;
        kotlin.jvm.internal.l.g(message, "message");
        return new ij.k.a(message);
    }

    @Override // Wi.f
    public final k p(p087dj.b bVar, b0 b0Var, List result) {
        kotlin.jvm.internal.l.g(result, "result");
        return new k(this, C1087u.c(this.f25100c, bVar, this.f25101d), bVar, result, b0Var);
    }
}
