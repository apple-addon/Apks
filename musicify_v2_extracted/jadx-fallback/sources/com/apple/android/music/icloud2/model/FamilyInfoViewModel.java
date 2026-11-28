package com.apple.android.music.icloud2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0007\b\u0007\u0018\u0000 C2\u00020\u0001:\u0003DEFB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJW\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060!2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&¢\u0006\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006G"}, d2 = {"Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "rebuildItems", "()V", "", "isOrganizer", "resolveCanAddMember", "(Z)Z", "requestMissingProfileImages", "", "dsid", "", "loadProfileImage", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "response", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;", "onFamilyMemberDetails", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "payment", "onSharedPaymentDetails", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V", "", "Lcom/apple/android/music/icloud2/model/a;", "items", "Lkotlin/Function1;", "Lcom/apple/android/music/icloud2/model/a$b;", "onMemberClick", "Lcom/apple/android/music/icloud2/model/a$c;", "onPendingInviteClick", "Lkotlin/Function0;", "onAddMemberClick", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;Loi/l;Loi/l;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "latestResponse", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "serverAllowsAddMember", "Z", "", "profileImages", "Ljava/util/Map;", "", "requestedProfileImages", "Ljava/util/Set;", "Companion", "c", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyInfoViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.icloud2.model.FamilyInfoViewModel.a Companion = null;
    private static final java.lang.String TAG = "FamilyInfoViewModel";
    private final Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel.c> _state;
    private com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse latestResponse;
    private final java.util.Map<java.lang.Long, java.lang.String> profileImages;
    private final java.util.Set<java.lang.Long> requestedProfileImages;
    private boolean serverAllowsAddMember;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.icloud2.model.FamilyInfoViewModel.c> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends com.apple.android.music.icloud2.model.FamilyInfoViewModel.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.a f43495a = null;

            static {
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$a r0 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$a
                    r0.<init>()
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.a.f43495a = r0
                    return
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.a
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = -782978532(0xffffffffd154b21c, float:-5.7095078E10)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "NotInFamily"
                    return r0
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0522b extends com.apple.android.music.icloud2.model.FamilyInfoViewModel.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.String f43496a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f43497b;

            public C0522b(java.lang.String r1, java.lang.String r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f43496a = r1
                    r0.f43497b = r2
                    return
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.C0522b
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$b r5 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.C0522b) r5
                    java.lang.String r1 = r5.f43496a
                    java.lang.String r3 = r4.f43496a
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    java.lang.String r4 = r4.f43497b
                    java.lang.String r5 = r5.f43497b
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L22
                    return r2
                L22:
                    return r0
            }

            public final int hashCode() {
                    r2 = this;
                    r0 = 0
                    java.lang.String r1 = r2.f43496a
                    if (r1 != 0) goto L7
                    r1 = r0
                    goto Lb
                L7:
                    int r1 = r1.hashCode()
                Lb:
                    int r1 = r1 * 31
                    java.lang.String r2 = r2.f43497b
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
                    java.lang.String r1 = r2.f43496a
                    r0.append(r1)
                    java.lang.String r1 = ", message="
                    r0.append(r1)
                    java.lang.String r2 = r2.f43497b
                    java.lang.String r1 = ")"
                    java.lang.String r2 = J3.B.a(r0, r2, r1)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends com.apple.android.music.icloud2.model.FamilyInfoViewModel.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.c f43498a = null;

            static {
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$c r0 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$c
                    r0.<init>()
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.c.f43498a = r0
                    return
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.c
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = -608965351(0xffffffffdbb3ed19, float:-1.01289425E17)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Stay"
                    return r0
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
        public final java.util.List<com.apple.android.music.icloud2.model.a> f43499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p055c9.e f43500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f43501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f43502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.Boolean f43503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f43504f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f43505g;

        public c() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ c(int r9) {
                r8 = this;
                bi.x r1 = p042bi.x.f36258a
                r7 = 0
                r2 = 0
                r3 = 1
                r4 = 1
                r5 = 0
                r6 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
        }

        public c(java.util.List<? extends com.apple.android.music.icloud2.model.a> r1, p055c9.e r2, boolean r3, boolean r4, java.lang.Boolean r5, boolean r6, boolean r7) {
                r0 = this;
                r0.<init>()
                r0.f43499a = r1
                r0.f43500b = r2
                r0.f43501c = r3
                r0.f43502d = r4
                r0.f43503e = r5
                r0.f43504f = r6
                r0.f43505g = r7
                return
        }

        public static com.apple.android.music.icloud2.model.FamilyInfoViewModel.c a(com.apple.android.music.icloud2.model.FamilyInfoViewModel.c r8, p064ci.b r9, p055c9.e r10, boolean r11, java.lang.Boolean r12, boolean r13, boolean r14, int r15) {
                r0 = r15 & 1
                if (r0 == 0) goto L6
                java.util.List<com.apple.android.music.icloud2.model.a> r9 = r8.f43499a
            L6:
                r1 = r9
                r9 = r15 & 2
                if (r9 == 0) goto Ld
                c9.e r10 = r8.f43500b
            Ld:
                r2 = r10
                r9 = r15 & 4
                if (r9 == 0) goto L16
                boolean r9 = r8.f43501c
            L14:
                r3 = r9
                goto L18
            L16:
                r9 = 0
                goto L14
            L18:
                r9 = r15 & 8
                if (r9 == 0) goto L1e
                boolean r11 = r8.f43502d
            L1e:
                r4 = r11
                r9 = r15 & 16
                if (r9 == 0) goto L25
                java.lang.Boolean r12 = r8.f43503e
            L25:
                r5 = r12
                r9 = r15 & 32
                if (r9 == 0) goto L2c
                boolean r13 = r8.f43504f
            L2c:
                r6 = r13
                r9 = r15 & 64
                if (r9 == 0) goto L33
                boolean r14 = r8.f43505g
            L33:
                r7 = r14
                r8.getClass()
                java.lang.String r8 = "items"
                kotlin.jvm.internal.l.g(r1, r8)
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r0 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$c
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.icloud2.model.FamilyInfoViewModel.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r5 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r5
                java.util.List<com.apple.android.music.icloud2.model.a> r1 = r5.f43499a
                java.util.List<com.apple.android.music.icloud2.model.a> r3 = r4.f43499a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                c9.e r1 = r4.f43500b
                c9.e r3 = r5.f43500b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                boolean r1 = r4.f43501c
                boolean r3 = r5.f43501c
                if (r1 == r3) goto L29
                return r2
            L29:
                boolean r1 = r4.f43502d
                boolean r3 = r5.f43502d
                if (r1 == r3) goto L30
                return r2
            L30:
                java.lang.Boolean r1 = r4.f43503e
                java.lang.Boolean r3 = r5.f43503e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L3b
                return r2
            L3b:
                boolean r1 = r4.f43504f
                boolean r3 = r5.f43504f
                if (r1 == r3) goto L42
                return r2
            L42:
                boolean r4 = r4.f43505g
                boolean r5 = r5.f43505g
                if (r4 == r5) goto L49
                return r2
            L49:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                java.util.List<com.apple.android.music.icloud2.model.a> r0 = r4.f43499a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                r2 = 0
                c9.e r3 = r4.f43500b
                if (r3 != 0) goto L10
                r3 = r2
                goto L14
            L10:
                int r3 = r3.hashCode()
            L14:
                int r0 = r0 + r3
                int r0 = r0 * r1
                boolean r3 = r4.f43501c
                int r0 = F9.j.b(r0, r1, r3)
                boolean r3 = r4.f43502d
                int r0 = F9.j.b(r0, r1, r3)
                java.lang.Boolean r3 = r4.f43503e
                if (r3 != 0) goto L27
                goto L2b
            L27:
                int r2 = r3.hashCode()
            L2b:
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r2 = r4.f43504f
                int r0 = F9.j.b(r0, r1, r2)
                boolean r4 = r4.f43505g
                int r4 = java.lang.Boolean.hashCode(r4)
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FamilyInfoUiState(items="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.icloud2.model.a> r1 = r2.f43499a
                r0.append(r1)
                java.lang.String r1 = ", payment="
                r0.append(r1)
                c9.e r1 = r2.f43500b
                r0.append(r1)
                java.lang.String r1 = ", isLoading="
                r0.append(r1)
                boolean r1 = r2.f43501c
                r0.append(r1)
                java.lang.String r1 = ", isRestrictedAccount="
                r0.append(r1)
                boolean r1 = r2.f43502d
                r0.append(r1)
                java.lang.String r1 = ", skipCvvCheck="
                r0.append(r1)
                java.lang.Boolean r1 = r2.f43503e
                r0.append(r1)
                java.lang.String r1 = ", canAddMember="
                r0.append(r1)
                boolean r1 = r2.f43504f
                r0.append(r1)
                java.lang.String r1 = ", isOrganizer="
                r0.append(r1)
                boolean r2 = r2.f43505g
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel$loadProfileImage$2", f = "FamilyInfoViewModel.kt", l = {262}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f43507b;

        public d(long r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilyInfoViewModel.d> r3) {
                r0 = this;
                r0.f43507b = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$d r3 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$d
                long r0 = r2.f43507b
                r3.<init>(r0, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$d r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43506a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                goto L26
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                D1.v.e()     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                long r3 = r5.f43507b     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                r5.f43506a = r2     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                java.lang.Object r6 = p516zb.q.a(r3, r5)     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                if (r6 != r0) goto L26
                return r0
            L26:
                com.apple.android.music.storeapi.model.UserProfile r6 = (com.apple.android.music.storeapi.model.UserProfile) r6     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                if (r6 == 0) goto L40
                com.apple.android.music.storeapi.model.UserProfileImage r5 = r6.getProfileImage()     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                if (r5 == 0) goto L40
                java.lang.String r5 = r5.getUrl()     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                if (r5 == 0) goto L40
                int r6 = r5.length()     // Catch: java.lang.Exception -> L3d java.util.concurrent.CancellationException -> L42
                if (r6 <= 0) goto L40
                return r5
            L3d:
                com.apple.android.music.icloud2.model.FamilyInfoViewModel.access$getTAG$cp()
            L40:
                r5 = 0
                return r5
            L42:
                r5 = move-exception
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel", f = "FamilyInfoViewModel.kt", l = {130}, m = "onFamilyMemberDetails")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.icloud2.model.FamilyInfoViewModel f43508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f43509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.model.FamilyInfoViewModel f43510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f43511d;

        public e(com.apple.android.music.icloud2.model.FamilyInfoViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilyInfoViewModel.e> r2) {
                r0 = this;
                r0.f43510c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f43509b = r2
                int r2 = r1.f43511d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f43511d = r2
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r2 = r1.f43510c
                r0 = 0
                java.lang.Object r1 = r2.onFamilyMemberDetails(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel$requestMissingProfileImages$1", f = "FamilyInfoViewModel.kt", l = {247}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.icloud2.model.FamilyInfoViewModel f43512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Iterator f43513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f43514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f43515d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f43516e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.model.FamilyInfoViewModel f43517f;

        public f(java.util.ArrayList r1, com.apple.android.music.icloud2.model.FamilyInfoViewModel r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f43516e = r1
                r0.f43517f = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$f r2 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$f
                java.util.ArrayList r0 = r1.f43516e
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r1 = r1.f43517f
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$f r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f43515d
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                long r3 = r7.f43514c
                java.util.Iterator r1 = r7.f43513b
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r5 = r7.f43512a
                p020ai.r.b(r8)
                goto L47
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                p020ai.r.b(r8)
                java.util.ArrayList r8 = r7.f43516e
                java.util.Iterator r8 = r8.iterator()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r1 = r7.f43517f
                r5 = r1
                r1 = r8
            L28:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L5b
                java.lang.Object r8 = r1.next()
                java.lang.Number r8 = (java.lang.Number) r8
                long r3 = r8.longValue()
                r7.f43512a = r5
                r7.f43513b = r1
                r7.f43514c = r3
                r7.f43515d = r2
                java.lang.Object r8 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.access$loadProfileImage(r5, r3, r7)
                if (r8 != r0) goto L47
                return r0
            L47:
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L28
                java.lang.Long r6 = new java.lang.Long
                r6.<init>(r3)
                java.util.Map r3 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.access$getProfileImages$p(r5)
                r3.put(r6, r8)
                com.apple.android.music.icloud2.model.FamilyInfoViewModel.access$rebuildItems(r5)
                goto L28
            L5b:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$a r0 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$a
            r0.<init>()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel.Companion = r0
            return
    }

    public FamilyInfoViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            com.apple.android.music.AppleMusicApplication r2 = (com.apple.android.music.AppleMusicApplication) r2
            ja.E0 r2 = r2.e()
            r1.settingsManager = r2
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r2 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$c
            r0 = 0
            r2.<init>(r0)
            Qj.y0 r2 = Qj.z0.a(r2)
            r1._state = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r1.state = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.profileImages = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.requestedProfileImages = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(p308oi.l r0, com.apple.android.music.icloud2.model.a.b r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$16$lambda$14(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getProfileImages$p(com.apple.android.music.icloud2.model.FamilyInfoViewModel r0) {
            java.util.Map<java.lang.Long, java.lang.String> r0 = r0.profileImages
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.TAG
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$loadProfileImage(com.apple.android.music.icloud2.model.FamilyInfoViewModel r0, long r1, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.loadProfileImage(r1, r3)
            return r0
    }

    public static final /* synthetic */ void access$rebuildItems(com.apple.android.music.icloud2.model.FamilyInfoViewModel r0) {
            r0.rebuildItems()
            return
    }

    public static /* synthetic */ kotlin.Unit b(p308oi.l r0, com.apple.android.music.icloud2.model.a.c r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$16$lambda$15(r0, r1)
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$16$lambda$14(p308oi.l r0, com.apple.android.music.icloud2.model.a r1) {
            r0.invoke(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$16$lambda$15(p308oi.l r0, com.apple.android.music.icloud2.model.a r1) {
            r0.invoke(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final java.lang.Object loadProfileImage(long r3, kotlin.coroutines.Continuation<? super java.lang.String> r5) {
            r2 = this;
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$d r0 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$d
            r1 = 0
            r0.<init>(r3, r1)
            java.lang.Object r2 = Nj.C1699g.f(r2, r0, r5)
            return r2
    }

    private final void rebuildItems() {
            r26 = this;
            r0 = r26
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r1 = r0.latestResponse
            if (r1 != 0) goto L8
            goto L1b1
        L8:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily r2 = r1.getFamily()
            if (r2 == 0) goto L13
            long r2 = r2.getOrganizer()
            goto L15
        L13:
            r2 = 0
        L15:
            long r4 = J3.F.b()
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()
            boolean r6 = r6.shouldSwapNameOrder()
            android.app.Application r7 = r0.getApplication()
            android.content.Context r7 = r7.getApplicationContext()
            java.util.List r8 = r1.getFamilyMembers()
            bi.x r9 = p042bi.x.f36258a
            if (r8 != 0) goto L36
            r8 = r9
        L36:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r10 = new java.util.ArrayList
            r11 = 10
            int r11 = p042bi.p.A(r8, r11)
            r10.<init>(r11)
            java.util.Iterator r8 = r8.iterator()
        L47:
            boolean r11 = r8.hasNext()
            java.lang.String r14 = "getString(...)"
            if (r11 == 0) goto L103
            java.lang.Object r11 = r8.next()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r11 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember) r11
            java.lang.String r15 = p055c9.c.a(r11, r6)
            long r16 = r11.getDsid()
            long r18 = r11.getDsid()
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            java.lang.String r13 = " "
            if (r18 != 0) goto L73
            r12 = 2132018519(0x7f140557, float:1.9675347E38)
            java.lang.String r12 = r7.getString(r12)
            java.lang.String r12 = J3.C1334e.a(r15, r13, r12)
            goto L74
        L73:
            r12 = r15
        L74:
            com.apple.android.music.AppleMusicApplication r20 = com.apple.android.music.AppleMusicApplication.f37873Q
            r23 = r1
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            long r20 = r11.getDsid()
            int r20 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r20 != 0) goto L93
            r13 = 2132019579(0x7f14097b, float:1.9677497E38)
            java.lang.String r1 = r1.getString(r13)
            kotlin.jvm.internal.l.f(r1, r14)
            r19 = r1
            r24 = r2
            goto Ldb
        L93:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r20 = r11.getAgeClassification()
            if (r20 != 0) goto L9e
            r24 = r2
            r2 = -1
        L9c:
            r3 = 1
            goto Lab
        L9e:
            int[] r19 = c9.c.a.f36634a
            int r20 = r20.ordinal()
            r19 = r19[r20]
            r24 = r2
            r2 = r19
            goto L9c
        Lab:
            if (r2 == r3) goto Lbd
            r3 = 2
            if (r2 == r3) goto Lbd
            r2 = 2132019564(0x7f14096c, float:1.9677466E38)
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.l.f(r1, r14)
        Lba:
            r19 = r1
            goto Ldb
        Lbd:
            r2 = 2132017905(0x7f1402f1, float:1.9674102E38)
            java.lang.String r1 = r1.getString(r2)
            int r2 = r11.getAge()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r13)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            goto Lba
        Ldb:
            java.lang.String r20 = p055c9.c.b(r15)
            java.util.Map<java.lang.Long, java.lang.String> r1 = r0.profileImages
            long r2 = r11.getDsid()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            r21 = r1
            java.lang.String r21 = (java.lang.String) r21
            com.apple.android.music.icloud2.model.a$b r15 = new com.apple.android.music.icloud2.model.a$b
            r22 = r11
            r18 = r12
            r15.<init>(r16, r18, r19, r20, r21, r22)
            r10.add(r15)
            r1 = r23
            r2 = r24
            goto L47
        L103:
            r23 = r1
            r24 = r2
            r3 = 1
            java.util.List r1 = r23.getFamilyInvitations()
            if (r1 != 0) goto L10f
            goto L110
        L10f:
            r9 = r1
        L110:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r9.iterator()
        L11b:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L178
            java.lang.Object r6 = r2.next()
            com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily r6 = (com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily) r6
            java.lang.String r8 = r6.getEmail()
            r9 = 0
            if (r8 != 0) goto L12f
            goto L172
        L12f:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r11 = r6.getMembershipStatus()
            if (r11 != 0) goto L137
            r11 = -1
            goto L13f
        L137:
            int[] r12 = p055c9.d.f36635a
            int r11 = r11.ordinal()
            r11 = r12[r11]
        L13f:
            switch(r11) {
                case 1: goto L154;
                case 2: goto L154;
                case 3: goto L14c;
                case 4: goto L14c;
                case 5: goto L144;
                case 6: goto L144;
                default: goto L142;
            }
        L142:
            r11 = r9
            goto L15b
        L144:
            r11 = 2132018616(0x7f1405b8, float:1.9675544E38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L15b
        L14c:
            r11 = 2132018615(0x7f1405b7, float:1.9675542E38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L15b
        L154:
            r11 = 2132018617(0x7f1405b9, float:1.9675546E38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
        L15b:
            if (r11 == 0) goto L172
            int r9 = r11.intValue()
            com.apple.android.music.icloud2.model.a$c r11 = new com.apple.android.music.icloud2.model.a$c
            java.lang.String r9 = r7.getString(r9)
            kotlin.jvm.internal.l.f(r9, r14)
            java.lang.String r12 = p055c9.c.b(r8)
            r11.<init>(r8, r9, r12, r6)
            r9 = r11
        L172:
            if (r9 == 0) goto L11b
            r1.add(r9)
            goto L11b
        L178:
            int r2 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r2 != 0) goto L17e
            r8 = r3
            goto L180
        L17e:
            r12 = 0
            r8 = r12
        L180:
            boolean r7 = r0.resolveCanAddMember(r8)
            ci.b r2 = Bd.c.i()
            r2.addAll(r10)
            r2.addAll(r1)
            if (r7 == 0) goto L195
            com.apple.android.music.icloud2.model.a$a r1 = com.apple.android.music.icloud2.model.a.C0525a.f43577a
            r2.add(r1)
        L195:
            ci.b r3 = Bd.c.d(r2)
            Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r0 = r0._state
        L19b:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r2 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r2
            r5 = 0
            r6 = 0
            r4 = 0
            r9 = 30
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r2 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.c.a(r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L19b
        L1b1:
            return
    }

    private final void requestMissingProfileImages() {
            r8 = this;
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r0 = r8.latestResponse
            r1 = 0
            if (r0 == 0) goto La
            java.util.List r0 = r0.getFamilyMembers()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto Lf
            bi.x r0 = p042bi.x.f36258a
        Lf:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L38
            java.lang.Object r3 = r0.next()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r3 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember) r3
            long r3 = r3.getDsid()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.add(r3)
            goto L20
        L38:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L41:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L68
            java.lang.Object r3 = r2.next()
            r4 = r3
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 == 0) goto L41
            java.util.Set<java.lang.Long> r6 = r8.requestedProfileImages
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            boolean r4 = r6.contains(r4)
            if (r4 != 0) goto L41
            r0.add(r3)
            goto L41
        L68:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L6f
            return
        L6f:
            java.util.Set<java.lang.Long> r2 = r8.requestedProfileImages
            r2.addAll(r0)
            u3.a r2 = androidx.lifecycle.c0.a(r8)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$f r3 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$f
            r3.<init>(r0, r8, r1)
            r8 = 3
            Nj.C1699g.c(r2, r1, r1, r3, r8)
            return
    }

    private final boolean resolveCanAddMember(boolean r2) {
            r1 = this;
            Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r0 = r1._state
            java.lang.Object r0 = r0.getValue()
            java.util.Objects.toString(r0)
            if (r2 != 0) goto Lc
            goto L2e
        Lc:
            boolean r2 = r1.serverAllowsAddMember
            if (r2 != 0) goto L11
            goto L2e
        L11:
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.j()
            if (r2 != 0) goto L1d
            goto L2e
        L1d:
            Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r1 = r1._state
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r1 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r1
            boolean r2 = r1.f43502d
            if (r2 != 0) goto L30
            java.lang.Boolean r1 = r1.f43503e
            if (r1 == 0) goto L2e
            goto L30
        L2e:
            r1 = 0
            return r1
        L30:
            r1 = 1
            return r1
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(java.util.List<? extends com.apple.android.music.icloud2.model.a> r22, p308oi.l<? super com.apple.android.music.icloud2.model.a.b, kotlin.Unit> r23, p308oi.l<? super com.apple.android.music.icloud2.model.a.c, kotlin.Unit> r24, p308oi.a<kotlin.Unit> r25) {
            r21 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            java.lang.String r3 = "items"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "onMemberClick"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "onPendingInviteClick"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "onAddMemberClick"
            r10 = r25
            kotlin.jvm.internal.l.g(r10, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r12 = 0
            r4 = r12
        L29:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto Lb8
            java.lang.Object r5 = r0.next()
            com.apple.android.music.icloud2.model.a r5 = (com.apple.android.music.icloud2.model.a) r5
            boolean r6 = r5 instanceof com.apple.android.music.icloud2.model.a.b
            if (r6 == 0) goto L5f
            com.apple.android.music.settings2.model.b$b$a r13 = new com.apple.android.music.settings2.model.b$b$a
            r6 = r5
            com.apple.android.music.icloud2.model.a$b r6 = (com.apple.android.music.icloud2.model.a.b) r6
            java.lang.String r14 = r6.f43579b
            c9.b r7 = new c9.b
            com.apple.android.music.icloud2.model.a$b r5 = (com.apple.android.music.icloud2.model.a.b) r5
            r8 = 0
            r7.<init>(r1, r8, r5)
            r20 = 714(0x2ca, float:1.0E-42)
            r18 = 0
            java.lang.String r15 = r6.f43580c
            java.lang.String r5 = r6.f43581d
            java.lang.String r6 = r6.f43582e
            r16 = r5
            r17 = r6
            r19 = r7
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            r3.add(r13)
            goto Lae
        L5f:
            boolean r6 = r5 instanceof com.apple.android.music.icloud2.model.a.c
            if (r6 == 0) goto L87
            com.apple.android.music.settings2.model.b$b$a r13 = new com.apple.android.music.settings2.model.b$b$a
            r6 = r5
            com.apple.android.music.icloud2.model.a$c r6 = (com.apple.android.music.icloud2.model.a.c) r6
            java.lang.String r14 = r6.f43584a
            Ba.F r7 = new Ba.F
            com.apple.android.music.icloud2.model.a$c r5 = (com.apple.android.music.icloud2.model.a.c) r5
            r8 = 3
            r7.<init>(r2, r8, r5)
            r17 = 0
            r18 = 0
            java.lang.String r15 = r6.f43585b
            java.lang.String r5 = r6.f43586c
            r20 = 714(0x2ca, float:1.0E-42)
            r16 = r5
            r19 = r7
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            r3.add(r13)
            goto Lae
        L87:
            com.apple.android.music.icloud2.model.a$a r4 = com.apple.android.music.icloud2.model.a.C0525a.f43577a
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 == 0) goto Lb2
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            android.app.Application r5 = r21.getApplication()
            android.content.Context r5 = r5.getApplicationContext()
            r6 = 2132017527(0x7f140177, float:1.9673335E38)
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r11 = 446(0x1be, float:6.25E-43)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
        Lae:
            r10 = r25
            goto L29
        Lb2:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lb8:
            ci.b r0 = Bd.c.i()
            boolean r1 = r3.isEmpty()
            r2 = 59
            if (r1 != 0) goto Lcc
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            r1.<init>(r12, r3, r12, r2)
            r0.add(r1)
        Lcc:
            if (r4 == 0) goto Lda
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            java.util.List r3 = Bd.c.l(r4)
            r1.<init>(r12, r3, r12, r2)
            r0.add(r1)
        Lda:
            ci.b r0 = Bd.c.d(r0)
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.icloud2.model.FamilyInfoViewModel.c> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r0 = r0.state
            return r0
    }

    public final java.lang.Object onFamilyMemberDetails(com.apple.android.music.common.viewmodel.FamilyViewModel r17, com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r18, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.FamilyInfoViewModel.b> r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            boolean r3 = r2 instanceof com.apple.android.music.icloud2.model.FamilyInfoViewModel.e
            if (r3 == 0) goto L19
            r3 = r2
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$e r3 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.e) r3
            int r4 = r3.f43511d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f43511d = r4
            goto L1e
        L19:
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$e r3 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$e
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.f43509b
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f43511d
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L39
            if (r5 != r7) goto L31
            com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = r3.f43508a
            p020ai.r.b(r2)
            goto Ld3
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            p020ai.r.b(r2)
            boolean r2 = r18.isSuccess()
            if (r2 != 0) goto L63
            r18.getStatus()
            Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r2 = r0._state
        L47:
            java.lang.Object r0 = r2.getValue()
            r3 = r0
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r3 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r3
            r8 = 0
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 123(0x7b, float:1.72E-43)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r1 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.c.a(r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L47
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$c r0 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.c.f43498a
            return r0
        L63:
            boolean r2 = r18.isMemberOfFamily()
            if (r2 != 0) goto L9b
            Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r2 = r0._state
        L6b:
            java.lang.Object r0 = r2.getValue()
            r3 = r0
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r3 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r3
            r8 = 0
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 123(0x7b, float:1.72E-43)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r1 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.c.a(r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L6b
            java.lang.String r0 = r18.getStatusMessage()
            if (r0 != 0) goto L8d
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$a r0 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.a.f43495a
            return r0
        L8d:
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$b r0 = new com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$b
            java.lang.String r1 = r18.getTitle()
            java.lang.String r2 = r18.getStatusMessage()
            r0.<init>(r1, r2)
            return r0
        L9b:
            r5 = r18
            r0.latestResponse = r5
            boolean r2 = r5.isShowAddMemberButton()
            r0.serverAllowsAddMember = r2
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily r2 = r5.getFamily()
            if (r2 == 0) goto Lb5
            long r8 = r2.getOrganizer()
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r8)
            goto Lb6
        Lb5:
            r2 = r6
        Lb6:
            r1.setOrganizerDsid(r2)
            int r2 = r5.getMaximumChildAccountAge()
            r1.setMaximumChildAge(r2)
            ja.L0 r1 = p202ja.L0.f60507a
            r3.f43508a = r0
            r3.f43511d = r7
            ja.E0 r1 = p202ja.L0.a()
            O2.e$a<java.lang.String> r2 = p202ja.L0.f60516j
            java.lang.Object r2 = r1.f(r2, r3)
            if (r2 != r4) goto Ld3
            return r4
        Ld3:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lf2
            java.lang.String r1 = "true"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto Le2
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto Lec
        Le2:
            java.lang.String r1 = "false"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto Lec
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
        Lec:
            if (r6 == 0) goto Lf2
            boolean r7 = r6.booleanValue()
        Lf2:
            r11 = r7
            Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r1 = r0._state
        Lf5:
            java.lang.Object r2 = r1.getValue()
            r8 = r2
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r8 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r8
            r13 = 0
            r14 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r15 = 115(0x73, float:1.61E-43)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r3 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.c.a(r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r2 = r1.compareAndSet(r2, r3)
            if (r2 == 0) goto Lf5
            r0.rebuildItems()
            r0.requestMissingProfileImages()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$c r0 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.c.f43498a
            return r0
    }

    public final void onSharedPaymentDetails(com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r12) {
            r11 = this;
            java.lang.String r0 = "payment"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = r12.getVerificationType()
            java.lang.String r1 = "SKIP"
            boolean r0 = r1.equalsIgnoreCase(r0)
            Qj.j0<com.apple.android.music.icloud2.model.FamilyInfoViewModel$c> r1 = r11._state
        L11:
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r3 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r3
            java.lang.String r4 = r12.getCreditCardImageUrl()
            r5 = 0
            if (r4 == 0) goto L26
            boolean r6 = Gj.A.Q(r4)
            if (r6 != 0) goto L26
            goto L27
        L26:
            r4 = r5
        L27:
            java.lang.String r6 = r12.getCardDetails()
            if (r6 == 0) goto L34
            boolean r7 = Gj.A.Q(r6)
            if (r7 != 0) goto L34
            goto L35
        L34:
            r6 = r5
        L35:
            java.lang.String r7 = r12.getCardFooter()
            if (r7 == 0) goto L42
            boolean r8 = Gj.A.Q(r7)
            if (r8 != 0) goto L42
            r5 = r7
        L42:
            c9.e r7 = new c9.e
            r7.<init>(r4, r6, r5)
            r5 = r7
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            r8 = 0
            r9 = 0
            r4 = 0
            r6 = 0
            r10 = 109(0x6d, float:1.53E-43)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r3 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.c.a(r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r2 = r1.compareAndSet(r2, r3)
            if (r2 == 0) goto L11
            r11.rebuildItems()
            return
    }
}
