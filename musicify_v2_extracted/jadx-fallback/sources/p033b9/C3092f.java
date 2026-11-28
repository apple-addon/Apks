package p033b9;

/* JADX INFO: renamed from: b9.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$createChildAccount$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {190}, m = "invokeSuspend")
public final class C3092f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f35512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ChildAccount f35513c;

    /* JADX INFO: renamed from: b9.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$createChildAccount$1$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f35514a;

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1, kotlin.coroutines.Continuation<? super p033b9.C3092f.a> r2) {
                r0 = this;
                r0.f35514a = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                b9.f$a r1 = new b9.f$a
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r0 = r0.f35514a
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
                int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1 = r1.f35514a
                r2 = 0
                r1.z1(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: b9.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f35515a;

        public b(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f35515a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse) r1
                int r1 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r0 = r0.f35515a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r0.t1()
                r2 = 0
                r1.setChildAccountToCreate(r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r0.t1()
                r1.refreshFamilyMemberDetails()
                r0.x1()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C3092f(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1, com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r2, kotlin.coroutines.Continuation<? super p033b9.C3092f> r3) {
            r0 = this;
            r0.f35512b = r1
            r0.f35513c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            b9.f r2 = new b9.f
            com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r0 = r1.f35512b
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r1 = r1.f35513c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.f r0 = (p033b9.C3092f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f35511a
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
            com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r6 = r5.f35512b
            com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.t1()
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3 = r5.f35513c
            Qj.g r1 = r1.createChildAccount(r3)
            b9.f$a r3 = new b9.f$a
            r4 = 0
            r3.<init>(r6, r4)
            Qj.v r4 = new Qj.v
            r4.<init>(r1, r3)
            b9.f$b r1 = new b9.f$b
            r1.<init>(r6)
            r5.f35511a = r2
            java.lang.Object r5 = r4.collect(r1, r5)
            if (r5 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
