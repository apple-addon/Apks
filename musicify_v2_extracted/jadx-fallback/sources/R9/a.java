package R9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$onPrivacyAccepted$1", f = "WhatsNewAndGDPRFragment.kt", l = {117}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment f16961b;

    /* JADX INFO: renamed from: R9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$onPrivacyAccepted$1$errorCode$1", f = "WhatsNewAndGDPRFragment.kt", l = {117}, m = "invokeSuspend")
    public static final class C0186a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16962a;

        public C0186a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                R9.a$a r0 = new R9.a$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                R9.a$a r0 = (R9.a.C0186a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f16962a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amsfacade.AmsApi r4 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()
                r3.f16962a = r2
                java.lang.Object r3 = r4.acceptPrivacy(r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                return r3
        }
    }

    public a(com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1, kotlin.coroutines.Continuation<? super R9.a> r2) {
            r0 = this;
            r0.f16961b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            R9.a r1 = new R9.a
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r0 = r0.f16961b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            R9.a r0 = (R9.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            java.lang.String r0 = "onPrivacyAccepted: acceptPrivacy failed -> "
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r8.f16960a
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r3 = r8.f16961b
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L1c
            if (r2 != r5) goto L14
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L12
            goto L33
        L12:
            r8 = move-exception
            goto L60
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            p020ai.r.b(r9)
            Xj.c r9 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L12
            Xj.b r9 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L12
            R9.a$a r2 = new R9.a$a     // Catch: java.lang.Throwable -> L12
            r6 = 2
            r7 = 0
            r2.<init>(r6, r7)     // Catch: java.lang.Throwable -> L12
            r8.f16960a = r5     // Catch: java.lang.Throwable -> L12
            java.lang.Object r9 = Nj.C1699g.f(r9, r2, r8)     // Catch: java.lang.Throwable -> L12
            if (r9 != r1) goto L33
            return r1
        L33:
            com.apple.mediaservices.amsfacade.ErrorCode r9 = (com.apple.mediaservices.amsfacade.ErrorCode) r9     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amsfacade.Error r8 = r9.getValue()     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.Success     // Catch: java.lang.Throwable -> L12
            if (r8 != r1) goto L41
            r3.dismissAllowingStateLoss()     // Catch: java.lang.Throwable -> L12
            goto L5b
        L41:
            java.lang.String r8 = "WhatsNewAndGDPRFragment"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L12
            r1.append(r9)     // Catch: java.lang.Throwable -> L12
            java.lang.String r9 = ", keeping dialog up"
            r1.append(r9)     // Catch: java.lang.Throwable -> L12
            java.lang.String r9 = r1.toString()     // Catch: java.lang.Throwable -> L12
            int r8 = android.util.Log.e(r8, r9)     // Catch: java.lang.Throwable -> L12
            Nj.K.c(r8)     // Catch: java.lang.Throwable -> L12
        L5b:
            r3.f45683a = r4
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L60:
            r3.f45683a = r4
            throw r8
    }
}
