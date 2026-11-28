package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends p190ij.g<kotlin.Pair<? extends p087dj.b, ? extends p087dj.f>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p087dj.b f59907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p087dj.f f59908c;

    public j(p087dj.b r2, p087dj.f r3) {
            r1 = this;
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r3)
            r1.<init>(r0)
            r1.f59907b = r2
            r1.f59908c = r3
            return
    }

    @Override // p190ij.g
    public final p426uj.AbstractC6333z a(Ei.D r3) {
            r2 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.b r0 = r2.f59907b
            Ei.e r3 = Ei.C1087u.a(r3, r0)
            if (r3 == 0) goto L22
            int r1 = p151gj.h.f58874a
            Ei.f r1 = Ei.EnumC1073f.ENUM_CLASS
            boolean r1 = p151gj.h.n(r3, r1)
            if (r1 == 0) goto L18
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L22
            uj.H r3 = r3.m()
            if (r3 == 0) goto L22
            return r3
        L22:
            wj.k r3 = wj.k.ERROR_ENUM_TYPE
            java.lang.String r0 = r0.toString()
            dj.f r2 = r2.f59908c
            java.lang.String r2 = r2.f56905a
            java.lang.String[] r2 = new java.lang.String[]{r0, r2}
            wj.i r2 = wj.l.c(r3, r2)
            return r2
    }

    @Override // p190ij.g
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            dj.b r1 = r2.f59907b
            dj.f r1 = r1.f()
            r0.append(r1)
            r1 = 46
            r0.append(r1)
            dj.f r2 = r2.f59908c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
