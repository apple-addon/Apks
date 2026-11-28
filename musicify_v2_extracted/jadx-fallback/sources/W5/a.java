package W5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f24790a = 0;

    static {
            java.lang.String r0 = "DiagnosticsWrkr"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public static final void a(U5.InterfaceC2445t r11, U5.U r12, U5.InterfaceC2440n r13, java.util.List r14) {
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L6:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r14.next()
            U5.z r0 = (U5.z) r0
            U5.r r1 = Gj.f.j(r0)
            U5.m r1 = r13.b(r1)
            if (r1 == 0) goto L23
            int r1 = r1.f22147c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L24
        L23:
            r1 = 0
        L24:
            java.lang.String r2 = r0.f22169a
            java.util.List r3 = r11.b(r2)
            r4 = r3
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r7 = 0
            r9 = 62
            java.lang.String r5 = ","
            r6 = 0
            r8 = 0
            java.lang.String r3 = p042bi.v.j0(r4, r5, r6, r7, r8, r9)
            java.util.List r4 = r12.a(r2)
            r5 = r4
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r10 = 62
            java.lang.String r6 = ","
            r9 = 0
            java.lang.String r4 = p042bi.v.j0(r5, r6, r7, r8, r9, r10)
            java.lang.String r5 = "\n"
            java.lang.String r6 = "\t "
            java.lang.StringBuilder r2 = H.C1151a.h(r5, r2, r6)
            java.lang.String r5 = r0.f22171c
            r2.append(r5)
            r2.append(r6)
            r2.append(r1)
            r2.append(r6)
            M5.C$b r0 = r0.f22170b
            java.lang.String r0 = r0.name()
            r2.append(r0)
            r2.append(r6)
            r2.append(r3)
            r2.append(r6)
            r2.append(r4)
            r0 = 9
            r2.append(r0)
            goto L6
        L79:
            return
    }
}
