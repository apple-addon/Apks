package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18330b;

    public /* synthetic */ G(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18329a = r2
            r0.f18330b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f18329a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            Vi.Z$a$a r7 = (Vi.Z.a.C0253a) r7
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r7, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0, r0}
            java.lang.Object r6 = r6.f18330b
            java.lang.String r6 = (java.lang.String) r6
            r7.b(r6, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L1c:
            dj.f r7 = (p087dj.f) r7
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            java.lang.Object r6 = r6.f18330b
            Ri.L r6 = (Ri.L) r6
            tj.g<dj.f, java.util.Collection<Ei.a0>> r1 = r6.f18341f
            tj.c$k r1 = (tj.c.k) r1
            java.lang.Object r1 = r1.invoke(r7)
            java.util.Collection r1 = (java.util.Collection) r1
            r0.<init>(r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Iterator r2 = r0.iterator()
        L3f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L65
            java.lang.Object r3 = r2.next()
            r4 = r3
            Ei.a0 r4 = (Ei.a0) r4
            r5 = 2
            java.lang.String r4 = Wi.y.a(r4, r5)
            java.lang.Object r5 = r1.get(r4)
            if (r5 != 0) goto L5f
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r1.put(r4, r5)
        L5f:
            java.util.List r5 = (java.util.List) r5
            r5.add(r3)
            goto L3f
        L65:
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L6d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8f
            java.lang.Object r2 = r1.next()
            java.util.List r2 = (java.util.List) r2
            int r3 = r2.size()
            r4 = 1
            if (r3 == r4) goto L6d
            java.util.Collection r2 = (java.util.Collection) r2
            Ri.K r3 = Ri.K.f18335a
            java.util.Collection r3 = p151gj.p.a(r2, r3)
            r0.removeAll(r2)
            r0.addAll(r3)
            goto L6d
        L8f:
            r6.m(r0, r7)
            Qi.i r6 = r6.f18337b
            Qi.c r7 = r6.f15907a
            Vi.Y r7 = r7.f15890r
            java.util.ArrayList r6 = r7.c(r6, r0)
            java.util.List r6 = p042bi.v.M0(r6)
            java.util.Collection r6 = (java.util.Collection) r6
            return r6
    }
}
