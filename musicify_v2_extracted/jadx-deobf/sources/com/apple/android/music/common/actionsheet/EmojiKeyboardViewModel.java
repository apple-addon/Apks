package com.apple.android.music.common.actionsheet;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.views.C12119Y;
import com.apple.android.music.data.emoji.EmojiProvider;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p355Qj.C4896w;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010\u001bR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u00078\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020#0\u00078\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006¢\u0006\f\n\u0004\b9\u0010-\u001a\u0004\b:\u0010/¨\u0006="}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "T", "Landroidx/lifecycle/H;", "value", "", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "getEmojiCategories", "()V", "", "groupId", "getEmojisByGroupId", "(I)V", "", "term", "getEmojisByText", "(Ljava/lang/String;)V", "codePoint", "saveEmojiAsRecentlyUsed", "Lcom/apple/android/music/common/views/Y;", "emojiVariationUIDetails", "updateSelectedEmojiKeyVariation", "(Lcom/apple/android/music/common/views/Y;)V", "emojiInUnicode", "updateEmojiKeySelected", "emojiVariations", "onLongPressed", "Lcom/apple/android/music/data/emoji/EmojiProvider;", "emojiProvider", "Lcom/apple/android/music/data/emoji/EmojiProvider;", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroups", "Ljava/util/List;", "getEmojiGroups", "()Ljava/util/List;", "setEmojiGroups", "(Ljava/util/List;)V", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "emojiKeysLiveData", "Landroidx/lifecycle/H;", "getEmojiKeysLiveData", "()Landroidx/lifecycle/H;", "emojiMainCategoriesLiveData", "getEmojiMainCategoriesLiveData", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "onEmojiKeySearchLiveData", "getOnEmojiKeySearchLiveData", "onEmojiKeyVariationSelectedLiveData", "getOnEmojiKeyVariationSelectedLiveData", "onEmojiKeySelectedLiveData", "getOnEmojiKeySelectedLiveData", "onEmojiLongPressedLiveData", "getOnEmojiLongPressedLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiKeyboardViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "EmojiKeyboardViewModel";
    private List<EmojiGroup> emojiGroups;
    private final AbstractC9138H<EmojiResult> emojiKeysLiveData;
    private final AbstractC9138H<List<EmojiGroup>> emojiMainCategoriesLiveData;
    private final EmojiProvider emojiProvider;
    private final AbstractC9138H<List<Emoji>> onEmojiKeySearchLiveData;
    private final AbstractC9138H<String> onEmojiKeySelectedLiveData;
    private final AbstractC9138H<C12119Y> onEmojiKeyVariationSelectedLiveData;
    private final AbstractC9138H<C12119Y> onEmojiLongPressedLiveData;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11615b extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = EmojiKeyboardViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojiCategories$1", m24904f = "EmojiKeyboardViewModel.kt", m24905l = {44}, m24906m = "invokeSuspend")
    public static final class C11616c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41965a;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ EmojiKeyboardViewModel f41967a;

            public a(EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f41967a = emojiKeyboardViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiResult emojiResult = (EmojiResult) obj;
                List<EmojiGroup> emojiGroups = emojiResult.getEmojiGroups();
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f41967a;
                emojiKeyboardViewModel.setEmojiGroups(emojiGroups);
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiMainCategoriesLiveData(), emojiResult.getEmojiGroups());
                return Unit.f64582a;
            }
        }

        public C11616c(Continuation<? super C11616c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmojiKeyboardViewModel.this.new C11616c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11616c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41965a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                EmojiKeyboardViewModel emojiKeyboardViewModel = EmojiKeyboardViewModel.this;
                InterfaceC4864g groups$default = EmojiProvider.getGroups$default(emojiKeyboardViewModel.emojiProvider, null, null, false, false, null, 31, null);
                a aVar = new a(emojiKeyboardViewModel);
                this.f41965a = 1;
                if (groups$default.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11617d extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = EmojiKeyboardViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByGroupId$1", m24904f = "EmojiKeyboardViewModel.kt", m24905l = {63, 67}, m24906m = "invokeSuspend")
    public static final class C11618e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41968a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f41969b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EmojiKeyboardViewModel f41970c;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByGroupId$1$1", m24904f = "EmojiKeyboardViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ EmojiKeyboardViewModel f41971a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EmojiKeyboardViewModel emojiKeyboardViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41971a = emojiKeyboardViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41971a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                String unused = EmojiKeyboardViewModel.TAG;
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f41971a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiKeysLiveData(), new EmojiResult(null, null, null, 7, null));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ EmojiKeyboardViewModel f41972a;

            public b(EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f41972a = emojiKeyboardViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f41972a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiKeysLiveData(), (EmojiResult) obj);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$e$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ EmojiKeyboardViewModel f41973a;

            public c(EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f41973a = emojiKeyboardViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f41973a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getEmojiKeysLiveData(), (EmojiResult) obj);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11618e(int i10, EmojiKeyboardViewModel emojiKeyboardViewModel, Continuation<? super C11618e> continuation) {
            super(2, continuation);
            this.f41969b = i10;
            this.f41970c = emojiKeyboardViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11618e(this.f41969b, this.f41970c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11618e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41968a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f41970c;
                int i11 = this.f41969b;
                if (i11 == 0) {
                    C4896w c4896w = new C4896w(emojiKeyboardViewModel.emojiProvider.getRecentlyUsed(), new a(emojiKeyboardViewModel, null));
                    b bVar = new b(emojiKeyboardViewModel);
                    this.f41968a = 1;
                } else {
                    InterfaceC4864g groups$default = EmojiProvider.getGroups$default(emojiKeyboardViewModel.emojiProvider, null, new Integer[]{new Integer(i11)}, false, true, null, 21, null);
                    c cVar = new c(emojiKeyboardViewModel);
                    this.f41968a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11619f extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = EmojiKeyboardViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByText$1", m24904f = "EmojiKeyboardViewModel.kt", m24905l = {80}, m24906m = "invokeSuspend")
    public static final class C11620g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41974a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f41976c;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ EmojiKeyboardViewModel f41977a;

            public a(String str, EmojiKeyboardViewModel emojiKeyboardViewModel) {
                this.f41977a = emojiKeyboardViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                EmojiResult emojiResult = (EmojiResult) obj;
                String unused = EmojiKeyboardViewModel.TAG;
                emojiResult.getEmojiGroups().size();
                EmojiKeyboardViewModel emojiKeyboardViewModel = this.f41977a;
                emojiKeyboardViewModel.post(emojiKeyboardViewModel.getOnEmojiKeySearchLiveData(), emojiResult.getEmojiItems());
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11620g(String str, Continuation<? super C11620g> continuation) {
            super(2, continuation);
            this.f41976c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmojiKeyboardViewModel.this.new C11620g(this.f41976c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11620g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41974a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                EmojiKeyboardViewModel emojiKeyboardViewModel = EmojiKeyboardViewModel.this;
                EmojiProvider emojiProvider = emojiKeyboardViewModel.emojiProvider;
                String str = this.f41976c;
                InterfaceC4864g emojis$default = EmojiProvider.getEmojis$default(emojiProvider, new String[]{str}, null, null, null, 14, null);
                a aVar = new a(str, emojiKeyboardViewModel);
                this.f41974a = 1;
                if (emojis$default.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiKeyboardViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        Context applicationContext = application.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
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
    public final <T> void post(AbstractC9138H<T> abstractC9138H, T t9) {
        if (abstractC9138H instanceof MutableLiveData) {
            ((MutableLiveData) abstractC9138H).postValue(t9);
        } else {
            Objects.toString(t9);
        }
    }

    public final void getEmojiCategories() {
        C11615b c11615b = new C11615b(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c11615b), null, new C11616c(null), 2);
    }

    public final List<EmojiGroup> getEmojiGroups() {
        return this.emojiGroups;
    }

    public final AbstractC9138H<EmojiResult> getEmojiKeysLiveData() {
        return this.emojiKeysLiveData;
    }

    public final AbstractC9138H<List<EmojiGroup>> getEmojiMainCategoriesLiveData() {
        return this.emojiMainCategoriesLiveData;
    }

    public final void getEmojisByGroupId(int groupId) {
        C11617d c11617d = new C11617d(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c11617d), null, new C11618e(groupId, this, null), 2);
    }

    public final void getEmojisByText(String term) {
        C19981l.m26525g(term, "term");
        C11619f c11619f = new C11619f(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c11619f), null, new C11620g(term, null), 2);
    }

    public final AbstractC9138H<List<Emoji>> getOnEmojiKeySearchLiveData() {
        return this.onEmojiKeySearchLiveData;
    }

    public final AbstractC9138H<String> getOnEmojiKeySelectedLiveData() {
        return this.onEmojiKeySelectedLiveData;
    }

    public final AbstractC9138H<C12119Y> getOnEmojiKeyVariationSelectedLiveData() {
        return this.onEmojiKeyVariationSelectedLiveData;
    }

    public final AbstractC9138H<C12119Y> getOnEmojiLongPressedLiveData() {
        return this.onEmojiLongPressedLiveData;
    }

    public final void onLongPressed(C12119Y emojiVariations) {
        C19981l.m26525g(emojiVariations, "emojiVariations");
        post(this.onEmojiLongPressedLiveData, emojiVariations);
    }

    public final void saveEmojiAsRecentlyUsed(String codePoint) {
        C19981l.m26525g(codePoint, "codePoint");
        this.emojiProvider.saveEmojiAsRecentlyUsed(codePoint);
    }

    public final void setEmojiGroups(List<EmojiGroup> list) {
        this.emojiGroups = list;
    }

    public final void updateEmojiKeySelected(String emojiInUnicode) {
        C19981l.m26525g(emojiInUnicode, "emojiInUnicode");
        post(this.onEmojiKeySelectedLiveData, emojiInUnicode);
    }

    public final void updateSelectedEmojiKeyVariation(C12119Y emojiVariationUIDetails) {
        C19981l.m26525g(emojiVariationUIDetails, "emojiVariationUIDetails");
        post(this.onEmojiKeyVariationSelectedLiveData, emojiVariationUIDetails);
    }
}
