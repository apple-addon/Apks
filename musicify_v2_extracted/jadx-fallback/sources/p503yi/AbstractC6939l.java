package p503yi;

/* JADX INFO: renamed from: yi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6939l {

    /* JADX INFO: renamed from: yi.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p503yi.AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Field f85755a;

        public a(java.lang.reflect.Field r2) {
                r1 = this;
                java.lang.String r0 = "field"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85755a = r2
                return
        }

        @Override // p503yi.AbstractC6939l
        public final java.lang.String a() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.reflect.Field r3 = r3.f85755a
                java.lang.String r1 = r3.getName()
                java.lang.String r2 = "getName(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r1 = Ni.A.a(r1)
                r0.append(r1)
                java.lang.String r1 = "()"
                r0.append(r1)
                java.lang.Class r3 = r3.getType()
                java.lang.String r1 = "getType(...)"
                kotlin.jvm.internal.l.f(r3, r1)
                java.lang.String r3 = Ki.C1633f.b(r3)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: renamed from: yi.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p503yi.AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f85756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Method f85757b;

        public b(java.lang.reflect.Method r2, java.lang.reflect.Method r3) {
                r1 = this;
                java.lang.String r0 = "getterMethod"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85756a = r2
                r1.f85757b = r3
                return
        }

        @Override // p503yi.AbstractC6939l
        public final java.lang.String a() {
                r0 = this;
                java.lang.reflect.Method r0 = r0.f85756a
                java.lang.String r0 = D0.n.b(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: yi.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p503yi.AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ei.U f85758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Yi.m f85759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final bj.a.c f85760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p021aj.c f85761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p021aj.g f85762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f85763f;

        public c(Ei.U r3, Yi.m r4, bj.a.c r5, p021aj.c r6, p021aj.g r7) {
                r2 = this;
                java.lang.String r0 = "proto"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "nameResolver"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "typeTable"
                kotlin.jvm.internal.l.g(r7, r0)
                r2.<init>()
                r2.f85758a = r3
                r2.f85759b = r4
                r2.f85760c = r5
                r2.f85761d = r6
                r2.f85762e = r7
                int r0 = r5.f36298b
                r1 = 4
                r0 = r0 & r1
                if (r0 != r1) goto L38
                bj.a$b r3 = r5.f36301e
                int r3 = r3.f36289c
                java.lang.String r3 = r6.c(r3)
                bj.a$b r4 = r5.f36301e
                int r4 = r4.f36290d
                java.lang.String r4 = r6.c(r4)
                java.lang.String r3 = r3.concat(r4)
                goto Le6
            L38:
                r5 = 1
                cj.d$a r4 = p065cj.h.b(r4, r6, r7, r5)
                if (r4 == 0) goto Le9
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r7 = r4.f37349a
                java.lang.String r7 = Ni.A.a(r7)
                r5.append(r7)
                Ei.k r7 = r3.d()
                java.lang.String r0 = "getContainingDeclaration(...)"
                kotlin.jvm.internal.l.f(r7, r0)
                Ei.r r0 = r3.getVisibility()
                Ei.q$g r1 = Ei.C1084q.f3455d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                java.lang.String r1 = "$"
                if (r0 == 0) goto L93
                boolean r0 = r7 instanceof p388sj.j
                if (r0 == 0) goto L93
                sj.j r7 = (p388sj.j) r7
                ej.h$f<Yi.b, java.lang.Integer> r3 = p043bj.a.f36269i
                java.lang.String r0 = "classModuleName"
                kotlin.jvm.internal.l.f(r3, r0)
                Yi.b r7 = r7.f75733e
                java.lang.Object r3 = p021aj.e.a(r7, r3)
                java.lang.Integer r3 = (java.lang.Integer) r3
                if (r3 == 0) goto L84
                int r3 = r3.intValue()
                java.lang.String r3 = r6.c(r3)
                goto L86
            L84:
                java.lang.String r3 = "main"
            L86:
                Gj.n r6 = p087dj.g.f56907a
                java.lang.String r7 = "_"
                java.lang.String r3 = r6.f(r3, r7)
                java.lang.String r3 = r1.concat(r3)
                goto Ld5
            L93:
                Ei.r r6 = r3.getVisibility()
                Ei.q$d r0 = Ei.C1084q.f3452a
                boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
                if (r6 == 0) goto Ld3
                boolean r6 = r7 instanceof Ei.I
                if (r6 == 0) goto Ld3
                sj.u r3 = (p388sj.u) r3
                Wi.p r3 = r3.f75784g0
                if (r3 == 0) goto Ld3
                lj.b r6 = r3.f25134c
                if (r6 == 0) goto Ld3
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>(r1)
                lj.b r3 = r3.f25133b
                java.lang.String r3 = r3.d()
                java.lang.String r7 = "getInternalName(...)"
                kotlin.jvm.internal.l.f(r3, r7)
                r7 = 47
                java.lang.String r3 = Gj.A.f0(r7, r3, r3)
                dj.f r3 = p087dj.f.o(r3)
                java.lang.String r3 = r3.e()
                r6.append(r3)
                java.lang.String r3 = r6.toString()
                goto Ld5
            Ld3:
                java.lang.String r3 = ""
            Ld5:
                r5.append(r3)
                java.lang.String r3 = "()"
                r5.append(r3)
                java.lang.String r3 = r4.f37350b
                r5.append(r3)
                java.lang.String r3 = r5.toString()
            Le6:
                r2.f85763f = r3
                return
            Le9:
                yi.h0 r2 = new yi.h0
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "No field signature for property: "
                r4.<init>(r5)
                r4.append(r3)
                java.lang.String r3 = r4.toString()
                r2.<init>(r3)
                throw r2
        }

        @Override // p503yi.AbstractC6939l
        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.f85763f
                return r0
        }
    }

    /* JADX INFO: renamed from: yi.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p503yi.AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p503yi.AbstractC6937j.e f85764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p503yi.AbstractC6937j.e f85765b;

        public d(p503yi.AbstractC6937j.e r1, p503yi.AbstractC6937j.e r2) {
                r0 = this;
                r0.<init>()
                r0.f85764a = r1
                r0.f85765b = r2
                return
        }

        @Override // p503yi.AbstractC6939l
        public final java.lang.String a() {
                r0 = this;
                yi.j$e r0 = r0.f85764a
                java.lang.String r0 = r0.f85748b
                return r0
        }
    }

    public AbstractC6939l() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.lang.String a();
}
