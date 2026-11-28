package fk;

/* JADX INFO: renamed from: fk.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4973p<Element, Collection, Builder> extends fk.AbstractC4955a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044bk.c<Element> f58342a;

    public AbstractC4973p(p044bk.c r1) {
            r0 = this;
            r0.<init>()
            r0.f58342a = r1
            return
    }

    @Override // fk.AbstractC4955a
    public void f(ek.a r4, int r5, java.lang.Object r6) {
            r3 = this;
            dk.e r0 = r3.getDescriptor()
            r1 = 0
            bk.c<Element> r2 = r3.f58342a
            java.lang.Object r4 = r4.i0(r0, r5, r2, r1)
            r3.i(r6, r5, r4)
            return
    }

    public abstract void i(Builder r1, int r2, Element r3);

    @Override // p044bk.j
    public void serialize(ek.d r7, Collection r8) {
            r6 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r6.d(r8)
            dk.e r1 = r6.getDescriptor()
            ek.b r7 = r7.t(r1)
            java.util.Iterator r8 = r6.c(r8)
            r2 = 0
        L16:
            if (r2 >= r0) goto L28
            dk.e r3 = r6.getDescriptor()
            java.lang.Object r4 = r8.next()
            bk.c<Element> r5 = r6.f58342a
            r7.v(r3, r2, r5, r4)
            int r2 = r2 + 1
            goto L16
        L28:
            r7.c(r1)
            return
    }
}
