package p063ch;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final java.util.List<p326pg.a<?>> a(com.google.firebase.components.ComponentRegistrar r10) {
            r9 = this;
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List r10 = r10.getComponents()
            java.util.Iterator r10 = r10.iterator()
        Ld:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r10.next()
            pg.a r0 = (p326pg.a) r0
            java.lang.String r2 = r0.f68555a
            if (r2 == 0) goto L32
            D9.l r7 = new D9.l
            r7.<init>(r2, r0)
            pg.a r1 = new pg.a
            int r6 = r0.f68559e
            java.util.Set<java.lang.Class<?>> r8 = r0.f68561g
            java.util.Set<pg.u<? super T>> r3 = r0.f68556b
            java.util.Set<pg.k> r4 = r0.f68557c
            int r5 = r0.f68558d
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0 = r1
        L32:
            r9.add(r0)
            goto Ld
        L36:
            return r9
    }
}
