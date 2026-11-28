package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@O4.S.b("navigation")
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO4/I;", "LO4/S;", "LO4/H;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class I extends O4.S<O4.H> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O4.T f14645c;

    public I(O4.T r2) {
            r1 = this;
            java.lang.String r0 = "navigatorProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f14645c = r2
            return
    }

    @Override // O4.S
    public final O4.G a() {
            r1 = this;
            O4.H r0 = new O4.H
            r0.<init>(r1)
            return r0
    }

    @Override // O4.S
    public final void d(java.util.List<O4.C1808s> r5, O4.L r6, O4.S.a r7) {
            r4 = this;
            java.util.Iterator r5 = r5.iterator()
        L4:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r5.next()
            O4.s r0 = (O4.C1808s) r0
            O4.G r1 = r0.f14721b
            java.lang.String r2 = "null cannot be cast to non-null type androidx.navigation.NavGraph"
            kotlin.jvm.internal.l.e(r1, r2)
            O4.H r1 = (O4.H) r1
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            R4.c r0 = r0.f14727h
            android.os.Bundle r0 = r0.a()
            r2.f62969a = r0
            R4.q r0 = r1.f14644g
            int r3 = r0.f16926c
            if (r3 != 0) goto L58
            R4.o r4 = r1.f14633b
            java.lang.String r5 = r4.f16916b
            if (r5 != 0) goto L38
            int r4 = r4.f16919e
            java.lang.String r5 = java.lang.String.valueOf(r4)
        L38:
            java.lang.String r4 = "superName"
            kotlin.jvm.internal.l.g(r5, r4)
            O4.H r4 = r0.f16924a
            R4.o r4 = r4.f14633b
            int r4 = r4.f16919e
            if (r4 == 0) goto L46
            goto L48
        L46:
            java.lang.String r5 = "the root navigation"
        L48:
            java.lang.String r4 = "no start destination defined via app:startDestination for "
            java.lang.String r4 = r4.concat(r5)
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L58:
            F.c0<O4.G> r1 = r0.f16925b
            java.lang.Object r1 = r1.e(r3)
            O4.G r1 = (O4.G) r1
            if (r1 != 0) goto L81
            java.lang.String r4 = r0.f16927d
            if (r4 != 0) goto L6e
            int r4 = r0.f16926c
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r0.f16927d = r4
        L6e:
            java.lang.String r4 = r0.f16927d
            kotlin.jvm.internal.l.d(r4)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "navigation destination "
            java.lang.String r7 = " is not a direct child of this NavGraph"
            java.lang.String r4 = F9.j.c(r6, r4, r7)
            r5.<init>(r4)
            throw r5
        L81:
            O4.T r0 = r4.f14645c
            java.lang.String r3 = r1.f14632a
            O4.S r0 = r0.b(r3)
            O4.U r3 = r4.b()
            T r2 = r2.f62969a
            android.os.Bundle r2 = (android.os.Bundle) r2
            android.os.Bundle r2 = r1.d(r2)
            O4.s r1 = r3.a(r1, r2)
            java.util.List r1 = Bd.c.l(r1)
            r0.d(r1, r6, r7)
            goto L4
        La2:
            return
    }
}
