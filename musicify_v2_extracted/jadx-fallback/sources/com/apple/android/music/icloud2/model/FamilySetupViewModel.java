package com.apple.android.music.icloud2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00128\u0006¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u0016\u0010$\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "", "checkEligibility", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "createFamily", "onRequestFailed", "()V", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LPj/h;", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;", "_createOutcome", "LPj/h;", "LQj/g;", "createOutcome", "LQj/g;", "getCreateOutcome", "()LQj/g;", "", "_navigateToFamilyInfo", "navigateToFamilyInfo", "getNavigateToFamilyInfo", "hasCheckedEligibility", "Z", "Companion", "c", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilySetupViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.icloud2.model.FamilySetupViewModel.a Companion = null;
    private static final java.lang.String TAG = "FamilySetupViewModel";
    private final Pj.h<com.apple.android.music.icloud2.model.FamilySetupViewModel.b> _createOutcome;
    private final Qj.j0<java.lang.Boolean> _navigateToFamilyInfo;
    private final Qj.j0<com.apple.android.music.icloud2.model.FamilySetupViewModel.c> _state;
    private final Qj.InterfaceC1832g<com.apple.android.music.icloud2.model.FamilySetupViewModel.b> createOutcome;
    private boolean hasCheckedEligibility;
    private final Qj.x0<java.lang.Boolean> navigateToFamilyInfo;
    private final Qj.x0<com.apple.android.music.icloud2.model.FamilySetupViewModel.c> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends com.apple.android.music.icloud2.model.FamilySetupViewModel.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.icloud2.model.FamilySetupViewModel.b.a f43556a = null;

            static {
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$b$a r0 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$b$a
                    r0.<init>()
                    com.apple.android.music.icloud2.model.FamilySetupViewModel.b.a.f43556a = r0
                    return
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.android.music.icloud2.model.FamilySetupViewModel.b.a
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = 409749248(0x186c4700, float:3.053813E-24)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Created"
                    return r0
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0524b extends com.apple.android.music.icloud2.model.FamilySetupViewModel.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.String f43557a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f43558b;

            public C0524b(java.lang.String r1, java.lang.String r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f43557a = r1
                    r0.f43558b = r2
                    return
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.android.music.icloud2.model.FamilySetupViewModel.b.C0524b
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$b$b r5 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.b.C0524b) r5
                    java.lang.String r1 = r5.f43557a
                    java.lang.String r3 = r4.f43557a
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    java.lang.String r4 = r4.f43558b
                    java.lang.String r5 = r5.f43558b
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L22
                    return r2
                L22:
                    return r0
            }

            public final int hashCode() {
                    r2 = this;
                    r0 = 0
                    java.lang.String r1 = r2.f43557a
                    if (r1 != 0) goto L7
                    r1 = r0
                    goto Lb
                L7:
                    int r1 = r1.hashCode()
                Lb:
                    int r1 = r1 * 31
                    java.lang.String r2 = r2.f43558b
                    if (r2 != 0) goto L12
                    goto L16
                L12:
                    int r0 = r2.hashCode()
                L16:
                    int r1 = r1 + r0
                    return r1
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "ShowMessage(title="
                    r0.<init>(r1)
                    java.lang.String r1 = r2.f43557a
                    r0.append(r1)
                    java.lang.String r1 = ", message="
                    r0.append(r1)
                    java.lang.String r2 = r2.f43558b
                    java.lang.String r1 = ")"
                    java.lang.String r2 = J3.B.a(r0, r2, r1)
                    return r2
            }
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Boolean f43559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f43560b;

        public c() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ c(int r2) {
                r1 = this;
                r2 = 0
                r0 = 0
                r1.<init>(r0, r2)
                return
        }

        public c(java.lang.Boolean r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f43559a = r1
                r0.f43560b = r2
                return
        }

        public static com.apple.android.music.icloud2.model.FamilySetupViewModel.c a(com.apple.android.music.icloud2.model.FamilySetupViewModel.c r1, boolean r2) {
                java.lang.Boolean r0 = r1.f43559a
                r1.getClass()
                com.apple.android.music.icloud2.model.FamilySetupViewModel$c r1 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$c
                r1.<init>(r0, r2)
                return r1
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L1d
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.icloud2.model.FamilySetupViewModel.c
                if (r0 != 0) goto L8
                goto L1b
            L8:
                com.apple.android.music.icloud2.model.FamilySetupViewModel$c r3 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r3
                java.lang.Boolean r0 = r3.f43559a
                java.lang.Boolean r1 = r2.f43559a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L15
                goto L1b
            L15:
                boolean r2 = r2.f43560b
                boolean r3 = r3.f43560b
                if (r2 == r3) goto L1d
            L1b:
                r2 = 0
                return r2
            L1d:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                java.lang.Boolean r0 = r1.f43559a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                int r0 = r0 * 31
                boolean r1 = r1.f43560b
                int r1 = java.lang.Boolean.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FamilySetupUiState(isEligible="
                r0.<init>(r1)
                java.lang.Boolean r1 = r2.f43559a
                r0.append(r1)
                java.lang.String r1 = ", isWorking="
                r0.append(r1)
                boolean r2 = r2.f43560b
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$checkEligibility$2", f = "FamilySetupViewModel.kt", l = {78}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f43562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.model.FamilySetupViewModel f43563c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$checkEligibility$2$1", f = "FamilySetupViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.model.FamilySetupViewModel f43564a;

            public a(com.apple.android.music.icloud2.model.FamilySetupViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilySetupViewModel.d.a> r2) {
                    r0 = this;
                    r0.f43564a = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                    r0 = this;
                    Qj.h r1 = (Qj.InterfaceC1833h) r1
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$d$a r1 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$d$a
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r0 = r0.f43564a
                    r1.<init>(r0, r3)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r1.invokeSuspend(r0)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r3)
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r2 = r2.f43564a
                    Qj.j0 r2 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$get_state$p(r2)
                Lb:
                    java.lang.Object r3 = r2.getValue()
                    r0 = r3
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r0
                    r1 = 0
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r0 = com.apple.android.music.icloud2.model.FamilySetupViewModel.c.a(r0, r1)
                    boolean r3 = r2.compareAndSet(r3, r0)
                    if (r3 == 0) goto Lb
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.model.FamilySetupViewModel f43565a;

            public b(com.apple.android.music.icloud2.model.FamilySetupViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43565a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    r5 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse r6 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse) r6
                    r7 = 0
                    if (r6 == 0) goto L10
                    java.lang.Boolean r6 = r6.isEligible()
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
                    goto L11
                L10:
                    r6 = r7
                L11:
                    r0 = r6 ^ 1
                    com.apple.android.music.icloud2.model.FamilySetupViewModel.access$getTAG$cp()
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r5 = r5.f43565a
                    Qj.j0 r1 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$get_state$p(r5)
                L1c:
                    java.lang.Object r2 = r1.getValue()
                    r3 = r2
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r3 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r3
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
                    r3.getClass()
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r3 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$c
                    r3.<init>(r4, r7)
                    boolean r2 = r1.compareAndSet(r2, r3)
                    if (r2 == 0) goto L1c
                    if (r6 == 0) goto L40
                    Qj.j0 r5 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$get_navigateToFamilyInfo$p(r5)
                    java.lang.Boolean r6 = java.lang.Boolean.TRUE
                    r5.setValue(r6)
                L40:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        public d(com.apple.android.music.common.viewmodel.FamilyViewModel r1, com.apple.android.music.icloud2.model.FamilySetupViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilySetupViewModel.d> r3) {
                r0 = this;
                r0.f43562b = r1
                r0.f43563c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.icloud2.model.FamilySetupViewModel$d r2 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$d
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r1.f43562b
                com.apple.android.music.icloud2.model.FamilySetupViewModel r1 = r1.f43563c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.model.FamilySetupViewModel$d r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43561a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L39
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.common.viewmodel.FamilyViewModel r6 = r5.f43562b
                Qj.g r6 = r6.checkEligibilityToOrganizeFamily()
                com.apple.android.music.icloud2.model.FamilySetupViewModel$d$a r1 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$d$a
                com.apple.android.music.icloud2.model.FamilySetupViewModel r3 = r5.f43563c
                r4 = 0
                r1.<init>(r3, r4)
                Qj.v r4 = new Qj.v
                r4.<init>(r6, r1)
                com.apple.android.music.icloud2.model.FamilySetupViewModel$d$b r6 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$d$b
                r6.<init>(r3)
                r5.f43561a = r2
                java.lang.Object r5 = r4.collect(r6, r5)
                if (r5 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2", f = "FamilySetupViewModel.kt", l = {111}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f43567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.model.FamilySetupViewModel f43568c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2$1", f = "FamilySetupViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.model.FamilySetupViewModel f43569a;

            public a(com.apple.android.music.icloud2.model.FamilySetupViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilySetupViewModel.e.a> r2) {
                    r0 = this;
                    r0.f43569a = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                    r0 = this;
                    Qj.h r1 = (Qj.InterfaceC1833h) r1
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$e$a r1 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$e$a
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r0 = r0.f43569a
                    r1.<init>(r0, r3)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r1.invokeSuspend(r0)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r3)
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r2 = r2.f43569a
                    Qj.j0 r2 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$get_state$p(r2)
                Lb:
                    java.lang.Object r3 = r2.getValue()
                    r0 = r3
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r0
                    r1 = 0
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r0 = com.apple.android.music.icloud2.model.FamilySetupViewModel.c.a(r0, r1)
                    boolean r3 = r2.compareAndSet(r3, r0)
                    if (r3 == 0) goto Lb
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.model.FamilySetupViewModel f43570a;

            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2$2", f = "FamilySetupViewModel.kt", l = {115, 123, 127}, m = "emit")
            public static final class a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public com.apple.android.music.icloud2.model.FamilySetupViewModel.e.b f43571a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse f43572b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f43573c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f43574d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.icloud2.model.FamilySetupViewModel.e.b<T> f43575e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public int f43576f;

                public a(com.apple.android.music.icloud2.model.FamilySetupViewModel.e.b<? super T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilySetupViewModel.e.b.a> r2) {
                        r0 = this;
                        r0.f43575e = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f43574d = r2
                        int r2 = r1.f43576f
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f43576f = r2
                        com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b<T> r2 = r1.f43575e
                        r0 = 0
                        java.lang.Object r1 = r2.c(r0, r1)
                        return r1
                }
            }

            public b(com.apple.android.music.icloud2.model.FamilySetupViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43570a = r1
                    return
            }

            public final java.lang.Object c(com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
                    r9 = this;
                    boolean r0 = r11 instanceof com.apple.android.music.icloud2.model.FamilySetupViewModel.e.b.a
                    if (r0 == 0) goto L13
                    r0 = r11
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b$a r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.e.b.a) r0
                    int r1 = r0.f43576f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f43576f = r1
                    goto L18
                L13:
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b$a r0 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b$a
                    r0.<init>(r9, r11)
                L18:
                    java.lang.Object r11 = r0.f43574d
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f43576f
                    r3 = 3
                    r4 = 2
                    r5 = 0
                    r6 = 1
                    if (r2 == 0) goto L4e
                    if (r2 == r6) goto L3c
                    if (r2 == r4) goto L37
                    if (r2 != r3) goto L2f
                    p020ai.r.b(r11)
                    goto Lfa
                L2f:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L37:
                    p020ai.r.b(r11)
                    goto Lb0
                L3c:
                    int r9 = r0.f43573c
                    com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse r10 = r0.f43572b
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b r2 = r0.f43571a
                    p020ai.r.b(r11)     // Catch: java.lang.Exception -> L48
                    r11 = r9
                    r9 = r2
                    goto L81
                L48:
                    r11 = move-exception
                    r8 = r11
                    r11 = r9
                    r9 = r2
                    r2 = r8
                    goto L74
                L4e:
                    p020ai.r.b(r11)
                    if (r10 == 0) goto L5b
                    int r11 = r10.getStatus()
                    if (r11 != 0) goto L5b
                    r11 = r6
                    goto L5c
                L5b:
                    r11 = r5
                L5c:
                    if (r11 == 0) goto L81
                    Qb.a r2 = Qb.a.f15781a     // Catch: java.lang.Exception -> L73
                    r0.f43571a = r9     // Catch: java.lang.Exception -> L73
                    r0.f43572b = r10     // Catch: java.lang.Exception -> L73
                    r0.f43573c = r11     // Catch: java.lang.Exception -> L73
                    r0.f43576f = r6     // Catch: java.lang.Exception -> L73
                    r2.getClass()     // Catch: java.lang.Exception -> L73
                    java.lang.Object r2 = Qb.a.c(r6, r6, r0)     // Catch: java.lang.Exception -> L73
                    if (r2 != r1) goto L81
                    goto Lf9
                L73:
                    r2 = move-exception
                L74:
                    java.lang.String r6 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$getTAG$cp()
                    java.lang.String r7 = "createFamily: subscription refresh failed, continuing"
                    int r2 = android.util.Log.d(r6, r7, r2)
                    Nj.K.c(r2)
                L81:
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r2 = r9.f43570a
                    Qj.j0 r2 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$get_state$p(r2)
                L87:
                    java.lang.Object r6 = r2.getValue()
                    r7 = r6
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r7 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r7
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$c r7 = com.apple.android.music.icloud2.model.FamilySetupViewModel.c.a(r7, r5)
                    boolean r6 = r2.compareAndSet(r6, r7)
                    if (r6 == 0) goto L87
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r9 = r9.f43570a
                    r2 = 0
                    if (r11 == 0) goto Lb3
                    Pj.h r9 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$get_createOutcome$p(r9)
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$b$a r10 = com.apple.android.music.icloud2.model.FamilySetupViewModel.b.a.f43556a
                    r0.f43571a = r2
                    r0.f43572b = r2
                    r0.f43576f = r4
                    java.lang.Object r9 = r9.I(r10, r0)
                    if (r9 != r1) goto Lb0
                    goto Lf9
                Lb0:
                    kotlin.Unit r9 = kotlin.Unit.f62964a
                    return r9
                Lb3:
                    if (r10 == 0) goto Lba
                    java.lang.String r11 = r10.getTitle()
                    goto Lbb
                Lba:
                    r11 = r2
                Lbb:
                    if (r11 == 0) goto Lc3
                    int r11 = r11.length()
                    if (r11 != 0) goto Ld4
                Lc3:
                    if (r10 == 0) goto Lca
                    java.lang.String r11 = r10.getStatusMessage()
                    goto Lcb
                Lca:
                    r11 = r2
                Lcb:
                    if (r11 == 0) goto Lfd
                    int r11 = r11.length()
                    if (r11 != 0) goto Ld4
                    goto Lfd
                Ld4:
                    Pj.h r9 = com.apple.android.music.icloud2.model.FamilySetupViewModel.access$get_createOutcome$p(r9)
                    com.apple.android.music.icloud2.model.FamilySetupViewModel$b$b r11 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$b$b
                    if (r10 == 0) goto Le1
                    java.lang.String r4 = r10.getTitle()
                    goto Le2
                Le1:
                    r4 = r2
                Le2:
                    if (r10 == 0) goto Le9
                    java.lang.String r10 = r10.getStatusMessage()
                    goto Lea
                Le9:
                    r10 = r2
                Lea:
                    r11.<init>(r4, r10)
                    r0.f43571a = r2
                    r0.f43572b = r2
                    r0.f43576f = r3
                    java.lang.Object r9 = r9.I(r11, r0)
                    if (r9 != r1) goto Lfa
                Lf9:
                    return r1
                Lfa:
                    kotlin.Unit r9 = kotlin.Unit.f62964a
                    return r9
                Lfd:
                    com.apple.android.music.icloud2.model.FamilySetupViewModel.access$getTAG$cp()
                    if (r10 == 0) goto L10b
                    int r9 = r10.getErrorNumber()
                    java.lang.Integer r11 = new java.lang.Integer
                    r11.<init>(r9)
                L10b:
                    if (r10 == 0) goto L110
                    r10.getTitle()
                L110:
                    if (r10 == 0) goto L115
                    r10.getStatusMessage()
                L115:
                    kotlin.Unit r9 = kotlin.Unit.f62964a
                    return r9
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse) r1
                    java.lang.Object r0 = r0.c(r1, r2)
                    return r0
            }
        }

        public e(com.apple.android.music.common.viewmodel.FamilyViewModel r1, com.apple.android.music.icloud2.model.FamilySetupViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilySetupViewModel.e> r3) {
                r0 = this;
                r0.f43567b = r1
                r0.f43568c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.icloud2.model.FamilySetupViewModel$e r2 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$e
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r1.f43567b
                com.apple.android.music.icloud2.model.FamilySetupViewModel r1 = r1.f43568c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.model.FamilySetupViewModel$e r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43566a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L39
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.common.viewmodel.FamilyViewModel r6 = r5.f43567b
                Qj.g r6 = r6.createFamilyIfEligible()
                com.apple.android.music.icloud2.model.FamilySetupViewModel$e$a r1 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$e$a
                com.apple.android.music.icloud2.model.FamilySetupViewModel r3 = r5.f43568c
                r4 = 0
                r1.<init>(r3, r4)
                Qj.v r4 = new Qj.v
                r4.<init>(r6, r1)
                com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b r6 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b
                r6.<init>(r3)
                r5.f43566a = r2
                java.lang.Object r5 = r4.collect(r6, r5)
                if (r5 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    static {
            com.apple.android.music.icloud2.model.FamilySetupViewModel$a r0 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$a
            r0.<init>()
            com.apple.android.music.icloud2.model.FamilySetupViewModel.Companion = r0
            return
    }

    public FamilySetupViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r3 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$c
            r0 = 0
            r3.<init>(r0)
            Qj.y0 r3 = Qj.z0.a(r3)
            r2._state = r3
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r3)
            r2.state = r3
            r3 = -2
            r0 = 6
            r1 = 0
            Pj.c r3 = Pj.k.a(r3, r0, r1)
            r2._createOutcome = r3
            Qj.c r3 = com.apple.android.music.library3.Q0.D(r3)
            r2.createOutcome = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            Qj.y0 r3 = Qj.z0.a(r3)
            r2._navigateToFamilyInfo = r3
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r3)
            r2.navigateToFamilyInfo = r3
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.icloud2.model.FamilySetupViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Pj.h access$get_createOutcome$p(com.apple.android.music.icloud2.model.FamilySetupViewModel r0) {
            Pj.h<com.apple.android.music.icloud2.model.FamilySetupViewModel$b> r0 = r0._createOutcome
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_navigateToFamilyInfo$p(com.apple.android.music.icloud2.model.FamilySetupViewModel r0) {
            Qj.j0<java.lang.Boolean> r0 = r0._navigateToFamilyInfo
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.icloud2.model.FamilySetupViewModel r0) {
            Qj.j0<com.apple.android.music.icloud2.model.FamilySetupViewModel$c> r0 = r0._state
            return r0
    }

    public final void checkEligibility(com.apple.android.music.common.viewmodel.FamilyViewModel r5) {
            r4 = this;
            java.lang.String r0 = "familyViewModel"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r4.hasCheckedEligibility
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            r4.hasCheckedEligibility = r0
            Qj.j0<com.apple.android.music.icloud2.model.FamilySetupViewModel$c> r1 = r4._state
        Lf:
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r3 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r3
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r3 = com.apple.android.music.icloud2.model.FamilySetupViewModel.c.a(r3, r0)
            boolean r2 = r1.compareAndSet(r2, r3)
            if (r2 == 0) goto Lf
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.icloud2.model.FamilySetupViewModel$d r1 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$d
            r2 = 0
            r1.<init>(r5, r4, r2)
            r4 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r4)
            return
    }

    public final void createFamily(com.apple.android.music.common.viewmodel.FamilyViewModel r5) {
            r4 = this;
            java.lang.String r0 = "familyViewModel"
            kotlin.jvm.internal.l.g(r5, r0)
            Qj.j0<com.apple.android.music.icloud2.model.FamilySetupViewModel$c> r0 = r4._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r0
            boolean r0 = r0.f43560b
            if (r0 == 0) goto L12
            return
        L12:
            Qj.j0<com.apple.android.music.icloud2.model.FamilySetupViewModel$c> r0 = r4._state
        L14:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r2 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r2
            r3 = 1
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r2 = com.apple.android.music.icloud2.model.FamilySetupViewModel.c.a(r2, r3)
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L14
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.icloud2.model.FamilySetupViewModel$e r1 = new com.apple.android.music.icloud2.model.FamilySetupViewModel$e
            r2 = 0
            r1.<init>(r5, r4, r2)
            r4 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r4)
            return
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.icloud2.model.FamilySetupViewModel.b> getCreateOutcome() {
            r0 = this;
            Qj.g<com.apple.android.music.icloud2.model.FamilySetupViewModel$b> r0 = r0.createOutcome
            return r0
    }

    public final Qj.x0<java.lang.Boolean> getNavigateToFamilyInfo() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.navigateToFamilyInfo
            return r0
    }

    public final Qj.x0<com.apple.android.music.icloud2.model.FamilySetupViewModel.c> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.icloud2.model.FamilySetupViewModel$c> r0 = r0.state
            return r0
    }

    public final void onRequestFailed() {
            r3 = this;
            Qj.j0<com.apple.android.music.icloud2.model.FamilySetupViewModel$c> r3 = r3._state
        L2:
            java.lang.Object r0 = r3.getValue()
            r1 = r0
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r1 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r1
            r2 = 0
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r1 = com.apple.android.music.icloud2.model.FamilySetupViewModel.c.a(r1, r2)
            boolean r0 = r3.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }
}
