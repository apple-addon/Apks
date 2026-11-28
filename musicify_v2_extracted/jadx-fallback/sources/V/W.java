package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V.Z f23076a;

    public W(V.Z r1) {
            r0 = this;
            r0.<init>()
            r0.f23076a = r1
            return
    }

    public final java.util.ArrayList a(int r23) {
            r22 = this;
            r0 = 1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = r22
            V.Z r2 = r2.f23076a
            M0.g r3 = M0.g.a.a()
            r5 = 0
            if (r3 == 0) goto L17
            oi.l r4 = r3.e()
            r10 = r4
            goto L18
        L17:
            r10 = r5
        L18:
            M0.g r11 = M0.g.a.b(r3)
            boolean r4 = r2.f23081b     // Catch: java.lang.Throwable -> L8b
            if (r4 == 0) goto L24
            V.H r4 = r2.f23082c     // Catch: java.lang.Throwable -> L8b
        L22:
            r9 = r4
            goto L2d
        L24:
            z0.C0 r4 = r2.f23084e     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L8b
            V.H r4 = (V.H) r4     // Catch: java.lang.Throwable -> L8b
            goto L22
        L2d:
            if (r9 == 0) goto L8f
            kotlin.jvm.internal.D r6 = new kotlin.jvm.internal.D     // Catch: java.lang.Throwable -> L8b
            r6.<init>()     // Catch: java.lang.Throwable -> L8b
            r6.f62967a = r0     // Catch: java.lang.Throwable -> L8b
            oi.l<java.lang.Integer, java.util.List<kotlin.Pair<java.lang.Integer, O1.a>>> r4 = r9.f23000k     // Catch: java.lang.Throwable -> L8b
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r4 = r4.invoke(r7)     // Catch: java.lang.Throwable -> L8b
            r7 = r4
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L8b
            r4 = r7
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L8b
            int r12 = r4.size()     // Catch: java.lang.Throwable -> L8b
            r4 = 0
            r13 = r4
        L4c:
            if (r13 >= r12) goto L8d
            java.lang.Object r4 = r7.get(r13)     // Catch: java.lang.Throwable -> L8b
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Throwable -> L8b
            W.f0 r14 = r2.f23093o     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r8 = r4.getFirst()     // Catch: java.lang.Throwable -> L8b
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> L8b
            int r15 = r8.intValue()     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r4 = r4.getSecond()     // Catch: java.lang.Throwable -> L8b
            O1.a r4 = (O1.a) r4     // Catch: java.lang.Throwable -> L8b
            r20 = r0
            r21 = r1
            long r0 = r4.f14391a     // Catch: java.lang.Throwable -> L8b
            L0.u r4 = V.Z.w     // Catch: java.lang.Throwable -> L8b
            V.V r19 = new V.V     // Catch: java.lang.Throwable -> L8b
            r8 = r23
            r4 = r19
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8b
            r19 = r4
            r18 = 0
            r16 = r0
            W.f0$b r0 = r14.a(r15, r16, r18, r19)     // Catch: java.lang.Throwable -> L8b
            r1 = r21
            r1.add(r0)     // Catch: java.lang.Throwable -> L8b
            int r13 = r13 + 1
            r0 = r20
            goto L4c
        L8b:
            r0 = move-exception
            goto L93
        L8d:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8b
        L8f:
            M0.g.a.d(r3, r11, r10)
            return r1
        L93:
            M0.g.a.d(r3, r11, r10)
            throw r0
    }
}
