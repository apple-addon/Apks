package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24250b;

    public /* synthetic */ E(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24249a = r2
            r0.f24250b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f24250b
            int r1 = r1.f24249a
            switch(r1) {
                case 0: goto L29;
                case 1: goto L14;
                default: goto L7;
            }
        L7:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.util.Objects.toString(r2)
            nk.e r0 = (nk.e) r0
            r0.cancel()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L14:
            yb.d r2 = (p496yb.d) r2
            java.lang.String r1 = "response"
            kotlin.jvm.internal.l.g(r2, r1)
            Nj.l r0 = (Nj.C1709l) r0
            boolean r1 = r0.w()
            if (r1 != 0) goto L26
            r0.resumeWith(r2)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L29:
            Vi.Z$a$a r2 = (Vi.Z.a.C0253a) r2
            java.lang.String r1 = "$this$function"
            kotlin.jvm.internal.l.g(r2, r1)
            Vi.h r1 = Vi.Q.f24270c
            Vi.h[] r1 = new Vi.C2611h[]{r1}
            java.lang.String r0 = (java.lang.String) r0
            r2.b(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
