package Ri;

/* JADX INFO: renamed from: Ri.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2032k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18399b;

    public /* synthetic */ C2032k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18398a = r2
            r0.f18399b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            int r0 = r7.f18398a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            Vi.Z$a$a r8 = (Vi.Z.a.C0253a) r8
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r8, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            java.lang.Object r7 = r7.f18399b
            java.lang.String r7 = (java.lang.String) r7
            r8.b(r7, r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1c:
            vj.g r8 = (vj.g) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r8, r0)
            Ri.v r1 = new Ri.v
            java.lang.Object r7 = r7.f18399b
            r3 = r7
            Ri.n r3 = (Ri.C2035n) r3
            Qi.i r2 = r3.f18417k
            Ei.e r7 = r3.f18416j
            if (r7 == 0) goto L33
            r7 = 1
        L31:
            r5 = r7
            goto L35
        L33:
            r7 = 0
            goto L31
        L35:
            Ri.v r6 = r3.f18408Q
            Ui.g r4 = r3.f18415h
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }
}
