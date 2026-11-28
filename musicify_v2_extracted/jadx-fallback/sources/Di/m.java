package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f2942b;

    public /* synthetic */ m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2941a = r2
            r0.f2942b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f2941a
            switch(r0) {
                case 0: goto L1e;
                case 1: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f2942b
            yi.Z r3 = (p503yi.Z) r3
            java.lang.reflect.Member r3 = r3.v()
            return r3
        Le:
            java.lang.Object r3 = r3.f2942b
            uj.k0 r3 = (p426uj.k0) r3
            uj.g0 r3 = r3.g()
            r3.getClass()
            uj.k0 r3 = p426uj.k0.e(r3)
            return r3
        L1e:
            java.lang.Object r3 = r3.f2942b
            Di.t r3 = (Di.t) r3
            Hi.N r3 = r3.f2954a
            java.lang.String r0 = ""
            java.lang.String r1 = "WARNING"
            Bi.m r3 = r3.f6405d
            java.lang.String r2 = "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version"
            Fi.k r3 = Fi.f.a(r3, r2, r0, r1)
            java.util.List r3 = Bd.c.l(r3)
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L3d
            Fi.g$a$a r3 = Fi.g.a.f4448a
            goto L43
        L3d:
            Fi.h r0 = new Fi.h
            r0.<init>(r3)
            r3 = r0
        L43:
            return r3
    }
}
