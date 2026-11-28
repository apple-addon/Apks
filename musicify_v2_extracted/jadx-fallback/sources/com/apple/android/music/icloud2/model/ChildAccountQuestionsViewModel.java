package com.apple.android.music.icloud2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "", "loadQuestions", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "onLoadFailed", "()V", "", "slot", "questionId", "selectQuestion", "(II)V", "", "answer", "setAnswer", "(ILjava/lang/String;)V", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;", "validate", "()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;", "applyTo", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "", "hasLoaded", "Z", "Companion", "b", "c", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountQuestionsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.a Companion = null;
    private static final int MIN_ANSWER_LENGTH = 3;
    public static final int QUESTION_COUNT = 3;
    private static final java.lang.String TAG = "ChildAccountQuestionsViewModel";
    private final Qj.j0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b> _state;
    private boolean hasLoaded;
    private final Qj.x0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> f43487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<java.lang.Integer> f43488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.List<java.lang.String> f43489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f43490d;

        public b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ b(int r6) {
                r5 = this;
                bi.x r6 = p042bi.x.f36258a
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 3
                r0.<init>(r1)
                r2 = 0
                r3 = r2
            La:
                if (r3 >= r1) goto L13
                r4 = 0
                r0.add(r4)
                int r3 = r3 + 1
                goto La
            L13:
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>(r1)
            L18:
                if (r2 >= r1) goto L22
                java.lang.String r4 = ""
                r3.add(r4)
                int r2 = r2 + 1
                goto L18
            L22:
                r1 = 1
                r5.<init>(r6, r0, r3, r1)
                return
        }

        public b(java.util.List<? extends java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> r1, java.util.List<java.lang.Integer> r2, java.util.List<java.lang.String> r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f43487a = r1
                r0.f43488b = r2
                r0.f43489c = r3
                r0.f43490d = r4
                return
        }

        public static com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b a(com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b r1, java.util.ArrayList r2, java.util.ArrayList r3, java.util.ArrayList r4, int r5) {
                r0 = r5 & 1
                if (r0 == 0) goto L6
                java.util.List<java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> r2 = r1.f43487a
            L6:
                r0 = r5 & 2
                if (r0 == 0) goto Lc
                java.util.List<java.lang.Integer> r3 = r1.f43488b
            Lc:
                r0 = r5 & 4
                if (r0 == 0) goto L12
                java.util.List<java.lang.String> r4 = r1.f43489c
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L19
                boolean r5 = r1.f43490d
                goto L1a
            L19:
                r5 = 0
            L1a:
                r1.getClass()
                java.lang.String r1 = "questionChoices"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "selectedQuestionIds"
                kotlin.jvm.internal.l.g(r3, r1)
                java.lang.String r1 = "answers"
                kotlin.jvm.internal.l.g(r4, r1)
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b
                r1.<init>(r2, r3, r4, r5)
                return r1
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r5 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r5
                java.util.List<java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> r1 = r5.f43487a
                java.util.List<java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> r3 = r4.f43487a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.List<java.lang.Integer> r1 = r4.f43488b
                java.util.List<java.lang.Integer> r3 = r5.f43488b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.util.List<java.lang.String> r1 = r4.f43489c
                java.util.List<java.lang.String> r3 = r5.f43489c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                boolean r4 = r4.f43490d
                boolean r5 = r5.f43490d
                if (r4 == r5) goto L34
                return r2
            L34:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.util.List<java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> r0 = r3.f43487a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.util.List<java.lang.Integer> r2 = r3.f43488b
                int r0 = F9.i.d(r0, r1, r2)
                java.util.List<java.lang.String> r2 = r3.f43489c
                int r0 = F9.i.d(r0, r1, r2)
                boolean r3 = r3.f43490d
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "QuestionsUiState(questionChoices="
                r0.<init>(r1)
                java.util.List<java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> r1 = r2.f43487a
                r0.append(r1)
                java.lang.String r1 = ", selectedQuestionIds="
                r0.append(r1)
                java.util.List<java.lang.Integer> r1 = r2.f43488b
                r0.append(r1)
                java.lang.String r1 = ", answers="
                r0.append(r1)
                java.util.List<java.lang.String> r1 = r2.f43489c
                r0.append(r1)
                java.lang.String r1 = ", isLoading="
                r0.append(r1)
                boolean r2 = r2.f43490d
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c[] $VALUES = null;
        public static final com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c ANSWER_TOO_SHORT = null;
        public static final com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c DUPLICATE_ANSWERS = null;
        public static final com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c QUESTION_NOT_CHOSEN = null;

        static {
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r0 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c
                java.lang.String r1 = "QUESTION_NOT_CHOSEN"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.QUESTION_NOT_CHOSEN = r0
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r1 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c
                java.lang.String r2 = "ANSWER_TOO_SHORT"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.ANSWER_TOO_SHORT = r1
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r2 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c
                java.lang.String r3 = "DUPLICATE_ANSWERS"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.DUPLICATE_ANSWERS = r2
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c[] r0 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c[]{r0, r1, r2}
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c> r0 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r1 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c) r1
                return r1
        }

        public static com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c[] values() {
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c[] r0 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c[] r0 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$loadQuestions$1", f = "ChildAccountQuestionsViewModel.kt", l = {54}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f43492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel f43493c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel f43494a;

            public a(com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43494a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                    r9 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse r10 = (com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse) r10
                    r11 = 0
                    if (r10 == 0) goto La
                    java.util.List r10 = r10.getQuestions()
                    goto Lb
                La:
                    r10 = r11
                Lb:
                    bi.x r0 = p042bi.x.f36258a
                    if (r10 != 0) goto L10
                    r10 = r0
                L10:
                    java.lang.Iterable r10 = (java.lang.Iterable) r10
                    java.util.ArrayList r10 = p042bi.v.Z(r10)
                    com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.access$getTAG$cp()
                    r10.size()
                    com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r9 = r9.f43494a
                    Qj.j0 r9 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.access$get_state$p(r9)
                L22:
                    java.lang.Object r1 = r9.getValue()
                    r2 = r1
                    com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r2 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r2
                    boolean r3 = r10.isEmpty()
                    r4 = 0
                    r5 = 3
                    if (r3 == 0) goto L3e
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>(r5)
                L36:
                    if (r4 >= r5) goto L70
                    r3.add(r0)
                    int r4 = r4 + 1
                    goto L36
                L3e:
                    int r3 = r10.size()
                    int r3 = r3 / r5
                    if (r3 != 0) goto L52
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>(r5)
                L4a:
                    if (r4 >= r5) goto L70
                    r3.add(r10)
                    int r4 = r4 + 1
                    goto L4a
                L52:
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r6.<init>(r5)
                L57:
                    if (r4 >= r5) goto L6f
                    int r7 = r4 * r3
                    r8 = 2
                    if (r4 != r8) goto L63
                    int r8 = r10.size()
                    goto L65
                L63:
                    int r8 = r7 + r3
                L65:
                    java.util.List r7 = r10.subList(r7, r8)
                    r6.add(r7)
                    int r4 = r4 + 1
                    goto L57
                L6f:
                    r3 = r6
                L70:
                    r4 = 6
                    com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r2 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b.a(r2, r3, r11, r11, r4)
                    boolean r1 = r9.compareAndSet(r1, r2)
                    if (r1 == 0) goto L22
                    kotlin.Unit r9 = kotlin.Unit.f62964a
                    return r9
            }
        }

        public d(com.apple.android.music.common.viewmodel.FamilyViewModel r1, com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.d> r3) {
                r0 = this;
                r0.f43492b = r1
                r0.f43493c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d r2 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r1.f43492b
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r1 = r1.f43493c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d r0 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f43491a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2e
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.common.viewmodel.FamilyViewModel r5 = r4.f43492b
                Qj.g r5 = r5.getChildSecurityQuestions()
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d$a r1 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d$a
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r3 = r4.f43493c
                r1.<init>(r3)
                r4.f43491a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L2e
                return r0
            L2e:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$a r0 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$a
            r0.<init>()
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.Companion = r0
            return
    }

    public ChildAccountQuestionsViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r2 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b
            r0 = 0
            r2.<init>(r0)
            Qj.y0 r2 = Qj.z0.a(r2)
            r1._state = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r1.state = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r0) {
            Qj.j0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b> r0 = r0._state
            return r0
    }

    public final void applyTo(com.apple.android.music.common.viewmodel.FamilyViewModel r6) {
            r5 = this;
            java.lang.String r0 = "familyViewModel"
            kotlin.jvm.internal.l.g(r6, r0)
            Qj.j0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b> r5 = r5._state
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r5 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r5
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r6 = r6.getChildAccountToCreate()
            if (r6 == 0) goto L63
            java.util.List<java.lang.Integer> r0 = r5.f43488b
            r1 = 0
            java.lang.Object r0 = p042bi.v.e0(r1, r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r2 = 0
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.toString()
            goto L25
        L24:
            r0 = r2
        L25:
            r6.securityQuestionSelector1 = r0
            java.util.List<java.lang.Integer> r0 = r5.f43488b
            r3 = 1
            java.lang.Object r4 = p042bi.v.e0(r3, r0)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L37
            java.lang.String r4 = r4.toString()
            goto L38
        L37:
            r4 = r2
        L38:
            r6.securityQuestionSelector2 = r4
            r4 = 2
            java.lang.Object r0 = p042bi.v.e0(r4, r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L47
            java.lang.String r2 = r0.toString()
        L47:
            r6.securityQuestionSelector3 = r2
            java.util.List<java.lang.String> r5 = r5.f43489c
            java.lang.Object r0 = p042bi.v.e0(r1, r5)
            java.lang.String r0 = (java.lang.String) r0
            r6.securityAnswerField1 = r0
            java.lang.Object r0 = p042bi.v.e0(r3, r5)
            java.lang.String r0 = (java.lang.String) r0
            r6.securityAnswerField2 = r0
            java.lang.Object r5 = p042bi.v.e0(r4, r5)
            java.lang.String r5 = (java.lang.String) r5
            r6.securityAnswerField3 = r5
        L63:
            return
    }

    public final Qj.x0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b> r0 = r0.state
            return r0
    }

    public final void loadQuestions(com.apple.android.music.common.viewmodel.FamilyViewModel r4) {
            r3 = this;
            java.lang.String r0 = "familyViewModel"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r3.hasLoaded
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            r3.hasLoaded = r0
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d r1 = new com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void onLoadFailed() {
            r4 = this;
            Qj.j0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b> r4 = r4._state
        L2:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r1
            r2 = 7
            r3 = 0
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b.a(r1, r3, r3, r3, r2)
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public final void selectQuestion(int r6, int r7) {
            r5 = this;
            Qj.j0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b> r5 = r5._state
        L2:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r1
            java.util.List<java.lang.Integer> r2 = r1.f43488b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.util.ArrayList r2 = com.apple.android.music.library3.X0.b(r2, r6, r3)
            r3 = 13
            r4 = 0
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b.a(r1, r4, r2, r4, r3)
            boolean r0 = r5.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public final void setAnswer(int r6, java.lang.String r7) {
            r5 = this;
            java.lang.String r0 = "answer"
            kotlin.jvm.internal.l.g(r7, r0)
            Qj.j0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b> r5 = r5._state
        L7:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r1
            java.util.List<java.lang.String> r2 = r1.f43489c
            java.util.ArrayList r2 = com.apple.android.music.library3.X0.b(r2, r6, r7)
            r3 = 11
            r4 = 0
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b.a(r1, r4, r4, r2, r3)
            boolean r0 = r5.compareAndSet(r0, r1)
            if (r0 == 0) goto L7
            return
    }

    public final com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c validate() {
            r3 = this;
            Qj.j0<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b> r3 = r3._state
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r3 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r3
            java.util.List<java.lang.Integer> r0 = r3.f43488b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L1a
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L1a
            goto L2f
        L1a:
            java.util.Iterator r0 = r0.iterator()
        L1e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L1e
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r3 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.QUESTION_NOT_CHOSEN
            return r3
        L2f:
            java.util.List<java.lang.String> r3 = r3.f43489c
            r0 = r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L42
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L42
            goto L5c
        L42:
            java.util.Iterator r0 = r0.iterator()
        L46:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            r2 = 3
            if (r1 >= r2) goto L46
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r3 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.ANSWER_TOO_SHORT
            return r3
        L5c:
            r0 = r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.U(r0)
            int r0 = r0.size()
            int r3 = r3.size()
            if (r0 == r3) goto L70
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r3 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.DUPLICATE_ANSWERS
            return r3
        L70:
            r3 = 0
            return r3
    }
}
