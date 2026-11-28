package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p308oi.a<Bi.m.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bi.m f1457a;

    public k(Bi.m r1) {
            r0 = this;
            r0.<init>()
            r0.f1457a = r1
            return
    }

    @Override // p308oi.a
    public final Bi.m.a invoke() {
            r13 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Bi.p> r1 = Bi.p.class
            r0.<init>(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            Bi.p[] r3 = Bi.p.values()
            int r4 = r3.length
            r5 = 0
        L17:
            if (r5 >= r4) goto L69
            r6 = r3[r5]
            dj.f r7 = r6.p()
            java.lang.String r7 = r7.e()
            r8 = 47
            r9 = 0
            Bi.m r10 = r13.f1457a
            if (r7 == 0) goto L62
            Ei.e r7 = r10.k(r7)
            uj.H r7 = r7.m()
            r11 = 48
            if (r7 == 0) goto L5e
            dj.f r12 = r6.n()
            java.lang.String r12 = r12.e()
            if (r12 == 0) goto L5a
            Ei.e r8 = r10.k(r12)
            uj.H r8 = r8.m()
            if (r8 == 0) goto L56
            r0.put(r6, r8)
            r1.put(r7, r8)
            r2.put(r8, r7)
            int r5 = r5 + 1
            goto L17
        L56:
            Bi.m.a(r11)
            throw r9
        L5a:
            Bi.m.a(r8)
            throw r9
        L5e:
            Bi.m.a(r11)
            throw r9
        L62:
            r10.getClass()
            Bi.m.a(r8)
            throw r9
        L69:
            Bi.m$a r13 = new Bi.m$a
            r13.<init>(r0, r1, r2)
            return r13
    }
}
