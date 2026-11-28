package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements T3.a, p450w4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f2889a;

    public i() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f2889a = r0
            return
    }

    public i(int r1) {
            r0 = this;
            r0.<init>()
            int[] r1 = new int[r1]
            Qj.y0 r1 = Qj.z0.a(r1)
            r0.f2889a = r1
            return
    }

    public /* synthetic */ i(java.lang.Object r1) {
            r0 = this;
            r0.f2889a = r1
            r0.<init>()
            return
    }

    @Override // T3.a
    public Uf.E a(long r5) {
            r4 = this;
            int r0 = r4.g(r5)
            if (r0 != 0) goto Lb
            Uf.E$b r4 = Uf.E.f22670b
            Uf.l0 r4 = Uf.l0.f22820e
            return r4
        Lb:
            java.lang.Object r4 = r4.f2889a
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            int r0 = r0 + (-1)
            java.lang.Object r4 = r4.get(r0)
            w4.c r4 = (p450w4.c) r4
            long r0 = r4.f80213d
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L2c
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L27
            goto L2c
        L27:
            Uf.E$b r4 = Uf.E.f22670b
            Uf.l0 r4 = Uf.l0.f22820e
            return r4
        L2c:
            Uf.E<B3.a> r4 = r4.f80210a
            return r4
    }

    @Override // T3.a
    public long b(long r8) {
            r7 = this;
            java.lang.Object r7 = r7.f2889a
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            boolean r0 = r7.isEmpty()
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L61
            r0 = 0
            java.lang.Object r0 = r7.get(r0)
            w4.c r0 = (p450w4.c) r0
            long r3 = r0.f80211b
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 >= 0) goto L1d
            goto L61
        L1d:
            r0 = 1
            r3 = r0
        L1f:
            int r4 = r7.size()
            if (r3 >= r4) goto L4c
            java.lang.Object r4 = r7.get(r3)
            w4.c r4 = (p450w4.c) r4
            long r4 = r4.f80211b
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 != 0) goto L32
            return r4
        L32:
            if (r6 >= 0) goto L49
            int r3 = r3 - r0
            java.lang.Object r7 = r7.get(r3)
            w4.c r7 = (p450w4.c) r7
            long r3 = r7.f80213d
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L46
            int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r8 > 0) goto L46
            return r3
        L46:
            long r7 = r7.f80211b
            return r7
        L49:
            int r3 = r3 + 1
            goto L1f
        L4c:
            java.lang.Object r7 = Re.M.d(r7)
            w4.c r7 = (p450w4.c) r7
            long r3 = r7.f80213d
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L5e
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 >= 0) goto L5d
            goto L5e
        L5d:
            return r3
        L5e:
            long r7 = r7.f80211b
            return r7
        L61:
            return r1
    }

    @Override // T3.a
    public boolean c(p450w4.c r10, long r11) {
            r9 = this;
            long r0 = r10.f80211b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 == 0) goto Lf
            r4 = r6
            goto L10
        Lf:
            r4 = r5
        L10:
            F3.m.n(r4)
            int r4 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r4 > 0) goto L23
            long r7 = r10.f80213d
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            int r2 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r2 >= 0) goto L23
        L21:
            r2 = r6
            goto L24
        L23:
            r2 = r5
        L24:
            java.lang.Object r9 = r9.f2889a
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            int r3 = r9.size()
            int r3 = r3 - r6
        L2d:
            if (r3 < 0) goto L50
            java.lang.Object r4 = r9.get(r3)
            w4.c r4 = (p450w4.c) r4
            long r7 = r4.f80211b
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 < 0) goto L40
            int r3 = r3 + r6
            r9.add(r3, r10)
            return r2
        L40:
            java.lang.Object r4 = r9.get(r3)
            w4.c r4 = (p450w4.c) r4
            long r7 = r4.f80211b
            int r4 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r4 > 0) goto L4d
            r2 = r5
        L4d:
            int r3 = r3 + (-1)
            goto L2d
        L50:
            r9.add(r5, r10)
            return r2
    }

    @Override // T3.a
    public void clear() {
            r0 = this;
            java.lang.Object r0 = r0.f2889a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            return
    }

    @Override // T3.a
    public long d(long r10) {
            r9 = this;
            java.lang.Object r9 = r9.f2889a
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            boolean r0 = r9.isEmpty()
            r1 = -9223372036854775808
            if (r0 == 0) goto Ld
            return r1
        Ld:
            r0 = 0
            java.lang.Object r3 = r9.get(r0)
            w4.c r3 = (p450w4.c) r3
            long r3 = r3.f80211b
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 >= 0) goto L23
            java.lang.Object r9 = r9.get(r0)
            w4.c r9 = (p450w4.c) r9
            long r9 = r9.f80211b
            return r9
        L23:
            r0 = 1
            r3 = r0
        L25:
            int r4 = r9.size()
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 >= r4) goto L58
            java.lang.Object r4 = r9.get(r3)
            w4.c r4 = (p450w4.c) r4
            long r7 = r4.f80211b
            int r7 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r7 >= 0) goto L55
            int r3 = r3 - r0
            java.lang.Object r9 = r9.get(r3)
            w4.c r9 = (p450w4.c) r9
            long r0 = r9.f80213d
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            long r2 = r4.f80211b
            if (r9 == 0) goto L54
            int r9 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r9 <= 0) goto L54
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 >= 0) goto L54
            return r0
        L54:
            return r2
        L55:
            int r3 = r3 + 1
            goto L25
        L58:
            java.lang.Object r9 = Re.M.d(r9)
            w4.c r9 = (p450w4.c) r9
            long r3 = r9.f80213d
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 == 0) goto L69
            int r9 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r9 >= 0) goto L69
            return r3
        L69:
            return r1
    }

    @Override // T3.a
    public void e(long r6) {
            r5 = this;
            int r0 = r5.g(r6)
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.Object r5 = r5.f2889a
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r1 = r0 + (-1)
            java.lang.Object r1 = r5.get(r1)
            w4.c r1 = (p450w4.c) r1
            long r1 = r1.f80213d
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L22
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 < 0) goto L24
        L22:
            int r0 = r0 + (-1)
        L24:
            r6 = 0
            java.util.List r5 = r5.subList(r6, r0)
            r5.clear()
            return
    }

    public p129fi.a f(androidx.room.K.b r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof androidx.room.C2983q
            if (r0 == 0) goto L13
            r0 = r6
            androidx.room.q r0 = (androidx.room.C2983q) r0
            int r1 = r0.f33799c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33799c = r1
            goto L18
        L13:
            androidx.room.q r0 = new androidx.room.q
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f33797a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33799c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r6)
            goto L3f
        L2f:
            p020ai.r.b(r6)
            r0.f33799c = r3
            java.lang.Object r4 = r4.f2889a
            Qj.y0 r4 = (Qj.y0) r4
            java.lang.Object r4 = r4.collect(r5, r0)
            if (r4 != r1) goto L3f
            return r1
        L3f:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }

    public int g(long r4) {
            r3 = this;
            r0 = 0
        L1:
            java.lang.Object r1 = r3.f2889a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            if (r0 >= r2) goto L1b
            java.lang.Object r1 = r1.get(r0)
            w4.c r1 = (p450w4.c) r1
            long r1 = r1.f80211b
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 >= 0) goto L18
            return r0
        L18:
            int r0 = r0 + 1
            goto L1
        L1b:
            int r3 = r1.size()
            return r3
    }

    @Override // p450w4.h
    public java.util.List getCues(long r3) {
            r2 = this;
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto Lb
            java.lang.Object r2 = r2.f2889a
            java.util.List r2 = (java.util.List) r2
            return r2
        Lb:
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
    }

    @Override // p450w4.h
    public long getEventTime(int r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            F3.m.n(r0)
            r0 = 0
            return r0
    }

    @Override // p450w4.h
    public int getEventTimeCount() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p450w4.h
    public int getNextEventTimeIndex(long r3) {
            r2 = this;
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8
            r2 = 0
            return r2
        L8:
            r2 = -1
            return r2
    }

    public void h(java.util.Set r8) {
            r7 = this;
            java.lang.String r0 = "tableIds"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto Lc
            goto L39
        Lc:
            java.lang.Object r0 = r7.f2889a
            Qj.y0 r0 = (Qj.y0) r0
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            int[] r2 = (int[]) r2
            int r3 = r2.length
            int[] r4 = new int[r3]
            r5 = 0
        L1b:
            if (r5 >= r3) goto L33
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            boolean r6 = r8.contains(r6)
            if (r6 == 0) goto L2c
            r6 = r2[r5]
            int r6 = r6 + 1
            goto L2e
        L2c:
            r6 = r2[r5]
        L2e:
            r4[r5] = r6
            int r5 = r5 + 1
            goto L1b
        L33:
            boolean r0 = r0.compareAndSet(r1, r4)
            if (r0 == 0) goto Lc
        L39:
            return
    }
}
