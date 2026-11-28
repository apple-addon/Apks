package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g<T> implements Rj.r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f18474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pj.a f18476c;

    public g(p108ei.e r1, int r2, Pj.a r3) {
            r0 = this;
            r0.<init>()
            r0.f18474a = r1
            r0.f18475b = r2
            r0.f18476c = r3
            return
    }

    @Override // Rj.r
    public final Qj.InterfaceC1832g<T> c(p108ei.e r5, int r6, Pj.a r7) {
            r4 = this;
            ei.e r0 = r4.f18474a
            ei.e r5 = r5.plus(r0)
            Pj.a r1 = Pj.a.SUSPEND
            Pj.a r2 = r4.f18476c
            int r3 = r4.f18475b
            if (r7 == r1) goto Lf
            goto L26
        Lf:
            r7 = -3
            if (r3 != r7) goto L13
            goto L25
        L13:
            if (r6 != r7) goto L17
        L15:
            r6 = r3
            goto L25
        L17:
            r7 = -2
            if (r3 != r7) goto L1b
            goto L25
        L1b:
            if (r6 != r7) goto L1e
            goto L15
        L1e:
            int r6 = r6 + r3
            if (r6 < 0) goto L22
            goto L25
        L22:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L25:
            r7 = r2
        L26:
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto L31
            if (r6 != r3) goto L31
            if (r7 != r2) goto L31
            return r4
        L31:
            Rj.g r4 = r4.g(r5, r6, r7)
            return r4
    }

    @Override // Qj.InterfaceC1832g
    public java.lang.Object collect(Qj.InterfaceC1833h<? super T> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            Rj.e r0 = new Rj.e
            r1 = 0
            r0.<init>(r3, r2, r1)
            java.lang.Object r2 = Nj.H.e(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public java.lang.String e() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract java.lang.Object f(Pj.t<? super T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    public abstract Rj.g<T> g(p108ei.e r1, int r2, Pj.a r3);

    public Qj.InterfaceC1832g<T> i() {
            r0 = this;
            r0 = 0
            return r0
    }

    public Pj.v<T> j(Nj.G r6) {
            r5 = this;
            r0 = -3
            int r1 = r5.f18475b
            if (r1 != r0) goto L6
            r1 = -2
        L6:
            Nj.I r0 = Nj.I.ATOMIC
            Rj.f r2 = new Rj.f
            r3 = 0
            r2.<init>(r5, r3)
            r3 = 4
            Pj.a r4 = r5.f18476c
            Pj.c r1 = Pj.k.a(r1, r3, r4)
            ei.e r5 = r5.f18474a
            ei.e r5 = Nj.A.b(r6, r5)
            Pj.s r6 = new Pj.s
            r6.<init>(r5, r1)
            r6.B0(r0, r6, r2)
            return r6
    }

    public java.lang.String toString() {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            java.lang.String r1 = r7.e()
            if (r1 == 0) goto Lf
            r0.add(r1)
        Lf:
            ei.f r1 = p108ei.f.f57341a
            ei.e r2 = r7.f18474a
            if (r2 == r1) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "context="
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.add(r1)
        L26:
            r1 = -3
            int r2 = r7.f18475b
            if (r2 == r1) goto L3c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "capacity="
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.add(r1)
        L3c:
            Pj.a r1 = Pj.a.SUSPEND
            Pj.a r2 = r7.f18476c
            if (r2 == r1) goto L53
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "onBufferOverflow="
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.add(r1)
        L53:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getSimpleName()
            r6.append(r7)
            r7 = 91
            r6.append(r7)
            r3 = 0
            r4 = 0
            java.lang.String r1 = ", "
            r2 = 0
            r5 = 62
            java.lang.String r7 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            r0 = 93
            java.lang.String r7 = H.C1151a.f(r6, r7, r0)
            return r7
    }
}
