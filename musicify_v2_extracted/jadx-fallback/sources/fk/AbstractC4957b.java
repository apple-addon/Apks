package fk;

/* JADX INFO: renamed from: fk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4957b<T> implements p044bk.c<T> {
    public AbstractC4957b() {
            r0 = this;
            r0.<init>()
            return
    }

    public p044bk.b<T> a(ek.a r1, java.lang.String r2) {
            r0 = this;
            de.f r1 = r1.a()
            vi.d r0 = r0.c()
            bk.b r0 = r1.R0(r2, r0)
            return r0
    }

    public p044bk.j<T> b(ek.d r2, T r3) {
            r1 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            de.f r2 = r2.a()
            vi.d r1 = r1.c()
            bk.j r1 = r2.S0(r1, r3)
            return r1
    }

    public abstract p445vi.d<T> c();

    @Override // p044bk.b
    public final T deserialize(ek.c r7) {
            r6 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r7, r0)
            dk.e r0 = r6.getDescriptor()
            ek.a r7 = r7.e(r0)
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            r2 = 0
            r3 = r2
        L14:
            dk.e r4 = r6.getDescriptor()
            int r4 = r7.v0(r4)
            r5 = -1
            if (r4 == r5) goto L70
            if (r4 == 0) goto L65
            r3 = 1
            if (r4 == r3) goto L48
            bk.i r6 = new bk.i
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid index in polymorphic deserialization of "
            r7.<init>(r0)
            T r0 = r1.f62969a
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L35
            java.lang.String r0 = "unknown class"
        L35:
            r7.append(r0)
            java.lang.String r0 = "\n Expected 0, 1 or DECODE_DONE(-1), but found "
            r7.append(r0)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L48:
            T r3 = r1.f62969a
            if (r3 == 0) goto L5d
            r1.f62969a = r3
            java.lang.String r3 = (java.lang.String) r3
            bk.b r3 = D0.n.d(r6, r7, r3)
            dk.e r5 = r6.getDescriptor()
            java.lang.Object r3 = r7.i0(r5, r4, r3, r2)
            goto L14
        L5d:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Cannot read polymorphic value before its type token"
            r6.<init>(r7)
            throw r6
        L65:
            dk.e r5 = r6.getDescriptor()
            java.lang.String r4 = r7.M(r5, r4)
            r1.f62969a = r4
            goto L14
        L70:
            if (r3 == 0) goto L76
            r7.c(r0)
            return r3
        L76:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Polymorphic value has not been read for class "
            r6.<init>(r7)
            T r7 = r1.f62969a
            java.lang.String r7 = (java.lang.String) r7
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    @Override // p044bk.j
    public final void serialize(ek.d r6, T r7) {
            r5 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r7, r0)
            bk.j r0 = D0.n.e(r5, r6, r7)
            dk.e r1 = r5.getDescriptor()
            ek.b r6 = r6.mo562e(r1)
            dk.e r2 = r5.getDescriptor()
            dk.e r3 = r0.getDescriptor()
            java.lang.String r3 = r3.h()
            r4 = 0
            r6.w0(r2, r4, r3)
            dk.e r5 = r5.getDescriptor()
            r2 = 1
            r6.v(r5, r2, r0, r7)
            r6.c(r1)
            return
    }
}
