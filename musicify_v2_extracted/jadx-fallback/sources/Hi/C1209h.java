package Hi;

/* JADX INFO: renamed from: Hi.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1209h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6502b;

    public /* synthetic */ C1209h(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6501a = r2
            r0.f6502b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f6501a
            switch(r0) {
                case 0: goto L2c;
                default: goto L5;
            }
        L5:
            Vi.Z$a$a r3 = (Vi.Z.a.C0253a) r3
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r3, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r1 = new Vi.C2611h[]{r0}
            java.lang.Object r2 = r2.f6502b
            java.lang.String r2 = (java.lang.String) r2
            r3.a(r2, r1)
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            r3.a(r2, r0)
            Vi.h r0 = Vi.Q.f24268a
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            r3.b(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2c:
            vj.g r3 = (vj.g) r3
            java.lang.Object r2 = r2.f6502b
            sj.w r2 = (p388sj.w) r2
            r3.f(r2)
            r2 = 0
            return r2
    }
}
