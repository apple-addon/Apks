package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/Z;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Z extends Yb.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35461c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f35462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f35463b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                b9.Z r0 = (p033b9.Z) r0
                r0.e1()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudComposeFragment$onViewCreated$1", f = "ICloudComposeFragment.kt", l = {49}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p033b9.Z f35465b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudComposeFragment$onViewCreated$1$1", f = "ICloudComposeFragment.kt", l = {50}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f35466a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p033b9.Z f35467b;

            /* JADX INFO: renamed from: b9.Z$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0422a implements Qj.InterfaceC1833h, kotlin.jvm.internal.InterfaceC5264h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ p033b9.Z f35468a;

                public C0422a(p033b9.Z r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f35468a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        com.apple.android.music.common.viewmodel.a r1 = (com.apple.android.music.common.viewmodel.a) r1
                        int r2 = p033b9.Z.f35461c
                        b9.Z r0 = r0.f35468a
                        java.util.Objects.toString(r1)
                        boolean r2 = r1 instanceof com.apple.android.music.common.viewmodel.a.h
                        if (r2 != 0) goto L16
                        boolean r2 = r1 instanceof com.apple.android.music.common.viewmodel.a.C0508a
                        if (r2 == 0) goto L12
                        goto L16
                    L12:
                        r0.u1(r1)
                        goto L19
                    L16:
                        r0.v1(r1)
                    L19:
                        kotlin.Unit r0 = kotlin.Unit.f62964a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        return r0
                }

                public final boolean equals(java.lang.Object r3) {
                        r2 = this;
                        boolean r0 = r3 instanceof Qj.InterfaceC1833h
                        r1 = 0
                        if (r0 == 0) goto L18
                        boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
                        if (r0 == 0) goto L18
                        ai.f r2 = r2.getFunctionDelegate()
                        kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
                        ai.f r3 = r3.getFunctionDelegate()
                        boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                        return r2
                    L18:
                        return r1
                }

                @Override // kotlin.jvm.internal.InterfaceC5264h
                public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
                        r7 = this;
                        kotlin.jvm.internal.a r0 = new kotlin.jvm.internal.a
                        java.lang.String r5 = "routeICloudError(Lcom/apple/android/music/common/viewmodel/FamilyUIError;)V"
                        r6 = 4
                        r1 = 2
                        b9.Z r2 = r7.f35468a
                        java.lang.Class<b9.Z> r3 = p033b9.Z.class
                        java.lang.String r4 = "routeICloudError"
                        r0.<init>(r1, r2, r3, r4, r5, r6)
                        return r0
                }

                public final int hashCode() {
                        r0 = this;
                        ai.f r0 = r0.getFunctionDelegate()
                        int r0 = r0.hashCode()
                        return r0
                }
            }

            public a(p033b9.Z r1, kotlin.coroutines.Continuation<? super b9.Z.b.a> r2) {
                    r0 = this;
                    r0.f35467b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    b9.Z$b$a r1 = new b9.Z$b$a
                    b9.Z r0 = r0.f35467b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    b9.Z$b$a r0 = (b9.Z.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f35466a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L30
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    b9.Z r5 = r4.f35467b
                    com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r5.t1()
                    Qj.g r1 = r1.getIcloudUIError()
                    b9.Z$b$a$a r3 = new b9.Z$b$a$a
                    r3.<init>(r5)
                    r4.f35466a = r2
                    java.lang.Object r4 = r1.collect(r3, r4)
                    if (r4 != r0) goto L30
                    return r0
                L30:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public b(p033b9.Z r1, kotlin.coroutines.Continuation<? super b9.Z.b> r2) {
                r0 = this;
                r0.f35465b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                b9.Z$b r1 = new b9.Z$b
                b9.Z r0 = r0.f35465b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b9.Z$b r0 = (b9.Z.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f35464a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                b9.Z r7 = r6.f35465b
                androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
                b9.Z$b$a r4 = new b9.Z$b$a
                r5 = 0
                r4.<init>(r7, r5)
                r6.f35464a = r2
                java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p033b9.Z f35469a;

        public c(p033b9.Z r1) {
                r0 = this;
                r0.f35469a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                b9.Z r0 = r0.f35469a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p033b9.Z f35470a;

        public d(p033b9.Z r1) {
                r0 = this;
                r0.f35470a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                b9.Z r0 = r0.f35470a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p033b9.Z f35471a;

        public e(p033b9.Z r1) {
                r0 = this;
                r0.f35471a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                b9.Z r1 = r1.f35471a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public Z() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.viewmodel.FamilyViewModel> r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.class
            vi.d r0 = r0.b(r1)
            b9.Z$c r1 = new b9.Z$c
            r1.<init>(r4)
            b9.Z$d r2 = new b9.Z$d
            r2.<init>(r4)
            b9.Z$e r3 = new b9.Z$e
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f35462a = r0
            Sa.t r0 = new Sa.t
            r1 = 1
            r0.<init>(r4, r1)
            ai.t r0 = p020ai.l.b(r0)
            r4.f35463b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r2, int r3) {
            r1 = this;
            r0 = -1647421151(0xffffffff9dce5921, float:-5.4619903E-21)
            r2.P(r0)
            r3 = r3 & 14
            r1.s1(r2, r3)
            r2.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r0 = this;
            r0.dismissAlertDialog()
            super.onDestroyView()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            androidx.lifecycle.C r2 = r1.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            androidx.lifecycle.x r2 = E.a.g(r2)
            b9.Z$b r3 = new b9.Z$b
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }

    public abstract void s1(p506z0.InterfaceC6988n r1, int r2);

    public final com.apple.android.music.common.viewmodel.FamilyViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f35462a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.viewmodel.FamilyViewModel r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel) r0
            return r0
    }

    public void u1(com.apple.android.music.common.viewmodel.a r8) {
            r7 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r8, r0)
            r8.toString()
            boolean r0 = r8 instanceof com.apple.android.music.common.viewmodel.a.g
            if (r0 == 0) goto L24
            com.apple.android.music.common.viewmodel.a$g r8 = (com.apple.android.music.common.viewmodel.a.g) r8
            b9.Z$a r0 = new b9.Z$a
            java.lang.String r5 = "onErrorDialogDismissed()V"
            r6 = 0
            r1 = 0
            java.lang.Class<b9.Z> r3 = p033b9.Z.class
            java.lang.String r4 = "onErrorDialogDismissed"
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.String r7 = r8.f42152a
            java.lang.String r8 = r8.f42153b
            r2.w1(r7, r8, r0)
            return
        L24:
            java.lang.Class r7 = r8.getClass()
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a
            vi.d r7 = r8.b(r7)
            r7.i()
            return
    }

    public void v1(com.apple.android.music.common.viewmodel.a r1) {
            r0 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            return
    }

    public final void w1(java.lang.String r4, java.lang.String r5, p308oi.a<kotlin.Unit> r6) {
            r3 = this;
            com.apple.android.music.ui.modal.a r0 = new com.apple.android.music.ui.modal.a
            b9.Y r1 = new b9.Y
            r2 = 0
            r1.<init>(r3, r6, r2)
            r0.<init>(r4, r5, r1)
            r3.showAlertDialog(r0)
            return
    }
}
