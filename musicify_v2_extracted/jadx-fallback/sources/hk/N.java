package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends hk.J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f59286h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59287j;

    public N() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // hk.J, hk.AbstractC5023e
    public final gk.l C() {
            r1 = this;
            gk.y r0 = new gk.y
            java.util.LinkedHashMap r1 = r1.f59278g
            r0.<init>(r1)
            return r0
    }

    @Override // hk.J, hk.AbstractC5023e
    public final void F(gk.l r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "element"
            kotlin.jvm.internal.l.g(r2, r3)
            boolean r3 = r1.f59287j
            if (r3 == 0) goto L3a
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L1e
            gk.B r2 = (gk.B) r2
            java.lang.String r2 = r2.d()
            r1.f59286h = r2
            r2 = 0
            r1.f59287j = r2
            return
        L1e:
            boolean r1 = r2 instanceof gk.y
            if (r1 != 0) goto L33
            boolean r1 = r2 instanceof gk.C5006d
            if (r1 == 0) goto L2d
            gk.f$a r1 = gk.f.f58906b
            hk.w r1 = O1.q.c(r1)
            throw r1
        L2d:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L33:
            gk.A$a r1 = gk.A.f58893b
            hk.w r1 = O1.q.c(r1)
            throw r1
        L3a:
            java.util.LinkedHashMap r3 = r1.f59278g
            java.lang.String r0 = r1.f59286h
            if (r0 == 0) goto L47
            r3.put(r0, r2)
            r2 = 1
            r1.f59287j = r2
            return
        L47:
            java.lang.String r1 = "tag"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }
}
