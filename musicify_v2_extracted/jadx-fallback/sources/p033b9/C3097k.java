package p033b9;

/* JADX INFO: renamed from: b9.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$checkAvailability$1", f = "ChildAccountCreationEmailFragment.kt", l = {103}, m = "invokeSuspend")
public final class C3097k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment f35535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ChildAccount f35536c;

    /* JADX INFO: renamed from: b9.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$checkAvailability$1$1", f = "ChildAccountCreationEmailFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment f35537a;

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1, kotlin.coroutines.Continuation<? super p033b9.C3097k.a> r2) {
                r0 = this;
                r0.f35537a = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                b9.k$a r1 = new b9.k$a
                com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r0 = r0.f35537a
                r1.<init>(r0, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.f43321f
                java.lang.Boolean r2 = java.lang.Boolean.FALSE
                com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1 = r1.f35537a
                z0.C0 r1 = r1.f43322e
                r1.setValue(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: b9.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment f35538a;

        public b(com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f35538a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                r6 = this;
                com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse r7 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse) r7
                if (r7 == 0) goto Lf
                java.lang.Boolean r7 = r7.getSuccess()
                java.lang.Boolean r8 = java.lang.Boolean.TRUE
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                goto L10
            Lf:
                r7 = 0
            L10:
                com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r6 = r6.f35538a
                if (r7 == 0) goto L24
                O4.w r0 = E1.M.g(r6)
                r2 = 0
                r5 = 14
                r1 = 2131362760(0x7f0a03c8, float:1.834531E38)
                r3 = 0
                r4 = 0
                M9.p.p(r0, r1, r2, r3, r4, r5)
                goto L3b
            L24:
                r7 = 2132018358(0x7f1404b6, float:1.967502E38)
                java.lang.String r7 = r6.getString(r7)
                r8 = 2132018357(0x7f1404b5, float:1.9675018E38)
                java.lang.String r8 = r6.getString(r8)
                Ba.k0 r0 = new Ba.k0
                r1 = 1
                r0.<init>(r1)
                r6.w1(r7, r8, r0)
            L3b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public C3097k(com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1, com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r2, kotlin.coroutines.Continuation<? super p033b9.C3097k> r3) {
            r0 = this;
            r0.f35535b = r1
            r0.f35536c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            b9.k r2 = new b9.k
            com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r0 = r1.f35535b
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r1 = r1.f35536c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.k r0 = (p033b9.C3097k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f35534a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L3d
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r6 = r5.f35535b
            com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.t1()
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3 = r5.f35536c
            Qj.g r1 = r1.checkAppleIDAvailability(r3)
            b9.k$a r3 = new b9.k$a
            r4 = 0
            r3.<init>(r6, r4)
            Qj.v r4 = new Qj.v
            r4.<init>(r1, r3)
            b9.k$b r1 = new b9.k$b
            r1.<init>(r6)
            r5.f35534a = r2
            java.lang.Object r5 = r4.collect(r1, r5)
            if (r5 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
