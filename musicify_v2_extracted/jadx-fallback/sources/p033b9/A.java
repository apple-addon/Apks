package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationTermsFragment$sendByEmail$1", f = "ChildAccountCreationTermsFragment.kt", l = {184}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p033b9.AbstractC3109x f35395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p446w0.W4 f35398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35399f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p446w0.W4 f35400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f35401b;

        public a(p446w0.W4 r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f35400a = r1
                r0.f35401b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                r2 = this;
                com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse r3 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse) r3
                w0.O4 r3 = p446w0.O4.Short
                w0.W4 r0 = r2.f35400a
                r0.getClass()
                w0.W4$b r1 = new w0.W4$b
                java.lang.String r2 = r2.f35401b
                r1.<init>(r2, r3)
                java.lang.Object r2 = r0.a(r1, r4)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L19
                return r2
            L19:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public A(p033b9.AbstractC3109x r1, java.lang.String r2, java.lang.String r3, p446w0.W4 r4, java.lang.String r5, kotlin.coroutines.Continuation<? super p033b9.A> r6) {
            r0 = this;
            r0.f35395b = r1
            r0.f35396c = r2
            r0.f35397d = r3
            r0.f35398e = r4
            r0.f35399f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            b9.A r0 = new b9.A
            w0.W4 r4 = r7.f35398e
            java.lang.String r5 = r7.f35399f
            b9.x r1 = r7.f35395b
            java.lang.String r2 = r7.f35396c
            java.lang.String r3 = r7.f35397d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.A r0 = (p033b9.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f35394a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L38
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            b9.x r6 = r5.f35395b
            com.apple.android.music.common.viewmodel.FamilyViewModel r6 = r6.t1()
            java.lang.String r1 = r5.f35397d
            java.lang.String r3 = r5.f35396c
            Qj.g r6 = r6.sendTOS(r3, r1)
            b9.A$a r1 = new b9.A$a
            java.lang.String r3 = r5.f35399f
            w0.W4 r4 = r5.f35398e
            r1.<init>(r4, r3)
            r5.f35394a = r2
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L38
            return r0
        L38:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
