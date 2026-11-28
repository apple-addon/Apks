package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1", f = "ConsumptionOnlyActivity.kt", l = {63}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.ConsumptionOnlyActivity f41183b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1$1", f = "ConsumptionOnlyActivity.kt", l = {69}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.ConsumptionOnlyActivity f41185b;

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0496a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.activity.ConsumptionOnlyActivity f41186a;

            /* JADX INFO: renamed from: com.apple.android.music.common.activity.C$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0497a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f41187a = null;

                static {
                        com.apple.android.music.viewmodel.e[] r0 = com.apple.android.music.viewmodel.e.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED     // Catch: java.lang.NoSuchFieldError -> L19
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                        r2 = 2
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                    L19:
                        com.apple.android.music.common.activity.C.a.C0496a.C0497a.f41187a = r0
                        return
                }
            }

            public C0496a(com.apple.android.music.common.activity.ConsumptionOnlyActivity r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41186a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    P9.a r2 = (P9.a) r2
                    com.apple.android.music.common.activity.ConsumptionOnlyActivity r1 = r1.f41186a
                    com.apple.android.music.viewmodel.e r3 = r2.f15327a
                    java.util.Objects.toString(r3)
                    int[] r3 = com.apple.android.music.common.activity.C.a.C0496a.C0497a.f41187a
                    com.apple.android.music.viewmodel.e r0 = r2.f15327a
                    int r0 = r0.ordinal()
                    r3 = r3[r0]
                    r0 = 1
                    if (r3 == r0) goto L37
                    r0 = 2
                    if (r3 == r0) goto L1a
                    goto L59
                L1a:
                    java.lang.Object r2 = r2.f15328b
                    boolean r3 = r2 instanceof P9.i
                    r0 = 0
                    if (r3 == 0) goto L24
                    P9.i r2 = (P9.i) r2
                    goto L25
                L24:
                    r2 = r0
                L25:
                    if (r2 == 0) goto L2d
                    boolean r2 = r2.f15356a
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                L2d:
                    if (r0 == 0) goto L59
                    boolean r2 = r0.booleanValue()
                    com.apple.android.music.common.activity.ConsumptionOnlyActivity.Z0(r1, r2)
                    goto L59
                L37:
                    com.apple.android.music.common.views.Loader r2 = r1.c0()
                    if (r2 == 0) goto L40
                    r2.b()
                L40:
                    r2 = 2131363933(0x7f0a085d, float:1.8347689E38)
                    android.view.View r1 = r1.findViewById(r2)
                    com.apple.android.music.common.views.CustomTextButton r1 = (com.apple.android.music.common.views.CustomTextButton) r1
                    boolean r2 = A.b.g()
                    if (r2 == 0) goto L53
                    r2 = 2132017488(0x7f140150, float:1.9673256E38)
                    goto L56
                L53:
                    r2 = 2132019733(0x7f140a15, float:1.967781E38)
                L56:
                    r1.setText(r2)
                L59:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(com.apple.android.music.common.activity.ConsumptionOnlyActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.activity.C.a> r2) {
                r0 = this;
                r0.f41185b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.activity.C$a r1 = new com.apple.android.music.common.activity.C$a
                com.apple.android.music.common.activity.ConsumptionOnlyActivity r0 = r0.f41185b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.activity.C$a r0 = (com.apple.android.music.common.activity.C.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41184a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3b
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
                com.apple.android.music.common.activity.C$a$a r1 = new com.apple.android.music.common.activity.C$a$a
                com.apple.android.music.common.activity.ConsumptionOnlyActivity r3 = r4.f41185b
                r1.<init>(r3)
                r4.f41184a = r2
                com.apple.android.music.common.activity.D r2 = new com.apple.android.music.common.activity.D
                r2.<init>(r1)
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r2, r4)
                if (r4 != r0) goto L36
                goto L38
            L36:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L38:
                if (r4 != r0) goto L3b
                return r0
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C(com.apple.android.music.common.activity.ConsumptionOnlyActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.activity.C> r2) {
            r0 = this;
            r0.f41183b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.common.activity.C r1 = new com.apple.android.music.common.activity.C
            com.apple.android.music.common.activity.ConsumptionOnlyActivity r0 = r0.f41183b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.activity.C r0 = (com.apple.android.music.common.activity.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f41182a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L2b
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.STARTED
            com.apple.android.music.common.activity.C$a r1 = new com.apple.android.music.common.activity.C$a
            com.apple.android.music.common.activity.ConsumptionOnlyActivity r3 = r5.f41183b
            r4 = 0
            r1.<init>(r3, r4)
            r5.f41182a = r2
            java.lang.Object r5 = androidx.lifecycle.P.b(r3, r6, r1, r5)
            if (r5 != r0) goto L2b
            return r0
        L2b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
