package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.scaffold.AppBarAware$PrimaryAppBar$3$1", f = "AppBarAware.kt", l = {183}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V.Z f1033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f1034c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f1035a;

        public a(com.apple.android.music.viewmodel.FloatingElementsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f1035a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                if (r1 != 0) goto La
                r1 = 1
                goto Lb
            La:
                r1 = 0
            Lb:
                com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.f1035a
                r0.setPageTitleVisible(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public L(V.Z r1, com.apple.android.music.viewmodel.FloatingElementsViewModel r2, kotlin.coroutines.Continuation<? super Ba.L> r3) {
            r0 = this;
            r0.f1033b = r1
            r0.f1034c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Ba.L r2 = new Ba.L
            V.Z r0 = r1.f1033b
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.f1034c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ba.L r0 = (Ba.L) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f1032a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L34
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            Ba.K r5 = new Ba.K
            V.Z r1 = r4.f1033b
            r3 = 0
            r5.<init>(r1, r3)
            Qj.m0 r5 = C4.f.l(r5)
            Ba.L$a r1 = new Ba.L$a
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r4.f1034c
            r1.<init>(r3)
            r4.f1032a = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
