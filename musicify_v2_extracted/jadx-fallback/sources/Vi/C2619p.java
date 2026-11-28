package Vi;

/* JADX INFO: renamed from: Vi.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2619p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24328b;

    public /* synthetic */ C2619p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24327a = r2
            r0.f24328b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f24327a
            switch(r0) {
                case 0: goto L53;
                default: goto L5;
            }
        L5:
            dj.c r5 = (p087dj.c) r5
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f24328b
            qj.b r4 = (p348qj.AbstractC6239b) r4
            r0 = r4
            Di.x r0 = (Di.x) r0
            r0.getClass()
            Ji.g r1 = r0.f74423b
            dj.f r2 = Bi.s.f1487k
            boolean r2 = r5.c(r2)
            r3 = 0
            if (r2 != 0) goto L23
            r1 = r3
            goto L35
        L23:
            rj.a r2 = p369rj.a.f75149m
            r2.getClass()
            java.lang.String r2 = p369rj.a.a(r5)
            rj.d r1 = r1.f9415b
            r1.getClass()
            java.io.InputStream r1 = p369rj.d.a(r2)
        L35:
            if (r1 == 0) goto L40
            tj.c r2 = r0.f74422a
            Hi.N r0 = r0.f74424c
            rj.c r5 = rj.c.a.a(r5, r2, r0, r1)
            goto L41
        L40:
            r5 = r3
        L41:
            if (r5 == 0) goto L52
            qj.l r4 = r4.f74425d
            if (r4 == 0) goto L4c
            r5.N0(r4)
            r3 = r5
            goto L52
        L4c:
            java.lang.String r4 = "components"
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L52:
            return r3
        L53:
            Vi.Z$a$a r5 = (Vi.Z.a.C0253a) r5
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r5, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            java.lang.Object r4 = r4.f24328b
            java.lang.String r4 = (java.lang.String) r4
            r5.b(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
