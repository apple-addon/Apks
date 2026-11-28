package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.ExtensionsKt$collectFamilyErrors$1", f = "Extensions.kt", l = {183}, m = "invokeSuspend")
public final class C4150g0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.C3464a f51269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f51270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> f51271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> f51272e;

    /* JADX INFO: renamed from: com.apple.android.music.utils.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.ExtensionsKt$collectFamilyErrors$1$1", f = "Extensions.kt", l = {184}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f51274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> f51275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> f51276d;

        /* JADX INFO: renamed from: com.apple.android.music.utils.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0615a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> f51277a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> f51278b;

            public C0615a(p308oi.l<? super com.apple.android.music.common.viewmodel.a, kotlin.Unit> r1, p308oi.l<? super com.apple.android.music.common.viewmodel.a, kotlin.Unit> r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f51277a = r1
                    r0.f51278b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.common.viewmodel.a r1 = (com.apple.android.music.common.viewmodel.a) r1
                    java.util.Objects.toString(r1)
                    boolean r2 = r1 instanceof com.apple.android.music.common.viewmodel.a.h
                    if (r2 != 0) goto L16
                    boolean r2 = r1 instanceof com.apple.android.music.common.viewmodel.a.C0508a
                    if (r2 == 0) goto Le
                    goto L16
                Le:
                    oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r0 = r0.f51278b
                    if (r0 == 0) goto L1d
                    r0.invoke(r1)
                    goto L1d
                L16:
                    oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r0 = r0.f51277a
                    if (r0 == 0) goto L1d
                    r0.invoke(r1)
                L1d:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.common.viewmodel.FamilyViewModel r1, p308oi.l<? super com.apple.android.music.common.viewmodel.a, kotlin.Unit> r2, p308oi.l<? super com.apple.android.music.common.viewmodel.a, kotlin.Unit> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4150g0.a> r4) {
                r0 = this;
                r0.f51274b = r1
                r0.f51275c = r2
                r0.f51276d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.utils.g0$a r3 = new com.apple.android.music.utils.g0$a
                oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r0 = r2.f51275c
                oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r1 = r2.f51276d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f51274b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.g0$a r0 = (com.apple.android.music.utils.C4150g0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f51273a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L30
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.common.viewmodel.FamilyViewModel r6 = r5.f51274b
                Qj.g r6 = r6.getIcloudUIError()
                com.apple.android.music.utils.g0$a$a r1 = new com.apple.android.music.utils.g0$a$a
                oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r3 = r5.f51275c
                oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r4 = r5.f51276d
                r1.<init>(r3, r4)
                r5.f51273a = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C4150g0(com.apple.android.music.common.fragment.C3464a r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2, p308oi.l<? super com.apple.android.music.common.viewmodel.a, kotlin.Unit> r3, p308oi.l<? super com.apple.android.music.common.viewmodel.a, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4150g0> r5) {
            r0 = this;
            r0.f51269b = r1
            r0.f51270c = r2
            r0.f51271d = r3
            r0.f51272e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.utils.g0 r0 = new com.apple.android.music.utils.g0
            oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r3 = r6.f51271d
            oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r4 = r6.f51272e
            com.apple.android.music.common.fragment.a r1 = r6.f51269b
            com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r6.f51270c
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
            com.apple.android.music.utils.g0 r0 = (com.apple.android.music.utils.C4150g0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f51268a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L31
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            androidx.lifecycle.u$b r8 = androidx.lifecycle.AbstractC2922u.b.STARTED
            com.apple.android.music.utils.g0$a r1 = new com.apple.android.music.utils.g0$a
            com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r7.f51270c
            oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r4 = r7.f51271d
            oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r5 = r7.f51272e
            r6 = 0
            r1.<init>(r3, r4, r5, r6)
            r7.f51268a = r2
            com.apple.android.music.common.fragment.a r2 = r7.f51269b
            java.lang.Object r7 = androidx.lifecycle.P.b(r2, r8, r1, r7)
            if (r7 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
