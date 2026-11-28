package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Di.t f2943a;

    public n(Di.t r1) {
            r0 = this;
            r0.<init>()
            r0.f2943a = r1
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.String r0 = "<destruct>"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r5.component1()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r5.component2()
            java.lang.String r5 = (java.lang.String) r5
            Di.t r4 = r4.f2943a
            Hi.N r4 = r4.f2954a
            java.lang.String r1 = "'"
            java.lang.String r2 = "()' member of List is redundant in Kotlin and might be removed soon. Please use '"
            java.lang.String r3 = "()' stdlib extension instead"
            java.lang.String r0 = J3.C1344j.e(r1, r0, r2, r5, r3)
            java.lang.String r1 = "()"
            java.lang.String r5 = A.c.d(r5, r1)
            java.lang.String r1 = "HIDDEN"
            Bi.m r4 = r4.f6405d
            Fi.k r4 = Fi.f.a(r4, r0, r5, r1)
            java.util.List r4 = Bd.c.l(r4)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L3c
            Fi.g$a$a r4 = Fi.g.a.f4448a
            return r4
        L3c:
            Fi.h r5 = new Fi.h
            r5.<init>(r4)
            return r5
    }
}
