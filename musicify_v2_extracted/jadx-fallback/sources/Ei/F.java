package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3402b;

    public /* synthetic */ F(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3401a = r2
            r0.f3402b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f3401a
            switch(r0) {
                case 0: goto L50;
                case 1: goto L29;
                default: goto L5;
            }
        L5:
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.f3402b
            qj.N r2 = (p348qj.N) r2
            qj.n r2 = r2.f74411a
            aj.c r0 = r2.f74462b
            dj.b r3 = p348qj.F.a(r0, r3)
            boolean r0 = r3.f56895c
            qj.l r2 = r2.f74461a
            if (r0 == 0) goto L22
            Ei.e r2 = r2.b(r3)
            goto L28
        L22:
            Ei.D r2 = r2.f74442b
            Ei.h r2 = Ei.C1087u.b(r2, r3)
        L28:
            return r2
        L29:
            Vi.Z$a$a r3 = (Vi.Z.a.C0253a) r3
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r3, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r1 = new Vi.C2611h[]{r0}
            java.lang.Object r2 = r2.f3402b
            java.lang.String r2 = (java.lang.String) r2
            r3.a(r2, r1)
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            r3.a(r2, r0)
            Vi.h r0 = Vi.Q.f24268a
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            r3.b(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L50:
            dj.c r3 = (p087dj.c) r3
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            Hi.u r0 = new Hi.u
            java.lang.Object r2 = r2.f3402b
            Ei.H r2 = (Ei.H) r2
            Ei.D r2 = r2.f3406b
            r0.<init>(r2, r3)
            return r0
    }
}
