package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {
    public static final java.lang.Object a(p195j3.G r19, android.content.Context r20, p195j3.AbstractC5090j r21, p195j3.F r22, N5.Y r23, p150gi.c r24) {
            r5 = r19
            r3 = r20
            r2 = r21
            r0 = r24
            boolean r1 = r0 instanceof p195j3.v
            if (r1 == 0) goto L1c
            r1 = r0
            j3.v r1 = (p195j3.v) r1
            int r4 = r1.f60124k
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r4 & r6
            if (r7 == 0) goto L1c
            int r4 = r4 - r6
            r1.f60124k = r4
        L1a:
            r9 = r1
            goto L22
        L1c:
            j3.v r1 = new j3.v
            r1.<init>(r0)
            goto L1a
        L22:
            java.lang.Object r0 = r9.f60123j
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f60124k
            r11 = 2
            r12 = 0
            r13 = 1
            if (r1 == 0) goto L75
            if (r1 == r13) goto L51
            if (r1 != r11) goto L49
            java.lang.Object r1 = r9.f60118d
            z0.w r1 = (p506z0.InterfaceC7005w) r1
            java.lang.Object r2 = r9.f60117c
            z0.U0 r2 = (p506z0.U0) r2
            java.lang.Object r3 = r9.f60116b
            Nj.r0 r3 = (Nj.InterfaceC1721r0) r3
            java.lang.Object r4 = r9.f60115a
            j3.h r4 = (p195j3.C5088h) r4
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L46
            goto L13f
        L46:
            r0 = move-exception
            goto L167
        L49:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L51:
            z0.A r1 = r9.f60122h
            z0.U0 r2 = r9.f60121g
            Nj.J0 r3 = r9.f60120f
            j3.h r4 = r9.f60119e
            java.lang.Object r5 = r9.f60118d
            j3.F r5 = (p195j3.F) r5
            java.lang.Object r6 = r9.f60117c
            j3.j r6 = (p195j3.AbstractC5090j) r6
            java.lang.Object r7 = r9.f60116b
            android.content.Context r7 = (android.content.Context) r7
            java.lang.Object r8 = r9.f60115a
            j3.G r8 = (p195j3.G) r8
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L46
            r14 = r4
            r4 = r2
            r2 = r6
            r6 = r3
            r3 = r7
            r7 = r5
            r5 = r8
            goto L11e
        L75:
            p020ai.r.b(r0)
            j3.h r14 = new j3.h
            r14.<init>(r5)
            j3.B r0 = new j3.B
            r0.<init>(r11, r12)
            r15 = 3
            Nj.J0 r7 = Nj.C1699g.c(r5, r12, r12, r0, r15)
            Z2.a1 r8 = r2.a()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r16 = Qj.z0.a(r0)
            j3.u r0 = new j3.u
            r0.<init>(r5, r2, r3)
            java.lang.Object r1 = r23.invoke()
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            ei.e r4 = r5.getCoroutineContext()
            Nj.r0$a r6 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r4 = r4.get(r6)
            Nj.r0 r4 = (Nj.InterfaceC1721r0) r4
            if (r4 == 0) goto Lb3
            D0.g r6 = new D0.g
            r13 = 6
            r6.<init>(r1, r13)
            r4.G(r6)
        Lb3:
            ei.e r4 = r5.getCoroutineContext()
            ei.e r1 = r4.plus(r1)
            ei.e r0 = r1.plus(r0)
            z0.U0 r1 = new z0.U0
            r1.<init>(r0)
            X2.b r0 = new X2.b
            r0.<init>(r8)
            z0.A r4 = new z0.A
            r4.<init>(r1, r0)
            j3.w r0 = new j3.w     // Catch: java.lang.Throwable -> L164
            r6 = 0
            r18 = r4
            r4 = r1
            r1 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L160
            r13 = r1
            r1 = r4
            Nj.C1699g.c(r5, r14, r12, r0, r11)     // Catch: java.lang.Throwable -> L15d
            j3.x r0 = new j3.x     // Catch: java.lang.Throwable -> L15d
            r5 = r8
            r8 = 0
            r6 = r19
            r4 = r20
            r2 = r21
            r17 = r7
            r3 = r16
            r7 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L159
            r5 = r4
            r4 = r0
            r0 = r3
            r3 = r5
            r5 = r6
            Nj.C1699g.c(r5, r12, r12, r4, r15)     // Catch: java.lang.Throwable -> L159
            j3.y r4 = new j3.y     // Catch: java.lang.Throwable -> L159
            r4.<init>(r11, r12)     // Catch: java.lang.Throwable -> L159
            r9.f60115a = r5     // Catch: java.lang.Throwable -> L159
            r9.f60116b = r3     // Catch: java.lang.Throwable -> L159
            r9.f60117c = r2     // Catch: java.lang.Throwable -> L159
            r7 = r22
            r9.f60118d = r7     // Catch: java.lang.Throwable -> L159
            r9.f60119e = r14     // Catch: java.lang.Throwable -> L159
            r6 = r17
            r9.f60120f = r6     // Catch: java.lang.Throwable -> L154
            r9.f60121g = r1     // Catch: java.lang.Throwable -> L154
            r9.f60122h = r13     // Catch: java.lang.Throwable -> L154
            r8 = 1
            r9.f60124k = r8     // Catch: java.lang.Throwable -> L154
            java.lang.Object r0 = com.apple.android.music.library3.Q0.w(r0, r4, r9)     // Catch: java.lang.Throwable -> L154
            if (r0 != r10) goto L11c
            goto L13b
        L11c:
            r4 = r1
            r1 = r13
        L11e:
            com.apple.android.music.social.fragments.onboarding.v r0 = new com.apple.android.music.social.fragments.onboarding.v     // Catch: java.lang.Throwable -> L152
            r0.<init>(r5, r7, r2, r14)     // Catch: java.lang.Throwable -> L152
            r9.f60115a = r14     // Catch: java.lang.Throwable -> L152
            r9.f60116b = r6     // Catch: java.lang.Throwable -> L152
            r9.f60117c = r4     // Catch: java.lang.Throwable -> L152
            r9.f60118d = r1     // Catch: java.lang.Throwable -> L152
            r9.f60119e = r12     // Catch: java.lang.Throwable -> L152
            r9.f60120f = r12     // Catch: java.lang.Throwable -> L152
            r9.f60121g = r12     // Catch: java.lang.Throwable -> L152
            r9.f60122h = r12     // Catch: java.lang.Throwable -> L152
            r9.f60124k = r11     // Catch: java.lang.Throwable -> L152
            java.lang.Object r0 = r2.g(r3, r0, r9)     // Catch: java.lang.Throwable -> L152
            if (r0 != r10) goto L13c
        L13b:
            return r10
        L13c:
            r2 = r4
            r3 = r6
            r4 = r14
        L13f:
            r1.dispose()
            r4.d()
            r3.a(r12)
            r2.z()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L14e:
            r2 = r4
            r3 = r6
        L150:
            r4 = r14
            goto L167
        L152:
            r0 = move-exception
            goto L14e
        L154:
            r0 = move-exception
        L155:
            r2 = r1
            r3 = r6
            r1 = r13
            goto L150
        L159:
            r0 = move-exception
            r6 = r17
            goto L155
        L15d:
            r0 = move-exception
        L15e:
            r6 = r7
            goto L155
        L160:
            r0 = move-exception
            r13 = r1
            r1 = r4
            goto L15e
        L164:
            r0 = move-exception
            r13 = r4
            goto L15e
        L167:
            r1.dispose()
            r4.d()
            r3.a(r12)
            r2.z()
            throw r0
    }
}
