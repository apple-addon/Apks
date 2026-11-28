package Ri;

/* JADX INFO: renamed from: Ri.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2027f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18382b;

    public /* synthetic */ C2027f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18381a = r2
            r0.f18382b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f18381a
            switch(r0) {
                case 0: goto L3c;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f18382b
            yi.f0 r4 = (p503yi.f0) r4
            Ei.g0 r4 = r4.f85733a
            java.util.List r4 = r4.getUpperBounds()
            java.lang.String r0 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L25:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r4.next()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            yi.e0 r2 = new yi.e0
            r3 = 0
            r2.<init>(r1, r3)
            r0.add(r2)
            goto L25
        L3b:
            return r0
        L3c:
            java.lang.Object r4 = r4.f18382b
            Ri.i r4 = (Ri.C2030i) r4
            Ui.a r4 = r4.f18389b
            dj.b r4 = r4.e()
            dj.c r4 = r4.a()
            return r4
    }
}
