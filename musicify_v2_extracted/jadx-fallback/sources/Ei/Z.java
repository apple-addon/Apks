package Ei;

import p288nj.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z<T extends p288nj.l> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ei.Z.a f3425e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f3426f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hi.AbstractC1205d f3427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<vj.g, T> f3428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vj.g f3429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i f3430d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Ei.Z> r1 = Ei.Z.class
            java.lang.String r2 = "scopeForOwnerModule"
            java.lang.String r3 = "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Ei.Z.f3426f = r1
            Ei.Z$a r0 = new Ei.Z$a
            r0.<init>()
            Ei.Z.f3425e = r0
            return
    }

    public Z() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public Z(Hi.AbstractC1205d r1, p408tj.c r2, p308oi.l r3, vj.g r4) {
            r0 = this;
            r0.<init>()
            r0.f3427a = r1
            r0.f3428b = r3
            r0.f3429c = r4
            Ei.Y r1 = new Ei.Y
            r3 = 0
            r1.<init>(r0, r3)
            r2.getClass()
            tj.c$h r3 = new tj.c$h
            r3.<init>(r2, r1)
            r0.f3430d = r3
            return
    }

    public final T a(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            Hi.d r0 = r1.f3427a
            Ei.D r0 = p232kj.d.j(r0)
            r2.e(r0)
            vi.l<java.lang.Object>[] r2 = Ei.Z.f3426f
            r0 = 0
            r2 = r2[r0]
            tj.i r1 = r1.f3430d
            java.lang.Object r1 = D1.v.f(r1, r2)
            nj.l r1 = (p288nj.l) r1
            return r1
    }
}
