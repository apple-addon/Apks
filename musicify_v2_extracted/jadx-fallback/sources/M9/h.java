package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.Integer, java.lang.String> f12338e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f12339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashSet<androidx.navigation.fragment.NavHostFragment> f12340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f12341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12342d;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            M9.h.f12338e = r0
            return
    }

    public h() {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f12340b = r0
            r0 = 0
            r1.f12341c = r0
            return
    }

    public final androidx.navigation.fragment.NavHostFragment a(androidx.fragment.app.H r4) {
            r3 = this;
            int r3 = r3.f12342d
            androidx.fragment.app.o r0 = r4.f30903y
            if (r0 == 0) goto Ld
            boolean r1 = r0 instanceof androidx.navigation.fragment.NavHostFragment
            if (r1 == 0) goto Ld
            androidx.navigation.fragment.NavHostFragment r0 = (androidx.navigation.fragment.NavHostFragment) r0
            return r0
        Ld:
            androidx.fragment.app.Q r0 = r4.f30883c
            java.util.List r0 = r0.f()
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            int r2 = r1.getId()
            if (r2 != r3) goto L17
            boolean r2 = r1.isVisible()
            if (r2 == 0) goto L17
            boolean r2 = r1 instanceof androidx.navigation.fragment.NavHostFragment
            if (r2 == 0) goto L17
            androidx.navigation.fragment.NavHostFragment r1 = (androidx.navigation.fragment.NavHostFragment) r1
            return r1
        L36:
            int r3 = r4.H()
            int r3 = r3 + (-1)
        L3c:
            if (r3 < 0) goto L5a
            java.util.ArrayList<androidx.fragment.app.a> r0 = r4.f30884d
            java.lang.Object r0 = r0.get(r3)
            androidx.fragment.app.G$k r0 = (androidx.fragment.app.G.k) r0
            java.lang.String r0 = r0.getName()
            androidx.fragment.app.o r0 = r4.E(r0)
            if (r0 == 0) goto L57
            boolean r1 = r0 instanceof androidx.navigation.fragment.NavHostFragment
            if (r1 == 0) goto L57
            androidx.navigation.fragment.NavHostFragment r0 = (androidx.navigation.fragment.NavHostFragment) r0
            return r0
        L57:
            int r3 = r3 + (-1)
            goto L3c
        L5a:
            r3 = 0
            return r3
    }

    public final void b(androidx.fragment.app.H r5, int r6) {
            r4 = this;
            java.util.HashMap<java.lang.Integer, java.lang.String> r0 = M9.h.f12338e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r6 = r0.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            boolean r0 = r5.Q()
            if (r0 == 0) goto L13
            return
        L13:
            androidx.fragment.app.a r0 = new androidx.fragment.app.a
            r0.<init>(r5)
            androidx.navigation.fragment.NavHostFragment r1 = r4.a(r5)
            if (r1 == 0) goto L21
            r0.l(r1)
        L21:
            androidx.fragment.app.o r1 = r5.E(r6)
            androidx.navigation.fragment.NavHostFragment r1 = (androidx.navigation.fragment.NavHostFragment) r1
            java.util.Objects.toString(r1)
            r2 = 0
            r1.setArguments(r2)
            boolean r2 = r1.isDetached()
            if (r2 == 0) goto L3d
            androidx.fragment.app.S$a r2 = new androidx.fragment.app.S$a
            r3 = 7
            r2.<init>(r1, r3)
            r0.b(r2)
        L3d:
            r0.p(r1)
            java.lang.String r4 = r4.f12341c
            if (r4 == 0) goto L47
            r0.c(r6)
        L47:
            r0.o(r1)
            r4 = 1
            r0.f30993p = r4
            r4 = 0
            r0.h(r4)
            r5.B()
            return
    }
}
