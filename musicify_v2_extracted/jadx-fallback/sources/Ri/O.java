package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Comparable f18356b;

    public /* synthetic */ O(java.lang.Comparable r1, int r2) {
            r0 = this;
            r0.f18355a = r2
            r0.f18356b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f18355a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            Vi.Z$a$a r2 = (Vi.Z.a.C0253a) r2
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r2, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            java.lang.Comparable r1 = r1.f18356b
            java.lang.String r1 = (java.lang.String) r1
            r2.a(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1c:
            nj.l r2 = (p288nj.l) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            Mi.c r0 = Mi.c.WHEN_GET_SUPER_MEMBERS
            java.lang.Comparable r1 = r1.f18356b
            dj.f r1 = (p087dj.f) r1
            java.util.Collection r1 = r2.b(r1, r0)
            return r1
    }
}
