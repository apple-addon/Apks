package p426uj;

/* JADX INFO: renamed from: uj.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6330w extends p426uj.g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.g0[] f77081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p426uj.d0[] f77082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77083d;

    public C6330w() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C6330w(Ei.g0[] r2, p426uj.d0[] r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "parameters"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f77081b = r2
            r1.f77082c = r3
            r1.f77083d = r4
            return
    }

    @Override // p426uj.g0
    public final boolean b() {
            r0 = this;
            boolean r0 = r0.f77083d
            return r0
    }

    @Override // p426uj.g0
    public final p426uj.d0 d(p426uj.AbstractC6333z r5) {
            r4 = this;
            uj.Y r5 = r5.n0()
            Ei.h r5 = r5.d()
            boolean r0 = r5 instanceof Ei.g0
            r1 = 0
            if (r0 == 0) goto L10
            Ei.g0 r5 = (Ei.g0) r5
            goto L11
        L10:
            r5 = r1
        L11:
            if (r5 != 0) goto L14
            goto L32
        L14:
            int r0 = r5.getIndex()
            Ei.g0[] r2 = r4.f77081b
            int r3 = r2.length
            if (r0 >= r3) goto L32
            r2 = r2[r0]
            uj.Y r2 = r2.i()
            uj.Y r5 = r5.i()
            boolean r5 = kotlin.jvm.internal.l.c(r2, r5)
            if (r5 == 0) goto L32
            uj.d0[] r4 = r4.f77082c
            r4 = r4[r0]
            return r4
        L32:
            return r1
    }

    @Override // p426uj.g0
    public final boolean e() {
            r0 = this;
            uj.d0[] r0 = r0.f77082c
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }
}
