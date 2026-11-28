package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f24245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f24246b;

    public C(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f24245a = r1
            r0.f24246b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            Vi.Z$a$a r5 = (Vi.Z.a.C0253a) r5
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r5, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r1 = new Vi.C2611h[]{r0}
            java.lang.String r2 = r4.f24245a
            r5.a(r2, r1)
            Vi.h r1 = Vi.Q.f24270c
            Vi.h[] r3 = new Vi.C2611h[]{r1}
            r5.a(r2, r3)
            Vi.h r3 = Vi.Q.f24268a
            Vi.h[] r0 = new Vi.C2611h[]{r0, r1, r1, r3}
            java.lang.String r4 = r4.f24246b
            r5.a(r4, r0)
            Vi.h[] r4 = new Vi.C2611h[]{r3}
            r5.b(r2, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
