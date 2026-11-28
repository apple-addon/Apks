package p033b9;

/* JADX INFO: renamed from: b9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$continueInvitation$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {157}, m = "invokeSuspend")
public final class C3091e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f35502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35505e;

    /* JADX INFO: renamed from: b9.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$continueInvitation$1$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f35506a;

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1, kotlin.coroutines.Continuation<? super p033b9.C3091e.a> r2) {
                r0 = this;
                r0.f35506a = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                b9.e$a r1 = new b9.e$a
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r0 = r0.f35506a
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
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1 = r1.f35506a
                r2 = 0
                r1.z1(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: b9.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f35507a;

        public b(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f35507a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r1
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r0 = r0.f35507a
                r0.finish()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C3091e(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1, java.lang.String r2, boolean r3, java.lang.String r4, kotlin.coroutines.Continuation<? super p033b9.C3091e> r5) {
            r0 = this;
            r0.f35502b = r1
            r0.f35503c = r2
            r0.f35504d = r3
            r0.f35505e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            b9.e r0 = new b9.e
            boolean r3 = r6.f35504d
            java.lang.String r4 = r6.f35505e
            com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1 = r6.f35502b
            java.lang.String r2 = r6.f35503c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.e r0 = (p033b9.C3091e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f35501a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L43
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r10 = r9.f35502b
            com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r10.t1()
            java.lang.String r4 = r9.f35503c
            r5 = 0
            boolean r6 = r9.f35504d
            r7 = 0
            java.lang.String r8 = r9.f35505e
            Qj.g r1 = r3.sendInvitation(r4, r5, r6, r7, r8)
            b9.e$a r3 = new b9.e$a
            r4 = 0
            r3.<init>(r10, r4)
            Qj.v r4 = new Qj.v
            r4.<init>(r1, r3)
            b9.e$b r1 = new b9.e$b
            r1.<init>(r10)
            r9.f35501a = r2
            java.lang.Object r9 = r4.collect(r1, r9)
            if (r9 != r0) goto L43
            return r0
        L43:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
