package p044bk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends fk.AbstractC4957b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.d<T> f36350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<? extends java.lang.annotation.Annotation> f36351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f36352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Map<p445vi.d<? extends T>, p044bk.c<? extends T>> f36353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f36354e;

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public g(p445vi.d r4, p445vi.d[] r5, p044bk.c[] r6, java.lang.annotation.Annotation[] r7) {
            r3 = this;
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r3.f36350a = r4
            bi.x r0 = p042bi.x.f36258a
            r3.f36351b = r0
            ai.m r0 = p020ai.m.PUBLICATION
            K.K0 r1 = new K.K0
            r2 = 2
            r1.<init>(r3, r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            r3.f36352c = r0
            int r0 = r5.length
            int r1 = r6.length
            if (r0 != r1) goto Le3
            java.util.ArrayList r4 = p042bi.n.s0(r5, r6)
            java.util.Map r4 = p042bi.H.y(r4)
            r3.f36353d = r4
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L39:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto La3
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r0 = r6.getValue()
            bk.c r0 = (p044bk.c) r0
            dk.e r0 = r0.getDescriptor()
            java.lang.String r0 = r0.h()
            java.lang.Object r1 = r5.get(r0)
            if (r1 != 0) goto L5c
            r5.containsKey(r0)
        L5c:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r1 != 0) goto L64
            r5.put(r0, r6)
            goto L39
        L64:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Multiple sealed subclasses of '"
            r5.<init>(r7)
            vi.d<T> r3 = r3.f36350a
            r5.append(r3)
            java.lang.String r3 = "' have the same serial name '"
            r5.append(r3)
            r5.append(r0)
            java.lang.String r3 = "': '"
            r5.append(r3)
            java.lang.Object r3 = r1.getKey()
            r5.append(r3)
            java.lang.String r3 = "', '"
            r5.append(r3)
            java.lang.Object r3 = r6.getKey()
            r5.append(r3)
            r3 = 39
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        La3:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            int r6 = r5.size()
            int r6 = p042bi.G.n(r6)
            r4.<init>(r6)
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        Lba:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lda
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r0 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getValue()
            bk.c r6 = (p044bk.c) r6
            r4.put(r0, r6)
            goto Lba
        Lda:
            r3.f36354e = r4
            java.util.List r4 = p242la.C5335f0.d(r7)
            r3.f36351b = r4
            return
        Le3:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "All subclasses of sealed class "
            r5.<init>(r6)
            java.lang.String r4 = r4.i()
            r5.append(r4)
            java.lang.String r4 = " should be marked @Serializable"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // fk.AbstractC4957b
    public final p044bk.b<T> a(ek.a r2, java.lang.String r3) {
            r1 = this;
            java.util.LinkedHashMap r0 = r1.f36354e
            java.lang.Object r0 = r0.get(r3)
            bk.c r0 = (p044bk.c) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            de.f r2 = r2.a()
            vi.d r1 = r1.c()
            bk.b r1 = r2.R0(r3, r1)
            return r1
    }

    @Override // fk.AbstractC4957b
    public final p044bk.j<T> b(ek.d r3, T r4) {
            r2 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Class r0 = r4.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            java.util.Map<vi.d<? extends T>, bk.c<? extends T>> r1 = r2.f36353d
            java.lang.Object r0 = r1.get(r0)
            bk.c r0 = (p044bk.c) r0
            if (r0 == 0) goto L1f
            goto L23
        L1f:
            bk.j r0 = super.b(r3, r4)
        L23:
            if (r0 == 0) goto L26
            return r0
        L26:
            r2 = 0
            return r2
    }

    @Override // fk.AbstractC4957b
    public final p445vi.d<T> c() {
            r0 = this;
            vi.d<T> r0 = r0.f36350a
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            java.lang.Object r0 = r0.f36352c
            java.lang.Object r0 = r0.getValue()
            dk.e r0 = (p088dk.e) r0
            return r0
    }
}
