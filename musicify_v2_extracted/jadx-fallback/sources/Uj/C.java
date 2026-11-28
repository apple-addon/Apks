package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uj.y f22905a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uj.A f22906b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F7.C1129h f22907c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uj.B f22908d = null;

    static {
            Uj.y r0 = new Uj.y
            java.lang.String r1 = "NO_THREAD_ELEMENTS"
            r0.<init>(r1)
            Uj.C.f22905a = r0
            Uj.A r0 = new Uj.A
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            Uj.C.f22906b = r0
            F7.h r0 = new F7.h
            r1 = 1
            r0.<init>(r1)
            Uj.C.f22907c = r0
            Uj.B r0 = new Uj.B
            r1 = 0
            r0.<init>(r1)
            Uj.C.f22908d = r0
            return
    }

    public static final void a(p108ei.e r4, java.lang.Object r5) {
            Uj.y r0 = Uj.C.f22905a
            if (r5 != r0) goto L5
            goto L25
        L5:
            boolean r0 = r5 instanceof Uj.H
            if (r0 == 0) goto L26
            Uj.H r5 = (Uj.H) r5
            Nj.M0<java.lang.Object>[] r4 = r5.f22917c
            int r0 = r4.length
            int r0 = r0 + (-1)
            if (r0 < 0) goto L25
        L12:
            int r1 = r0 + (-1)
            r2 = r4[r0]
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object[] r3 = r5.f22916b
            r0 = r3[r0]
            r2.v(r0)
            if (r1 >= 0) goto L23
            goto L25
        L23:
            r0 = r1
            goto L12
        L25:
            return
        L26:
            F7.h r0 = Uj.C.f22907c
            r1 = 0
            java.lang.Object r4 = r4.fold(r1, r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r4, r0)
            Nj.M0 r4 = (Nj.M0) r4
            r4.v(r5)
            return
    }

    public static final java.lang.Object b(p108ei.e r2) {
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Uj.A r1 = Uj.C.f22906b
            java.lang.Object r2 = r2.fold(r0, r1)
            kotlin.jvm.internal.l.d(r2)
            return r2
    }

    public static final java.lang.Object c(p108ei.e r1, java.lang.Object r2) {
            if (r2 != 0) goto L6
            java.lang.Object r2 = b(r1)
        L6:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r2 != r0) goto L10
            Uj.y r1 = Uj.C.f22905a
            return r1
        L10:
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L26
            Uj.H r0 = new Uj.H
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.<init>(r2, r1)
            Uj.B r2 = Uj.C.f22908d
            java.lang.Object r1 = r1.fold(r0, r2)
            return r1
        L26:
            Nj.M0 r2 = (Nj.M0) r2
            java.lang.Object r1 = r2.f0(r1)
            return r1
    }
}
