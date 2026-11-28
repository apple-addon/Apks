package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.m1 f63028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f63029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B0.c<p308oi.l<p213k0.a, kotlin.Unit>> f63030c;

    public E(p233l0.m1 r3) {
            r2 = this;
            r2.<init>()
            r2.f63028a = r3
            B0.c r3 = new B0.c
            r0 = 16
            oi.l[] r0 = new p308oi.l[r0]
            r1 = 0
            r3.<init>(r1, r0)
            r2.f63030c = r3
            return
    }

    public final void a() {
            r1 = this;
            int r0 = r1.f63029b
            int r0 = r0 + 1
            r1.f63029b = r0
            return
    }

    public final boolean b() {
            r11 = this;
            int r0 = r11.f63029b
            int r0 = r0 + (-1)
            r11.f63029b = r0
            r1 = 0
            if (r0 != 0) goto L3c
            B0.c<oi.l<k0.a, kotlin.Unit>> r0 = r11.f63030c
            int r2 = r0.f757c
            if (r2 == 0) goto L3c
            l0.m1 r2 = r11.f63028a
            k0.e r3 = r2.f63325a
            b0.b1 r4 = r2.f63326b
            n0.c r5 = p270n0.c.MergeIfPossible
            k0.a r6 = r3.f61749b
            l0.n r6 = r6.a()
            r6.b()
            k0.a r6 = r3.f61749b
            T[] r7 = r0.f755a
            int r8 = r0.f757c
            r9 = r1
        L27:
            if (r9 >= r8) goto L33
            r10 = r7[r9]
            oi.l r10 = (p308oi.l) r10
            r10.invoke(r6)
            int r9 = r9 + 1
            goto L27
        L33:
            r2.l(r6)
            p213k0.e.a(r3, r4, r1, r5)
            r0.o()
        L3c:
            int r11 = r11.f63029b
            if (r11 <= 0) goto L42
            r11 = 1
            return r11
        L42:
            return r1
    }
}
