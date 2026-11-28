package com.apple.android.music.common;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import fk.C18545e;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p048C4.C0558f;
import p067D1.C0767v;
import p215K2.InterfaceC3125i;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4315j;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.C18311f;
import p660gk.AbstractC18808c;
import p679hi.InterfaceC18961a;
import p712ja.C19368B0;
import p712ja.C19370C0;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0004\b\u0016\u0010\u0010R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR+\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R/\u0010-\u001a\u0004\u0018\u00010'2\b\u0010\u001f\u001a\u0004\u0018\u00010'8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u00178\u0006¢\u0006\f\n\u0004\b2\u0010\u0019\u001a\u0004\b3\u0010\u001bR.\u00105\u001a\u0004\u0018\u00010\u00072\b\u00104\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006="}, m26487d2 = {"Lcom/apple/android/music/common/NavTabsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "", "map", "Lcom/apple/android/music/common/y;", "parseBottomTab", "(Ljava/util/Map;)Lcom/apple/android/music/common/y;", "", "tabsList", "", "persistLastSeenBottomTabs", "(Ljava/util/List;)V", "getTabs", "()V", "getPreviousTopLevelNavDestinations", "()Ljava/util/List;", "destinations", "setPreviousTopLevelNavDestinations", "Landroidx/lifecycle/H;", "getBottomTabsLiveData", "Landroidx/lifecycle/H;", "getGetBottomTabsLiveData", "()Landroidx/lifecycle/H;", "previousTopLevelNavDestinations", "Ljava/util/List;", "Lcom/apple/android/music/common/z;", "<set-?>", "selectedTab$delegate", "Lz0/t0;", "getSelectedTab", "()Lcom/apple/android/music/common/z;", "setSelectedTab", "(Lcom/apple/android/music/common/z;)V", "selectedTab", "Lm1/A;", "topNavTabsCoordinates$delegate", "getTopNavTabsCoordinates", "()Lm1/A;", "setTopNavTabsCoordinates", "(Lm1/A;)V", "topNavTabsCoordinates", "Landroidx/lifecycle/MutableLiveData;", "", "isLastSeenBottomTabRetrieved", "Landroidx/lifecycle/MutableLiveData;", "liveIsLastSeenBottomTabRetrieved", "getLiveIsLastSeenBottomTabRetrieved", "value", "lastSeenBottomTabIdentifier", "Ljava/lang/String;", "getLastSeenBottomTabIdentifier", "()Ljava/lang/String;", "setLastSeenBottomTabIdentifier", "(Ljava/lang/String;)V", "Companion", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NavTabsViewModel extends AndroidViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final EnumC12179z DEFAULT_START_TAB = EnumC12179z.NEW;
    private static final long GET_BAG_TIMEOUT_MILLIS = 3000;
    private static final long RETRIEVE_PREF_TIMEOUT_MILLIS = 100;
    private static final String TAG = "NavTabsViewModel";
    private final AbstractC9138H<List<C12177y>> getBottomTabsLiveData;
    private final MutableLiveData<Boolean> isLastSeenBottomTabRetrieved;
    private String lastSeenBottomTabIdentifier;
    private final AbstractC9138H<Boolean> liveIsLastSeenBottomTabRetrieved;
    private List<C12177y> previousTopLevelNavDestinations;

    /* JADX INFO: renamed from: selectedTab$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 selectedTab;

    /* JADX INFO: renamed from: topNavTabsCoordinates$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 topNavTabsCoordinates;

    /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$1", m24904f = "NavTabsViewModel.kt", m24905l = {92}, m24906m = "invokeSuspend")
    public static final class C11553a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41759a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Application f41761c;

        /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$1$1", m24904f = "NavTabsViewModel.kt", m24905l = {96}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public NavTabsViewModel f41762a;

            /* JADX INFO: renamed from: b */
            public int f41763b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ NavTabsViewModel f41764c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Application f41765d;

            /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26152a implements InterfaceC4864g<String> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4864g f41766a;

                /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static final class C26153a<T> implements InterfaceC4866h {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4866h f41767a;

                    /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$1$1$invokeSuspend$$inlined$map$1$2", m24904f = "NavTabsViewModel.kt", m24905l = {50}, m24906m = "emit")
                    public static final class C26154a extends AbstractC18775c {

                        /* JADX INFO: renamed from: a */
                        public /* synthetic */ Object f41768a;

                        /* JADX INFO: renamed from: b */
                        public int f41769b;

                        public C26154a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // gi.AbstractC18773a
                        public final Object invokeSuspend(Object obj) {
                            this.f41768a = obj;
                            this.f41769b |= Integer.MIN_VALUE;
                            return C26153a.this.emit(null, this);
                        }
                    }

                    public C26153a(InterfaceC4866h interfaceC4866h) {
                        this.f41767a = interfaceC4866h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p355Qj.InterfaceC4866h
                    public final Object emit(Object obj, Continuation continuation) {
                        C26154a c26154a;
                        if (continuation instanceof C26154a) {
                            c26154a = (C26154a) continuation;
                            int i10 = c26154a.f41769b;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c26154a.f41769b = i10 - Integer.MIN_VALUE;
                            } else {
                                c26154a = new C26154a(continuation);
                            }
                        } else {
                            c26154a = new C26154a(continuation);
                        }
                        Object obj2 = c26154a.f41768a;
                        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        int i11 = c26154a.f41769b;
                        if (i11 == 0) {
                            C8541r.m11034b(obj2);
                            Object objMo6534c = ((AbstractC4310e) obj).mo6534c(C19368B0.f61973a);
                            c26154a.f41769b = 1;
                            if (this.f41767a.emit(objMo6534c, c26154a) == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj2);
                        }
                        return Unit.f64582a;
                    }
                }

                public C26152a(InterfaceC4864g interfaceC4864g) {
                    this.f41766a = interfaceC4864g;
                }

                @Override // p355Qj.InterfaceC4864g
                public final Object collect(InterfaceC4866h<? super String> interfaceC4866h, Continuation continuation) {
                    Object objCollect = this.f41766a.collect(new C26153a(interfaceC4866h), continuation);
                    return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NavTabsViewModel navTabsViewModel, Application application, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41764c = navTabsViewModel;
                this.f41765d = application;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41764c, this.f41765d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                NavTabsViewModel navTabsViewModel;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f41763b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Context applicationContext = this.f41765d.getApplicationContext();
                    C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                    C26152a c26152a = new C26152a(C19370C0.m25675a(applicationContext).getData());
                    NavTabsViewModel navTabsViewModel2 = this.f41764c;
                    this.f41762a = navTabsViewModel2;
                    this.f41763b = 1;
                    Object objM16694x = C12947Q0.m16694x(c26152a, this);
                    if (objM16694x == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM16694x;
                    navTabsViewModel = navTabsViewModel2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    navTabsViewModel = this.f41762a;
                    C8541r.m11034b(obj);
                }
                String str = (String) obj;
                if (str == null) {
                    str = "";
                }
                navTabsViewModel.setLastSeenBottomTabIdentifier(str);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11553a(Application application, Continuation<? super C11553a> continuation) {
            super(2, continuation);
            this.f41761c = application;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavTabsViewModel.this.new C11553a(this.f41761c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11553a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41759a;
            NavTabsViewModel navTabsViewModel = NavTabsViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = new a(navTabsViewModel, this.f41761c, null);
                    this.f41759a = 1;
                    if (C4076S0.m6183b(NavTabsViewModel.RETRIEVE_PREF_TIMEOUT_MILLIS, aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (C4073Q0 unused) {
                String unused2 = NavTabsViewModel.TAG;
                NavTabsViewModel.INSTANCE.getClass();
                Objects.toString(NavTabsViewModel.DEFAULT_START_TAB);
                navTabsViewModel.setLastSeenBottomTabIdentifier(NavTabsViewModel.DEFAULT_START_TAB.name());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$getTabs$1", m24904f = "NavTabsViewModel.kt", m24905l = {115, 134}, m24906m = "invokeSuspend")
    public static final class C11555c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41771a;

        /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$getTabs$1$1", m24904f = "NavTabsViewModel.kt", m24905l = {C13449BR.displayTextTitle}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f41773a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ NavTabsViewModel f41774b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NavTabsViewModel navTabsViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41774b = navTabsViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41774b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Exception {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f41773a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C20307b c20307bM1394e = C0767v.m1394e();
                    this.f41773a = 1;
                    obj = C20307b.m26789b(c20307bM1394e, null, this, 3);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                ArrayList arrayList = (ArrayList) ((Bag) obj).valueFromPath((Object) null, "musicTabs/subscriber");
                ArrayList arrayList2 = new ArrayList();
                NavTabsViewModel navTabsViewModel = this.f41774b;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C12177y bottomTab = navTabsViewModel.parseBottomTab((Map) it.next());
                        if (bottomTab != null) {
                            arrayList2.add(bottomTab);
                        }
                    }
                }
                navTabsViewModel.persistLastSeenBottomTabs(arrayList2);
                C15564i c15564i = C15564i.f52666a;
                AbstractC9138H<List<C12177y>> getBottomTabsLiveData = navTabsViewModel.getGetBottomTabsLiveData();
                c15564i.getClass();
                C15564i.m19413B(getBottomTabsLiveData, arrayList2);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<String> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4864g f41775a;

            /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$c$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f41776a;

                /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$getTabs$1$invokeSuspend$$inlined$map$1$2", m24904f = "NavTabsViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26155a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f41777a;

                    /* JADX INFO: renamed from: b */
                    public int f41778b;

                    public C26155a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f41777a = obj;
                        this.f41778b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f41776a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26155a c26155a;
                    if (continuation instanceof C26155a) {
                        c26155a = (C26155a) continuation;
                        int i10 = c26155a.f41778b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26155a.f41778b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26155a = new C26155a(continuation);
                        }
                    } else {
                        c26155a = new C26155a(continuation);
                    }
                    Object obj2 = c26155a.f41777a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26155a.f41778b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        Object objMo6534c = ((AbstractC4310e) obj).mo6534c(C19368B0.f61974b);
                        c26155a.f41778b = 1;
                        if (this.f41776a.emit(objMo6534c, c26155a) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4864g interfaceC4864g) {
                this.f41775a = interfaceC4864g;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super String> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f41775a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        public C11555c(Continuation<? super C11555c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavTabsViewModel.this.new C11555c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11555c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        
            if (r10 == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (r11 == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v14 */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List list;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41771a;
            NavTabsViewModel navTabsViewModel = NavTabsViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = new a(navTabsViewModel, null);
                    this.f41771a = 1;
                    Object objM6183b = C4076S0.m6183b(NavTabsViewModel.GET_BAG_TIMEOUT_MILLIS, aVar, this);
                    this = objM6183b;
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                        String str = (String) obj;
                        if (str != null) {
                            AbstractC18808c.a aVar2 = AbstractC18808c.f60459d;
                            aVar2.getClass();
                            list = (List) aVar2.m25051b(new C18545e(C12177y.Companion.serializer()), str);
                            String unused = NavTabsViewModel.TAG;
                            C10083v.m14454j0(list, null, null, null, null, 63);
                        } else {
                            InterfaceC18961a<EnumC12179z> interfaceC18961aM16204a = EnumC12179z.m16204a();
                            ArrayList arrayList = new ArrayList(C10077p.m14397A(interfaceC18961aM16204a, 10));
                            Iterator<EnumC12179z> it = interfaceC18961aM16204a.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new C12177y(it.next(), null));
                            }
                            String unused2 = NavTabsViewModel.TAG;
                            C10083v.m14454j0(arrayList, null, null, null, null, 63);
                            list = arrayList;
                        }
                        C15564i c15564i = C15564i.f52666a;
                        AbstractC9138H<List<C12177y>> getBottomTabsLiveData = navTabsViewModel.getGetBottomTabsLiveData();
                        c15564i.getClass();
                        C15564i.m19413B(getBottomTabsLiveData, list);
                        return Unit.f64582a;
                    }
                    C8541r.m11034b(obj);
                    this = this;
                }
            } catch (Exception e10) {
                String unused3 = NavTabsViewModel.TAG;
                e10.getMessage();
                Context applicationContext = navTabsViewModel.getApplication().getApplicationContext();
                C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                b bVar = new b(C19370C0.m25675a(applicationContext).getData());
                this.f41771a = 2;
                obj = C12947Q0.m16694x(bVar, this);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$persistLastSeenBottomTabs$1", m24904f = "NavTabsViewModel.kt", m24905l = {C13449BR.iconDrawable}, m24906m = "invokeSuspend")
    public static final class C11556d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41780a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List<C12177y> f41782c;

        /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.NavTabsViewModel$persistLastSeenBottomTabs$1$1", m24904f = "NavTabsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f41783a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ List<C12177y> f41784b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<C12177y> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41784b = list;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f41784b, continuation);
                aVar.f41783a = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
                return ((a) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C4306a c4306a = (C4306a) this.f41783a;
                AbstractC4310e.a<String> aVar = C19368B0.f61974b;
                AbstractC18808c.a aVar2 = AbstractC18808c.f60459d;
                aVar2.getClass();
                c4306a.m6537h(aVar, aVar2.m25053d(new C18545e(C12177y.Companion.serializer()), this.f41784b));
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11556d(List<C12177y> list, Continuation<? super C11556d> continuation) {
            super(2, continuation);
            this.f41782c = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavTabsViewModel.this.new C11556d(this.f41782c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11556d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41780a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Context applicationContext = NavTabsViewModel.this.getApplication().getApplicationContext();
                C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                InterfaceC3125i<AbstractC4310e> interfaceC3125iM25675a = C19370C0.m25675a(applicationContext);
                a aVar = new a(this.f41782c, null);
                this.f41780a = 1;
                if (C4315j.m6551f(interfaceC3125iM25675a, aVar, this) == enumC18475a) {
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
    public NavTabsViewModel(Application application) throws Throwable {
        super(application);
        C19981l.m26525g(application, "application");
        this.getBottomTabsLiveData = new MutableLiveData();
        this.selectedTab = C0558f.m1093h(DEFAULT_START_TAB);
        this.topNavTabsCoordinates = C0558f.m1093h(null);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.isLastSeenBottomTabRetrieved = mutableLiveData;
        this.liveIsLastSeenBottomTabRetrieved = mutableLiveData;
        C4101g.m6222d(C18311f.f58862a, new C11553a(application, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C12177y parseBottomTab(Map<String, String> map) {
        String str = map.get("id");
        EnumC12179z enumC12179z = null;
        if (str == null) {
            return null;
        }
        EnumC12179z.Companion.getClass();
        for (EnumC12179z enumC12179z2 : EnumC12179z.m16204a()) {
            if (C19981l.m26521c(enumC12179z2.m16208o(), str)) {
                enumC12179z = enumC12179z2;
                break;
            }
        }
        return new C12177y(enumC12179z, map.get("url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistLastSeenBottomTabs(List<C12177y> tabsList) {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11556d(tabsList, null), 3);
    }

    public final AbstractC9138H<List<C12177y>> getGetBottomTabsLiveData() {
        return this.getBottomTabsLiveData;
    }

    public final String getLastSeenBottomTabIdentifier() {
        String str = this.lastSeenBottomTabIdentifier;
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.lastSeenBottomTabIdentifier;
    }

    public final AbstractC9138H<Boolean> getLiveIsLastSeenBottomTabRetrieved() {
        return this.liveIsLastSeenBottomTabRetrieved;
    }

    public final List<C12177y> getPreviousTopLevelNavDestinations() {
        return this.previousTopLevelNavDestinations;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EnumC12179z getSelectedTab() {
        return (EnumC12179z) this.selectedTab.getValue();
    }

    public final void getTabs() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11555c(null), 2);
    }

    public final InterfaceC20458A getTopNavTabsCoordinates() {
        return (InterfaceC20458A) this.topNavTabsCoordinates.getValue();
    }

    public final void setLastSeenBottomTabIdentifier(String str) {
        this.lastSeenBottomTabIdentifier = str;
        boolean z10 = str != null;
        if (Boolean.valueOf(z10).equals(this.isLastSeenBottomTabRetrieved.getValue())) {
            return;
        }
        ExtensionsKt.m19318x(this.isLastSeenBottomTabRetrieved, Boolean.valueOf(z10));
    }

    public final void setPreviousTopLevelNavDestinations(List<C12177y> destinations) {
        C19981l.m26525g(destinations, "destinations");
        this.previousTopLevelNavDestinations = destinations;
    }

    public final void setSelectedTab(EnumC12179z enumC12179z) {
        C19981l.m26525g(enumC12179z, "<set-?>");
        this.selectedTab.setValue(enumC12179z);
    }

    public final void setTopNavTabsCoordinates(InterfaceC20458A interfaceC20458A) {
        this.topNavTabsCoordinates.setValue(interfaceC20458A);
    }
}
