package p453w7;

/* JADX INFO: renamed from: w7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6572i {
    public static final void a(O0.i r14, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r15, p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> r16, p337q7.j r17, p308oi.l<? super java.lang.Integer, kotlin.Unit> r18, p506z0.InterfaceC6988n r19, int r20, int r21) {
            r3 = r16
            r4 = r17
            r10 = r20
            java.lang.String r0 = "bottomSheetState"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "playlistAudioPreviewState"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -1276997998(0xffffffffb3e28e92, float:-1.05498785E-7)
            r1 = r19
            z0.q r8 = r1.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L28
            boolean r0 = r8.O(r14)
            if (r0 == 0) goto L25
            r0 = 4
            goto L26
        L25:
            r0 = 2
        L26:
            r0 = r0 | r10
            goto L29
        L28:
            r0 = r10
        L29:
            boolean r1 = r8.C(r15)
            if (r1 == 0) goto L32
            r1 = 32
            goto L34
        L32:
            r1 = 16
        L34:
            r0 = r0 | r1
            boolean r1 = r8.O(r3)
            if (r1 == 0) goto L3e
            r1 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r1 = 128(0x80, float:1.8E-43)
        L40:
            r0 = r0 | r1
            boolean r1 = r8.C(r4)
            if (r1 == 0) goto L4a
            r1 = 2048(0x800, float:2.87E-42)
            goto L4c
        L4a:
            r1 = 1024(0x400, float:1.435E-42)
        L4c:
            r0 = r0 | r1
            r1 = r21 & 16
            if (r1 == 0) goto L56
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L53:
            r5 = r18
            goto L68
        L56:
            r5 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L53
            r5 = r18
            boolean r6 = r8.C(r5)
            if (r6 == 0) goto L65
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r6 = 8192(0x2000, float:1.148E-41)
        L67:
            r0 = r0 | r6
        L68:
            r6 = r0 & 9363(0x2493, float:1.312E-41)
            r7 = 9362(0x2492, float:1.3119E-41)
            if (r6 != r7) goto L7a
            boolean r6 = r8.j()
            if (r6 != 0) goto L75
            goto L7a
        L75:
            r8.I()
            goto L14d
        L7a:
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            r7 = 0
            if (r1 == 0) goto L9a
            r1 = -1248723604(0xffffffffb591fd6c, float:-1.0877097E-6)
            r8.P(r1)
            java.lang.Object r1 = r8.A()
            if (r1 != r6) goto L94
            K.p r1 = new K.p
            r5 = 5
            r1.<init>(r5)
            r8.t(r1)
        L94:
            oi.l r1 = (p308oi.l) r1
            r8.Y(r7)
            goto L9b
        L9a:
            r1 = r5
        L9b:
            androidx.lifecycle.g0 r5 = p393t3.a.a(r8)
            if (r5 == 0) goto L164
            boolean r9 = r5 instanceof androidx.lifecycle.InterfaceC2919q
            if (r9 == 0) goto Lad
            r9 = r5
            androidx.lifecycle.q r9 = (androidx.lifecycle.InterfaceC2919q) r9
            s3.a r9 = r9.getDefaultViewModelCreationExtras()
            goto Laf
        Lad:
            s3.a$a r9 = p374s3.a.C0822a.f75177b
        Laf:
            kotlin.jvm.internal.H r11 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r12 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r11 = r11.b(r12)
            androidx.lifecycle.b0 r5 = p393t3.b.a(r11, r5, r9, r8)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r5
            Qj.x0 r9 = r5.getEditState()
            z0.t0 r9 = C4.f.c(r9, r8)
            boolean r11 = r5.isEmptyState(r8, r7)
            java.lang.Object r12 = r9.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r12 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r12
            r13 = -1248716363(0xffffffffb59219b5, float:-1.0885329E-6)
            r8.P(r13)
            boolean r12 = r8.O(r12)
            java.lang.Object r13 = r8.A()
            if (r12 != 0) goto Le1
            if (r13 != r6) goto Le9
        Le1:
            K.q r13 = new K.q
            r13.<init>(r11, r5, r9)
            r8.t(r13)
        Le9:
            oi.l r13 = (p308oi.l) r13
            r8.Y(r7)
            r9 = -1248698251(0xffffffffb5926075, float:-1.090592E-6)
            r8.P(r9)
            boolean r9 = r8.C(r5)
            java.lang.Object r11 = r8.A()
            if (r9 != 0) goto L100
            if (r11 != r6) goto L10a
        L100:
            Ba.c0 r11 = new Ba.c0
            r9 = 11
            r11.<init>(r5, r9)
            r8.t(r11)
        L10a:
            oi.l r11 = (p308oi.l) r11
            r8.Y(r7)
            r9 = -1248692528(0xffffffffb59276d0, float:-1.0912427E-6)
            r8.P(r9)
            boolean r9 = r8.C(r5)
            java.lang.Object r12 = r8.A()
            if (r9 != 0) goto L121
            if (r12 != r6) goto L12a
        L121:
            Sb.J4 r12 = new Sb.J4
            r6 = 5
            r12.<init>(r5, r6)
            r8.t(r12)
        L12a:
            r6 = r12
            oi.l r6 = (p308oi.l) r6
            r8.Y(r7)
            r5 = r0 & 7182(0x1c0e, float:1.0064E-41)
            int r0 = r0 << 9
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r0
            r5 = r5 | r7
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r0
            r5 = r5 | r7
            r7 = 29360128(0x1c00000, float:7.052966E-38)
            r0 = r0 & r7
            r9 = r5 | r0
            r0 = r14
            r7 = r1
            r5 = r3
            r3 = r4
            r2 = r11
            r1 = r13
            r4 = r15
            com.apple.android.music.ui.modal.AnthemBottomSheetKt.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r7
        L14d:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L163
            w7.h r0 = new w7.h
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r7 = r21
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L163:
            return
        L164:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r14.<init>(r0)
            throw r14
    }
}
