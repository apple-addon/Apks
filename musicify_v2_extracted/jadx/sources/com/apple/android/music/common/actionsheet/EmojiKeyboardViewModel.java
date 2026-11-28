package com.apple.android.music.common.actionsheet;

import Nj.C1699g;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.data.emoji.EmojiProvider;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010\u001bR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u00078\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020#0\u00078\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006¢\u0006\f\n\u0004\b9\u0010-\u001a\u0004\b:\u0010/¨\u0006="}, d2 = {"Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "T", "Landroidx/lifecycle/H;", "value", "", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "getEmojiCategories", "()V", "", "groupId", "getEmojisByGroupId", "(I)V", "", "term", "getEmojisByText", "(Ljava/lang/String;)V", "codePoint", "saveEmojiAsRecentlyUsed", "Lcom/apple/android/music/common/views/Y;", "emojiVariationUIDetails", "updateSelectedEmojiKeyVariation", "(Lcom/apple/android/music/common/views/Y;)V", "emojiInUnicode", "updateEmojiKeySelected", "emojiVariations", "onLongPressed", "Lcom/apple/android/music/data/emoji/EmojiProvider;", "emojiProvider", "Lcom/apple/android/music/data/emoji/EmojiProvider;", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroups", "Ljava/util/List;", "getEmojiGroups", "()Ljava/util/List;", "setEmojiGroups", "(Ljava/util/List;)V", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "emojiKeysLiveData", "Landroidx/lifecycle/H;", "getEmojiKeysLiveData", "()Landroidx/lifecycle/H;", "emojiMainCategoriesLiveData", "getEmojiMainCategoriesLiveData", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "onEmojiKeySearchLiveData", "getOnEmojiKeySearchLiveData", "onEmojiKeyVariationSelectedLiveData", "getOnEmojiKeyVariationSelectedLiveData", "onEmojiKeySelectedLiveData", "getOnEmojiKeySelectedLiveData", "onEmojiLongPressedLiveData", "getOnEmojiLongPressedLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiKeyboardViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "EmojiKeyboardViewModel";
    private List<EmojiGroup> emojiGroups;
    private final androidx.lifecycle.H<EmojiResult> emojiKeysLiveData;
    private final androidx.lifecycle.H<List<EmojiGroup>> emojiMainCategoriesLiveData;
    private final EmojiProvider emojiProvider;
    private final androidx.lifecycle.H<List<Emoji>> onEmojiKeySearchLiveData;
    private final androidx.lifecycle.H<String> onEmojiKeySelectedLiveData;
    private final androidx.lifecycle.H<com.apple.android.music.common.views.Y> onEmojiKeyVariationSelectedLiveData;
    private final androidx.lifecycle.H<com.apple.android.music.common.views.Y> onEmojiLongPressedLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = EmojiKeyboardViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojiCategories$1", f = "EmojiKeyboardViewModel.kt", l = {44}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40775a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ EmojiKeyboardViewModel f40777a;

            public a(EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f40777a = emojiKeyboardViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiResult emojiResult = (EmojiResult) obj;
                List<EmojiGroup> emojiGroups = emojiResult.getEmojiGroups();
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f40777a;
                emojiKeyboardViewModel.setEmojiGroups(emojiGroups);
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiMainCategoriesLiveData(), emojiResult.getEmojiGroups());
                return Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmojiKeyboardViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40775a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                EmojiKeyboardViewModel emojiKeyboardViewModel = EmojiKeyboardViewModel.this;
                InterfaceC1832g groups$default = EmojiProvider.getGroups$default(emojiKeyboardViewModel.emojiProvider, null, null, false, false, null, 31, null);
                a aVar2 = new a(emojiKeyboardViewModel);
                this.f40775a = 1;
                if (groups$default.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = EmojiKeyboardViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByGroupId$1", f = "EmojiKeyboardViewModel.kt", l = {63, 67}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f40779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EmojiKeyboardViewModel f40780c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByGroupId$1$1", f = "EmojiKeyboardViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ EmojiKeyboardViewModel f40781a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EmojiKeyboardViewModel emojiKeyboardViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40781a = emojiKeyboardViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40781a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                String unused = EmojiKeyboardViewModel.TAG;
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f40781a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiKeysLiveData(), new EmojiResult(null, null, null, 7, null));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ EmojiKeyboardViewModel f40782a;

            public b(EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f40782a = emojiKeyboardViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f40782a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiKeysLiveData(), (EmojiResult) obj);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ EmojiKeyboardViewModel f40783a;

            public c(EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f40783a = emojiKeyboardViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f40783a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiKeysLiveData(), (EmojiResult) obj);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10, EmojiKeyboardViewModel emojiKeyboardViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f40779b = i10;
            this.f40780c = emojiKeyboardViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f40779b, this.f40780c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        
            if (r4.collect(r1, r11) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
        
            if (r1.collect(r3, r11) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
        
            return r0;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = EmojiKeyboardViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByText$1", f = "EmojiKeyboardViewModel.kt", l = {80}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40784a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f40786c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ EmojiKeyboardViewModel f40787a;

            public a(String str, EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f40787a = emojiKeyboardViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiResult emojiResult = (EmojiResult) obj;
                String unused = EmojiKeyboardViewModel.TAG;
                emojiResult.getEmojiGroups().size();
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f40787a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getOnEmojiKeySearchLiveData(), emojiResult.getEmojiItems());
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f40786c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmojiKeyboardViewModel.this.new g(this.f40786c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40784a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                EmojiKeyboardViewModel emojiKeyboardViewModel = EmojiKeyboardViewModel.this;
                EmojiProvider emojiProvider = emojiKeyboardViewModel.emojiProvider;
                String str = this.f40786c;
                InterfaceC1832g emojis$default = EmojiProvider.getEmojis$default(emojiProvider, new String[]{str}, null, null, null, 14, null);
                a aVar2 = new a(str, emojiKeyboardViewModel);
                this.f40784a = 1;
                if (emojis$default.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiKeyboardViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        Context applicationContext = application.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        this.emojiProvider = new EmojiProvider(applicationContext);
        this.emojiKeysLiveData = new MutableLiveData();
        this.emojiMainCategoriesLiveData = new MutableLiveData();
        this.onEmojiKeySearchLiveData = new MutableLiveData();
        this.onEmojiKeyVariationSelectedLiveData = new SingleLiveEventObservable();
        this.onEmojiKeySelectedLiveData = new SingleLiveEventObservable();
        this.onEmojiLongPressedLiveData = new SingleLiveEventObservable();
    }

    public static /* synthetic */ void getEmojisByGroupId$default(EmojiKeyboardViewModel emojiKeyboardViewModel, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        emojiKeyboardViewModel.getEmojisByGroupId(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void post(androidx.lifecycle.H<T> h3, T t9) {
        if (h3 instanceof MutableLiveData) {
            ((MutableLiveData) h3).postValue(t9);
        } else {
            Objects.toString(t9);
        }
    }

    public final void getEmojiCategories() {
        b bVar = new b(Nj.D.a.f13561a);
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(bVar), null, new c(null), 2);
    }

    public final List<EmojiGroup> getEmojiGroups() {
        return this.emojiGroups;
    }

    public final androidx.lifecycle.H<EmojiResult> getEmojiKeysLiveData() {
        return this.emojiKeysLiveData;
    }

    public final androidx.lifecycle.H<List<EmojiGroup>> getEmojiMainCategoriesLiveData() {
        return this.emojiMainCategoriesLiveData;
    }

    public final void getEmojisByGroupId(int groupId) {
        d dVar = new d(Nj.D.a.f13561a);
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(dVar), null, new e(groupId, this, null), 2);
    }

    public final void getEmojisByText(String term) {
        kotlin.jvm.internal.l.g(term, "term");
        f fVar = new f(Nj.D.a.f13561a);
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(fVar), null, new g(term, null), 2);
    }

    public final androidx.lifecycle.H<List<Emoji>> getOnEmojiKeySearchLiveData() {
        return this.onEmojiKeySearchLiveData;
    }

    public final androidx.lifecycle.H<String> getOnEmojiKeySelectedLiveData() {
        return this.onEmojiKeySelectedLiveData;
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.views.Y> getOnEmojiKeyVariationSelectedLiveData() {
        return this.onEmojiKeyVariationSelectedLiveData;
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.views.Y> getOnEmojiLongPressedLiveData() {
        return this.onEmojiLongPressedLiveData;
    }

    public final void onLongPressed(com.apple.android.music.common.views.Y emojiVariations) {
        kotlin.jvm.internal.l.g(emojiVariations, "emojiVariations");
        post(this.onEmojiLongPressedLiveData, emojiVariations);
    }

    public final void saveEmojiAsRecentlyUsed(String codePoint) {
        kotlin.jvm.internal.l.g(codePoint, "codePoint");
        this.emojiProvider.saveEmojiAsRecentlyUsed(codePoint);
    }

    public final void setEmojiGroups(List<EmojiGroup> list) {
        this.emojiGroups = list;
    }

    public final void updateEmojiKeySelected(String emojiInUnicode) {
        kotlin.jvm.internal.l.g(emojiInUnicode, "emojiInUnicode");
        post(this.onEmojiKeySelectedLiveData, emojiInUnicode);
    }

    public final void updateSelectedEmojiKeyVariation(com.apple.android.music.common.views.Y emojiVariationUIDetails) {
        kotlin.jvm.internal.l.g(emojiVariationUIDetails, "emojiVariationUIDetails");
        post(this.onEmojiKeyVariationSelectedLiveData, emojiVariationUIDetails);
    }
}
