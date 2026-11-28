package fk;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class U<Key, Value, Collection, Builder extends java.util.Map<Key, Value>> extends fk.AbstractC4955a<java.util.Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044bk.c<Key> f58285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044bk.c<Value> f58286b;

    public U(p044bk.c r1, p044bk.c r2) {
            r0 = this;
            r0.<init>()
            r0.f58285a = r1
            r0.f58286b = r2
            return
    }

    @Override // fk.AbstractC4955a
    public final void f(ek.a r5, int r6, java.lang.Object r7) {
            r4 = this;
            java.util.Map r7 = (java.util.Map) r7
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r7, r0)
            dk.e r0 = r4.getDescriptor()
            bk.c<Key> r1 = r4.f58285a
            r2 = 0
            java.lang.Object r0 = r5.i0(r0, r6, r1, r2)
            dk.e r1 = r4.getDescriptor()
            int r1 = r5.v0(r1)
            int r3 = r6 + 1
            if (r1 != r3) goto L4b
            boolean r6 = r7.containsKey(r0)
            bk.c<Value> r3 = r4.f58286b
            if (r6 == 0) goto L3f
            dk.e r6 = r3.getDescriptor()
            dk.i r6 = r6.getKind()
            boolean r6 = r6 instanceof p088dk.d
            if (r6 != 0) goto L3f
            dk.e r4 = r4.getDescriptor()
            java.lang.Object r6 = p042bi.H.q(r0, r7)
            java.lang.Object r4 = r5.i0(r4, r1, r3, r6)
            goto L47
        L3f:
            dk.e r4 = r4.getDescriptor()
            java.lang.Object r4 = r5.i0(r4, r1, r3, r2)
        L47:
            r7.put(r0, r4)
            return
        L4b:
            java.lang.String r4 = "Value must follow key in a map, index for key: "
            java.lang.String r5 = ", returned index for value: "
            java.lang.String r4 = J3.r.d(r6, r1, r4, r5)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    @Override // p044bk.j
    public final void serialize(ek.d r8, Collection r9) {
            r7 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r8, r0)
            r7.d(r9)
            dk.e r0 = r7.getDescriptor()
            ek.b r8 = r8.t(r0)
            java.util.Iterator r9 = r7.c(r9)
            r1 = 0
        L15:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r9.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            dk.e r4 = r7.getDescriptor()
            int r5 = r1 + 1
            bk.c<Key> r6 = r7.f58285a
            r8.v(r4, r1, r6, r3)
            dk.e r3 = r7.getDescriptor()
            int r1 = r1 + 2
            bk.c<Value> r4 = r7.f58286b
            r8.v(r3, r5, r4, r2)
            goto L15
        L40:
            r8.c(r0)
            return
    }
}
