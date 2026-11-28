package hk;

/* JADX INFO: renamed from: hk.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5042y<T> implements java.util.Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gk.r f59376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.T f59377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044bk.c f59378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59380e;

    public C5042y(gk.r r2, hk.T r3, p044bk.c r4) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f59376a = r2
            r1.f59377b = r3
            r1.f59378c = r4
            r2 = 1
            r1.f59379d = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r7 = this;
            boolean r0 = r7.f59380e
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            hk.T r0 = r7.f59377b
            byte r2 = r0.w()
            r3 = 10
            r4 = 1
            r5 = 0
            r6 = 9
            if (r2 != r6) goto L33
            r7.f59380e = r4
            r0.g(r6)
            byte r7 = r0.w()
            if (r7 == r3) goto L32
            byte r7 = r0.w()
            r2 = 8
            if (r7 == r2) goto L2b
            r0.p()
            return r1
        L2b:
            java.lang.String r7 = "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead."
            r2 = 6
            hk.AbstractC5019a.r(r0, r7, r1, r5, r2)
            throw r5
        L32:
            return r1
        L33:
            byte r1 = r0.w()
            if (r1 == r3) goto L3a
            return r4
        L3a:
            boolean r7 = r7.f59380e
            if (r7 != 0) goto L69
            java.lang.String r7 = Re.C1906e.e(r6)
            int r1 = r0.f59330a
            int r2 = r1 + (-1)
            hk.f r3 = r0.f59305h
            int r4 = r3.f59349b
            if (r1 == r4) goto L58
            if (r2 >= 0) goto L4f
            goto L58
        L4f:
            char[] r1 = r3.f59348a
            char r1 = r1[r2]
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L5a
        L58:
            java.lang.String r1 = "EOF"
        L5a:
            java.lang.String r3 = "Expected "
            java.lang.String r4 = ", but had '"
            java.lang.String r6 = "' instead"
            java.lang.String r7 = J3.C1344j.e(r3, r7, r4, r1, r6)
            r1 = 4
            hk.AbstractC5019a.r(r0, r7, r2, r5, r1)
            throw r5
        L69:
            return r4
    }

    @Override // java.util.Iterator
    public final T next() {
            r7 = this;
            boolean r0 = r7.f59379d
            hk.T r4 = r7.f59377b
            if (r0 == 0) goto La
            r0 = 0
            r7.f59379d = r0
            goto Lf
        La:
            r0 = 44
            r4.h(r0)
        Lf:
            hk.U r1 = new hk.U
            hk.a0 r3 = hk.a0.OBJ
            bk.c r0 = r7.f59378c
            dk.e r5 = r0.getDescriptor()
            gk.r r2 = r7.f59376a
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r7 = r1.a0(r0)
            return r7
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
