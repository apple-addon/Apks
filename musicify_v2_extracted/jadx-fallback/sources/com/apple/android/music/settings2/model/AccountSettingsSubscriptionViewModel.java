package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\t2\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020!0$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040$8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/c;", "change", "", "setPendingChange", "(Lcom/apple/android/music/settings2/model/c;)V", "LK7/a;", "offer", "LSa/O;", "toRenewalOptionUIItem", "(LK7/a;)LSa/O;", "onChangeHandled", "observeSubscriptionChanges", "", "isLoading", "setLoading", "(Z)V", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptions", "showSubscriptionList", "(Ljava/util/List;)V", "currentSubscription", "Lkotlin/Pair;", "offers", "cancellation", "showRenewalOptions", "showSubscriptionDetails", "(LK7/a;Lkotlin/Pair;LK7/a;Z)V", "LQj/j0;", "LSa/g0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_pendingChange", "pendingChange", "getPendingChange", "isObservingSubscriptionChanges", "Z", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final Qj.j0<com.apple.android.music.settings2.model.c> _pendingChange;
    private final Qj.j0<Sa.g0> _state;
    private boolean isObservingSubscriptionChanges;
    private final Qj.x0<com.apple.android.music.settings2.model.c> pendingChange;
    private final Qj.x0<Sa.g0> state;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$1", f = "AccountSettingsSubscriptionViewModel.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel f49587b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0578a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel f49588a;

            public C0578a(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49588a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.model.subscription.MusicStatus r1 = (com.apple.android.music.model.subscription.MusicStatus) r1
                    com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = r0.f49588a
                    Qj.j0 r0 = com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.access$get_pendingChange$p(r0)
                    com.apple.android.music.settings2.model.c$b r1 = com.apple.android.music.settings2.model.c.b.f50003a
                    r0.setValue(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.a> r2) {
                r0 = this;
                r0.f49587b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = r0.f49587b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a r0 = (com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49586a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L4c
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                ja.a1 r5 = p202ja.a1.f60659a
                r5.getClass()
                ja.E0 r5 = p202ja.a1.j()
                O2.e$a<java.lang.String> r1 = p202ja.a1.f60653D
                java.lang.String r3 = p202ja.a1.f60654E
                Qj.g r5 = r5.c(r1, r3)
                ja.e1 r1 = new ja.e1
                r1.<init>(r5)
                Qj.D r5 = com.apple.android.music.library3.Q0.p(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a$a r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a$a
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r3 = r4.f49587b
                r1.<init>(r3)
                r4.f49586a = r2
                Sa.a r2 = new Sa.a
                r2.<init>(r1)
                java.lang.Object r4 = r5.collect(r2, r4)
                if (r4 != r0) goto L47
                goto L49
            L47:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L49:
                if (r4 != r0) goto L4c
                return r0
            L4c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$2", f = "AccountSettingsSubscriptionViewModel.kt", l = {100}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel f49590b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel f49591a;

            public a(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49591a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.String r1 = (java.lang.String) r1
                    com.apple.android.music.settings2.model.c$c r2 = new com.apple.android.music.settings2.model.c$c
                    r2.<init>(r1)
                    com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = r0.f49591a
                    com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.access$setPendingChange(r0, r2)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.b> r2) {
                r0 = this;
                r0.f49590b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = r0.f49590b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b r0 = (com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49589a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3d
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                ja.a1 r5 = p202ja.a1.f60659a
                r5.getClass()
                ja.E0 r5 = p202ja.a1.j()
                O2.e$a<java.lang.String> r1 = p202ja.a1.f60682z
                java.lang.String r3 = ""
                Qj.g r5 = r5.c(r1, r3)
                Qj.D r5 = com.apple.android.music.library3.Q0.p(r5, r2)
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b$a r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b$a
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r3 = r4.f49590b
                r1.<init>(r3)
                r4.f49589a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L3d
                return r0
            L3d:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$3", f = "AccountSettingsSubscriptionViewModel.kt", l = {112}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel f49593b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel f49594a;

            public a(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49594a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = r0.f49594a
                    com.apple.android.music.settings2.model.c$a r1 = com.apple.android.music.settings2.model.c.a.f50002a
                    com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.access$setPendingChange(r0, r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public c(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.c> r2) {
                r0 = this;
                r0.f49593b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = r0.f49593b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c r0 = (com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49592a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L45
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.f15342j
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c$a r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c$a
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r3 = r4.f49593b
                r1.<init>(r3)
                r4.f49592a = r2
                Sa.c r2 = new Sa.c
                r2.<init>(r1)
                Sa.b r1 = new Sa.b
                r1.<init>(r2)
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L3b
                goto L3d
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L3d:
                if (r4 != r0) goto L40
                goto L42
            L40:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L42:
                if (r4 != r0) goto L45
                return r0
            L45:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public AccountSettingsSubscriptionViewModel() {
            r3 = this;
            r3.<init>()
            Sa.g0 r0 = new Sa.g0
            r1 = 0
            r2 = 7
            r0.<init>(r1, r1, r2)
            Qj.y0 r0 = Qj.z0.a(r0)
            r3._state = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.state = r0
            Qj.y0 r0 = Qj.z0.a(r1)
            r3._pendingChange = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.pendingChange = r0
            return
    }

    public static final /* synthetic */ Qj.j0 access$get_pendingChange$p(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.c> r0 = r0._pendingChange
            return r0
    }

    public static final /* synthetic */ void access$setPendingChange(com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0, com.apple.android.music.settings2.model.c r1) {
            r0.setPendingChange(r1)
            return
    }

    private final void setPendingChange(com.apple.android.music.settings2.model.c r4) {
            r3 = this;
            Qj.j0<com.apple.android.music.settings2.model.c> r3 = r3._pendingChange
        L2:
            java.lang.Object r0 = r3.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.c r1 = (com.apple.android.music.settings2.model.c) r1
            boolean r2 = r1 instanceof com.apple.android.music.settings2.model.c.b
            if (r2 == 0) goto Le
            goto Lf
        Le:
            r1 = r4
        Lf:
            boolean r0 = r3.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    private final Sa.O toRenewalOptionUIItem(K7.a r8) {
            r7 = this;
            java.lang.String r1 = r8.f10702h
            java.lang.String r7 = r8.f10695a
            if (r7 != 0) goto L8
            java.lang.String r7 = ""
        L8:
            r2 = r7
            java.lang.String r7 = r8.f10696b
            r0 = 0
            if (r7 == 0) goto L16
            int r3 = r7.length()
            if (r3 <= 0) goto L16
            r3 = r7
            goto L17
        L16:
            r3 = r0
        L17:
            int r7 = r8.f10703i
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            if (r7 == 0) goto L20
            goto L21
        L20:
            r4 = r0
        L21:
            java.lang.String r5 = r8.f10699e
            boolean r6 = r8.f10701g
            Sa.O r0 = new Sa.O
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.c> getPendingChange() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.c> r0 = r0.pendingChange
            return r0
    }

    public final Qj.x0<Sa.g0> getState() {
            r0 = this;
            Qj.x0<Sa.g0> r0 = r0.state
            return r0
    }

    public final void observeSubscriptionChanges() {
            r4 = this;
            boolean r0 = r4.isObservingSubscriptionChanges
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.isObservingSubscriptionChanges = r0
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b
            r1.<init>(r4, r2)
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c r1 = new com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c
            r1.<init>(r4, r2)
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void onChangeHandled(com.apple.android.music.settings2.model.c r4) {
            r3 = this;
            java.lang.String r0 = "change"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.j0<com.apple.android.music.settings2.model.c> r3 = r3._pendingChange
        L7:
            java.lang.Object r0 = r3.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.c r1 = (com.apple.android.music.settings2.model.c) r1
            boolean r2 = kotlin.jvm.internal.l.c(r1, r4)
            if (r2 == 0) goto L15
            r1 = 0
        L15:
            boolean r0 = r3.compareAndSet(r0, r1)
            if (r0 == 0) goto L7
            return
    }

    public final void setLoading(boolean r5) {
            r4 = this;
            Qj.j0<Sa.g0> r4 = r4._state
        L2:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            Sa.g0 r1 = (Sa.g0) r1
            java.util.List<Sa.e0> r2 = r1.f19292b
            Sa.d0 r3 = r1.f19293c
            r1.getClass()
            java.lang.String r1 = "subscriptions"
            kotlin.jvm.internal.l.g(r2, r1)
            Sa.g0 r1 = new Sa.g0
            r1.<init>(r5, r2, r3)
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public final void showSubscriptionDetails(K7.a r12, kotlin.Pair<K7.a, ? extends java.util.List<K7.a>> r13, K7.a r14, boolean r15) {
            r11 = this;
            java.lang.String r0 = "currentSubscription"
            kotlin.jvm.internal.l.g(r12, r0)
            Qj.j0<Sa.g0> r0 = r11._state
            java.lang.String r2 = r12.f10696b
            java.lang.String r3 = r12.f10698d
            java.lang.String r4 = r12.f10697c
            java.lang.String r5 = r12.f10700f
            java.lang.String r6 = r12.f10699e
            r12 = 0
            if (r15 == 0) goto L22
            if (r13 == 0) goto L22
            java.lang.Object r1 = r13.getFirst()
            K7.a r1 = (K7.a) r1
            if (r1 == 0) goto L22
            java.lang.String r1 = r1.f10695a
            r7 = r1
            goto L23
        L22:
            r7 = r12
        L23:
            bi.x r1 = p042bi.x.f36258a
            if (r15 == 0) goto L59
            if (r13 == 0) goto L56
            java.lang.Object r13 = r13.getSecond()
            java.util.List r13 = (java.util.List) r13
            if (r13 == 0) goto L56
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r15 = new java.util.ArrayList
            r8 = 10
            int r8 = p042bi.p.A(r13, r8)
            r15.<init>(r8)
            java.util.Iterator r13 = r13.iterator()
        L42:
            boolean r8 = r13.hasNext()
            if (r8 == 0) goto L57
            java.lang.Object r8 = r13.next()
            K7.a r8 = (K7.a) r8
            Sa.O r8 = r11.toRenewalOptionUIItem(r8)
            r15.add(r8)
            goto L42
        L56:
            r15 = r12
        L57:
            if (r15 != 0) goto L5b
        L59:
            r8 = r1
            goto L5c
        L5b:
            r8 = r15
        L5c:
            if (r14 == 0) goto L62
            java.lang.String r11 = r14.f10695a
            r9 = r11
            goto L63
        L62:
            r9 = r12
        L63:
            if (r14 == 0) goto L68
            java.lang.String r11 = r14.f10695a
            goto L69
        L68:
            r11 = r12
        L69:
            if (r11 != 0) goto L71
            if (r14 == 0) goto L71
            java.lang.String r11 = r14.f10696b
            r10 = r11
            goto L72
        L71:
            r10 = r12
        L72:
            Sa.d0 r1 = new Sa.d0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Sa.g0 r11 = new Sa.g0
            r13 = 2
            r11.<init>(r12, r1, r13)
            r0.setValue(r11)
            return
    }

    public final void showSubscriptionList(java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r7) {
            r6 = this;
            java.lang.String r0 = "subscriptions"
            kotlin.jvm.internal.l.g(r7, r0)
            Qj.j0<Sa.g0> r6 = r6._state
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r7, r1)
            r0.<init>(r1)
            java.util.Iterator r7 = r7.iterator()
        L18:
            boolean r1 = r7.hasNext()
            r2 = 0
            if (r1 == 0) goto L44
            java.lang.Object r1 = r7.next()
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r1 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail) r1
            Sa.e0 r3 = new Sa.e0
            java.lang.String r4 = r1.getSubscriptionId()
            com.apple.android.music.storeapi.model.responses.subscription.Plan r5 = r1.getLatestPlan()
            if (r5 == 0) goto L35
            java.lang.String r2 = r5.getDisplayName()
        L35:
            if (r2 != 0) goto L39
            java.lang.String r2 = ""
        L39:
            java.lang.String r1 = r1.getServiceType()
            r3.<init>(r4, r2, r1)
            r0.add(r3)
            goto L18
        L44:
            Sa.g0 r7 = new Sa.g0
            r1 = 4
            r7.<init>(r0, r2, r1)
            r6.setValue(r7)
            return
    }
}
