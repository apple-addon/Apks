package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d4 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.c4 f17807a;

    public d4(Re.c4 r1, E5.b r2) {
            r0 = this;
            r0.<init>()
            r0.f17807a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            Re.c4 r8 = r8.f17807a
            Re.O0 r0 = r8.k()
            r0.g()
            Re.C0 r0 = new Re.C0
            r0.<init>(r8)
            r8.l = r0
            Re.o r0 = new Re.o
            r0.<init>(r8)
            r0.n()
            r8.f17760c = r0
            Re.j r0 = r8.Y()
            Re.G0 r1 = r8.f17756a
            p283ne.C5538m.h(r1)
            r0.f17898d = r1
            Re.t3 r0 = new Re.t3
            r0.<init>(r8)
            r0.n()
            r8.f17773j = r0
            Re.s4 r0 = new Re.s4
            r0.<init>(r8)
            r0.n()
            r8.f17766f = r0
            Re.A2 r0 = new Re.A2
            r0.<init>(r8)
            r0.n()
            r8.f17770h = r0
            Re.Q3 r0 = new Re.Q3
            r0.<init>(r8)
            r0.n()
            r8.f17764e = r0
            Re.v0 r0 = new Re.v0
            r0.<init>(r8)
            r8.f17762d = r0
            int r0 = r8.f17749T
            int r1 = r8.f17750U
            if (r0 == r1) goto L71
            Re.m0 r0 = r8.j()
            int r1 = r8.f17749T
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r8.f17750U
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Re.o0 r0 = r0.f17991f
            java.lang.String r3 = "Not all upload components initialized"
            r0.c(r3, r1, r2)
        L71:
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f17779y
            r1 = 1
            r0.set(r1)
            Re.O0 r0 = r8.k()
            r0.g()
            Re.o r0 = r8.f17760c
            Re.c4.t(r0)
            r0.y0()
            Re.o r0 = r8.f17760c
            Re.c4.t(r0)
            r0.g()
            r0.m()
            boolean r1 = r0.U()
            r2 = 0
            if (r1 == 0) goto Le3
            Re.S<java.lang.Long> r1 = Re.I.f17401t0
            r4 = 0
            java.lang.Object r5 = r1.a(r4)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 != 0) goto Lab
            goto Le3
        Lab:
            android.database.sqlite.SQLiteDatabase r5 = r0.p()
            Re.R0 r6 = r0.f18141a
            se.a r6 = r6.f17572H
            r6.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.Object r1 = r1.a(r4)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String[] r1 = new java.lang.String[]{r6, r1}
            java.lang.String r4 = "trigger_uris"
            java.lang.String r6 = "abs(timestamp_millis - ?) > cast(? as integer)"
            int r1 = r5.delete(r4, r6, r1)
            if (r1 <= 0) goto Le3
            Re.m0 r0 = r0.j()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Re.o0 r0 = r0.f17987H
            java.lang.String r4 = "Deleted stale trigger uris. rowsDeleted"
            r0.a(r1, r4)
        Le3:
            Re.t3 r0 = r8.f17773j
            Re.y0 r0 = r0.f18134h
            long r0 = r0.a()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L101
            Re.t3 r0 = r8.f17773j
            Re.y0 r0 = r0.f18134h
            se.a r1 = r8.b()
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            r0.b(r1)
        L101:
            r8.K()
            return
    }
}
