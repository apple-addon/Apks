package fk;

/* JADX INFO: renamed from: fk.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4955a<Element, Collection, Builder> implements p044bk.c<Collection> {
    public abstract Builder a();

    public abstract int b(Builder r1);

    public abstract java.util.Iterator<Element> c(Collection r1);

    public abstract int d(Collection r1);

    @Override // p044bk.b
    public Collection deserialize(ek.c r2) {
            r1 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.e(r2)
            return r1
    }

    public final java.lang.Object e(ek.c r5) {
            r4 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r4.a()
            int r1 = r4.b(r0)
            dk.e r2 = r4.getDescriptor()
            ek.a r5 = r5.e(r2)
        L15:
            dk.e r2 = r4.getDescriptor()
            int r2 = r5.v0(r2)
            r3 = -1
            if (r2 == r3) goto L25
            int r2 = r2 + r1
            r4.f(r5, r2, r0)
            goto L15
        L25:
            dk.e r1 = r4.getDescriptor()
            r5.c(r1)
            java.lang.Object r4 = r4.h(r0)
            return r4
    }

    public abstract void f(ek.a r1, int r2, java.lang.Object r3);

    public abstract Builder g(Collection r1);

    public abstract Collection h(Builder r1);
}
