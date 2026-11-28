package p044bk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends fk.AbstractC4957b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.d<T> f36347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<? extends java.lang.annotation.Annotation> f36348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f36349c;

    public f(p445vi.d<T> r3) {
            r2 = this;
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f36347a = r3
            bi.x r3 = p042bi.x.f36258a
            r2.f36348b = r3
            ai.m r3 = p020ai.m.PUBLICATION
            F7.f r0 = new F7.f
            r1 = 5
            r0.<init>(r2, r1)
            ai.k r3 = p020ai.l.a(r3, r0)
            r2.f36349c = r3
            return
    }

    public f(p445vi.d<T> r2, java.lang.annotation.Annotation[] r3) {
            r1 = this;
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.util.List r2 = p242la.C5335f0.d(r3)
            r1.f36348b = r2
            return
    }

    @Override // fk.AbstractC4957b
    public final p445vi.d<T> c() {
            r0 = this;
            vi.d<T> r0 = r0.f36347a
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            java.lang.Object r0 = r0.f36349c
            java.lang.Object r0 = r0.getValue()
            dk.e r0 = (p088dk.e) r0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "kotlinx.serialization.PolymorphicSerializer(baseClass: "
            r0.<init>(r1)
            vi.d<T> r2 = r2.f36347a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
