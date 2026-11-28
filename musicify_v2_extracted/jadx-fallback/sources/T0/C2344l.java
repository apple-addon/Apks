package T0;

/* JADX INFO: renamed from: T0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2344l extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r22 = this;
            r0 = r22
            java.lang.Object r0 = r0.receiver
            T0.m r0 = (T0.C2345m) r0
            T0.s r1 = r0.f20720a
            T0.J r2 = r1.f()
            F.L<T0.J> r3 = r0.f20722c
            F.L<T0.j> r11 = r0.f20723d
            r12 = 8
            r13 = 0
            if (r2 != 0) goto L5d
            java.lang.Object[] r2 = r11.f3555b
            long[] r14 = r11.f3554a
            int r15 = r14.length
            int r15 = r15 + (-2)
            if (r15 < 0) goto L114
            r4 = r13
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        L23:
            r6 = r14[r4]
            r22 = 7
            r20 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = ~r6
            long r8 = r8 << r22
            long r8 = r8 & r6
            long r8 = r8 & r20
            int r5 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r5 == 0) goto L58
            int r5 = r4 - r15
            int r5 = ~r5
            int r5 = r5 >>> 31
            int r5 = 8 - r5
            r8 = r13
        L3e:
            if (r8 >= r5) goto L56
            long r9 = r6 & r18
            int r9 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r9 >= 0) goto L52
            int r9 = r4 << 3
            int r9 = r9 + r8
            r9 = r2[r9]
            T0.j r9 = (T0.InterfaceC2342j) r9
            T0.H r10 = T0.H.Inactive
            r9.d(r10)
        L52:
            long r6 = r6 >> r12
            int r8 = r8 + 1
            goto L3e
        L56:
            if (r5 != r12) goto L114
        L58:
            if (r4 == r15) goto L114
            int r4 = r4 + 1
            goto L23
        L5d:
            r22 = 7
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            r20 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            boolean r4 = r2.f14366H
            if (r4 == 0) goto L114
            boolean r4 = r3.a(r2)
            if (r4 == 0) goto L75
            r2.x2()
        L75:
            T0.H r4 = r2.w2()
            O0.i$c r5 = r2.f14367a
            boolean r5 = r5.f14366H
            if (r5 != 0) goto L84
            java.lang.String r5 = "visitAncestors called on an unattached node"
            p234l1.a.b(r5)
        L84:
            O0.i$c r5 = r2.f14367a
            o1.E r2 = p291o1.C5571k.g(r2)
            r6 = r13
        L8b:
            if (r2 == 0) goto Ld7
            o1.b0 r7 = r2.f66494i0
            O0.i$c r7 = r7.f66680f
            int r7 = r7.f14370d
            r7 = r7 & 5120(0x1400, float:7.175E-42)
            if (r7 == 0) goto Lc8
        L97:
            if (r5 == 0) goto Lc8
            int r7 = r5.f14369c
            r8 = r7 & 5120(0x1400, float:7.175E-42)
            if (r8 == 0) goto Lc5
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto La5
            int r6 = r6 + 1
        La5:
            boolean r7 = r5 instanceof T0.InterfaceC2342j
            if (r7 == 0) goto Lc5
            boolean r7 = r11.a(r5)
            if (r7 != 0) goto Lb0
            goto Lc5
        Lb0:
            r7 = 1
            if (r6 > r7) goto Lba
            r7 = r5
            T0.j r7 = (T0.InterfaceC2342j) r7
            r7.d(r4)
            goto Lc2
        Lba:
            r7 = r5
            T0.j r7 = (T0.InterfaceC2342j) r7
            T0.H r8 = T0.H.ActiveParent
            r7.d(r8)
        Lc2:
            r11.l(r5)
        Lc5:
            O0.i$c r5 = r5.f14371e
            goto L97
        Lc8:
            o1.E r2 = r2.H()
            if (r2 == 0) goto Ld5
            o1.b0 r5 = r2.f66494i0
            if (r5 == 0) goto Ld5
            o1.I0 r5 = r5.f66679e
            goto L8b
        Ld5:
            r5 = 0
            goto L8b
        Ld7:
            java.lang.Object[] r2 = r11.f3555b
            long[] r4 = r11.f3554a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L114
            r6 = r13
        Le1:
            r7 = r4[r6]
            long r9 = ~r7
            long r9 = r9 << r22
            long r9 = r9 & r7
            long r9 = r9 & r20
            int r9 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r9 == 0) goto L10f
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            int r9 = 8 - r9
            r10 = r13
        Lf5:
            if (r10 >= r9) goto L10d
            long r14 = r7 & r18
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L109
            int r14 = r6 << 3
            int r14 = r14 + r10
            r14 = r2[r14]
            T0.j r14 = (T0.InterfaceC2342j) r14
            T0.H r15 = T0.H.Inactive
            r14.d(r15)
        L109:
            long r7 = r7 >> r12
            int r10 = r10 + 1
            goto Lf5
        L10d:
            if (r9 != r12) goto L114
        L10f:
            if (r6 == r5) goto L114
            int r6 = r6 + 1
            goto Le1
        L114:
            T0.J r2 = r1.f()
            if (r2 == 0) goto L124
            T0.J r2 = r1.f20728c
            T0.H r2 = r2.w2()
            T0.H r4 = T0.H.Inactive
            if (r2 != r4) goto L127
        L124:
            r1.z()
        L127:
            r3.e()
            r11.e()
            r0.f20724e = r13
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
