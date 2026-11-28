package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1", f = "FamilyInfoFragment.kt", l = {106}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f35413b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1$1", f = "FamilyInfoFragment.kt", l = {107}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f35415b;

        /* JADX INFO: renamed from: b9.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0419a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f35416a;

            /* JADX INFO: renamed from: b9.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1$1$1", f = "FamilyInfoFragment.kt", l = {108, 108}, m = "emit")
            public static final class C0420a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public com.apple.android.music.icloud2.fragment.FamilyInfoFragment f35417a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f35418b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ b9.G.a.C0419a<T> f35419c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f35420d;

                public C0420a(b9.G.a.C0419a<? super T> r1, kotlin.coroutines.Continuation<? super b9.G.a.C0419a.C0420a> r2) {
                        r0 = this;
                        r0.f35419c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f35418b = r2
                        int r2 = r1.f35420d
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f35420d = r2
                        b9.G$a$a<T> r2 = r1.f35419c
                        r0 = 0
                        java.lang.Object r1 = r2.c(r0, r1)
                        return r1
                }
            }

            public C0419a(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f35416a = r1
                    return
            }

            public final java.lang.Object c(com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                    r5 = this;
                    boolean r0 = r7 instanceof b9.G.a.C0419a.C0420a
                    if (r0 == 0) goto L13
                    r0 = r7
                    b9.G$a$a$a r0 = (b9.G.a.C0419a.C0420a) r0
                    int r1 = r0.f35420d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f35420d = r1
                    goto L18
                L13:
                    b9.G$a$a$a r0 = new b9.G$a$a$a
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.f35418b
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f35420d
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L38
                    if (r2 == r4) goto L32
                    if (r2 != r3) goto L2a
                    p020ai.r.b(r7)
                    goto L60
                L2a:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L32:
                    com.apple.android.music.icloud2.fragment.FamilyInfoFragment r5 = r0.f35417a
                    p020ai.r.b(r7)
                    goto L52
                L38:
                    p020ai.r.b(r7)
                    int r7 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
                    com.apple.android.music.icloud2.fragment.FamilyInfoFragment r5 = r5.f35416a
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel r7 = r5.z1()
                    com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r5.t1()
                    r0.f35417a = r5
                    r0.f35420d = r4
                    java.lang.Object r7 = r7.onFamilyMemberDetails(r2, r6, r0)
                    if (r7 != r1) goto L52
                    goto L5f
                L52:
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel$b r7 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.b) r7
                    r6 = 0
                    r0.f35417a = r6
                    r0.f35420d = r3
                    java.lang.Object r5 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.x1(r5, r7, r0)
                    if (r5 != r1) goto L60
                L5f:
                    return r1
                L60:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r1
                    java.lang.Object r0 = r0.c(r1, r2)
                    return r0
            }
        }

        public a(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1, kotlin.coroutines.Continuation<? super b9.G.a> r2) {
                r0 = this;
                r0.f35415b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                b9.G$a r1 = new b9.G$a
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r0 = r0.f35415b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b9.G$a r0 = (b9.G.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f35414a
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
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r5 = r4.f35415b
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r5.t1()
                Qj.x0 r1 = r1.getFamilyMemberDetailsFlow()
                b9.G$a$a r3 = new b9.G$a$a
                r3.<init>(r5)
                r4.f35414a = r2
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

    public G(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1, kotlin.coroutines.Continuation<? super p033b9.G> r2) {
            r0 = this;
            r0.f35413b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            b9.G r1 = new b9.G
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment r0 = r0.f35413b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.G r0 = (p033b9.G) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35412a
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
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment r7 = r6.f35413b
            androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
            b9.G$a r4 = new b9.G$a
            r5 = 0
            r4.<init>(r7, r5)
            r6.f35412a = r2
            java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
            if (r6 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
