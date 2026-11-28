package Sb;

/* JADX INFO: renamed from: Sb.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2171c4 {

    /* JADX INFO: renamed from: Sb.c4$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.StoreApiDialogsKt$StoreApiDialogs$4$1", f = "StoreApiDialogs.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.account.DialogConnectorViewModel f20085a;

        public a(com.apple.android.music.account.DialogConnectorViewModel r1, kotlin.coroutines.Continuation<? super Sb.C2171c4.a> r2) {
                r0 = this;
                r0.f20085a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Sb.c4$a r1 = new Sb.c4$a
                com.apple.android.music.account.DialogConnectorViewModel r0 = r0.f20085a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Sb.c4$a r0 = (Sb.C2171c4.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.account.DialogConnectorViewModel r2 = r2.f20085a
                androidx.lifecycle.H r2 = r2.getCommerceUrl()
                java.lang.Object r2 = r2.getValue()
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L20
                com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r3 = com.apple.android.music.utils.StoreListener.f51171a
                G7.a r3 = new G7.a
                r0 = 14
                r1 = 0
                r3.<init>(r0, r2, r1)
                com.apple.android.music.utils.StoreListener.b(r3)
            L20:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: renamed from: Sb.c4$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20086a = null;

        static {
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type[] r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Silent     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.SilentPreferred     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sb.C2171c4.b.f20086a = r0
                return
        }
    }

    public static final void a(p506z0.InterfaceC6988n r18, int r19) {
            r0 = r19
            r1 = 1
            r2 = 2
            r3 = 1454441722(0x56b104fa, float:9.731747E13)
            r4 = r18
            z0.q r8 = r4.i(r3)
            if (r0 != 0) goto L1b
            boolean r3 = r8.j()
            if (r3 != 0) goto L16
            goto L1b
        L16:
            r8.I()
            goto L23e
        L1b:
            androidx.lifecycle.g0 r3 = p393t3.a.a(r8)
            if (r3 == 0) goto L24c
            boolean r4 = r3 instanceof androidx.lifecycle.InterfaceC2919q
            if (r4 == 0) goto L2d
            r4 = r3
            androidx.lifecycle.q r4 = (androidx.lifecycle.InterfaceC2919q) r4
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            goto L2f
        L2d:
            s3.a$a r4 = p374s3.a.C0822a.f75177b
        L2f:
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.account.DialogConnectorViewModel> r6 = com.apple.android.music.account.DialogConnectorViewModel.class
            vi.d r5 = r5.b(r6)
            androidx.lifecycle.b0 r3 = p393t3.b.a(r5, r3, r4, r8)
            com.apple.android.music.account.DialogConnectorViewModel r3 = (com.apple.android.music.account.DialogConnectorViewModel) r3
            java.util.Objects.toString(r3)
            Qj.x0 r4 = r3.getShouldShowAuthenticationDialog()
            z0.t0 r11 = p333q3.b.c(r4, r8)
            Qj.x0 r4 = r3.getShouldShowStandardDialog()
            z0.t0 r12 = p333q3.b.c(r4, r8)
            Qj.x0 r4 = r3.getShouldShowCommerceWebView()
            z0.t0 r13 = p333q3.b.c(r4, r8)
            Qj.x0 r4 = r3.getShouldShowAMSAuthWithType()
            z0.t0 r4 = p333q3.b.c(r4, r8)
            java.lang.Object r5 = r11.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.Object r6 = r4.getValue()
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r6 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r6
            r7 = -497234920(0xffffffffe25ccc18, float:-1.01824755E21)
            r8.P(r7)
            boolean r5 = r8.c(r5)
            boolean r6 = r8.O(r6)
            r5 = r5 | r6
            java.lang.Object r6 = r8.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L89
            if (r6 != r14) goto L93
        L89:
            com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
            r5.getClass()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r8.t(r6)
        L93:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r15 = r6.booleanValue()
            r5 = 0
            r8.Y(r5)
            java.lang.Object r6 = r11.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            java.lang.Object r6 = r12.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            java.lang.Object r6 = r13.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            java.lang.Object r6 = r4.getValue()
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r6 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r6
            java.util.Objects.toString(r6)
            java.lang.Object r6 = r4.getValue()
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r6 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r6
            java.util.Objects.toString(r6)
            r6 = -497214621(0xffffffffe25d1b63, float:-1.019676E21)
            r8.P(r6)
            java.lang.Object r6 = r8.A()
            if (r6 != r14) goto Lde
            Nj.B r6 = new Nj.B
            r6.<init>(r1)
            r8.t(r6)
        Lde:
            oi.l r6 = (p308oi.l) r6
            r8.Y(r5)
            java.lang.Object r4 = r4.getValue()
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r4
            r7 = -497181965(0xffffffffe25d9af3, float:-1.0219739E21)
            r8.P(r7)
            r7 = 0
            if (r4 != 0) goto Lf4
            r1 = r5
            goto L153
        Lf4:
            r9 = -497180700(0xffffffffe25d9fe4, float:-1.02206294E21)
            r8.P(r9)
            if (r15 == 0) goto L14a
            int[] r9 = Sb.C2171c4.b.f20086a
            int r4 = r4.ordinal()
            r4 = r9[r4]
            if (r4 == r1) goto L10f
            if (r4 == r2) goto L10c
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive
        L10a:
            r4 = r1
            goto L112
        L10c:
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.SilentPreferred
            goto L10a
        L10f:
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Silent
            goto L10a
        L112:
            g7.a r1 = r3.getDialogState()
            if (r1 == 0) goto L11b
            android.os.Bundle r1 = r1.f58654d
            goto L11c
        L11b:
            r1 = r7
        L11c:
            r9 = 433093409(0x19d07b21, float:2.1556427E-23)
            r8.P(r9)
            boolean r9 = r8.C(r3)
            java.lang.Object r10 = r8.A()
            if (r9 != 0) goto L12e
            if (r10 != r14) goto L136
        L12e:
            F7.o r10 = new F7.o
            r10.<init>(r3, r2)
            r8.t(r10)
        L136:
            oi.a r10 = (p308oi.a) r10
            r8.Y(r5)
            r9 = 384(0x180, float:5.38E-43)
            r16 = r7
            r7 = r10
            r10 = 0
            r17 = r5
            r5 = r1
            r1 = r17
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt.AuthenticationDialogAms(r4, r5, r6, r7, r8, r9, r10)
            goto L14e
        L14a:
            r1 = r5
            r3.hideAMSAuthWithType()
        L14e:
            r8.Y(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L153:
            r8.Y(r1)
            r4 = -497152366(0xffffffffe25e0e92, float:-1.0240568E21)
            r8.P(r4)
            java.lang.Object r4 = r11.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L19d
            if (r15 == 0) goto L19d
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r4 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive
            g7.a r5 = r3.getDialogState()
            if (r5 == 0) goto L176
            android.os.Bundle r7 = r5.f58654d
            r5 = r7
            goto L177
        L176:
            r5 = 0
        L177:
            r7 = -497140833(0xffffffffe25e3b9f, float:-1.0248683E21)
            r8.P(r7)
            boolean r7 = r8.C(r3)
            java.lang.Object r9 = r8.A()
            if (r7 != 0) goto L189
            if (r9 != r14) goto L191
        L189:
            F7.p r9 = new F7.p
            r9.<init>(r3, r2)
            r8.t(r9)
        L191:
            r7 = r9
            oi.a r7 = (p308oi.a) r7
            r8.Y(r1)
            r9 = 390(0x186, float:5.47E-43)
            r10 = 0
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt.AuthenticationDialogAms(r4, r5, r6, r7, r8, r9, r10)
        L19d:
            r8.Y(r1)
            r4 = -497133660(0xffffffffe25e57a4, float:-1.0253731E21)
            r8.P(r4)
            java.lang.Object r4 = r12.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L20a
            g7.a r4 = r3.getDialogState()
            java.lang.String r5 = ""
            if (r4 == 0) goto L1c2
            yb.c r4 = r4.f58651a
            if (r4 == 0) goto L1c2
            java.lang.String r4 = r4.f85196f
            if (r4 != 0) goto L1c3
        L1c2:
            r4 = r5
        L1c3:
            g7.a r6 = r3.getDialogState()
            if (r6 == 0) goto L1d6
            yb.c r6 = r6.f58651a
            if (r6 == 0) goto L1d6
            java.lang.String r6 = r6.f85195e
            if (r6 != 0) goto L1d3
            r7 = r5
            goto L1d4
        L1d3:
            r7 = r6
        L1d4:
            r5 = r7
            goto L1d7
        L1d6:
            r5 = 0
        L1d7:
            g7.a r6 = r3.getDialogState()
            if (r6 == 0) goto L1e5
            yb.c r6 = r6.f58651a
            if (r6 == 0) goto L1e5
            java.util.ArrayList r7 = r6.f85192b
            r6 = r7
            goto L1e6
        L1e5:
            r6 = 0
        L1e6:
            r7 = -497122052(0xffffffffe25e84fc, float:-1.0261899E21)
            r8.P(r7)
            boolean r7 = r8.C(r3)
            java.lang.Object r9 = r8.A()
            if (r7 != 0) goto L1f8
            if (r9 != r14) goto L200
        L1f8:
            F7.r r9 = new F7.r
            r9.<init>(r3, r2)
            r8.t(r9)
        L200:
            r7 = r9
            oi.l r7 = (p308oi.l) r7
            r8.Y(r1)
            r9 = 0
            Gj.C1149a.c(r4, r5, r6, r7, r8, r9)
        L20a:
            r8.Y(r1)
            java.lang.Object r2 = r13.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L23e
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r4 = -497111620(0xffffffffe25eadbc, float:-1.026924E21)
            r8.P(r4)
            boolean r4 = r8.C(r3)
            java.lang.Object r5 = r8.A()
            if (r4 != 0) goto L22d
            if (r5 != r14) goto L236
        L22d:
            Sb.c4$a r5 = new Sb.c4$a
            r4 = 0
            r5.<init>(r3, r4)
            r8.t(r5)
        L236:
            oi.p r5 = (p308oi.p) r5
            r8.Y(r1)
            p506z0.V.g(r2, r5, r8)
        L23e:
            z0.S0 r1 = r8.a0()
            if (r1 == 0) goto L24b
            Sb.b4 r2 = new Sb.b4
            r2.<init>(r0)
            r1.f85921d = r2
        L24b:
            return
        L24c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
