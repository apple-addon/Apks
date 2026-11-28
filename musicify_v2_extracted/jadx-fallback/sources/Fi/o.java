package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Fi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fi.g f4461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.j0 f4462b;

    public o() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public o(Fi.g r1, p426uj.j0 r2) {
            r0 = this;
            r0.<init>()
            r0.f4461a = r1
            r0.f4462b = r2
            return
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.j0 r0 = r1.f4462b
            java.lang.Object r0 = r0.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1a
            Fi.g r1 = r1.f4461a
            boolean r1 = r1.c0(r2)
            return r1
        L1a:
            r1 = 0
            return r1
    }

    @Override // Fi.g
    public final boolean isEmpty() {
            r4 = this;
            Fi.g r0 = r4.f4461a
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L11
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L11
            goto L36
        L11:
            java.util.Iterator r0 = r0.iterator()
        L15:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            Fi.b r1 = (Fi.b) r1
            dj.c r1 = r1.c()
            if (r1 == 0) goto L15
            uj.j0 r3 = r4.f4462b
            java.lang.Object r1 = r3.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L15
            r2 = 1
        L36:
            return r2
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<Fi.b> iterator() {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Fi.g r1 = r5.f4461a
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object r2 = r1.next()
            r3 = r2
            Fi.b r3 = (Fi.b) r3
            dj.c r3 = r3.c()
            if (r3 == 0) goto Lb
            uj.j0 r4 = r5.f4462b
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lb
            r0.add(r2)
            goto Lb
        L30:
            java.util.Iterator r5 = r0.iterator()
            return r5
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.j0 r0 = r1.f4462b
            java.lang.Object r0 = r0.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1a
            Fi.g r1 = r1.f4461a
            Fi.b r1 = r1.x(r2)
            return r1
        L1a:
            r1 = 0
            return r1
    }
}
