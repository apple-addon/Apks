package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends Ki.AbstractC1635h implements Ui.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Enum<?> f11265b;

    public y(p087dj.f r1, java.lang.Enum<?> r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f11265b = r2
            return
    }

    @Override // Ui.m
    public final p087dj.b c() {
            r1 = this;
            java.lang.Enum<?> r1 = r1.f11265b
            java.lang.Class r1 = r1.getClass()
            boolean r0 = r1.isEnum()
            if (r0 == 0) goto Ld
            goto L11
        Ld:
            java.lang.Class r1 = r1.getEnclosingClass()
        L11:
            kotlin.jvm.internal.l.d(r1)
            dj.b r1 = Ki.C1633f.a(r1)
            return r1
    }

    @Override // Ui.m
    public final p087dj.f d() {
            r0 = this;
            java.lang.Enum<?> r0 = r0.f11265b
            java.lang.String r0 = r0.name()
            dj.f r0 = p087dj.f.o(r0)
            return r0
    }
}
