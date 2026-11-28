package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends p082de.AbstractC4927f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends vj.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final vj.e.a f77904b = null;

        static {
                vj.e$a r0 = new vj.e$a
                r0.<init>()
                vj.e.a.f77904b = r0
                return
        }
    }

    public e() {
            r1 = this;
            r0 = 29
            r1.<init>(r0)
            return
    }

    public static p426uj.H i1(p426uj.H r11) {
            uj.Y r0 = r11.n0()
            boolean r1 = r0 instanceof p170hj.c
            r2 = 10
            r3 = 0
            if (r1 == 0) goto L80
            hj.c r0 = (p170hj.c) r0
            uj.d0 r1 = r0.f59258a
            uj.p0 r4 = r1.c()
            uj.p0 r5 = p426uj.p0.IN_VARIANCE
            if (r4 != r5) goto L18
            goto L19
        L18:
            r1 = r3
        L19:
            if (r1 == 0) goto L27
            uj.z r1 = r1.getType()
            if (r1 == 0) goto L27
            uj.o0 r1 = r1.K0()
            r7 = r1
            goto L28
        L27:
            r7 = r3
        L28:
            vj.m r1 = r0.f59259b
            if (r1 != 0) goto L69
            java.util.Collection r1 = r0.b()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r4 = new java.util.ArrayList
            int r2 = p042bi.p.A(r1, r2)
            r4.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L3f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L53
            java.lang.Object r2 = r1.next()
            uj.z r2 = (p426uj.AbstractC6333z) r2
            uj.o0 r2 = r2.K0()
            r4.add(r2)
            goto L3f
        L53:
            vj.m r1 = new vj.m
            java.lang.String r2 = "projection"
            uj.d0 r5 = r0.f59258a
            kotlin.jvm.internal.l.g(r5, r2)
            vj.k r2 = new vj.k
            r6 = 0
            r2.<init>(r4, r6)
            r4 = 8
            r1.<init>(r5, r2, r3, r4)
            r0.f59259b = r1
        L69:
            vj.i r4 = new vj.i
            xj.b r5 = p484xj.b.FOR_SUBTYPING
            vj.m r6 = r0.f59259b
            kotlin.jvm.internal.l.d(r6)
            uj.W r8 = r11.U()
            boolean r9 = r11.I0()
            r10 = 32
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        L80:
            boolean r1 = r0 instanceof p190ij.s
            if (r1 != 0) goto Ldc
            boolean r1 = r0 instanceof p426uj.C6332y
            if (r1 == 0) goto Ldb
            boolean r1 = r11.I0()
            if (r1 == 0) goto Ldb
            uj.y r0 = (p426uj.C6332y) r0
            java.util.LinkedHashSet<uj.z> r11 = r0.f77086b
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = p042bi.p.A(r11, r2)
            r1.<init>(r2)
            java.util.Iterator r11 = r11.iterator()
            r2 = 0
        La0:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto Lb5
            java.lang.Object r2 = r11.next()
            uj.z r2 = (p426uj.AbstractC6333z) r2
            uj.o0 r2 = D1.c.t(r2)
            r1.add(r2)
            r2 = 1
            goto La0
        Lb5:
            if (r2 != 0) goto Lb8
            goto Ld3
        Lb8:
            uj.z r11 = r0.f77085a
            if (r11 == 0) goto Lc0
            uj.o0 r3 = D1.c.t(r11)
        Lc0:
            r1.isEmpty()
            java.util.LinkedHashSet r11 = new java.util.LinkedHashSet
            r11.<init>(r1)
            r11.hashCode()
            uj.y r1 = new uj.y
            r1.<init>(r11)
            r1.f77085a = r3
            r3 = r1
        Ld3:
            if (r3 != 0) goto Ld6
            goto Ld7
        Ld6:
            r0 = r3
        Ld7:
            uj.H r11 = r0.f()
        Ldb:
            return r11
        Ldc:
            ij.s r0 = (p190ij.s) r0
            r0.getClass()
            java.util.ArrayList r11 = new java.util.ArrayList
            p042bi.p.A(r3, r2)
            throw r3
    }

    public final p426uj.o0 h1(p484xj.f r9) {
            r8 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r9, r0)
            boolean r0 = r9 instanceof p426uj.AbstractC6333z
            if (r0 == 0) goto L60
            uj.z r9 = (p426uj.AbstractC6333z) r9
            uj.o0 r9 = r9.K0()
            boolean r0 = r9 instanceof p426uj.H
            if (r0 == 0) goto L1b
            r0 = r9
            uj.H r0 = (p426uj.H) r0
            uj.H r0 = i1(r0)
            goto L39
        L1b:
            boolean r0 = r9 instanceof p426uj.AbstractC6327t
            if (r0 == 0) goto L5a
            r0 = r9
            uj.t r0 = (p426uj.AbstractC6327t) r0
            uj.H r1 = r0.f77077b
            uj.H r2 = i1(r1)
            uj.H r0 = r0.f77078c
            uj.H r3 = i1(r0)
            if (r2 != r1) goto L35
            if (r3 == r0) goto L33
            goto L35
        L33:
            r0 = r9
            goto L39
        L35:
            uj.o0 r0 = p426uj.C.a(r2, r3)
        L39:
            vj.f r1 = new vj.f
            java.lang.String r6 = "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;"
            r7 = 0
            r2 = 1
            java.lang.Class<vj.e> r4 = vj.e.class
            java.lang.String r5 = "prepareType"
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            uj.z r8 = P0.o.j(r9)
            if (r8 == 0) goto L54
            java.lang.Object r8 = r1.invoke(r8)
            uj.z r8 = (p426uj.AbstractC6333z) r8
            goto L55
        L54:
            r8 = 0
        L55:
            uj.o0 r8 = P0.o.p(r0, r8)
            return r8
        L5a:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L60:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Failed requirement."
            r8.<init>(r9)
            throw r8
    }
}
