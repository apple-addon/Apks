package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;", "Lb9/Z;", "<init>", "()V", "", "code", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudCVVVerificationFragment extends p033b9.Z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43411f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f43412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f43413e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse f43414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43416c;

        public a(com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1, com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r2, p506z0.InterfaceC7000t0 r3) {
                r0 = this;
                r0.<init>()
                r0.f43414a = r2
                r0.f43415b = r1
                r0.f43416c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r33, p506z0.InterfaceC6988n r34, java.lang.Integer r35) {
                r32 = this;
                r0 = r32
                r1 = r33
                S.A r1 = (S.A) r1
                r2 = r34
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r35
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$FlowScaffold"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r3 & 17
                r3 = 16
                if (r1 != r3) goto L29
                boolean r1 = r2.j()
                if (r1 != 0) goto L24
                goto L29
            L24:
                r2.I()
                goto L136
            L29:
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r1 = r0.f43414a
                if (r1 != 0) goto L2f
                goto L136
            L2f:
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r3 = r0.f43415b
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r3.t1()
                java.lang.String r5 = r1.getVerificationType()
                boolean r4 = r4.isCVVValidation(r5)
                O0.i$a r5 = O0.i.a.f14365a
                r6 = 1065353216(0x3f800000, float:1.0)
                O0.i r5 = S.C2062f1.e(r5, r6)
                r6 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r6 = E1.M.f(r2, r6)
                r7 = 2131166477(0x7f07050d, float:1.79472E38)
                float r7 = E1.M.f(r2, r7)
                O0.i r5 = S.O0.g(r5, r6, r7)
                int r6 = p507z1.C7015c.f86345e
                java.lang.String r6 = r1.getCardDetails()
                java.lang.String r7 = "intent_key_is_create_child_id"
                r8 = 0
                r9 = 1
                java.lang.String r10 = ""
                java.lang.String r11 = "getString(...)"
                if (r4 == 0) goto L8a
                android.os.Bundle r12 = r3.getArguments()
                if (r12 == 0) goto L75
                boolean r12 = r12.getBoolean(r7, r8)
                if (r12 != r9) goto L75
                r12 = r9
                goto L76
            L75:
                r12 = r8
            L76:
                if (r12 == 0) goto L8a
                if (r6 != 0) goto L7b
                r6 = r10
            L7b:
                java.lang.Object[] r6 = new java.lang.Object[]{r6}
                r7 = 2132017508(0x7f140164, float:1.9673296E38)
                java.lang.String r6 = r3.getString(r7, r6)
                kotlin.jvm.internal.l.f(r6, r11)
                goto Lc2
            L8a:
                if (r4 == 0) goto L9e
                if (r6 != 0) goto L8f
                r6 = r10
            L8f:
                java.lang.Object[] r6 = new java.lang.Object[]{r6}
                r7 = 2132018485(0x7f140535, float:1.9675278E38)
                java.lang.String r6 = r3.getString(r7, r6)
                kotlin.jvm.internal.l.f(r6, r11)
                goto Lc2
            L9e:
                android.os.Bundle r6 = r3.getArguments()
                if (r6 == 0) goto Lab
                boolean r6 = r6.getBoolean(r7, r8)
                if (r6 != r9) goto Lab
                r8 = r9
            Lab:
                if (r8 == 0) goto Lb8
                r6 = 2132017509(0x7f140165, float:1.9673298E38)
                java.lang.String r6 = r3.getString(r6)
                kotlin.jvm.internal.l.f(r6, r11)
                goto Lc2
            Lb8:
                r6 = 2132018484(0x7f140534, float:1.9675276E38)
                java.lang.String r6 = r3.getString(r6)
                kotlin.jvm.internal.l.f(r6, r11)
            Lc2:
                r7 = 6
                r8 = 0
                z1.c r6 = p507z1.C7026n.a(r6, r8, r7)
                z0.E1 r7 = Rb.n.f17010e
                java.lang.Object r7 = r2.y(r7)
                bc.g r7 = (p036bc.g) r7
                g8.a r7 = r7.f35716t
                z1.X r19 = r7.d(r2)
                z0.E1 r7 = Rb.n.f17009d
                java.lang.Object r7 = r2.y(r7)
                bc.a r7 = (p036bc.a) r7
                long r10 = r7.f35614A
                r22 = 0
                r23 = 262136(0x3fff8, float:3.67331E-40)
                r20 = r2
                r2 = r6
                r6 = 0
                r13 = r8
                r12 = r9
                r8 = 0
                r14 = r3
                r3 = r5
                r30 = r10
                r11 = r4
                r4 = r30
                r10 = 0
                r15 = r11
                r16 = r12
                r11 = 0
                r17 = r13
                r13 = 0
                r18 = r14
                r14 = 0
                r21 = r15
                r15 = 0
                r24 = r16
                r16 = 0
                r25 = r17
                r17 = 0
                r26 = r18
                r18 = 0
                r27 = r21
                r21 = 0
                r28 = r26
                r29 = r27
                p446w0.S5.c(r2, r3, r4, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                r2 = r20
                com.apple.android.music.icloud2.fragment.k r3 = new com.apple.android.music.icloud2.fragment.k
                z0.t0<java.lang.String> r0 = r0.f43416c
                r14 = r28
                r15 = r29
                r3.<init>(r0, r15, r14, r1)
                r0 = -1863133193(0xffffffff90f2d7f7, float:-9.5784916E-29)
                r12 = 1
                H0.h r0 = H0.i.c(r0, r12, r3, r2)
                r1 = 48
                r13 = 0
                p011a9.s.a(r13, r0, r2, r1, r12)
            L136:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$onViewCreated$1", f = "ICloudCVVVerificationFragment.kt", l = {54}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43418b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$onViewCreated$1$1", f = "ICloudCVVVerificationFragment.kt", l = {55}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f43419a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43420b;

            /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0521a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43421a;

                public C0521a(com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f43421a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse) r1
                        int r2 = com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.f43411f
                        com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r0 = r0.f43421a
                        r2 = 0
                        r0.x1(r2)
                        z0.C0 r0 = r0.f43412d
                        r0.setValue(r1)
                        kotlin.Unit r0 = kotlin.Unit.f62964a
                        return r0
                }
            }

            public a(com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.b.a> r2) {
                    r0 = this;
                    r0.f43420b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a r1 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r0 = r0.f43420b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a r0 = (com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f43419a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L3a
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r5 = r4.f43420b
                    com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r5.t1()
                    Qj.g r1 = r1.getSharedPaymentDetailsFlow()
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a$a r3 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a$a
                    r3.<init>(r5)
                    r4.f43419a = r2
                    Qj.a0$a r5 = new Qj.a0$a
                    r5.<init>(r3)
                    java.lang.Object r4 = r1.collect(r5, r4)
                    if (r4 != r0) goto L35
                    goto L37
                L35:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                L37:
                    if (r4 != r0) goto L3a
                    return r0
                L3a:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public b(com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.b> r2) {
                r0 = this;
                r0.f43418b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b r1 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r0 = r0.f43418b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b r0 = (com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f43417a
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
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r7 = r6.f43418b
                androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a r4 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a
                r5 = 0
                r4.<init>(r7, r5)
                r6.f43417a = r2
                java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$verify$1", f = "ICloudCVVVerificationFragment.kt", l = {142}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse f43424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43425d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$verify$1$1", f = "ICloudCVVVerificationFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43426a;

            public a(com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.c.a> r2) {
                    r0 = this;
                    r0.f43426a = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                    r0 = this;
                    Qj.h r1 = (Qj.InterfaceC1833h) r1
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$a r1 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$a
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r0 = r0.f43426a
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
                    int r2 = com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.f43411f
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1 = r1.f43426a
                    r2 = 0
                    r1.x1(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43427a;

            public b(com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43427a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                    r2 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse r3 = (com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse) r3
                    if (r3 == 0) goto L9
                    java.lang.String r3 = r3.getVerificationToken()
                    goto La
                L9:
                    r3 = 0
                La:
                    int r4 = com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.f43411f
                    com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r2 = r2.f43427a
                    androidx.fragment.app.G r4 = r2.getParentFragmentManager()
                    java.lang.String r0 = com.apple.android.music.utils.G.f51106c
                    kotlin.Pair r1 = new kotlin.Pair
                    r1.<init>(r0, r3)
                    kotlin.Pair[] r3 = new kotlin.Pair[]{r1}
                    android.os.Bundle r3 = p352r2.c.a(r3)
                    java.lang.String r0 = "requestkey_verifyCVV"
                    r4.g0(r0, r3)
                    r2.finish()
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        public c(com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r1, com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.c> r4) {
                r0 = this;
                r0.f43423b = r1
                r0.f43424c = r2
                r0.f43425d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c r3 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r0 = r2.f43424c
                java.lang.String r1 = r2.f43425d
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r2 = r2.f43423b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c r0 = (com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43422a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3f
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r6 = r5.f43423b
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.t1()
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r3 = r5.f43424c
                java.lang.String r4 = r5.f43425d
                Qj.g r1 = r1.verifyCVV(r3, r4)
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$a r3 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$a
                r4 = 0
                r3.<init>(r6, r4)
                Qj.v r4 = new Qj.v
                r4.<init>(r1, r3)
                com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$b r1 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$b
                r1.<init>(r6)
                r5.f43422a = r2
                java.lang.Object r5 = r4.collect(r1, r5)
                if (r5 != r0) goto L3f
                return r0
            L3f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public ICloudCVVVerificationFragment() {
            r1 = this;
            r1.<init>()
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r1.f43412d = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f43413e = r0
            return
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            r2 = 1
            r1.x1(r2)
            androidx.lifecycle.C r2 = r1.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            androidx.lifecycle.x r2 = E.a.g(r2)
            com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b r3 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r0 = -1787873818(0xffffffff956f35e6, float:-4.8308184E-26)
            r14.P(r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 1581662922(0x5e4642ca, float:3.5715508E18)
            r14.P(r2)
            java.lang.Object r2 = r14.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L20
            Sa.U r2 = new Sa.U
            r4 = 2
            r2.<init>(r4)
            r14.t(r2)
        L20:
            oi.a r2 = (p308oi.a) r2
            r14.J()
            r4 = 48
            java.lang.Object r1 = L0.d.d(r1, r2, r14, r4)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            z0.C0 r2 = r13.f43412d
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse) r2
            r4 = 2132017528(0x7f140178, float:1.9673337E38)
            java.lang.String r5 = O1.q.s(r14, r4)
            z0.C0 r4 = r13.f43413e
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r7 = r4.booleanValue()
            r4 = 2132019079(0x7f140787, float:1.9676483E38)
            java.lang.String r4 = O1.q.s(r14, r4)
            r6 = 1
            if (r2 == 0) goto L60
            java.lang.Object r8 = r1.getValue()
            java.lang.String r8 = (java.lang.String) r8
            int r8 = r8.length()
            if (r8 <= 0) goto L60
            r8 = r6
            goto L61
        L60:
            r8 = r0
        L61:
            r9 = 1581677685(0x5e467c75, float:3.5756088E18)
            r14.P(r9)
            boolean r9 = r14.C(r2)
            r10 = r15 & 14
            r10 = r10 ^ 6
            r11 = 4
            if (r10 <= r11) goto L78
            boolean r10 = r14.O(r13)
            if (r10 != 0) goto L7c
        L78:
            r15 = r15 & 6
            if (r15 != r11) goto L7d
        L7c:
            r0 = r6
        L7d:
            r15 = r9 | r0
            boolean r0 = r14.O(r1)
            r15 = r15 | r0
            java.lang.Object r0 = r14.A()
            if (r15 != 0) goto L8c
            if (r0 != r3) goto L94
        L8c:
            b9.V r0 = new b9.V
            r0.<init>(r13, r2, r1)
            r14.t(r0)
        L94:
            oi.a r0 = (p308oi.a) r0
            r14.J()
            r15 = r8
            a9.i r8 = new a9.i
            r8.<init>(r4, r15, r0)
            com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$a r15 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$a
            r15.<init>(r13, r2, r1)
            r13 = 779168768(0x2e712c00, float:5.4836136E-11)
            H0.h r9 = H0.i.c(r13, r6, r15, r14)
            r12 = 18
            r6 = 0
            r11 = 196608(0x30000, float:2.75506E-40)
            r10 = r14
            p011a9.m.a(r5, r6, r7, r8, r9, r10, r11, r12)
            r10.J()
            return
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.x1(r0)
            super.u1(r2)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.x1(r0)
            r2.toString()
            return
    }

    public final void x1(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f43413e
            r0.setValue(r1)
            return
    }

    public final void y1(com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r4, java.lang.String r5) {
            r3 = this;
            int r0 = r5.length()
            if (r0 != 0) goto L7
            goto L15
        L7:
            z0.C0 r0 = r3.f43413e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L16
        L15:
            return
        L16:
            r0 = 1
            r3.x1(r0)
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c r1 = new com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
