package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {
    public static final p108ei.e a(p108ei.e r4, p108ei.e r5, boolean r6) {
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Nj.x r1 = new Nj.x
            r2 = 0
            r1.<init>(r2)
            java.lang.Object r1 = r4.fold(r0, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            Nj.x r2 = new Nj.x
            r3 = 0
            r2.<init>(r3)
            java.lang.Object r0 = r5.fold(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r1 != 0) goto L2b
            if (r0 != 0) goto L2b
            ei.e r4 = r4.plus(r5)
            return r4
        L2b:
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            r1.f62969a = r5
            ei.f r5 = p108ei.f.f57341a
            Nj.y r2 = new Nj.y
            r2.<init>(r1, r6)
            java.lang.Object r4 = r4.fold(r5, r2)
            ei.e r4 = (p108ei.e) r4
            if (r0 == 0) goto L52
            T r6 = r1.f62969a
            ei.e r6 = (p108ei.e) r6
            Nj.z r0 = new Nj.z
            r2 = 0
            r3 = 0
            r0.<init>(r2, r3)
            java.lang.Object r5 = r6.fold(r5, r0)
            r1.f62969a = r5
        L52:
            T r5 = r1.f62969a
            ei.e r5 = (p108ei.e) r5
            ei.e r4 = r4.plus(r5)
            return r4
    }

    public static final p108ei.e b(Nj.G r1, p108ei.e r2) {
            ei.e r1 = r1.getCoroutineContext()
            r0 = 1
            ei.e r1 = a(r1, r2, r0)
            Xj.c r2 = Nj.Y.f13596a
            if (r1 == r2) goto L19
            ei.d$a r0 = ei.d.a.f57340a
            ei.e$a r0 = r1.get(r0)
            if (r0 != 0) goto L19
            ei.e r1 = r1.plus(r2)
        L19:
            return r1
    }

    public static final Nj.U0<?> c(kotlin.coroutines.Continuation<?> r2, p108ei.e r3, java.lang.Object r4) {
            boolean r0 = r2 instanceof p150gi.d
            r1 = 0
            if (r0 != 0) goto L6
            goto L28
        L6:
            Nj.V0 r0 = Nj.V0.f13591a
            ei.e$a r0 = r3.get(r0)
            if (r0 == 0) goto L28
            gi.d r2 = (p150gi.d) r2
        L10:
            boolean r0 = r2 instanceof Nj.V
            if (r0 == 0) goto L15
            goto L23
        L15:
            gi.d r2 = r2.getCallerFrame()
            if (r2 != 0) goto L1c
            goto L23
        L1c:
            boolean r0 = r2 instanceof Nj.U0
            if (r0 == 0) goto L10
            r1 = r2
            Nj.U0 r1 = (Nj.U0) r1
        L23:
            if (r1 == 0) goto L28
            r1.F0(r3, r4)
        L28:
            return r1
    }
}
