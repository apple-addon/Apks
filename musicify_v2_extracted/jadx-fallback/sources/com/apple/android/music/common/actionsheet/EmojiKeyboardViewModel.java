package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010\u001bR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u00078\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020#0\u00078\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006¢\u0006\f\n\u0004\b9\u0010-\u001a\u0004\b:\u0010/¨\u0006="}, d2 = {"Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "T", "Landroidx/lifecycle/H;", "value", "", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "getEmojiCategories", "()V", "", "groupId", "getEmojisByGroupId", "(I)V", "", "term", "getEmojisByText", "(Ljava/lang/String;)V", "codePoint", "saveEmojiAsRecentlyUsed", "Lcom/apple/android/music/common/views/Y;", "emojiVariationUIDetails", "updateSelectedEmojiKeyVariation", "(Lcom/apple/android/music/common/views/Y;)V", "emojiInUnicode", "updateEmojiKeySelected", "emojiVariations", "onLongPressed", "Lcom/apple/android/music/data/emoji/EmojiProvider;", "emojiProvider", "Lcom/apple/android/music/data/emoji/EmojiProvider;", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroups", "Ljava/util/List;", "getEmojiGroups", "()Ljava/util/List;", "setEmojiGroups", "(Ljava/util/List;)V", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "emojiKeysLiveData", "Landroidx/lifecycle/H;", "getEmojiKeysLiveData", "()Landroidx/lifecycle/H;", "emojiMainCategoriesLiveData", "getEmojiMainCategoriesLiveData", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "onEmojiKeySearchLiveData", "getOnEmojiKeySearchLiveData", "onEmojiKeyVariationSelectedLiveData", "getOnEmojiKeyVariationSelectedLiveData", "onEmojiKeySelectedLiveData", "getOnEmojiKeySelectedLiveData", "onEmojiLongPressedLiveData", "getOnEmojiLongPressedLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiKeyboardViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.a Companion = null;
    private static final java.lang.String TAG = "EmojiKeyboardViewModel";
    private java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> emojiGroups;
    private final androidx.lifecycle.H<com.apple.android.music.data.emoji.providermodel.EmojiResult> emojiKeysLiveData;
    private final androidx.lifecycle.H<java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup>> emojiMainCategoriesLiveData;
    private final com.apple.android.music.data.emoji.EmojiProvider emojiProvider;
    private final androidx.lifecycle.H<java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> onEmojiKeySearchLiveData;
    private final androidx.lifecycle.H<java.lang.String> onEmojiKeySelectedLiveData;
    private final androidx.lifecycle.H<com.apple.android.music.common.views.Y> onEmojiKeyVariationSelectedLiveData;
    private final androidx.lifecycle.H<com.apple.android.music.common.views.Y> onEmojiLongPressedLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojiCategories$1", f = "EmojiKeyboardViewModel.kt", l = {44}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40776b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40777a;

            public a(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f40777a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                    java.util.List r2 = r1.getEmojiGroups()
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.f40777a
                    r0.setEmojiGroups(r2)
                    androidx.lifecycle.H r2 = r0.getEmojiMainCategoriesLiveData()
                    java.util.List r1 = r1.getEmojiGroups()
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$post(r0, r2, r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public c(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.c> r2) {
                r0 = this;
                r0.f40776b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c r1 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.f40776b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c r0 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f40775a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r12)
                goto L38
            Ld:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L15:
                p020ai.r.b(r12)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r12 = r11.f40776b
                com.apple.android.music.data.emoji.EmojiProvider r3 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getEmojiProvider$p(r12)
                r7 = 0
                r8 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r9 = 31
                r10 = 0
                Qj.g r1 = com.apple.android.music.data.emoji.EmojiProvider.getGroups$default(r3, r4, r5, r6, r7, r8, r9, r10)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c$a r3 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c$a
                r3.<init>(r12)
                r11.f40775a = r2
                java.lang.Object r11 = r1.collect(r3, r11)
                if (r11 != r0) goto L38
                return r0
            L38:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByGroupId$1", f = "EmojiKeyboardViewModel.kt", l = {63, 67}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f40779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40780c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByGroupId$1$1", f = "EmojiKeyboardViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40781a;

            public a(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.e.a> r2) {
                    r0 = this;
                    r0.f40781a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$a r1 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$a
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.f40781a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Qj.h r1 = (Qj.InterfaceC1833h) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$a r0 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.e.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    r6 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r7)
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getTAG$cp()
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r6 = r6.f40781a
                    androidx.lifecycle.H r7 = r6.getEmojiKeysLiveData()
                    com.apple.android.music.data.emoji.providermodel.EmojiResult r0 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                    r4 = 7
                    r5 = 0
                    r1 = 0
                    r2 = 0
                    r3 = 0
                    r0.<init>(r1, r2, r3, r4, r5)
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$post(r6, r7, r0)
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40782a;

            public b(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f40782a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.f40782a
                    androidx.lifecycle.H r2 = r0.getEmojiKeysLiveData()
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$post(r0, r2, r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40783a;

            public c(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f40783a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.f40783a
                    androidx.lifecycle.H r2 = r0.getEmojiKeysLiveData()
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$post(r0, r2, r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public e(int r1, com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.e> r3) {
                r0 = this;
                r0.f40779b = r1
                r0.f40780c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e r2 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e
                int r0 = r1.f40779b
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1 = r1.f40780c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e r0 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f40778a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L15:
                p020ai.r.b(r12)
                goto L69
            L19:
                p020ai.r.b(r12)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r12 = r11.f40780c
                int r1 = r11.f40779b
                if (r1 != 0) goto L43
                com.apple.android.music.data.emoji.EmojiProvider r1 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getEmojiProvider$p(r12)
                Qj.g r1 = r1.getRecentlyUsed()
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$a r2 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$a
                r4 = 0
                r2.<init>(r12, r4)
                Qj.w r4 = new Qj.w
                r4.<init>(r1, r2)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$b r1 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$b
                r1.<init>(r12)
                r11.f40778a = r3
                java.lang.Object r11 = r4.collect(r1, r11)
                if (r11 != r0) goto L69
                goto L68
            L43:
                com.apple.android.music.data.emoji.EmojiProvider r3 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getEmojiProvider$p(r12)
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r1)
                java.lang.Integer[] r5 = new java.lang.Integer[]{r4}
                r7 = 1
                r8 = 0
                r4 = 0
                r6 = 0
                r9 = 21
                r10 = 0
                Qj.g r1 = com.apple.android.music.data.emoji.EmojiProvider.getGroups$default(r3, r4, r5, r6, r7, r8, r9, r10)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$c r3 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$c
                r3.<init>(r12)
                r11.f40778a = r2
                java.lang.Object r11 = r1.collect(r3, r11)
                if (r11 != r0) goto L69
            L68:
                return r0
            L69:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByText$1", f = "EmojiKeyboardViewModel.kt", l = {80}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f40786c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f40787a;

            public a(java.lang.String r1, com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f40787a = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getTAG$cp()
                    java.util.List r2 = r1.getEmojiGroups()
                    r2.size()
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.f40787a
                    androidx.lifecycle.H r2 = r0.getOnEmojiKeySearchLiveData()
                    java.util.List r1 = r1.getEmojiItems()
                    com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$post(r0, r2, r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public g(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.g> r3) {
                r0 = this;
                r0.f40785b = r1
                r0.f40786c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g r2 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r1.f40785b
                java.lang.String r1 = r1.f40786c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g r0 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f40784a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r11)
                goto L3c
            Ld:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L15:
                p020ai.r.b(r11)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r11 = r10.f40785b
                com.apple.android.music.data.emoji.EmojiProvider r3 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.access$getEmojiProvider$p(r11)
                java.lang.String r1 = r10.f40786c
                java.lang.String[] r4 = new java.lang.String[]{r1}
                r6 = 0
                r7 = 0
                r5 = 0
                r8 = 14
                r9 = 0
                Qj.g r3 = com.apple.android.music.data.emoji.EmojiProvider.getEmojis$default(r3, r4, r5, r6, r7, r8, r9)
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g$a r4 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g$a
                r4.<init>(r1, r11)
                r10.f40784a = r2
                java.lang.Object r10 = r3.collect(r4, r10)
                if (r10 != r0) goto L3c
                return r0
            L3c:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    static {
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$a r0 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.Companion = r0
            return
    }

    public EmojiKeyboardViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.data.emoji.EmojiProvider r0 = new com.apple.android.music.data.emoji.EmojiProvider
            android.content.Context r3 = r3.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            r0.<init>(r3)
            r2.emojiProvider = r0
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.emojiKeysLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.emojiMainCategoriesLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.onEmojiKeySearchLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.onEmojiKeyVariationSelectedLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.onEmojiKeySelectedLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.onEmojiLongPressedLiveData = r3
            return
    }

    public static final /* synthetic */ com.apple.android.music.data.emoji.EmojiProvider access$getEmojiProvider$p(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0) {
            com.apple.android.music.data.emoji.EmojiProvider r0 = r0.emojiProvider
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$post(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0, androidx.lifecycle.H r1, java.lang.Object r2) {
            r0.post(r1, r2)
            return
    }

    public static /* synthetic */ void getEmojisByGroupId$default(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.getEmojisByGroupId(r1)
            return
    }

    private final <T> void post(androidx.lifecycle.H<T> r1, T r2) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.lifecycle.MutableLiveData
            if (r0 == 0) goto La
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            r1.postValue(r2)
            return
        La:
            java.util.Objects.toString(r2)
            return
    }

    public final void getEmojiCategories() {
            r4 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$b r1 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$b
            r1.<init>(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r1 = r2.plus(r1)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c r2 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> getEmojiGroups() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r0 = r0.emojiGroups
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojiKeysLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.data.emoji.providermodel.EmojiResult> r0 = r0.emojiKeysLiveData
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup>> getEmojiMainCategoriesLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup>> r0 = r0.emojiMainCategoriesLiveData
            return r0
    }

    public final void getEmojisByGroupId(int r5) {
            r4 = this;
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$d r0 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$d
            Nj.D$a r1 = Nj.D.a.f13561a
            r0.<init>(r1)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e r2 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e
            r3 = 0
            r2.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public final void getEmojisByText(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "term"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$f r0 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$f
            Nj.D$a r1 = Nj.D.a.f13561a
            r0.<init>(r1)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g r2 = new com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> getOnEmojiKeySearchLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r0 = r0.onEmojiKeySearchLiveData
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String> getOnEmojiKeySelectedLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.String> r0 = r0.onEmojiKeySelectedLiveData
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.views.Y> getOnEmojiKeyVariationSelectedLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.common.views.Y> r0 = r0.onEmojiKeyVariationSelectedLiveData
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.views.Y> getOnEmojiLongPressedLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.common.views.Y> r0 = r0.onEmojiLongPressedLiveData
            return r0
    }

    public final void onLongPressed(com.apple.android.music.common.views.Y r2) {
            r1 = this;
            java.lang.String r0 = "emojiVariations"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.H<com.apple.android.music.common.views.Y> r0 = r1.onEmojiLongPressedLiveData
            r1.post(r0, r2)
            return
    }

    public final void saveEmojiAsRecentlyUsed(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "codePoint"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.data.emoji.EmojiProvider r1 = r1.emojiProvider
            r1.saveEmojiAsRecentlyUsed(r2)
            return
    }

    public final void setEmojiGroups(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r1) {
            r0 = this;
            r0.emojiGroups = r1
            return
    }

    public final void updateEmojiKeySelected(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "emojiInUnicode"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.H<java.lang.String> r0 = r1.onEmojiKeySelectedLiveData
            r1.post(r0, r2)
            return
    }

    public final void updateSelectedEmojiKeyVariation(com.apple.android.music.common.views.Y r2) {
            r1 = this;
            java.lang.String r0 = "emojiVariationUIDetails"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.H<com.apple.android.music.common.views.Y> r0 = r1.onEmojiKeyVariationSelectedLiveData
            r1.post(r0, r2)
            return
    }
}
