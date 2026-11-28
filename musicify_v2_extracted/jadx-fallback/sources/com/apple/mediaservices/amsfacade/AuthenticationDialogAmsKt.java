package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Landroid/os/Bundle;", "signInBundle", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "onComplete", "Lkotlin/Function0;", "onDismiss", "AuthenticationDialogAms", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V", "", "TAG", "Ljava/lang/String;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "pageViewState", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationDialogAmsKt {
    private static final java.lang.String TAG = "AmsAuthDialog";

    public static final void AuthenticationDialogAms(com.apple.mediaservices.amsfacade.AmsApi.AuthType r19, android.os.Bundle r20, p308oi.l<? super com.apple.mediaservices.amsfacade.ErrorCode, kotlin.Unit> r21, p308oi.a<kotlin.Unit> r22, p506z0.InterfaceC6988n r23, int r24, int r25) {
            r3 = r21
            r4 = r22
            r5 = r24
            java.lang.String r0 = "onComplete"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onDismiss"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -303949203(0xffffffffede21a6d, float:-8.746945E27)
            r1 = r23
            z0.q r0 = r1.i(r0)
            r1 = r25 & 1
            r2 = 4
            if (r1 == 0) goto L24
            r6 = r5 | 6
            r7 = r6
            r6 = r19
            goto L38
        L24:
            r6 = r5 & 6
            if (r6 != 0) goto L35
            r6 = r19
            boolean r7 = r0.O(r6)
            if (r7 == 0) goto L32
            r7 = r2
            goto L33
        L32:
            r7 = 2
        L33:
            r7 = r7 | r5
            goto L38
        L35:
            r6 = r19
            r7 = r5
        L38:
            r8 = r25 & 2
            if (r8 == 0) goto L41
            r7 = r7 | 48
        L3e:
            r9 = r20
            goto L53
        L41:
            r9 = r5 & 48
            if (r9 != 0) goto L3e
            r9 = r20
            boolean r10 = r0.C(r9)
            if (r10 == 0) goto L50
            r10 = 32
            goto L52
        L50:
            r10 = 16
        L52:
            r7 = r7 | r10
        L53:
            r10 = r25 & 4
            if (r10 == 0) goto L5a
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L6a
        L5a:
            r10 = r5 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L6a
            boolean r10 = r0.C(r3)
            if (r10 == 0) goto L67
            r10 = 256(0x100, float:3.59E-43)
            goto L69
        L67:
            r10 = 128(0x80, float:1.8E-43)
        L69:
            r7 = r7 | r10
        L6a:
            r10 = r25 & 8
            if (r10 == 0) goto L71
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            goto L81
        L71:
            r10 = r5 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L81
            boolean r10 = r0.C(r4)
            if (r10 == 0) goto L7e
            r10 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r10 = 1024(0x400, float:1.435E-42)
        L80:
            r7 = r7 | r10
        L81:
            r10 = r7 & 1171(0x493, float:1.641E-42)
            r13 = 1170(0x492, float:1.64E-42)
            if (r10 != r13) goto L95
            boolean r10 = r0.j()
            if (r10 != 0) goto L8e
            goto L95
        L8e:
            r0.I()
            r1 = r6
            r2 = r9
            goto L18d
        L95:
            if (r1 == 0) goto L9b
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive
            r15 = r1
            goto L9c
        L9b:
            r15 = r6
        L9c:
            if (r8 == 0) goto L9f
            r9 = 0
        L9f:
            z0.E1 r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r6 = r0.y(r6)
            android.content.Context r6 = (android.content.Context) r6
            androidx.lifecycle.g0 r8 = p393t3.a.a(r0)
            if (r8 == 0) goto L19d
            boolean r10 = r8 instanceof androidx.lifecycle.InterfaceC2919q
            if (r10 == 0) goto Lb9
            r10 = r8
            androidx.lifecycle.q r10 = (androidx.lifecycle.InterfaceC2919q) r10
            s3.a r10 = r10.getDefaultViewModelCreationExtras()
            goto Lbb
        Lb9:
            s3.a$a r10 = p374s3.a.C0822a.f75177b
        Lbb:
            kotlin.jvm.internal.H r13 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.mediaservices.amsfacade.AmsAuthViewModel> r14 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.class
            vi.d r13 = r13.b(r14)
            androidx.lifecycle.b0 r8 = p393t3.b.a(r13, r8, r10, r0)
            r14 = r8
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r14 = (com.apple.mediaservices.amsfacade.AmsAuthViewModel) r14
            Qj.x0 r8 = r14.getPageViewState()
            z0.t0 r8 = p333q3.b.c(r8, r0)
            r10 = 75543845(0x480b525, float:3.025901E-36)
            r0.P(r10)
            java.lang.Object r10 = r0.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r13) goto Le7
            com.apple.mediaservices.amsfacade.AmsApi r10 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()
            r0.t(r10)
        Le7:
            com.apple.mediaservices.amsfacade.AmsApi r10 = (com.apple.mediaservices.amsfacade.AmsApi) r10
            r1 = 0
            r0.Y(r1)
            r12 = 75555163(0x480e15b, float:3.029961E-36)
            r0.P(r12)
            boolean r12 = r0.C(r14)
            r11 = r7 & 14
            r1 = 1
            if (r11 != r2) goto Lfe
            r2 = r1
            goto Lff
        Lfe:
            r2 = 0
        Lff:
            r2 = r2 | r12
            boolean r11 = r0.C(r6)
            r2 = r2 | r11
            boolean r11 = r0.C(r9)
            r2 = r2 | r11
            java.lang.Object r11 = r0.A()
            if (r2 != 0) goto L112
            if (r11 != r13) goto L114
        L112:
            r2 = r13
            goto L118
        L114:
            r17 = r9
            r2 = r13
            goto L127
        L118:
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 r13 = new com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1
            r18 = 0
            r16 = r6
            r17 = r9
            r13.<init>(r14, r15, r16, r17, r18)
            r0.t(r13)
            r11 = r13
        L127:
            oi.p r11 = (p308oi.p) r11
            r6 = 0
            r0.Y(r6)
            p506z0.V.g(r15, r11, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r9 = 75559560(0x480f288, float:3.0315385E-36)
            r0.P(r9)
            boolean r9 = r0.C(r14)
            r11 = r7 & 896(0x380, float:1.256E-42)
            r12 = 256(0x100, float:3.59E-43)
            if (r11 != r12) goto L144
            r11 = r1
            goto L145
        L144:
            r11 = 0
        L145:
            r9 = r9 | r11
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r11 = 2048(0x800, float:2.87E-42)
            if (r7 != r11) goto L14e
            r7 = r1
            goto L14f
        L14e:
            r7 = 0
        L14f:
            r7 = r7 | r9
            java.lang.Object r9 = r0.A()
            if (r7 != 0) goto L158
            if (r9 != r2) goto L161
        L158:
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1 r9 = new com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1
            r2 = 0
            r9.<init>(r14, r3, r4, r2)
            r0.t(r9)
        L161:
            oi.p r9 = (p308oi.p) r9
            r2 = 0
            r0.Y(r2)
            p506z0.V.g(r6, r9, r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r2 = AuthenticationDialogAms$lambda$0(r8)
            if (r2 != 0) goto L171
            goto L18a
        L171:
            oi.q r6 = r10.getPageViewWrapper$app_fuseRelease()
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1 r7 = new com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1
            r7.<init>(r2, r14, r4)
            r2 = -984178640(0xffffffffc556a030, float:-3434.0117)
            H0.h r1 = H0.i.c(r2, r1, r7, r0)
            r2 = 54
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.invoke(r1, r0, r2)
        L18a:
            r1 = r15
            r2 = r17
        L18d:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L19c
            com.apple.mediaservices.amsfacade.b r0 = new com.apple.mediaservices.amsfacade.b
            r6 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L19c:
            return
        L19d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewState AuthenticationDialogAms$lambda$0(p506z0.D1<com.apple.mediaservices.amsuikit.pageview.PageViewState> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r0
            return r0
    }

    private static final kotlin.Unit AuthenticationDialogAms$lambda$5(com.apple.mediaservices.amsfacade.AmsApi.AuthType r7, android.os.Bundle r8, p308oi.l r9, p308oi.a r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            AuthenticationDialogAms(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsfacade.AmsApi.AuthType r0, android.os.Bundle r1, p308oi.l r2, p308oi.a r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = AuthenticationDialogAms$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }
}
