package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;", "Lb9/Z;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyInviteFragment extends p033b9.Z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43370f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f43371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f43372e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f43373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f43374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f43375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f43376d;

        public a(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f43373a = r1
                r0.f43374b = r2
                r0.f43375c = r3
                r0.f43376d = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.icloud2.fragment.FamilyInviteFragment.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$a r5 = (com.apple.android.music.icloud2.fragment.FamilyInviteFragment.a) r5
                java.lang.String r1 = r5.f43373a
                java.lang.String r3 = r4.f43373a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f43374b
                java.lang.String r3 = r5.f43374b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f43375c
                java.lang.String r3 = r5.f43375c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r4 = r4.f43376d
                java.lang.String r5 = r5.f43376d
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f43373a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                r1 = 0
                java.lang.String r2 = r3.f43374b
                if (r2 != 0) goto Lf
                r2 = r1
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f43375c
                if (r2 != 0) goto L1c
                r2 = r1
                goto L20
            L1c:
                int r2 = r2.hashCode()
            L20:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r3 = r3.f43376d
                if (r3 != 0) goto L28
                goto L2c
            L28:
                int r1 = r3.hashCode()
            L2c:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FamilyInvite(inviteCode="
                r0.<init>(r1)
                java.lang.String r1 = r2.f43373a
                r0.append(r1)
                java.lang.String r1 = ", organizerEmail="
                r0.append(r1)
                java.lang.String r1 = r2.f43374b
                r0.append(r1)
                java.lang.String r1 = ", organizerFirstName="
                r0.append(r1)
                java.lang.String r1 = r2.f43375c
                r0.append(r1)
                java.lang.String r1 = ", organizerLastName="
                r0.append(r1)
                java.lang.String r2 = r2.f43376d
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$ScreenContent$1$1", f = "FamilyInviteFragment.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInviteFragment f43377a;

        public b(com.apple.android.music.icloud2.fragment.FamilyInviteFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.FamilyInviteFragment.b> r2) {
                r0 = this;
                r0.f43377a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$b r1 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$b
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment r0 = r0.f43377a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$b r0 = (com.apple.android.music.icloud2.fragment.FamilyInviteFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r6)
                int r6 = com.apple.android.music.icloud2.fragment.FamilyInviteFragment.f43370f
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment r5 = r5.f43377a
                android.os.Bundle r6 = r5.getArguments()
                if (r6 == 0) goto L1c
                java.lang.String r0 = "url"
                java.lang.String r6 = r6.getString(r0)
                if (r6 == 0) goto L1c
                android.net.Uri r6 = android.net.Uri.parse(r6)
                goto L1d
            L1c:
                r6 = 0
            L1d:
                if (r6 != 0) goto L23
                r5.finish()
                goto L5d
            L23:
                java.lang.String r0 = "aaaction"
                java.lang.String r0 = r6.getQueryParameter(r0)
                java.lang.String r1 = "showFamilyInvite"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L35
                r5.finish()
                goto L5d
            L35:
                java.lang.String r0 = "inviteCode"
                java.lang.String r0 = r6.getQueryParameter(r0)
                if (r0 != 0) goto L41
                r5.finish()
                goto L5d
            L41:
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$a r1 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$a
                java.lang.String r2 = "organizerEmail"
                java.lang.String r2 = r6.getQueryParameter(r2)
                java.lang.String r3 = "organizerFirstName"
                java.lang.String r3 = r6.getQueryParameter(r3)
                java.lang.String r4 = "organizerLastName"
                java.lang.String r6 = r6.getQueryParameter(r4)
                r1.<init>(r0, r2, r3, r6)
                z0.C0 r5 = r5.f43371d
                r5.setValue(r1)
            L5d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$respond$1", f = "FamilyInviteFragment.kt", l = {170, 188}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f43379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInviteFragment f43380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43381d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInviteFragment f43382a;

            public a(com.apple.android.music.icloud2.fragment.FamilyInviteFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43382a = r1
                    return
            }

            public final java.lang.Object c(kotlin.coroutines.Continuation r6) {
                    r5 = this;
                    boolean r0 = r6 instanceof com.apple.android.music.icloud2.fragment.j
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.apple.android.music.icloud2.fragment.j r0 = (com.apple.android.music.icloud2.fragment.j) r0
                    int r1 = r0.f43458d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f43458d = r1
                    goto L18
                L13:
                    com.apple.android.music.icloud2.fragment.j r0 = new com.apple.android.music.icloud2.fragment.j
                    r0.<init>(r5, r6)
                L18:
                    java.lang.Object r6 = r0.f43456b
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f43458d
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L36
                    if (r2 != r4) goto L2e
                    com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$a r5 = r0.f43455a
                    p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c java.lang.Exception -> L56
                    goto L49
                L2a:
                    r6 = move-exception
                    goto L5f
                L2c:
                    r6 = move-exception
                    goto L5e
                L2e:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L36:
                    p020ai.r.b(r6)
                    Qb.a r6 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c java.lang.Exception -> L56
                    r0.f43455a = r5     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c java.lang.Exception -> L56
                    r0.f43458d = r4     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c java.lang.Exception -> L56
                    r6.getClass()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c java.lang.Exception -> L56
                    java.lang.Object r6 = Qb.a.c(r4, r4, r0)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c java.lang.Exception -> L56
                    if (r6 != r1) goto L49
                    return r1
                L49:
                    com.apple.android.music.icloud2.fragment.FamilyInviteFragment r6 = r5.f43382a
                    int r0 = com.apple.android.music.icloud2.fragment.FamilyInviteFragment.f43370f
                L4d:
                    r6.y1(r3)
                    com.apple.android.music.icloud2.fragment.FamilyInviteFragment r5 = r5.f43382a
                    r5.finish()
                    goto L5b
                L56:
                    int r6 = com.apple.android.music.icloud2.fragment.FamilyInviteFragment.f43370f     // Catch: java.lang.Throwable -> L2a
                    com.apple.android.music.icloud2.fragment.FamilyInviteFragment r6 = r5.f43382a
                    goto L4d
                L5b:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
                L5e:
                    throw r6     // Catch: java.lang.Throwable -> L2a
                L5f:
                    com.apple.android.music.icloud2.fragment.FamilyInviteFragment r0 = r5.f43382a
                    int r1 = com.apple.android.music.icloud2.fragment.FamilyInviteFragment.f43370f
                    r0.y1(r3)
                    com.apple.android.music.icloud2.fragment.FamilyInviteFragment r5 = r5.f43382a
                    r5.finish()
                    throw r6
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse) r1
                    java.lang.Object r0 = r0.c(r2)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInviteFragment f43383a;

            public b(com.apple.android.music.icloud2.fragment.FamilyInviteFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43383a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse) r1
                    int r1 = com.apple.android.music.icloud2.fragment.FamilyInviteFragment.f43370f
                    r1 = 0
                    com.apple.android.music.icloud2.fragment.FamilyInviteFragment r0 = r0.f43383a
                    r0.y1(r1)
                    r0.finish()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public c(boolean r1, com.apple.android.music.icloud2.fragment.FamilyInviteFragment r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.FamilyInviteFragment.c> r4) {
                r0 = this;
                r0.f43379b = r1
                r0.f43380c = r2
                r0.f43381d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c r3 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c
                java.lang.String r0 = r2.f43381d
                boolean r1 = r2.f43379b
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment r2 = r2.f43380c
                r3.<init>(r1, r2, r0, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c r0 = (com.apple.android.music.icloud2.fragment.FamilyInviteFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43378a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                goto L50
            L19:
                p020ai.r.b(r6)
                java.lang.String r6 = r5.f43381d
                boolean r1 = r5.f43379b
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment r4 = r5.f43380c
                if (r1 == 0) goto L3a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r4.t1()
                Qj.g r6 = r1.acceptInvitation(r6)
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$a r1 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$a
                r1.<init>(r4)
                r5.f43378a = r3
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L50
                goto L4f
            L3a:
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r4.t1()
                Qj.g r6 = r1.declineInvitation(r6)
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$b r1 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$b
                r1.<init>(r4)
                r5.f43378a = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L50
            L4f:
                return r0
            L50:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public FamilyInviteFragment() {
            r1 = this;
            r1.<init>()
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r1.f43371d = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f43372e = r0
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r47, int r48) {
            r46 = this;
            r0 = r46
            r8 = r47
            r1 = 263199620(0xfb01b84, float:1.7365539E-29)
            r8.P(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r2 = -1536286242(0xffffffffa46e21de, float:-5.163671E-17)
            r8.P(r2)
            r2 = r48 & 14
            r11 = 6
            r12 = r2 ^ 6
            r13 = 0
            r14 = 4
            if (r12 <= r14) goto L21
            boolean r2 = r8.O(r0)
            if (r2 != 0) goto L25
        L21:
            r2 = r48 & 6
            if (r2 != r14) goto L27
        L25:
            r2 = 1
            goto L28
        L27:
            r2 = r13
        L28:
            java.lang.Object r3 = r8.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            r5 = 0
            if (r2 != 0) goto L33
            if (r3 != r4) goto L3b
        L33:
            com.apple.android.music.icloud2.fragment.FamilyInviteFragment$b r3 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$b
            r3.<init>(r0, r5)
            r8.t(r3)
        L3b:
            oi.p r3 = (p308oi.p) r3
            r8.J()
            p506z0.V.g(r1, r3, r8)
            z0.C0 r1 = r0.f43371d
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.icloud2.fragment.FamilyInviteFragment$a r1 = (com.apple.android.music.icloud2.fragment.FamilyInviteFragment.a) r1
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.d(r2, r3)
            O0.e r7 = O0.c.a.f14339a
            m1.a0 r7 = S.C2076l.d(r7, r13)
            long r9 = r8.m()
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r8.q()
            O0.i r6 = O0.h.c(r6, r8)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            r16 = r12
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r17 = r8.k()
            if (r17 == 0) goto L30b
            r8.G()
            boolean r17 = r8.g()
            if (r17 == 0) goto L85
            r8.H(r12)
            goto L88
        L85:
            r8.r()
        L88:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r14, r8)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r7, r8)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r9)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r15, r8)
            mh.w r6 = Gj.f.m(r8)
            r5 = 317639372(0x12eecacc, float:1.5069905E-27)
            r8.P(r5)
            if (r1 == 0) goto L2d2
            O0.i r5 = S.C2062f1.d(r2, r3)
            r20 = r2
            r2 = 0
            O0.i r5 = Gj.f.k(r5, r6, r2, r11)
            Sb.v r21 = Sb.C2298v.f20504a
            r21.getClass()
            r3 = 390(0x186, float:5.47E-43)
            r11 = 2
            S.T0 r3 = Sb.C2298v.e(r13, r2, r8, r3, r11)
            O0.i r3 = S.O0.e(r5, r3)
            r5 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r5 = E1.M.f(r8, r5)
            O0.i r3 = S.O0.h(r3, r5, r2, r11)
            O0.e$a r5 = O0.c.a.f14351n
            S.e$c r11 = S.C2057e.f18735e
            r2 = 54
            S.z r2 = S.C2099x.a(r11, r5, r8, r2)
            long r24 = r8.m()
            int r5 = java.lang.Long.hashCode(r24)
            z0.J0 r11 = r8.q()
            O0.i r3 = O0.h.c(r3, r8)
            z0.c r24 = r8.k()
            if (r24 == 0) goto L2cd
            r8.G()
            boolean r24 = r8.g()
            if (r24 == 0) goto L104
            r8.H(r12)
            goto L107
        L104:
            r8.r()
        L107:
            p506z0.H1.c(r2, r14, r8)
            p506z0.H1.c(r11, r7, r8)
            F9.k.e(r5, r8, r10, r8, r9)
            p506z0.H1.c(r3, r15, r8)
            r2 = 2131231890(0x7f080492, float:1.8079874E38)
            r11 = 6
            Z0.c r2 = p411u1.c.a(r2, r8, r11)
            r3 = r6
            r6 = 0
            r5 = r7
            r7 = 0
            r22 = r1
            r1 = r2
            r2 = 0
            r24 = r3
            r3 = 0
            r25 = r4
            r4 = 0
            r26 = r5
            r5 = 0
            r27 = r9
            r9 = 56
            r28 = r10
            r10 = 124(0x7c, float:1.74E-43)
            r19 = r12
            r12 = r20
            r11 = r22
            r33 = r24
            r29 = r25
            r30 = r26
            r32 = r27
            r31 = r28
            r13 = 0
            r20 = r14
            r14 = 1065353216(0x3f800000, float:1.0)
            K.A0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            O0.i r1 = S.C2062f1.e(r12, r14)
            r2 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r2 = E1.M.f(r8, r2)
            r3 = 1
            O0.i r2 = S.O0.h(r1, r13, r2, r3)
            java.lang.String r1 = r11.f43375c
            if (r1 == 0) goto L177
            java.lang.String r4 = r11.f43376d
            if (r4 == 0) goto L177
            java.lang.String r5 = r11.f43374b
            if (r5 == 0) goto L177
            r6 = 2132019999(0x7f140b1f, float:1.9678349E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r4, r5}
            java.lang.String r1 = r0.getString(r6, r1)
            kotlin.jvm.internal.l.d(r1)
            goto L181
        L177:
            r1 = 2132020000(0x7f140b20, float:1.967835E38)
            java.lang.String r1 = r0.getString(r1)
            kotlin.jvm.internal.l.d(r1)
        L181:
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r8.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35705h
            z1.X r4 = r4.d(r8)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r8.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            K1.h r13 = new K1.h
            r7 = 3
            r13.<init>(r7)
            r7 = r20
            r20 = 0
            r23 = 0
            r18 = r3
            r21 = r4
            r3 = r5
            r9 = 0
            r5 = 0
            r10 = r7
            r7 = 0
            r8 = 0
            r24 = r9
            r9 = 0
            r26 = r10
            r25 = r11
            r10 = 0
            r27 = r12
            r12 = 0
            r28 = r14
            r34 = r15
            r14 = 0
            r35 = r16
            r16 = 0
            r36 = 4
            r17 = 0
            r37 = r18
            r18 = 0
            r38 = r19
            r19 = 0
            r39 = r24
            r24 = 0
            r40 = r25
            r25 = 130040(0x1fbf8, float:1.82225E-40)
            r22 = r47
            r44 = r26
            r0 = r27
            r45 = r34
            r41 = r35
            r43 = r38
            r42 = r40
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r8 = r22
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r14)
            S.e$h r1 = S.C2057e.f18737g
            O0.e$b r2 = O0.c.a.f14348j
            r11 = 6
            S.a1 r1 = S.Y0.a(r1, r2, r8, r11)
            long r2 = r8.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r8.q()
            O0.i r0 = O0.h.c(r0, r8)
            z0.c r4 = r8.k()
            if (r4 == 0) goto L2c8
            r8.G()
            boolean r4 = r8.g()
            if (r4 == 0) goto L224
            r4 = r43
            r8.H(r4)
        L221:
            r7 = r44
            goto L228
        L224:
            r8.r()
            goto L221
        L228:
            p506z0.H1.c(r1, r7, r8)
            r5 = r30
            p506z0.H1.c(r3, r5, r8)
            r1 = r31
            r3 = r32
            F9.k.e(r2, r8, r1, r8, r3)
            r1 = r45
            p506z0.H1.c(r0, r1, r8)
            r0 = 2132017786(0x7f14027a, float:1.967386E38)
            java.lang.String r0 = O1.q.s(r8, r0)
            r1 = -1466890624(0xffffffffa8910680, float:-1.6101053E-14)
            r8.P(r1)
            r1 = r41
            r2 = 4
            r3 = r46
            if (r1 <= r2) goto L256
            boolean r4 = r8.O(r3)
            if (r4 != 0) goto L25a
        L256:
            r4 = r48 & 6
            if (r4 != r2) goto L25e
        L25a:
            r13 = 1
        L25b:
            r11 = r42
            goto L260
        L25e:
            r13 = 0
            goto L25b
        L260:
            boolean r4 = r8.O(r11)
            r4 = r4 | r13
            java.lang.Object r5 = r8.A()
            if (r4 != 0) goto L270
            r4 = r29
            if (r5 != r4) goto L27b
            goto L272
        L270:
            r4 = r29
        L272:
            b9.M r5 = new b9.M
            r6 = 0
            r5.<init>(r3, r6, r11)
            r8.t(r5)
        L27b:
            oi.a r5 = (p308oi.a) r5
            r8.J()
            r9 = 0
            p033b9.P.a(r0, r5, r8, r9)
            r0 = 2132017785(0x7f140279, float:1.9673858E38)
            java.lang.String r0 = O1.q.s(r8, r0)
            r5 = -1466882977(0xffffffffa891245f, float:-1.6114007E-14)
            r8.P(r5)
            if (r1 <= r2) goto L299
            boolean r1 = r8.O(r3)
            if (r1 != 0) goto L29f
        L299:
            r22 = 6
            r1 = r48 & 6
            if (r1 != r2) goto L2a1
        L29f:
            r13 = 1
            goto L2a2
        L2a1:
            r13 = r9
        L2a2:
            boolean r1 = r8.O(r11)
            r1 = r1 | r13
            java.lang.Object r2 = r8.A()
            if (r1 != 0) goto L2af
            if (r2 != r4) goto L2b8
        L2af:
            b9.N r2 = new b9.N
            r1 = 0
            r2.<init>(r3, r1, r11)
            r8.t(r2)
        L2b8:
            oi.a r2 = (p308oi.a) r2
            r8.J()
            p033b9.P.a(r0, r2, r8, r9)
            r8.u()
            r8.u()
        L2c6:
            r0 = 0
            goto L2d7
        L2c8:
            Nj.K.g()
            r0 = 0
            throw r0
        L2cd:
            r0 = 0
            Nj.K.g()
            throw r0
        L2d2:
            r3 = r0
            r33 = r6
            r9 = r13
            goto L2c6
        L2d7:
            r8.J()
            r1 = 317698543(0x12efb1ef, float:1.5126885E-27)
            r8.P(r1)
            z0.C0 r1 = r3.f43372e
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L2f2
            r3 = 1
            Sb.E1.a(r0, r8, r9, r3)
        L2f2:
            r8.J()
            z0.E1 r0 = Rb.n.f17007b
            r3 = r33
            z0.P0 r0 = r0.b(r3)
            H0.h r1 = p033b9.E.f35408a
            r2 = 56
            p506z0.F.a(r0, r1, r8, r2)
            r8.u()
            r8.J()
            return
        L30b:
            r0 = r5
            Nj.K.g()
            throw r0
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.y1(r0)
            super.u1(r2)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.y1(r0)
            r2.toString()
            return
    }

    public final void x1(java.lang.String r4, boolean r5) {
            r3 = this;
            z0.C0 r0 = r3.f43372e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lf
            return
        Lf:
            r0 = 1
            r3.y1(r0)
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c r1 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c
            r2 = 0
            r1.<init>(r5, r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void y1(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f43372e
            r0.setValue(r1)
            return
    }
}
