package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<p295o5.a> f57947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f57948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f57950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p116f5.e[] f57951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Zj.i f57952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F.C1095c<p116f5.e> f57953h;

    public h(int r4, p308oi.a<? extends p295o5.a> r5) {
            r3 = this;
            r0 = 1
            r3.<init>()
            r3.f57946a = r4
            r3.f57947b = r5
            java.util.concurrent.locks.ReentrantLock r5 = new java.util.concurrent.locks.ReentrantLock
            r5.<init>()
            r3.f57948c = r5
            f5.e[] r5 = new p116f5.e[r4]
            r3.f57951f = r5
            int r5 = Zj.j.f28621a
            Zj.i r5 = new Zj.i
            r1 = 0
            r5.<init>(r4, r1)
            r3.f57952g = r5
            F.c r5 = new F.c
            r5.<init>()
            r1 = 0
            if (r4 < r0) goto L46
            r2 = 1073741824(0x40000000, float:2.0)
            if (r4 > r2) goto L40
            int r1 = java.lang.Integer.bitCount(r4)
            if (r1 == r0) goto L35
            int r4 = r4 - r0
            int r4 = java.lang.Integer.highestOneBit(r4)
            int r4 = r4 << r0
        L35:
            int r0 = r4 + (-1)
            r5.f3594d = r0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r5.f3591a = r4
            r3.f57953h = r5
            return
        L40:
            java.lang.String r3 = "capacity must be <= 2^30"
            E.a.l(r3)
            throw r1
        L46:
            java.lang.String r3 = "capacity must be >= 1"
            E.a.l(r3)
            throw r1
    }

    public final java.lang.Object a(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p116f5.g
            if (r0 == 0) goto L13
            r0 = r7
            f5.g r0 = (p116f5.g) r0
            int r1 = r0.f57945d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57945d = r1
            goto L18
        L13:
            f5.g r0 = new f5.g
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f57943b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f57945d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            f5.h r6 = r0.f57942a
            p020ai.r.b(r7)
            goto L41
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            r0.f57942a = r6
            r0.f57945d = r3
            Zj.i r7 = r6.f57952g
            java.lang.Object r7 = r7.c(r0)
            if (r7 != r1) goto L41
            return r1
        L41:
            java.util.concurrent.locks.ReentrantLock r7 = r6.f57948c     // Catch: java.lang.Throwable -> L8c
            F.c<f5.e> r0 = r6.f57953h
            r7.lock()     // Catch: java.lang.Throwable -> L8c
            boolean r1 = r6.f57950e     // Catch: java.lang.Throwable -> L8e
            r2 = 0
            if (r1 != 0) goto L96
            int r1 = r0.f3592b     // Catch: java.lang.Throwable -> L8e
            int r4 = r0.f3593c     // Catch: java.lang.Throwable -> L8e
            if (r1 != r4) goto L74
            int r1 = r6.f57949d     // Catch: java.lang.Throwable -> L8e
            int r4 = r6.f57946a     // Catch: java.lang.Throwable -> L8e
            if (r1 < r4) goto L5a
            goto L74
        L5a:
            f5.e r1 = new f5.e     // Catch: java.lang.Throwable -> L8e
            oi.a<o5.a> r4 = r6.f57947b     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r4 = r4.invoke()     // Catch: java.lang.Throwable -> L8e
            o5.a r4 = (p295o5.a) r4     // Catch: java.lang.Throwable -> L8e
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L8e
            int r4 = r6.f57949d     // Catch: java.lang.Throwable -> L8e
            int r5 = r4 + 1
            r6.f57949d = r5     // Catch: java.lang.Throwable -> L8e
            f5.e[] r5 = r6.f57951f     // Catch: java.lang.Throwable -> L8e
            r5[r4] = r1     // Catch: java.lang.Throwable -> L8e
            r0.a(r1)     // Catch: java.lang.Throwable -> L8e
        L74:
            int r1 = r0.f3592b     // Catch: java.lang.Throwable -> L8e
            int r4 = r0.f3593c     // Catch: java.lang.Throwable -> L8e
            if (r1 == r4) goto L90
            E[] r4 = r0.f3591a     // Catch: java.lang.Throwable -> L8e
            r5 = r4[r1]     // Catch: java.lang.Throwable -> L8e
            r4[r1] = r2     // Catch: java.lang.Throwable -> L8e
            int r1 = r1 + r3
            int r2 = r0.f3594d     // Catch: java.lang.Throwable -> L8e
            r1 = r1 & r2
            r0.f3592b = r1     // Catch: java.lang.Throwable -> L8e
            f5.e r5 = (p116f5.e) r5     // Catch: java.lang.Throwable -> L8e
            r7.unlock()     // Catch: java.lang.Throwable -> L8c
            return r5
        L8c:
            r7 = move-exception
            goto La2
        L8e:
            r0 = move-exception
            goto L9e
        L90:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L8e
            r0.<init>()     // Catch: java.lang.Throwable -> L8e
            throw r0     // Catch: java.lang.Throwable -> L8e
        L96:
            java.lang.String r0 = "Connection pool is closed"
            r1 = 21
            H1.a.o(r1, r0)     // Catch: java.lang.Throwable -> L8e
            throw r2     // Catch: java.lang.Throwable -> L8e
        L9e:
            r7.unlock()     // Catch: java.lang.Throwable -> L8c
            throw r0     // Catch: java.lang.Throwable -> L8c
        La2:
            Zj.i r6 = r6.f57952g
            r6.release()
            throw r7
    }

    public final void b() {
            r5 = this;
            r0 = 1
            java.util.concurrent.locks.ReentrantLock r1 = r5.f57948c
            r1.lock()
            r5.f57950e = r0     // Catch: java.lang.Throwable -> L16
            f5.e[] r5 = r5.f57951f     // Catch: java.lang.Throwable -> L16
            int r2 = r5.length     // Catch: java.lang.Throwable -> L16
            r3 = 0
        Lc:
            if (r3 >= r2) goto L1a
            r4 = r5[r3]     // Catch: java.lang.Throwable -> L16
            if (r4 == 0) goto L18
            r4.close()     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r5 = move-exception
            goto L20
        L18:
            int r3 = r3 + r0
            goto Lc
        L1a:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16
            r1.unlock()
            return
        L20:
            r1.unlock()
            throw r5
    }

    public final void c(java.lang.StringBuilder r13) {
            r12 = this;
            java.lang.String r0 = ", "
            F.c<f5.e> r1 = r12.f57953h
            java.util.concurrent.locks.ReentrantLock r2 = r12.f57948c
            r2.lock()
            ci.b r3 = Bd.c.i()     // Catch: java.lang.Throwable -> L10c
            int r4 = r1.f3593c     // Catch: java.lang.Throwable -> L10c
            int r5 = r1.f3592b     // Catch: java.lang.Throwable -> L10c
            int r4 = r4 - r5
            int r5 = r1.f3594d     // Catch: java.lang.Throwable -> L10c
            r4 = r4 & r5
            r5 = 0
            r6 = r5
        L17:
            if (r6 >= r4) goto L3a
            if (r6 < 0) goto L34
            int r7 = r1.f3593c     // Catch: java.lang.Throwable -> L10c
            int r8 = r1.f3592b     // Catch: java.lang.Throwable -> L10c
            int r7 = r7 - r8
            int r9 = r1.f3594d     // Catch: java.lang.Throwable -> L10c
            r7 = r7 & r9
            if (r6 >= r7) goto L34
            E[] r7 = r1.f3591a     // Catch: java.lang.Throwable -> L10c
            int r8 = r8 + r6
            r8 = r8 & r9
            r7 = r7[r8]     // Catch: java.lang.Throwable -> L10c
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> L10c
            r3.add(r7)     // Catch: java.lang.Throwable -> L10c
            int r6 = r6 + 1
            goto L17
        L34:
            java.lang.ArrayIndexOutOfBoundsException r12 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L10c
            r12.<init>()     // Catch: java.lang.Throwable -> L10c
            throw r12     // Catch: java.lang.Throwable -> L10c
        L3a:
            ci.b r6 = Bd.c.d(r3)     // Catch: java.lang.Throwable -> L10c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10c
            r1.<init>()     // Catch: java.lang.Throwable -> L10c
            r3 = 9
            r1.append(r3)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r3 = r12.toString()     // Catch: java.lang.Throwable -> L10c
            r1.append(r3)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r3 = " ("
            r1.append(r3)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L10c
            r13.append(r1)     // Catch: java.lang.Throwable -> L10c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10c
            r1.<init>()     // Catch: java.lang.Throwable -> L10c
            java.lang.String r3 = "capacity="
            r1.append(r3)     // Catch: java.lang.Throwable -> L10c
            int r3 = r12.f57946a     // Catch: java.lang.Throwable -> L10c
            r1.append(r3)     // Catch: java.lang.Throwable -> L10c
            r1.append(r0)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L10c
            r13.append(r1)     // Catch: java.lang.Throwable -> L10c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10c
            r1.<init>()     // Catch: java.lang.Throwable -> L10c
            java.lang.String r3 = "permits="
            r1.append(r3)     // Catch: java.lang.Throwable -> L10c
            Zj.i r3 = r12.f57952g     // Catch: java.lang.Throwable -> L10c
            r3.getClass()     // Catch: java.lang.Throwable -> L10c
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Zj.g.f28616g     // Catch: java.lang.Throwable -> L10c
            int r3 = r4.get(r3)     // Catch: java.lang.Throwable -> L10c
            int r3 = java.lang.Math.max(r3, r5)     // Catch: java.lang.Throwable -> L10c
            r1.append(r3)     // Catch: java.lang.Throwable -> L10c
            r1.append(r0)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L10c
            r13.append(r0)     // Catch: java.lang.Throwable -> L10c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10c
            r0.<init>()     // Catch: java.lang.Throwable -> L10c
            java.lang.String r1 = "queue=(size="
            r0.append(r1)     // Catch: java.lang.Throwable -> L10c
            int r1 = r6.d()     // Catch: java.lang.Throwable -> L10c
            r0.append(r1)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r1 = ")["
            r0.append(r1)     // Catch: java.lang.Throwable -> L10c
            r11 = 63
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.String r1 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L10c
            r0.append(r1)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r1 = "], "
            r0.append(r1)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L10c
            r13.append(r0)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r0 = ")"
            r13.append(r0)     // Catch: java.lang.Throwable -> L10c
            r0 = 10
            r13.append(r0)     // Catch: java.lang.Throwable -> L10c
            f5.e[] r12 = r12.f57951f     // Catch: java.lang.Throwable -> L10c
            int r1 = r12.length     // Catch: java.lang.Throwable -> L10c
            r3 = r5
        Ld7:
            if (r5 >= r1) goto L112
            r4 = r12[r5]     // Catch: java.lang.Throwable -> L10c
            int r3 = r3 + 1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10c
            r6.<init>()     // Catch: java.lang.Throwable -> L10c
            java.lang.String r7 = "\t\t["
            r6.append(r7)     // Catch: java.lang.Throwable -> L10c
            r6.append(r3)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r7 = "] - "
            r6.append(r7)     // Catch: java.lang.Throwable -> L10c
            if (r4 == 0) goto Lf8
            o5.a r7 = r4.f57928a     // Catch: java.lang.Throwable -> L10c
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L10c
            goto Lf9
        Lf8:
            r7 = 0
        Lf9:
            r6.append(r7)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L10c
            r13.append(r6)     // Catch: java.lang.Throwable -> L10c
            r13.append(r0)     // Catch: java.lang.Throwable -> L10c
            if (r4 == 0) goto L10f
            r4.c(r13)     // Catch: java.lang.Throwable -> L10c
            goto L10f
        L10c:
            r0 = move-exception
            r12 = r0
            goto L118
        L10f:
            int r5 = r5 + 1
            goto Ld7
        L112:
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L10c
            r2.unlock()
            return
        L118:
            r2.unlock()
            throw r12
    }

    public final void d(p116f5.e r3) {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f57948c
            r0.lock()
            F.c<f5.e> r1 = r2.f57953h     // Catch: java.lang.Throwable -> L15
            r1.a(r3)     // Catch: java.lang.Throwable -> L15
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            r0.unlock()
            Zj.i r2 = r2.f57952g
            r2.release()
            return
        L15:
            r2 = move-exception
            r0.unlock()
            throw r2
    }
}
