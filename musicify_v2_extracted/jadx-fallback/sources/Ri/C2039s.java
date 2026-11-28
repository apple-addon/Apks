package Ri;

/* JADX INFO: renamed from: Ri.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2039s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18431b;

    public /* synthetic */ C2039s(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18430a = r2
            r0.f18431b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f18430a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            uj.z r2 = (p426uj.AbstractC6333z) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f18431b
            uj.f r1 = (p426uj.AbstractC6314f) r1
            r1.n(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L16:
            dj.f r2 = (p087dj.f) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f18431b
            Ri.v r1 = (Ri.C2042v) r1
            java.util.ArrayList r1 = r1.O(r2)
            return r1
    }
}
