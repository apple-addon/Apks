package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f75774b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f75773a = r2
            r0.f75774b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f75773a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            java.lang.Object r12 = r12.f75774b
            java.util.List r12 = (java.util.List) r12
            r12.get(r13)
            r12 = 0
            return r12
        L14:
            dj.f r13 = (p087dj.f) r13
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r12 = r12.f75774b
            sj.q$b r12 = (sj.q.b) r12
            java.lang.Object r0 = r12.f75763c
            java.lang.Object r13 = r0.get(r13)
            byte[] r13 = (byte[]) r13
            if (r13 != 0) goto L2a
            goto L42
        L2a:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r13)
            sj.q r12 = r12.f75769i
            qj.n r13 = r12.f75756b
            qj.l r13 = r13.f74461a
            ej.f r13 = r13.f74455p
            Yi.q$a r1 = Yi.q.f27334M
            ej.p r13 = r1.c(r0, r13)
            r6 = r13
            Yi.q r6 = (Yi.q) r6
            if (r6 != 0) goto L45
        L42:
            r12 = 0
            goto L112
        L45:
            qj.n r12 = r12.f75756b
            qj.E r12 = r12.f74469i
            r12.getClass()
            java.lang.String r13 = "proto"
            kotlin.jvm.internal.l.g(r6, r13)
            java.util.List<Yi.a> r13 = r6.l
            java.lang.String r0 = "getAnnotationList(...)"
            kotlin.jvm.internal.l.f(r13, r0)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r13, r1)
            r0.<init>(r1)
            java.util.Iterator r13 = r13.iterator()
        L69:
            boolean r1 = r13.hasNext()
            qj.n r11 = r12.f74386a
            if (r1 == 0) goto L86
            java.lang.Object r1 = r13.next()
            Yi.a r1 = (Yi.a) r1
            kotlin.jvm.internal.l.d(r1)
            aj.c r2 = r11.f74462b
            qj.f r3 = r12.f74387b
            Fi.c r1 = r3.a(r1, r2)
            r0.add(r1)
            goto L69
        L86:
            boolean r12 = r0.isEmpty()
            if (r12 == 0) goto L90
            Fi.g$a$a r12 = Fi.g.a.f4448a
        L8e:
            r3 = r12
            goto L96
        L90:
            Fi.h r12 = new Fi.h
            r12.<init>(r0)
            goto L8e
        L96:
            aj.b$b r12 = p021aj.b.f29153d
            int r13 = r6.f27338d
            java.lang.Object r12 = r12.c(r13)
            Yi.w r12 = (Yi.w) r12
            Ei.p r5 = p348qj.J.a(r12)
            sj.w r0 = new sj.w
            qj.l r12 = r11.f74461a
            tj.c r1 = r12.f74441a
            int r12 = r6.f27339e
            aj.c r13 = r11.f74462b
            dj.f r4 = p348qj.F.b(r13, r12)
            aj.g r8 = r11.f74464d
            Ei.k r2 = r11.f74463c
            aj.c r7 = r11.f74462b
            aj.h r9 = r11.f74465e
            Wi.p r10 = r11.f74467g
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.util.List<Yi.r> r12 = r6.f27340f
            java.lang.String r13 = "getTypeParameterList(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            qj.n r12 = p348qj.C6251n.b(r11, r0, r12)
            qj.N r12 = r12.f74468h
            java.util.List r13 = r12.b()
            int r1 = r6.f27337c
            r2 = r1 & 4
            r3 = 4
            if (r2 != r3) goto Ldf
            Yi.p r1 = r6.f27341g
            java.lang.String r2 = "getUnderlyingType(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            goto Lea
        Ldf:
            r2 = 8
            r1 = r1 & r2
            if (r1 != r2) goto L11b
            int r1 = r6.f27342h
            Yi.p r1 = r8.a(r1)
        Lea:
            r2 = 0
            uj.H r1 = r12.d(r1, r2)
            int r3 = r6.f27337c
            r4 = r3 & 16
            r5 = 16
            if (r4 != r5) goto Lff
            Yi.p r3 = r6.f27343j
            java.lang.String r4 = "getExpandedType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            goto L10a
        Lff:
            r4 = 32
            r3 = r3 & r4
            if (r3 != r4) goto L113
            int r3 = r6.f27344k
            Yi.p r3 = r8.a(r3)
        L10a:
            uj.H r12 = r12.d(r3, r2)
            r0.N0(r13, r1, r12)
            r12 = r0
        L112:
            return r12
        L113:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "No expandedType in ProtoBuf.TypeAlias"
            r12.<init>(r13)
            throw r12
        L11b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "No underlyingType in ProtoBuf.TypeAlias"
            r12.<init>(r13)
            throw r12
    }
}
