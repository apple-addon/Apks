package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.List<xb.d.b> f83749a = null;

    static {
            wb.b$a r0 = new wb.b$a
            r0.<init>()
            wb.b$a$a r1 = p457wb.C6709b.a.C0871a.f82237a
            r1.getClass()
            wb.a$a r1 = new wb.a$a
            r1.<init>()
            wb.j$a r2 = new wb.j$a
            r2.<init>()
            wb.y$a r3 = new wb.y$a
            r3.<init>()
            wb.o$a r4 = new wb.o$a
            r4.<init>()
            wb.z$a r5 = new wb.z$a
            r5.<init>()
            com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$Factory r6 = new com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$Factory
            r6.<init>()
            wb.i$a r7 = new wb.i$a
            r7.<init>()
            wb.l$a r8 = new wb.l$a
            r8.<init>()
            wb.A$a r9 = new wb.A$a
            r9.<init>()
            wb.k$a r10 = new wb.k$a
            r10.<init>()
            wb.u$a r11 = new wb.u$a
            r11.<init>()
            r12 = 12
            xb.d$b[] r12 = new xb.d.b[r12]
            r13 = 0
            r12[r13] = r0
            r0 = 1
            r12[r0] = r1
            r0 = 2
            r12[r0] = r2
            r0 = 3
            r12[r0] = r3
            r0 = 4
            r12[r0] = r4
            r0 = 5
            r12[r0] = r5
            r0 = 6
            r12[r0] = r6
            r0 = 7
            r12[r0] = r7
            r0 = 8
            r12[r0] = r8
            r0 = 9
            r12[r0] = r9
            r0 = 10
            r12[r0] = r10
            r0 = 11
            r12[r0] = r11
            java.util.List r0 = p042bi.o.t(r12)
            p476xb.h.f83749a = r0
            return
    }

    public static java.util.ArrayList a(java.util.List r2, com.apple.android.music.storeapi.modelprivate.Response r3) {
            java.lang.String r0 = "actionFactories"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r2.next()
            xb.d$b r1 = (xb.d.b) r1
            java.util.List r1 = r1.a(r3)     // Catch: java.lang.Exception -> L10
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Exception -> L10
            r0.addAll(r1)     // Catch: java.lang.Exception -> L10
            goto L10
        L26:
            return r0
    }
}
