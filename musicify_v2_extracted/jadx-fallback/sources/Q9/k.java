package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15766a;

    public /* synthetic */ k(int r1) {
            r0 = this;
            r0.f15766a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            int r11 = r11.f15766a
            switch(r11) {
                case 0: goto Lfa;
                case 1: goto Lf5;
                case 2: goto Ld0;
                case 3: goto Lca;
                case 4: goto Lb8;
                case 5: goto La5;
                case 6: goto L9e;
                case 7: goto L97;
                case 8: goto L86;
                default: goto L5;
            }
        L5:
            java.lang.String r12 = (java.lang.String) r12
            com.apple.android.music.mediaapi.models.anthem.OperationType r11 = com.apple.android.music.mediaapi.models.anthem.OperationType.ADD
            int r11 = r11.ordinal()
            java.lang.String r11 = java.lang.String.valueOf(r11)
            boolean r11 = kotlin.jvm.internal.l.c(r12, r11)
            if (r11 == 0) goto L1e
            com.apple.android.music.mediaapi.models.anthem.AddOperation$Companion r11 = com.apple.android.music.mediaapi.models.anthem.AddOperation.Companion
            bk.c r11 = r11.serializer()
            goto L79
        L1e:
            com.apple.android.music.mediaapi.models.anthem.OperationType r11 = com.apple.android.music.mediaapi.models.anthem.OperationType.MOVE
            int r11 = r11.ordinal()
            java.lang.String r11 = java.lang.String.valueOf(r11)
            boolean r11 = kotlin.jvm.internal.l.c(r12, r11)
            if (r11 == 0) goto L35
            com.apple.android.music.mediaapi.models.anthem.MoveOperation$Companion r11 = com.apple.android.music.mediaapi.models.anthem.MoveOperation.Companion
            bk.c r11 = r11.serializer()
            goto L79
        L35:
            com.apple.android.music.mediaapi.models.anthem.OperationType r11 = com.apple.android.music.mediaapi.models.anthem.OperationType.REMOVE
            int r11 = r11.ordinal()
            java.lang.String r11 = java.lang.String.valueOf(r11)
            boolean r11 = kotlin.jvm.internal.l.c(r12, r11)
            if (r11 == 0) goto L4c
            com.apple.android.music.mediaapi.models.anthem.RemoveOperation$Companion r11 = com.apple.android.music.mediaapi.models.anthem.RemoveOperation.Companion
            bk.c r11 = r11.serializer()
            goto L79
        L4c:
            com.apple.android.music.mediaapi.models.anthem.OperationType r11 = com.apple.android.music.mediaapi.models.anthem.OperationType.RENAME_UPDATE
            int r11 = r11.ordinal()
            java.lang.String r11 = java.lang.String.valueOf(r11)
            boolean r11 = kotlin.jvm.internal.l.c(r12, r11)
            if (r11 == 0) goto L63
            com.apple.android.music.mediaapi.models.anthem.UpdateOperation$Companion r11 = com.apple.android.music.mediaapi.models.anthem.UpdateOperation.Companion
            bk.c r11 = r11.serializer()
            goto L79
        L63:
            com.apple.android.music.mediaapi.models.anthem.OperationType r11 = com.apple.android.music.mediaapi.models.anthem.OperationType.REMOVE_ALL
            int r11 = r11.ordinal()
            java.lang.String r11 = java.lang.String.valueOf(r11)
            boolean r11 = kotlin.jvm.internal.l.c(r12, r11)
            if (r11 == 0) goto L7a
            com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation$Companion r11 = com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation.Companion
            bk.c r11 = r11.serializer()
        L79:
            return r11
        L7a:
            bk.i r11 = new bk.i
            java.lang.String r0 = "Anthem Unknown type: "
            java.lang.String r12 = A.b.e(r0, r12)
            r11.<init>(r12)
            throw r11
        L86:
            w1.L r12 = (p447w1.L) r12
            java.lang.String r11 = "$this$semantics"
            kotlin.jvm.internal.l.g(r12, r11)
            vi.l<java.lang.Object>[] r11 = p447w1.H.f80111a
            w1.K<kotlin.Unit> r11 = p447w1.D.f80073h
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r12.d(r11, r0)
            return r0
        L97:
            com.apple.mediaservices.amskit.bindings.Session r12 = (com.apple.mediaservices.amskit.bindings.Session) r12
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r11 = com.apple.mediaservices.amskit.AMSKit.b(r12)
            return r11
        L9e:
            gk.g r12 = (gk.g) r12
            kotlin.Unit r11 = com.apple.android.music.mli.MLIViewModel.i(r12)
            return r11
        La5:
            V.x r12 = (V.InterfaceC2532x) r12
            java.lang.String r11 = "$this$item"
            kotlin.jvm.internal.l.g(r12, r11)
            r11 = 12
            long r11 = Gj.C1149a.b(r11)
            V.c r0 = new V.c
            r0.<init>(r11)
            return r0
        Lb8:
            java.util.List r12 = (java.util.List) r12
            java.lang.String r11 = "it"
            kotlin.jvm.internal.l.g(r12, r11)
            java.util.Collection r12 = (java.util.Collection) r12
            M0.q r11 = new M0.q
            r11.<init>()
            r11.addAll(r12)
            return r11
        Lca:
            java.lang.Long r12 = (java.lang.Long) r12
            r12.longValue()
            return r12
        Ld0:
            o5.c r12 = (p295o5.c) r12
            java.lang.String r11 = "statement"
            kotlin.jvm.internal.l.g(r12, r11)
            ci.i r11 = new ci.i
            r11.<init>()
        Ldc:
            boolean r0 = r12.H0()
            if (r0 == 0) goto Lf0
            r0 = 0
            long r0 = r12.n0(r0)
            int r0 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.add(r0)
            goto Ldc
        Lf0:
            ci.i r11 = G.b.e(r11)
            return r11
        Lf5:
            m1.y0$a r12 = (m1.y0.a) r12
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lfa:
            r0 = r12
            X0.c r0 = (X0.c) r0
            java.lang.String r11 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r0, r11)
            r0.Z1()
            r11 = 0
            java.lang.Float r12 = java.lang.Float.valueOf(r11)
            long r1 = V0.C2558y.f23304b
            V0.y r3 = new V0.y
            r3.<init>(r1)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r12, r3)
            r12 = 1062836634(0x3f59999a, float:0.85)
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            V0.y r3 = new V0.y
            r3.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r12, r3)
            r12 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            long r2 = V0.C2558y.f23310h
            V0.y r5 = new V0.y
            r5.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r12, r5)
            kotlin.Pair[] r12 = new kotlin.Pair[]{r4, r1, r2}
            r1 = 14
            V0.S r1 = V0.AbstractC2555v.a.h(r12, r11, r11, r1)
            r8 = 0
            r9 = 6
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = 62
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
