package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudInviteFragment$sendInvitation$1", f = "ICloudInviteFragment.kt", l = {80}, m = "invokeSuspend")
public final class c0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p033b9.d0 f35488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f35492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse, kotlin.Unit> f35493g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudInviteFragment$sendInvitation$1$1", f = "ICloudInviteFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f35494a;

        public a(p308oi.a<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super b9.c0.a> r2) {
                r0 = this;
                r0.f35494a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                b9.c0$a r1 = new b9.c0$a
                oi.a<kotlin.Unit> r0 = r0.f35494a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b9.c0$a r0 = (b9.c0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = p033b9.d0.f35500d
                oi.a<kotlin.Unit> r1 = r1.f35494a
                r1.invoke()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f35495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse, kotlin.Unit> f35496b;

        public b(p308oi.a<kotlin.Unit> r1, p308oi.l<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse, kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f35495a = r1
                r0.f35496b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r1
                if (r1 != 0) goto Lc
                int r1 = p033b9.d0.f35500d
                oi.a<kotlin.Unit> r0 = r0.f35495a
                r0.invoke()
                goto L11
            Lc:
                oi.l<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse, kotlin.Unit> r0 = r0.f35496b
                r0.invoke(r1)
            L11:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public c0(p033b9.d0 r1, java.lang.String r2, boolean r3, java.lang.String r4, p308oi.a r5, p308oi.l r6, kotlin.coroutines.Continuation r7) {
            r0 = this;
            r0.f35488b = r1
            r0.f35489c = r2
            r0.f35490d = r3
            r0.f35491e = r4
            r0.f35492f = r5
            r0.f35493g = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            b9.c0 r0 = new b9.c0
            oi.a<kotlin.Unit> r5 = r8.f35492f
            oi.l<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse, kotlin.Unit> r6 = r8.f35493g
            boolean r3 = r8.f35490d
            java.lang.String r4 = r8.f35491e
            b9.d0 r1 = r8.f35488b
            java.lang.String r2 = r8.f35489c
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.c0 r0 = (p033b9.c0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f35487a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L47
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            b9.d0 r10 = r9.f35488b
            com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r10.t1()
            r5 = 0
            boolean r6 = r9.f35490d
            java.lang.String r4 = r9.f35489c
            r7 = 0
            java.lang.String r8 = r9.f35491e
            Qj.g r10 = r3.sendInvitation(r4, r5, r6, r7, r8)
            b9.c0$a r1 = new b9.c0$a
            oi.a<kotlin.Unit> r3 = r9.f35492f
            r4 = 0
            r1.<init>(r3, r4)
            Qj.w r4 = new Qj.w
            r4.<init>(r10, r1)
            b9.c0$b r10 = new b9.c0$b
            oi.l<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse, kotlin.Unit> r1 = r9.f35493g
            r10.<init>(r3, r1)
            r9.f35487a = r2
            java.lang.Object r9 = r4.collect(r10, r9)
            if (r9 != r0) goto L47
            return r0
        L47:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
