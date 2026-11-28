package p426uj;

/* JADX INFO: renamed from: uj.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6325q extends p426uj.g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f77073d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.g0 f77074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p426uj.g0 f77075c;

    public C6325q(p426uj.g0 r1, p426uj.g0 r2) {
            r0 = this;
            r0.<init>()
            r0.f77074b = r1
            r0.f77075c = r2
            return
    }

    @Override // p426uj.g0
    public final boolean a() {
            r1 = this;
            uj.g0 r0 = r1.f77074b
            boolean r0 = r0.a()
            if (r0 != 0) goto L13
            uj.g0 r1 = r1.f77075c
            boolean r1 = r1.a()
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // p426uj.g0
    public final boolean b() {
            r1 = this;
            uj.g0 r0 = r1.f77074b
            boolean r0 = r0.b()
            if (r0 != 0) goto L13
            uj.g0 r1 = r1.f77075c
            boolean r1 = r1.b()
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // p426uj.g0
    public final Fi.g c(Fi.g r2) {
            r1 = this;
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.g0 r0 = r1.f77074b
            Fi.g r2 = r0.c(r2)
            uj.g0 r1 = r1.f77075c
            Fi.g r1 = r1.c(r2)
            return r1
    }

    @Override // p426uj.g0
    public final p426uj.d0 d(p426uj.AbstractC6333z r2) {
            r1 = this;
            uj.g0 r0 = r1.f77074b
            uj.d0 r0 = r0.d(r2)
            if (r0 != 0) goto Lf
            uj.g0 r1 = r1.f77075c
            uj.d0 r1 = r1.d(r2)
            return r1
        Lf:
            return r0
    }

    @Override // p426uj.g0
    public final p426uj.AbstractC6333z f(p426uj.AbstractC6333z r2, p426uj.p0 r3) {
            r1 = this;
            java.lang.String r0 = "topLevelType"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.g0 r0 = r1.f77074b
            uj.z r2 = r0.f(r2, r3)
            uj.g0 r1 = r1.f77075c
            uj.z r1 = r1.f(r2, r3)
            return r1
    }
}
