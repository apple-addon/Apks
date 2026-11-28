package p493y7;

/* JADX INFO: renamed from: y7.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6918o {

    /* JADX INFO: renamed from: y7.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.composables.tracklist.CollectionTrackListKt$CloseSwipeActionsOnScroll$1$1", f = "CollectionTrackList.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U.L f85028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Wb.s f85029b;

        public a(U.L r1, Wb.s r2, kotlin.coroutines.Continuation<? super p493y7.C6918o.a> r3) {
                r0 = this;
                r0.f85028a = r1
                r0.f85029b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                y7.o$a r2 = new y7.o$a
                U.L r0 = r1.f85028a
                Wb.s r1 = r1.f85029b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                y7.o$a r0 = (p493y7.C6918o.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                U.L r2 = r1.f85028a
                O.D r2 = r2.f21611i
                boolean r2 = r2.b()
                if (r2 == 0) goto L15
                r2 = 0
                Wb.s r1 = r1.f85029b
                r1.b(r2)
            L15:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public static final void a(U.L r7, Wb.s r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = 1579539320(0x5e25db78, float:2.9878195E18)
            z0.q r9 = r9.i(r0)
            r0 = r10 & 6
            r1 = 4
            if (r0 != 0) goto L17
            boolean r0 = r9.O(r7)
            if (r0 == 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r10
            goto L18
        L17:
            r0 = r10
        L18:
            r2 = r10 & 48
            r3 = 32
            if (r2 != 0) goto L29
            boolean r2 = r9.O(r8)
            if (r2 == 0) goto L26
            r2 = r3
            goto L28
        L26:
            r2 = 16
        L28:
            r0 = r0 | r2
        L29:
            r2 = r0 & 19
            r4 = 18
            if (r2 != r4) goto L3a
            boolean r2 = r9.j()
            if (r2 != 0) goto L36
            goto L3a
        L36:
            r9.I()
            goto L76
        L3a:
            O.D r2 = r7.f21611i
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r4 = 2100148031(0x7d2db73f, float:1.4431744E37)
            r9.P(r4)
            r4 = r0 & 14
            r5 = 0
            r6 = 1
            if (r4 != r1) goto L52
            r1 = r6
            goto L53
        L52:
            r1 = r5
        L53:
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r3) goto L58
            goto L59
        L58:
            r6 = r5
        L59:
            r0 = r1 | r6
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L65
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L6e
        L65:
            y7.o$a r1 = new y7.o$a
            r0 = 0
            r1.<init>(r7, r8, r0)
            r9.t(r1)
        L6e:
            oi.p r1 = (p308oi.p) r1
            r9.Y(r5)
            p506z0.V.g(r2, r1, r9)
        L76:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L84
            I.z0 r0 = new I.z0
            r1 = 2
            r0.<init>(r10, r1, r7, r8)
            r9.f85921d = r0
        L84:
            return
    }

    public static final void b(O0.i.a r32, S.T0 r33, U.L r34, Qj.InterfaceC1832g r35, p506z0.InterfaceC7000t0 r36, D7.q r37, D7.r r38, boolean r39, p397t7.i r40, p308oi.l r41, p308oi.p r42, p308oi.p r43, H0.h r44, H0.h r45, p308oi.p r46, p308oi.l r47, H0.h r48, p506z0.InterfaceC6988n r49, int r50, int r51) {
            r1 = r34
            r6 = r35
            r7 = r36
            r0 = r40
            r10 = r41
            r12 = r42
            r13 = r43
            r8 = r44
            r9 = r45
            r11 = r47
            r14 = r50
            r15 = r51
            java.lang.String r2 = "trackListFlow"
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "trackStates"
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "onEvent"
            kotlin.jvm.internal.l.g(r10, r2)
            java.lang.String r2 = "onLibraryAction"
            kotlin.jvm.internal.l.g(r12, r2)
            java.lang.String r2 = "onQueueAction"
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "relatedContent"
            kotlin.jvm.internal.l.g(r11, r2)
            r2 = 507780906(0x1e441f2a, float:1.0382598E-20)
            r3 = r49
            z0.q r4 = r3.i(r2)
            r2 = r14 | 6
            r3 = r14 & 48
            r16 = 32
            if (r3 != 0) goto L57
            r3 = r33
            boolean r17 = r4.O(r3)
            if (r17 == 0) goto L52
            r17 = r16
            goto L54
        L52:
            r17 = 16
        L54:
            r2 = r2 | r17
            goto L59
        L57:
            r3 = r33
        L59:
            r5 = r14 & 384(0x180, float:5.38E-43)
            r17 = 128(0x80, float:1.8E-43)
            r18 = 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L6d
            boolean r5 = r4.O(r1)
            if (r5 == 0) goto L6a
            r5 = r18
            goto L6c
        L6a:
            r5 = r17
        L6c:
            r2 = r2 | r5
        L6d:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            r19 = 1024(0x400, float:1.435E-42)
            r20 = 2048(0x800, float:2.87E-42)
            if (r5 != 0) goto L81
            boolean r5 = r4.C(r6)
            if (r5 == 0) goto L7e
            r5 = r20
            goto L80
        L7e:
            r5 = r19
        L80:
            r2 = r2 | r5
        L81:
            r5 = r14 & 24576(0x6000, float:3.4438E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            r22 = 16384(0x4000, float:2.2959E-41)
            if (r5 != 0) goto L95
            boolean r5 = r4.O(r7)
            if (r5 == 0) goto L92
            r5 = r22
            goto L94
        L92:
            r5 = r21
        L94:
            r2 = r2 | r5
        L95:
            r5 = 196608(0x30000, float:2.75506E-40)
            r23 = r14 & r5
            r24 = 131072(0x20000, float:1.83671E-40)
            r25 = 65536(0x10000, float:9.1835E-41)
            r7 = r37
            if (r23 != 0) goto Lae
            boolean r23 = r4.O(r7)
            if (r23 == 0) goto Laa
            r23 = r24
            goto Lac
        Laa:
            r23 = r25
        Lac:
            r2 = r2 | r23
        Lae:
            r23 = 1572864(0x180000, float:2.204052E-39)
            r26 = r14 & r23
            r27 = 524288(0x80000, float:7.34684E-40)
            r28 = 1048576(0x100000, float:1.469368E-39)
            r7 = r38
            if (r26 != 0) goto Lc7
            boolean r26 = r4.O(r7)
            if (r26 == 0) goto Lc3
            r26 = r28
            goto Lc5
        Lc3:
            r26 = r27
        Lc5:
            r2 = r2 | r26
        Lc7:
            r26 = 12582912(0xc00000, float:1.7632415E-38)
            r26 = r14 & r26
            r7 = r39
            if (r26 != 0) goto Ldc
            boolean r26 = r4.c(r7)
            if (r26 == 0) goto Ld8
            r26 = 8388608(0x800000, float:1.1754944E-38)
            goto Lda
        Ld8:
            r26 = 4194304(0x400000, float:5.877472E-39)
        Lda:
            r2 = r2 | r26
        Ldc:
            r26 = 100663296(0x6000000, float:2.4074124E-35)
            r26 = r14 & r26
            if (r26 != 0) goto Lef
            boolean r26 = r4.O(r0)
            if (r26 == 0) goto Leb
            r26 = 67108864(0x4000000, float:1.5046328E-36)
            goto Led
        Leb:
            r26 = 33554432(0x2000000, float:9.403955E-38)
        Led:
            r2 = r2 | r26
        Lef:
            r26 = 805306368(0x30000000, float:4.656613E-10)
            r26 = r14 & r26
            if (r26 != 0) goto L102
            boolean r26 = r4.C(r10)
            if (r26 == 0) goto Lfe
            r26 = 536870912(0x20000000, float:1.0842022E-19)
            goto L100
        Lfe:
            r26 = 268435456(0x10000000, float:2.524355E-29)
        L100:
            r2 = r2 | r26
        L102:
            r26 = r15 & 6
            if (r26 != 0) goto L114
            boolean r26 = r4.C(r12)
            if (r26 == 0) goto L10f
            r26 = 4
            goto L111
        L10f:
            r26 = 2
        L111:
            r26 = r15 | r26
            goto L116
        L114:
            r26 = r15
        L116:
            r29 = r15 & 48
            if (r29 != 0) goto L125
            boolean r29 = r4.C(r13)
            if (r29 == 0) goto L121
            goto L123
        L121:
            r16 = 16
        L123:
            r26 = r26 | r16
        L125:
            r49 = r5
            r5 = r15 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L135
            boolean r5 = r4.C(r8)
            if (r5 == 0) goto L133
            r17 = r18
        L133:
            r26 = r26 | r17
        L135:
            r5 = r15 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L143
            boolean r5 = r4.C(r9)
            if (r5 == 0) goto L141
            r19 = r20
        L141:
            r26 = r26 | r19
        L143:
            r5 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L154
            r5 = r46
            boolean r16 = r4.C(r5)
            if (r16 == 0) goto L151
            r21 = r22
        L151:
            r26 = r26 | r21
            goto L156
        L154:
            r5 = r46
        L156:
            r16 = r15 & r49
            if (r16 != 0) goto L165
            boolean r16 = r4.C(r11)
            if (r16 == 0) goto L161
            goto L163
        L161:
            r24 = r25
        L163:
            r26 = r26 | r24
        L165:
            r16 = r15 & r23
            r7 = r48
            if (r16 != 0) goto L175
            boolean r16 = r4.C(r7)
            if (r16 == 0) goto L173
            r27 = r28
        L173:
            r26 = r26 | r27
        L175:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r2 & r16
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto L199
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r26 & r0
            r1 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r1) goto L199
            boolean r0 = r4.j()
            if (r0 != 0) goto L190
            goto L199
        L190:
            r4.I()
            r1 = r32
            r30 = r4
            goto L2e3
        L199:
            O0.i$a r0 = O0.i.a.f14365a
            androidx.paging.y r1 = U4.h.f22080a
            r1 = 388053246(0x172138fe, float:5.209384E-25)
            r4.z(r1)
            ei.f r1 = p108ei.f.f57341a
            r32 = r0
            r0 = 1046463091(0x3e5fc273, float:0.2185152)
            r4.z(r0)
            boolean r0 = r4.O(r6)
            r49 = r0
            java.lang.Object r0 = r4.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r49 != 0) goto L1bd
            if (r0 != r7) goto L1c5
        L1bd:
            U4.e r0 = new U4.e
            r0.<init>(r6)
            r4.t(r0)
        L1c5:
            U4.e r0 = (U4.e) r0
            r6 = 0
            r4.Y(r6)
            r6 = 1046463169(0x3e5fc2c1, float:0.21851636)
            r4.z(r6)
            boolean r6 = r4.C(r1)
            boolean r16 = r4.C(r0)
            r6 = r6 | r16
            java.lang.Object r3 = r4.A()
            r5 = 0
            if (r6 != 0) goto L1e4
            if (r3 != r7) goto L1ec
        L1e4:
            U4.f r3 = new U4.f
            r3.<init>(r1, r0, r5)
            r4.t(r3)
        L1ec:
            oi.p r3 = (p308oi.p) r3
            r6 = 0
            r4.Y(r6)
            p506z0.V.g(r0, r3, r4)
            r3 = 1046463438(0x3e5fc3ce, float:0.21852037)
            r4.z(r3)
            boolean r3 = r4.C(r1)
            boolean r6 = r4.C(r0)
            r3 = r3 | r6
            java.lang.Object r6 = r4.A()
            if (r3 != 0) goto L20c
            if (r6 != r7) goto L214
        L20c:
            U4.g r6 = new U4.g
            r6.<init>(r1, r0, r5)
            r4.t(r6)
        L214:
            oi.p r6 = (p308oi.p) r6
            r1 = 0
            r4.Y(r1)
            p506z0.V.g(r0, r6, r4)
            r4.Y(r1)
            if (r8 == 0) goto L22a
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "banner"
            r1.<init>(r3, r8)
            goto L22b
        L22a:
            r1 = r5
        L22b:
            if (r9 == 0) goto L234
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r3 = "header"
            r5.<init>(r3, r9)
        L234:
            kotlin.Pair[] r1 = new kotlin.Pair[]{r1, r5}
            java.util.List r6 = p042bi.n.P(r1)
            r1 = -1116802495(0xffffffffbd6ef241, float:-0.0583365)
            r4.P(r1)
            if (r40 == 0) goto L268
            r1 = r6
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r3 = r1.size()
            int r1 = r2 >> 24
            r1 = r1 & 14
            r1 = r1 | 64
            r5 = r2 & 896(0x380, float:1.256E-42)
            r5 = r5 | r1
            r1 = r6
            r6 = r32
            r32 = r1
            r1 = r0
            r16 = r2
            r2 = r34
            r0 = r40
            Kf.f.d(r0, r1, r2, r3, r4, r5)
            r0 = r4
            r4 = r1
            r1 = r2
        L266:
            r2 = 0
            goto L275
        L268:
            r1 = r6
            r6 = r32
            r32 = r1
            r1 = r4
            r4 = r0
            r0 = r1
            r1 = r34
            r16 = r2
            goto L266
        L275:
            r0.Y(r2)
            Rb.d r2 = Rb.C1874c.b(r0)
            r3 = 755185371(0x2d0336db, float:7.458668E-12)
            r0.P(r3)
            r3 = -1767603107(0xffffffff96a4845d, float:-2.6579162E-25)
            r0.P(r3)
            java.lang.Object r3 = r0.A()
            if (r3 != r7) goto L296
            Wb.s r3 = new Wb.s
            r3.<init>()
            r0.t(r3)
        L296:
            Wb.s r3 = (Wb.s) r3
            r5 = 0
            r0.Y(r5)
            r0.Y(r5)
            int r5 = r16 >> 6
            r5 = r5 & 14
            a(r1, r3, r0, r5)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r17 = S.C2062f1.e(r6, r5)
            r5 = r0
            y7.t r0 = new y7.t
            Sb.z5 r7 = r2.f16996f
            r2 = r33
            r9 = r37
            r8 = r39
            r14 = r46
            r15 = r48
            r30 = r5
            r18 = r6
            r16 = r11
            r5 = r36
            r6 = r3
            r11 = r10
            r3 = r32
            r10 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = -1556978028(0xffffffffa3326694, float:-9.671121E-18)
            r2 = 1
            r4 = r30
            H0.h r5 = H0.i.c(r1, r2, r0, r4)
            r8 = 6
            r4 = 0
            r7 = 3072(0xc00, float:4.305E-42)
            r3 = r17
            r6 = r30
            S.C2093u.a(r3, r4, r5, r6, r7, r8)
            r1 = r18
        L2e3:
            z0.S0 r0 = r30.a0()
            if (r0 == 0) goto L319
            r2 = r0
            y7.n r0 = new y7.n
            r3 = r34
            r4 = r35
            r5 = r36
            r6 = r37
            r7 = r38
            r8 = r39
            r9 = r40
            r10 = r41
            r11 = r42
            r12 = r43
            r13 = r44
            r14 = r45
            r15 = r46
            r16 = r47
            r17 = r48
            r18 = r50
            r19 = r51
            r31 = r2
            r2 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r2 = r31
            r2.f85921d = r0
        L319:
            return
    }
}
