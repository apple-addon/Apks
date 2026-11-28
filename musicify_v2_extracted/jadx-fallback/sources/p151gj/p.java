package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static final <H> java.util.Collection<H> a(java.util.Collection<? extends H> r8, p308oi.l<? super H, ? extends Ei.InterfaceC1068a> r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            int r0 = r8.size()
            r1 = 1
            if (r0 > r1) goto Ld
            return r8
        Ld:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>(r8)
            Dj.e r8 = new Dj.e
            r8.<init>()
        L17:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L81
            java.lang.Object r2 = p042bi.v.b0(r0)
            Dj.e r3 = new Dj.e
            r3.<init>()
            Vi.G r4 = new Vi.G
            r5 = 2
            r4.<init>(r3, r5)
            java.util.ArrayList r2 = p151gj.l.g(r2, r0, r9, r4)
            int r4 = r2.size()
            if (r4 != r1) goto L49
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L49
            java.lang.Object r2 = p042bi.v.y0(r2)
            java.lang.String r3 = "single(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r8.add(r2)
            goto L17
        L49:
            java.lang.Object r4 = p151gj.l.s(r2, r9)
            java.lang.Object r5 = r9.invoke(r4)
            Ei.a r5 = (Ei.InterfaceC1068a) r5
            java.util.Iterator r2 = r2.iterator()
        L57:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L74
            java.lang.Object r6 = r2.next()
            kotlin.jvm.internal.l.d(r6)
            java.lang.Object r7 = r9.invoke(r6)
            Ei.a r7 = (Ei.InterfaceC1068a) r7
            boolean r7 = p151gj.l.k(r5, r7)
            if (r7 != 0) goto L57
            r3.add(r6)
            goto L57
        L74:
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L7d
            r8.addAll(r3)
        L7d:
            r8.add(r4)
            goto L17
        L81:
            return r8
    }
}
