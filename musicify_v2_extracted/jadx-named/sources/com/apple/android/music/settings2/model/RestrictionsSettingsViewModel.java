package com.apple.android.music.settings2.model;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p064Ck.C0708p;
import p067D1.C0767v;
import p118F9.C1363i;
import p118F9.C1364j;
import p134G4.C1513I;
import p135G5.C1549e;
import p135G5.C1550f;
import p150H.C1787a;
import p170I.C2084W;
import p170I.C2094a1;
import p195J3.C2501h;
import p195J3.C2519q;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4271z1;
import p355Qj.C4865g0;
import p355Qj.C4867h0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5499n;
import p377S.C5552P0;
import p388Sa.C5780Q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19374E0;
import p712ja.C19388L0;
import p712ja.C19403T0;
import p712ja.C19404U;
import p712ja.C19418a1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 :2\u00020\u0001:\u0003;<=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010$J9\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00150&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0015H\u0014¢\u0006\u0004\b+\u0010$R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function0;", "", "", "", "load", "", "LSa/Q;", "ratingOptions", "(Loi/a;)Ljava/util/List;", "options", "rating", "selectedRatingLabel", "(Ljava/util/List;I)Ljava/lang/String;", "", "enabled", "", "onAgeVerificationRequired", "setRestrictionsEnabled", "(ZLoi/a;)V", "isAgeVerificationRequired", "()Z", "allowed", "setExplicitContentAllowed", "(Z)V", "setMusicVideosAllowed", "setMoviesRating", "(I)V", "setShowsRating", "setProfilesAndPostsAllowed", "resetToDefaults", "()V", "updateVideoRestrictionCookie", "Lkotlin/Function1;", "onExplicitSettingUpdated", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/l;)Ljava/util/List;", "onCleared", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Companion", "e", "d", "c", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RestrictionsSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "RestrictionsSettingsViewModel";
    private final InterfaceC4871j0<C15065e> _state;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15065e> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1", m24904f = "RestrictionsSettingsViewModel.kt", m24905l = {91}, m24906m = "invokeSuspend")
    public static final class C15061a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51192a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1$1", m24904f = "RestrictionsSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<Boolean, Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean f51194a;

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
                boolean zBooleanValue = bool.booleanValue();
                bool2.booleanValue();
                a aVar = new a(3, continuation);
                aVar.f51194a = zBooleanValue;
                return aVar.invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Boolean.valueOf(this.f51194a);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RestrictionsSettingsViewModel f51195a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a$b$a */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1$2", m24904f = "RestrictionsSettingsViewModel.kt", m24905l = {93}, m24906m = "emit")
            public static final class a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public b f51196a;

                /* JADX INFO: renamed from: b */
                public boolean f51197b;

                /* JADX INFO: renamed from: c */
                public /* synthetic */ Object f51198c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ b<T> f51199d;

                /* JADX INFO: renamed from: e */
                public int f51200e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(b<? super T> bVar, Continuation<? super a> continuation) {
                    super(continuation);
                    this.f51199d = bVar;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f51198c = obj;
                    this.f51200e |= Integer.MIN_VALUE;
                    return this.f51199d.m19086c(false, this);
                }
            }

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1$2$isExplicitAllowed$1", m24904f = "RestrictionsSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
            public static final class C26188b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
                public C26188b() {
                    throw null;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C26188b(2, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
                    return ((C26188b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    C8541r.m11034b(obj);
                    return Boolean.valueOf(C19404U.m25731c());
                }
            }

            public b(RestrictionsSettingsViewModel restrictionsSettingsViewModel) {
                this.f51195a = restrictionsSettingsViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: c */
            public final Object m19086c(boolean z10, Continuation<? super Unit> continuation) throws Throwable {
                a aVar;
                Object value;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f51200e;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f51200e = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(this, continuation);
                    }
                } else {
                    aVar = new a(this, continuation);
                }
                Object objM6224f = aVar.f51198c;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = aVar.f51200e;
                if (i11 == 0) {
                    C8541r.m11034b(objM6224f);
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C26188b c26188b = new C26188b(2, null);
                    aVar.f51196a = this;
                    aVar.f51197b = z10;
                    aVar.f51200e = 1;
                    objM6224f = C4101g.m6224f(executorC7857b, c26188b, aVar);
                    if (objM6224f == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = aVar.f51197b;
                    this = aVar.f51196a;
                    C8541r.m11034b(objM6224f);
                }
                boolean z11 = z10;
                boolean zBooleanValue = ((Boolean) objM6224f).booleanValue();
                InterfaceC4871j0 interfaceC4871j0 = this.f51195a._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C15065e.m19087a((C15065e) value, z11, zBooleanValue, false, false, false, 0, 0, null, null, 508)));
                return Unit.f64582a;
            }

            @Override // p355Qj.InterfaceC4866h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m19086c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        public C15061a(Continuation<? super C15061a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RestrictionsSettingsViewModel.this.new C15061a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15061a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51192a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4899x0 interfaceC4899x0 = (InterfaceC4899x0) C19388L0.f62098r.getValue();
                InterfaceC4899x0 interfaceC4899x1 = (InterfaceC4899x0) C19388L0.f62095o.getValue();
                a aVar = new a(3, null);
                b bVar = new b(RestrictionsSettingsViewModel.this);
                this.f51192a = 1;
                Object objM8118a = C5499n.m8118a(bVar, this, C4867h0.f16315a, new C4865g0(aVar, null), new InterfaceC4864g[]{interfaceC4899x0, interfaceC4899x1});
                if (objM8118a != EnumC18475a.COROUTINE_SUSPENDED) {
                    objM8118a = Unit.f64582a;
                }
                if (objM8118a == obj2) {
                    return obj2;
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

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$2", m24904f = "RestrictionsSettingsViewModel.kt", m24905l = {109}, m24906m = "invokeSuspend")
    public static final class C15062b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51201a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Application f51203c;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$2$loaded$1", m24904f = "RestrictionsSettingsViewModel.kt", m24905l = {113, 114}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C15064d>, Object> {

            /* JADX INFO: renamed from: a */
            public List f51204a;

            /* JADX INFO: renamed from: b */
            public List f51205b;

            /* JADX INFO: renamed from: c */
            public int f51206c;

            /* JADX INFO: renamed from: d */
            public int f51207d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RestrictionsSettingsViewModel f51208e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Application f51209f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RestrictionsSettingsViewModel restrictionsSettingsViewModel, Application application, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f51208e = restrictionsSettingsViewModel;
                this.f51209f = application;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51208e, this.f51209f, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C15064d> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                List listRatingOptions;
                List listRatingOptions2;
                Object objM25701b;
                List list;
                int i10;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = this.f51207d;
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    Application application = this.f51209f;
                    C1549e c1549e = new C1549e(application, 2);
                    RestrictionsSettingsViewModel restrictionsSettingsViewModel = this.f51208e;
                    listRatingOptions = restrictionsSettingsViewModel.ratingOptions(c1549e);
                    listRatingOptions2 = restrictionsSettingsViewModel.ratingOptions(new C1550f(application, 2));
                    C19388L0 c19388l0 = C19388L0.f62081a;
                    this.f51204a = listRatingOptions;
                    this.f51205b = listRatingOptions2;
                    this.f51207d = 1;
                    objM25701b = c19388l0.m25701b(this);
                    if (objM25701b != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    listRatingOptions2 = this.f51205b;
                    List list2 = this.f51204a;
                    C8541r.m11034b(obj);
                    objM25701b = obj;
                    listRatingOptions = list2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i12 = this.f51206c;
                    listRatingOptions2 = this.f51205b;
                    List list3 = this.f51204a;
                    C8541r.m11034b(obj);
                    list = list3;
                    i10 = i12;
                }
                return new C15064d(list, listRatingOptions2, i10, ((Number) obj).intValue(), C19418a1.m25770k());
                int iIntValue = ((Number) objM25701b).intValue();
                C19388L0 c19388l1 = C19388L0.f62081a;
                this.f51204a = listRatingOptions;
                this.f51205b = listRatingOptions2;
                this.f51206c = iIntValue;
                this.f51207d = 2;
                Object objM25702c = c19388l1.m25702c(this);
                if (objM25702c != enumC18475a) {
                    list = listRatingOptions;
                    i10 = iIntValue;
                    obj = objM25702c;
                    return new C15064d(list, listRatingOptions2, i10, ((Number) obj).intValue(), C19418a1.m25770k());
                }
                return enumC18475a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15062b(Application application, Continuation<? super C15062b> continuation) {
            super(2, continuation);
            this.f51203c = application;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RestrictionsSettingsViewModel.this.new C15062b(this.f51203c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15062b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51201a;
            RestrictionsSettingsViewModel restrictionsSettingsViewModel = RestrictionsSettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(restrictionsSettingsViewModel, this.f51203c, null);
                this.f51201a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C15064d c15064d = (C15064d) obj;
            InterfaceC4871j0 interfaceC4871j0 = restrictionsSettingsViewModel._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C15065e.m19087a((C15065e) value, false, false, false, false, c15064d.f51214e, c15064d.f51212c, c15064d.f51213d, c15064d.f51210a, c15064d.f51211b, 15)));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15064d {

        /* JADX INFO: renamed from: a */
        public final List<C5780Q> f51210a;

        /* JADX INFO: renamed from: b */
        public final List<C5780Q> f51211b;

        /* JADX INFO: renamed from: c */
        public final int f51212c;

        /* JADX INFO: renamed from: d */
        public final int f51213d;

        /* JADX INFO: renamed from: e */
        public final boolean f51214e;

        public C15064d(List<C5780Q> movieOptions, List<C5780Q> showOptions, int i10, int i11, boolean z10) {
            C19981l.m26525g(movieOptions, "movieOptions");
            C19981l.m26525g(showOptions, "showOptions");
            this.f51210a = movieOptions;
            this.f51211b = showOptions;
            this.f51212c = i10;
            this.f51213d = i11;
            this.f51214e = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15064d)) {
                return false;
            }
            C15064d c15064d = (C15064d) obj;
            return C19981l.m26521c(this.f51210a, c15064d.f51210a) && C19981l.m26521c(this.f51211b, c15064d.f51211b) && this.f51212c == c15064d.f51212c && this.f51213d == c15064d.f51213d && this.f51214e == c15064d.f51214e;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f51214e) + C2084W.m3470a(this.f51213d, C2084W.m3470a(this.f51212c, C1363i.m2293d(this.f51210a.hashCode() * 31, 31, this.f51211b), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("InitialLoad(movieOptions=");
            sb2.append(this.f51210a);
            sb2.append(", showOptions=");
            sb2.append(this.f51211b);
            sb2.append(", moviesRating=");
            sb2.append(this.f51212c);
            sb2.append(", showsRating=");
            sb2.append(this.f51213d);
            sb2.append(", isMinor=");
            return C2501h.m3991b(sb2, this.f51214e, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15065e {

        /* JADX INFO: renamed from: a */
        public final boolean f51215a;

        /* JADX INFO: renamed from: b */
        public final boolean f51216b;

        /* JADX INFO: renamed from: c */
        public final boolean f51217c;

        /* JADX INFO: renamed from: d */
        public final boolean f51218d;

        /* JADX INFO: renamed from: e */
        public final boolean f51219e;

        /* JADX INFO: renamed from: f */
        public final int f51220f;

        /* JADX INFO: renamed from: g */
        public final int f51221g;

        /* JADX INFO: renamed from: h */
        public final List<C5780Q> f51222h;

        /* JADX INFO: renamed from: i */
        public final List<C5780Q> f51223i;

        public C15065e(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, int i11, List<C5780Q> movieRatingOptions, List<C5780Q> showRatingOptions) {
            C19981l.m26525g(movieRatingOptions, "movieRatingOptions");
            C19981l.m26525g(showRatingOptions, "showRatingOptions");
            this.f51215a = z10;
            this.f51216b = z11;
            this.f51217c = z12;
            this.f51218d = z13;
            this.f51219e = z14;
            this.f51220f = i10;
            this.f51221g = i11;
            this.f51222h = movieRatingOptions;
            this.f51223i = showRatingOptions;
        }

        /* JADX INFO: renamed from: a */
        public static C15065e m19087a(C15065e c15065e, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, int i11, List list, List list2, int i12) {
            if ((i12 & 1) != 0) {
                z10 = c15065e.f51215a;
            }
            boolean z15 = z10;
            if ((i12 & 2) != 0) {
                z11 = c15065e.f51216b;
            }
            boolean z16 = z11;
            if ((i12 & 4) != 0) {
                z12 = c15065e.f51217c;
            }
            boolean z17 = z12;
            if ((i12 & 8) != 0) {
                z13 = c15065e.f51218d;
            }
            boolean z18 = z13;
            if ((i12 & 16) != 0) {
                z14 = c15065e.f51219e;
            }
            boolean z19 = z14;
            int i13 = (i12 & 32) != 0 ? c15065e.f51220f : i10;
            int i14 = (i12 & 64) != 0 ? c15065e.f51221g : i11;
            List movieRatingOptions = (i12 & 128) != 0 ? c15065e.f51222h : list;
            List showRatingOptions = (i12 & 256) != 0 ? c15065e.f51223i : list2;
            c15065e.getClass();
            C19981l.m26525g(movieRatingOptions, "movieRatingOptions");
            C19981l.m26525g(showRatingOptions, "showRatingOptions");
            return new C15065e(z15, z16, z17, z18, z19, i13, i14, movieRatingOptions, showRatingOptions);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15065e)) {
                return false;
            }
            C15065e c15065e = (C15065e) obj;
            return this.f51215a == c15065e.f51215a && this.f51216b == c15065e.f51216b && this.f51217c == c15065e.f51217c && this.f51218d == c15065e.f51218d && this.f51219e == c15065e.f51219e && this.f51220f == c15065e.f51220f && this.f51221g == c15065e.f51221g && C19981l.m26521c(this.f51222h, c15065e.f51222h) && C19981l.m26521c(this.f51223i, c15065e.f51223i);
        }

        public final int hashCode() {
            return this.f51223i.hashCode() + C1363i.m2293d(C2084W.m3470a(this.f51221g, C2084W.m3470a(this.f51220f, C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(Boolean.hashCode(this.f51215a) * 31, 31, this.f51216b), 31, this.f51217c), 31, this.f51218d), 31, this.f51219e), 31), 31), 31, this.f51222h);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RestrictionsState(isRestrictionsEnabled=");
            sb2.append(this.f51215a);
            sb2.append(", isExplicitContentAllowed=");
            sb2.append(this.f51216b);
            sb2.append(", areMusicVideosAllowed=");
            sb2.append(this.f51217c);
            sb2.append(", isProfilesAndPostsAllowed=");
            sb2.append(this.f51218d);
            sb2.append(", isMinor=");
            sb2.append(this.f51219e);
            sb2.append(", moviesRating=");
            sb2.append(this.f51220f);
            sb2.append(", showsRating=");
            sb2.append(this.f51221g);
            sb2.append(", movieRatingOptions=");
            sb2.append(this.f51222h);
            sb2.append(", showRatingOptions=");
            return C1513I.m2608b(sb2, this.f51223i, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15066f extends C19980k implements InterfaceC21233l<Integer, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Integer num) {
            ((RestrictionsSettingsViewModel) this.receiver).setMoviesRating(num.intValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15067g extends C19980k implements InterfaceC21233l<Integer, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Integer num) {
            ((RestrictionsSettingsViewModel) this.receiver).setShowsRating(num.intValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15068h extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((RestrictionsSettingsViewModel) this.receiver).setProfilesAndPostsAllowed(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15069i extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((RestrictionsSettingsViewModel) this.receiver).setMusicVideosAllowed(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestrictionsSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        boolean zBooleanValue = ((Boolean) ((InterfaceC4899x0) C19388L0.f62098r.getValue()).getValue()).booleanValue();
        boolean zM25729a = C19404U.m25729a();
        boolean zAreMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
        boolean zM25713a = C19403T0.m25713a();
        boolean zM25765f = C19418a1.m25765f();
        C10085x c10085x = C10085x.f36819a;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C15065e(zBooleanValue, zM25729a, zAreMusicVideosAllowed, zM25713a, zM25765f, 900, 900, c10085x, c10085x));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15061a(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15062b(application, null), 3);
        updateVideoRestrictionCookie();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getPreferenceItems$default(RestrictionsSettingsViewModel restrictionsSettingsViewModel, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC21222a = new C0708p(2);
        }
        if ((i10 & 2) != 0) {
            interfaceC21233l = new C2094a1(3);
        }
        return restrictionsSettingsViewModel.getPreferenceItems(interfaceC21222a, interfaceC21233l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$2(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$3(RestrictionsSettingsViewModel restrictionsSettingsViewModel, InterfaceC21222a interfaceC21222a, boolean z10) {
        restrictionsSettingsViewModel.setRestrictionsEnabled(z10, interfaceC21222a);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$4(InterfaceC21233l interfaceC21233l, RestrictionsSettingsViewModel restrictionsSettingsViewModel, boolean z10) {
        interfaceC21233l.invoke(Boolean.valueOf(z10));
        restrictionsSettingsViewModel.setExplicitContentAllowed(z10);
        return Unit.f64582a;
    }

    private final boolean isAgeVerificationRequired() {
        if (C15564i.m19426i() != 2) {
            return false;
        }
        getApplication().getApplicationContext();
        return !C15564i.m19443z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<C5780Q> ratingOptions(InterfaceC21222a<? extends Map<Integer, String>> load) {
        try {
            Map<Integer, String> mapInvoke = load.invoke();
            ArrayList arrayList = new ArrayList(mapInvoke.size());
            for (Map.Entry<Integer, String> entry : mapInvoke.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                arrayList.add(new C5780Q(Integer.valueOf(iIntValue), entry.getValue(), null));
            }
            return arrayList;
        } catch (Exception unused) {
            return C10085x.f36819a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    private final void resetToDefaults() {
        boolean z10;
        C15065e value;
        if (C19404U.m25729a()) {
            z10 = true;
        } else {
            if (C15564i.m19426i() == 2) {
                getApplication().getApplicationContext();
                if (C15564i.m19443z()) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        C19374E0 c19374e0M25696a = C19388L0.m25696a();
        Boolean bool = Boolean.TRUE;
        c19374e0M25696a.m25683h(C19388L0.f62084d, bool);
        C15564i.m19412A(getApplication().getApplicationContext(), z10);
        MediaPlaybackPreferences.getInstance().setMovieMaxRatingAllowed(900);
        MediaPlaybackPreferences.getInstance().setTvShowMaxRatingAllowed(900);
        MediaPlaybackPreferences.getInstance().setMusicVideosAllowed(true);
        C19388L0.m25696a().m25683h(C19388L0.f62086f, String.valueOf(900));
        C19388L0.m25696a().m25683h(C19388L0.f62087g, String.valueOf(900));
        C19388L0.m25696a().m25683h(C19388L0.f62091k, bool);
        C19403T0.m25722j(true);
        updateVideoRestrictionCookie();
        InterfaceC4871j0<C15065e> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15065e.m19087a(value, false, z10, true, true, false, 900, 900, null, null, 401)));
    }

    private final String selectedRatingLabel(List<C5780Q> options, int rating) {
        Object next;
        Iterator<T> it = options.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C19981l.m26521c(((C5780Q) next).f19479a, Integer.valueOf(rating)));
        C5780Q c5780q = (C5780Q) next;
        if (c5780q != null) {
            return c5780q.f19480b;
        }
        return null;
    }

    private final void setExplicitContentAllowed(boolean allowed) {
        C19388L0.m25696a().m25683h(C19388L0.f62084d, Boolean.TRUE);
        C15564i.m19412A(getApplication().getApplicationContext(), allowed);
        if (C15564i.m19426i() == 1) {
            C19404U.m25732d(allowed);
        }
        InterfaceC4871j0<C15065e> interfaceC4871j0 = this._state;
        while (true) {
            C15065e value = interfaceC4871j0.getValue();
            boolean z10 = allowed;
            if (interfaceC4871j0.compareAndSet(value, C15065e.m19087a(value, false, z10, false, false, false, 0, 0, null, null, 509))) {
                return;
            } else {
                allowed = z10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMoviesRating(int rating) {
        MediaPlaybackPreferences.getInstance().setMovieMaxRatingAllowed(rating);
        C19388L0.m25696a().m25683h(C19388L0.f62086f, String.valueOf(rating));
        InterfaceC4871j0<C15065e> interfaceC4871j0 = this._state;
        while (true) {
            C15065e value = interfaceC4871j0.getValue();
            int i10 = rating;
            if (interfaceC4871j0.compareAndSet(value, C15065e.m19087a(value, false, false, false, false, false, i10, 0, null, null, 479))) {
                return;
            } else {
                rating = i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMusicVideosAllowed(boolean allowed) {
        MediaPlaybackPreferences.getInstance().setMusicVideosAllowed(allowed);
        C19388L0.m25696a().m25683h(C19388L0.f62091k, Boolean.valueOf(allowed));
        updateVideoRestrictionCookie();
        InterfaceC4871j0<C15065e> interfaceC4871j0 = this._state;
        while (true) {
            C15065e value = interfaceC4871j0.getValue();
            boolean z10 = allowed;
            if (interfaceC4871j0.compareAndSet(value, C15065e.m19087a(value, false, false, z10, false, false, 0, 0, null, null, 507))) {
                return;
            } else {
                allowed = z10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProfilesAndPostsAllowed(boolean allowed) {
        C19403T0.m25722j(allowed);
        InterfaceC4871j0<C15065e> interfaceC4871j0 = this._state;
        while (true) {
            C15065e value = interfaceC4871j0.getValue();
            boolean z10 = allowed;
            if (interfaceC4871j0.compareAndSet(value, C15065e.m19087a(value, false, false, false, z10, false, 0, 0, null, null, 503))) {
                return;
            } else {
                allowed = z10;
            }
        }
    }

    private final void setRestrictionsEnabled(boolean enabled, InterfaceC21222a<Unit> onAgeVerificationRequired) {
        boolean z10;
        if (enabled && isAgeVerificationRequired()) {
            onAgeVerificationRequired.invoke();
            return;
        }
        C19388L0 c19388l0 = C19388L0.f62081a;
        C19388L0.m25696a().m25683h(C19388L0.f62089i, Boolean.valueOf(enabled));
        InterfaceC4871j0<C15065e> interfaceC4871j0 = this._state;
        while (true) {
            C15065e value = interfaceC4871j0.getValue();
            z10 = enabled;
            if (interfaceC4871j0.compareAndSet(value, C15065e.m19087a(value, z10, false, false, false, false, 0, 0, null, null, 510))) {
                break;
            } else {
                enabled = z10;
            }
        }
        if (z10) {
            return;
        }
        resetToDefaults();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowsRating(int rating) {
        MediaPlaybackPreferences.getInstance().setTvShowMaxRatingAllowed(rating);
        C19388L0.m25696a().m25683h(C19388L0.f62087g, String.valueOf(rating));
        InterfaceC4871j0<C15065e> interfaceC4871j0 = this._state;
        while (true) {
            C15065e value = interfaceC4871j0.getValue();
            int i10 = rating;
            if (interfaceC4871j0.compareAndSet(value, C15065e.m19087a(value, false, false, false, false, false, 0, i10, null, null, C13449BR.topTitle))) {
                return;
            } else {
                rating = i10;
            }
        }
    }

    private final void updateVideoRestrictionCookie() {
        C0767v.m1394e().m26793e().setCookieFromHeaderValue(C2519q.m4021d(!MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() ? 1 : 0, "itrv=", ";path=/;domain=.apple.com"), C0767v.m1394e().m26791a().dsid());
    }

    public final List<AbstractC15100b> getPreferenceItems(InterfaceC21222a<Unit> onAgeVerificationRequired, InterfaceC21233l<? super Boolean, Unit> onExplicitSettingUpdated) {
        RestrictionsSettingsViewModel restrictionsSettingsViewModel;
        int i10 = 1;
        C19981l.m26525g(onAgeVerificationRequired, "onAgeVerificationRequired");
        C19981l.m26525g(onExplicitSettingUpdated, "onExplicitSettingUpdated");
        C15065e value = this._state.getValue();
        BagConfig bagConfigM3016b = C1787a.m3016b();
        boolean z10 = value.f51215a;
        String string = getApplication().getApplicationContext().getString(R.string.settings_content_restrictions_general_switch);
        C19981l.m26524f(string, "getString(...)");
        AbstractC15100b.b.e eVar = new AbstractC15100b.b.e(z10, string, null, false, new C4271z1(this, i10, onAgeVerificationRequired), 12);
        String string2 = getApplication().getApplicationContext().getString(R.string.content_restriction_music_title);
        C19981l.m26524f(string2, "getString(...)");
        AbstractC15100b.b.e eVar2 = new AbstractC15100b.b.e(value.f51216b, string2, getApplication().getApplicationContext().getString(R.string.allow_explicit_content), z10, new C5552P0(onExplicitSettingUpdated, i10, this));
        String string3 = getApplication().getApplicationContext().getString(R.string.content_restriction_music_videos_title);
        C19981l.m26524f(string3, "getString(...)");
        ArrayList arrayListM14392v = C10076o.m14392v(eVar, eVar2, new AbstractC15100b.b.e(value.f51217c, string3, getApplication().getApplicationContext().getString(value.f51217c ? R.string.content_restrictions_allow_music_videos : R.string.content_restrictions_block_music_videos), z10, new C15069i(1, this, RestrictionsSettingsViewModel.class, "setMusicVideosAllowed", "setMusicVideosAllowed(Z)V", 0)));
        if (bagConfigM3016b != null && bagConfigM3016b.getIsVideoSupported()) {
            List<C5780Q> list = value.f51222h;
            if (list.isEmpty()) {
                restrictionsSettingsViewModel = this;
            } else {
                String string4 = getApplication().getApplicationContext().getString(R.string.show_settings_movies_title);
                C19981l.m26524f(string4, "getString(...)");
                restrictionsSettingsViewModel = this;
                arrayListM14392v.add(new AbstractC15100b.b.d(value.f51220f, string4, selectedRatingLabel(list, value.f51220f), z10, value.f51222h, new C15066f(1, this, RestrictionsSettingsViewModel.class, "setMoviesRating", "setMoviesRating(I)V", 0)));
            }
            List<C5780Q> list2 = value.f51223i;
            if (!list2.isEmpty()) {
                String string5 = restrictionsSettingsViewModel.getApplication().getApplicationContext().getString(R.string.show_tv_shows_title_long);
                C19981l.m26524f(string5, "getString(...)");
                arrayListM14392v.add(new AbstractC15100b.b.d(value.f51221g, string5, restrictionsSettingsViewModel.selectedRatingLabel(list2, value.f51221g), z10, value.f51223i, new C15067g(1, restrictionsSettingsViewModel, RestrictionsSettingsViewModel.class, "setShowsRating", "setShowsRating(I)V", 0)));
            }
        }
        if ((bagConfigM3016b == null || bagConfigM3016b.getIsConnectEnabled() || bagConfigM3016b.getIsAMFEnabled()) && !value.f51219e) {
            String string6 = getApplication().getApplicationContext().getString(R.string.settings_profiles);
            C19981l.m26524f(string6, "getString(...)");
            arrayListM14392v.add(new AbstractC15100b.b.e(value.f51218d, string6, null, z10, new C15068h(1, this, RestrictionsSettingsViewModel.class, "setProfilesAndPostsAllowed", "setProfilesAndPostsAllowed(Z)V", 0), 4));
        }
        return C0354c.m568l(new AbstractC15100b.a(null, arrayListM14392v, null, 59));
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C15065e> getState() {
        return this.state;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        if (this._state.getValue().f51215a) {
            return;
        }
        C19388L0.m25696a().m25683h(C19388L0.f62085e, "-1");
    }
}
