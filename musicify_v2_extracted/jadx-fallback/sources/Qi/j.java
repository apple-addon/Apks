package Qi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Qi.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qi.i f15911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.InterfaceC1079l f15912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f15914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.h<Ui.x, Ri.V> f15915e;

    public j(Qi.i r2, Ei.InterfaceC1079l r3, Ui.y r4, int r5) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "typeParameterOwner"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f15911a = r2
            r1.f15912b = r3
            r1.f15913c = r5
            java.util.ArrayList r2 = r4.getTypeParameters()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
            r4 = 0
        L21:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L36
            int r5 = r4 + 1
            java.lang.Object r0 = r2.next()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.put(r0, r4)
            r4 = r5
            goto L21
        L36:
            r1.f15914d = r3
            Qi.i r2 = r1.f15911a
            Qi.c r2 = r2.f15907a
            tj.c r2 = r2.f15874a
            Hi.a r3 = new Hi.a
            r4 = 1
            r3.<init>(r1, r4)
            tj.c$j r2 = r2.f(r3)
            r1.f15915e = r2
            return
    }

    @Override // Qi.k
    public final Ei.g0 a(Ui.x r2) {
            r1 = this;
            java.lang.String r0 = "javaTypeParameter"
            kotlin.jvm.internal.l.g(r2, r0)
            tj.h<Ui.x, Ri.V> r0 = r1.f15915e
            java.lang.Object r0 = r0.invoke(r2)
            Ri.V r0 = (Ri.V) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            Qi.i r1 = r1.f15911a
            Qi.k r1 = r1.f15908b
            Ei.g0 r1 = r1.a(r2)
            return r1
    }
}
