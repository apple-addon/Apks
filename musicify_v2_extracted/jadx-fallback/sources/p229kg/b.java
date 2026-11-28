package p229kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Re.Q {
    public static java.lang.String b(androidx.glance.appwidget.protobuf.AbstractC2886i r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.size()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r5.size()
            if (r1 >= r2) goto L8f
            byte r2 = r5.d(r1)
            r3 = 34
            if (r2 == r3) goto L86
            r3 = 39
            if (r2 == r3) goto L80
            r3 = 92
            if (r2 == r3) goto L7a
            switch(r2) {
                case 7: goto L74;
                case 8: goto L6e;
                case 9: goto L68;
                case 10: goto L62;
                case 11: goto L5c;
                case 12: goto L56;
                case 13: goto L50;
                default: goto L23;
            }
        L23:
            r4 = 32
            if (r2 < r4) goto L30
            r4 = 126(0x7e, float:1.77E-43)
            if (r2 > r4) goto L30
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L30:
            r0.append(r3)
            int r3 = r2 >>> 6
            r3 = r3 & 3
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            int r3 = r2 >>> 3
            r3 = r3 & 7
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            r2 = r2 & 7
            int r2 = r2 + 48
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L50:
            java.lang.String r2 = "\\r"
            r0.append(r2)
            goto L8b
        L56:
            java.lang.String r2 = "\\f"
            r0.append(r2)
            goto L8b
        L5c:
            java.lang.String r2 = "\\v"
            r0.append(r2)
            goto L8b
        L62:
            java.lang.String r2 = "\\n"
            r0.append(r2)
            goto L8b
        L68:
            java.lang.String r2 = "\\t"
            r0.append(r2)
            goto L8b
        L6e:
            java.lang.String r2 = "\\b"
            r0.append(r2)
            goto L8b
        L74:
            java.lang.String r2 = "\\a"
            r0.append(r2)
            goto L8b
        L7a:
            java.lang.String r2 = "\\\\"
            r0.append(r2)
            goto L8b
        L80:
            java.lang.String r2 = "\\'"
            r0.append(r2)
            goto L8b
        L86:
            java.lang.String r2 = "\\\""
            r0.append(r2)
        L8b:
            int r1 = r1 + 1
            goto La
        L8f:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static void c(java.lang.Class r4) {
            Bh.e r0 = new Bh.e
            java.lang.String r4 = r4.getName()
            java.lang.String r1 = "It is not allowed to subscribe with a(n) "
            java.lang.String r2 = " multiple times. Please create a fresh instance of "
            java.lang.String r3 = " and subscribe that to the target source instead."
            java.lang.String r4 = J3.C1344j.e(r1, r4, r2, r4, r3)
            r0.<init>(r4)
            Vh.a.a(r0)
            return
    }

    public static void d(java.util.concurrent.atomic.AtomicReference r1, Ah.b r2, java.lang.Class r3) {
            java.lang.String r0 = "next is null"
            java.util.Objects.requireNonNull(r2, r0)
        L5:
            r0 = 0
            boolean r0 = r1.compareAndSet(r0, r2)
            if (r0 == 0) goto Ld
            return
        Ld:
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L5
            r2.dispose()
            java.lang.Object r1 = r1.get()
            Eh.b r2 = Eh.b.DISPOSED
            if (r1 == r2) goto L21
            c(r3)
        L21:
            return
    }

    public static final void e(p447w1.y r8, int r9, p429v1.h r10) {
            B0.c r0 = new B0.c
            r1 = 16
            w1.y[] r1 = new p447w1.y[r1]
            r2 = 0
            r0.<init>(r2, r1)
            java.util.List r8 = r8.i(r2, r2)
        Le:
            int r1 = r0.f757c
            r0.g(r1, r8)
        L13:
            int r8 = r0.f757c
            if (r8 == 0) goto L8c
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.t(r8)
            w1.y r8 = (p447w1.y) r8
            boolean r1 = p447w1.C.c(r8)
            if (r1 != 0) goto L13
            w1.K<kotlin.Unit> r1 = p447w1.D.f80074i
            w1.q r3 = r8.f80189d
            F.K<w1.K<?>, java.lang.Object> r4 = r3.f80178a
            boolean r1 = r4.b(r1)
            if (r1 == 0) goto L32
            goto L13
        L32:
            o1.d0 r1 = r8.d()
            if (r1 == 0) goto L85
            r4 = 1
            U0.d r5 = Gj.C1149a.g(r1, r4)
            O1.k r5 = C3.C0984b.l(r5)
            int r6 = r5.f14402a
            int r7 = r5.f14404c
            if (r6 >= r7) goto L13
            int r6 = r5.f14403b
            int r7 = r5.f14405d
            if (r6 < r7) goto L4e
            goto L13
        L4e:
            w1.K<oi.p<U0.c, kotlin.coroutines.Continuation<? super U0.c>, java.lang.Object>> r6 = p447w1.C6561p.f80157e
            java.lang.Object r6 = p447w1.r.a(r3, r6)
            oi.p r6 = (p308oi.p) r6
            w1.K<w1.n> r7 = p447w1.D.f80086v
            java.lang.Object r3 = p447w1.r.a(r3, r7)
            w1.n r3 = (p447w1.C6559n) r3
            if (r6 == 0) goto L80
            if (r3 == 0) goto L80
            oi.a<java.lang.Float> r3 = r3.f80148b
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 <= 0) goto L80
            int r4 = r4 + r9
            v1.l r3 = new v1.l
            r3.<init>(r8, r4, r5, r1)
            r10.invoke(r3)
            e(r8, r4, r10)
            goto L13
        L80:
            java.util.List r8 = r8.i(r2, r2)
            goto Le
        L85:
            java.lang.String r8 = "Expected semantics node to have a coordinator."
            ai.h r8 = J3.C1336f.a(r8)
            throw r8
        L8c:
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            com.google.android.gms.internal.measurement.f5 r0 = com.google.android.gms.internal.measurement.C4600f5.f53743b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.e5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4593e5) r0
            boolean r0 = r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
