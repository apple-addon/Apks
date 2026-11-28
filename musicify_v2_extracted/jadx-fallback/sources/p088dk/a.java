package p088dk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List<? extends java.lang.annotation.Annotation> f56941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f56942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashSet f56943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f56944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f56945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f56946g;

    public a(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "serialName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f56940a = r2
            bi.x r2 = p042bi.x.f36258a
            r1.f56941b = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f56942c = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r1.f56943d = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f56944e = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f56945f = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f56946g = r2
            return
    }

    public static /* synthetic */ void b(p088dk.a r0, java.lang.String r1, p088dk.e r2, int r3) {
            r3 = r3 & 8
            if (r3 == 0) goto L6
            r3 = 0
            goto L7
        L6:
            r3 = 1
        L7:
            r0.a(r1, r2, r3)
            return
    }

    public final void a(java.lang.String r3, p088dk.e r4, boolean r5) {
            r2 = this;
            bi.x r0 = p042bi.x.f36258a
            java.lang.String r1 = "elementName"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r1)
            java.util.HashSet r1 = r2.f56943d
            boolean r1 = r1.add(r3)
            if (r1 == 0) goto L2d
            java.util.ArrayList r1 = r2.f56942c
            r1.add(r3)
            java.util.ArrayList r3 = r2.f56944e
            r3.add(r4)
            java.util.ArrayList r3 = r2.f56945f
            r3.add(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
            java.util.ArrayList r2 = r2.f56946g
            r2.add(r3)
            return
        L2d:
            java.lang.String r4 = "Element with name '"
            java.lang.String r5 = "' is already registered in "
            java.lang.StringBuilder r3 = H.C1151a.h(r4, r3, r5)
            java.lang.String r2 = r2.f56940a
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }
}
