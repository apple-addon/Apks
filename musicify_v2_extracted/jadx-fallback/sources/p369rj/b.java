package p369rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Bi.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p369rj.d f75150b;

    public b() {
            r1 = this;
            r1.<init>()
            rj.d r0 = new rj.d
            r0.<init>()
            r1.f75150b = r0
            return
    }

    @Override // Bi.b
    public final Ei.M a(p408tj.c r15, Ei.D r16, java.lang.Iterable r17, Gi.c r18, Gi.a r19, boolean r20) {
            r14 = this;
            r2 = r16
            java.lang.String r0 = "builtInsModule"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "classDescriptorFactories"
            r6 = r17
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "platformDependentDeclarationFilter"
            r9 = r18
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "additionalClassPartsProvider"
            r8 = r19
            kotlin.jvm.internal.l.g(r8, r0)
            java.util.Set<dj.c> r0 = Bi.s.f1492q
            b0.A1 r3 = new b0.A1
            rj.d r14 = r14.f75150b
            r3.<init>(r14)
            java.lang.String r14 = "packageFqNames"
            kotlin.jvm.internal.l.g(r0, r14)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r14 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r0, r4)
            r14.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L3b:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L6c
            java.lang.Object r4 = r0.next()
            dj.c r4 = (p087dj.c) r4
            rj.a r5 = p369rj.a.f75149m
            r5.getClass()
            java.lang.String r5 = p369rj.a.a(r4)
            java.lang.Object r7 = r3.invoke(r5)
            java.io.InputStream r7 = (java.io.InputStream) r7
            if (r7 == 0) goto L60
            rj.c r4 = rj.c.a.a(r4, r15, r2, r7)
            r14.add(r4)
            goto L3b
        L60:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Resource not found in classpath: "
            java.lang.String r0 = A.b.e(r0, r5)
            r14.<init>(r0)
            throw r14
        L6c:
            Ei.M r5 = new Ei.M
            r5.<init>(r14)
            Ei.H r7 = new Ei.H
            r7.<init>(r15, r2)
            qj.l r0 = new qj.l
            com.google.android.gms.internal.cast.B0 r3 = new com.google.android.gms.internal.cast.B0
            r3.<init>(r5)
            qj.e r4 = new qj.e
            rj.a r10 = p369rj.a.f75149m
            r4.<init>(r2, r7, r10)
            W.K r12 = new W.K
            r12.<init>(r15)
            ej.f r10 = r10.f68615a
            r11 = 0
            r13 = 851968(0xd0000, float:1.193861E-39)
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.util.Iterator r14 = r14.iterator()
        L96:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto La6
            java.lang.Object r1 = r14.next()
            rj.c r1 = (p369rj.c) r1
            r1.N0(r0)
            goto L96
        La6:
            return r5
    }
}
