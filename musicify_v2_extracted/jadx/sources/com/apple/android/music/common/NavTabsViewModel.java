package com.apple.android.music.common;

import K2.InterfaceC1581i;
import Nj.C1699g;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.util.MimeTypes;
import fk.C4962e;
import gk.AbstractC5005c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0004\b\u0016\u0010\u0010R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR+\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R/\u0010-\u001a\u0004\u0018\u00010'2\b\u0010\u001f\u001a\u0004\u0018\u00010'8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u00178\u0006¢\u0006\f\n\u0004\b2\u0010\u0019\u001a\u0004\b3\u0010\u001bR.\u00105\u001a\u0004\u0018\u00010\u00072\b\u00104\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/apple/android/music/common/NavTabsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "", "map", "Lcom/apple/android/music/common/y;", "parseBottomTab", "(Ljava/util/Map;)Lcom/apple/android/music/common/y;", "", "tabsList", "", "persistLastSeenBottomTabs", "(Ljava/util/List;)V", "getTabs", "()V", "getPreviousTopLevelNavDestinations", "()Ljava/util/List;", "destinations", "setPreviousTopLevelNavDestinations", "Landroidx/lifecycle/H;", "getBottomTabsLiveData", "Landroidx/lifecycle/H;", "getGetBottomTabsLiveData", "()Landroidx/lifecycle/H;", "previousTopLevelNavDestinations", "Ljava/util/List;", "Lcom/apple/android/music/common/z;", "<set-?>", "selectedTab$delegate", "Lz0/t0;", "getSelectedTab", "()Lcom/apple/android/music/common/z;", "setSelectedTab", "(Lcom/apple/android/music/common/z;)V", "selectedTab", "Lm1/A;", "topNavTabsCoordinates$delegate", "getTopNavTabsCoordinates", "()Lm1/A;", "setTopNavTabsCoordinates", "(Lm1/A;)V", "topNavTabsCoordinates", "Landroidx/lifecycle/MutableLiveData;", "", "isLastSeenBottomTabRetrieved", "Landroidx/lifecycle/MutableLiveData;", "liveIsLastSeenBottomTabRetrieved", "getLiveIsLastSeenBottomTabRetrieved", "value", "lastSeenBottomTabIdentifier", "Ljava/lang/String;", "getLastSeenBottomTabIdentifier", "()Ljava/lang/String;", "setLastSeenBottomTabIdentifier", "(Ljava/lang/String;)V", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NavTabsViewModel extends AndroidViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final EnumC3570z DEFAULT_START_TAB = EnumC3570z.NEW;
    private static final long GET_BAG_TIMEOUT_MILLIS = 3000;
    private static final long RETRIEVE_PREF_TIMEOUT_MILLIS = 100;
    private static final String TAG = "NavTabsViewModel";
    private final androidx.lifecycle.H<List<C3569y>> getBottomTabsLiveData;
    private final MutableLiveData<Boolean> isLastSeenBottomTabRetrieved;
    private String lastSeenBottomTabIdentifier;
    private final androidx.lifecycle.H<Boolean> liveIsLastSeenBottomTabRetrieved;
    private List<C3569y> previousTopLevelNavDestinations;

    /* JADX INFO: renamed from: selectedTab$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 selectedTab;

    /* JADX INFO: renamed from: topNavTabsCoordinates$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 topNavTabsCoordinates;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$1", f = "NavTabsViewModel.kt", l = {92}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40573a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Application f40575c;

        /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$1$1", f = "NavTabsViewModel.kt", l = {96}, m = "invokeSuspend")
        public static final class C0487a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public NavTabsViewModel f40576a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f40577b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ NavTabsViewModel f40578c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Application f40579d;

            /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0488a implements InterfaceC1832g<String> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1832g f40580a;

                /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static final class C0489a<T> implements InterfaceC1833h {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ InterfaceC1833h f40581a;

                    /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$a$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$1$1$invokeSuspend$$inlined$map$1$2", f = "NavTabsViewModel.kt", l = {50}, m = "emit")
                    public static final class C0490a extends p150gi.c {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public /* synthetic */ Object f40582a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public int f40583b;

                        public C0490a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // p150gi.a
                        public final Object invokeSuspend(Object obj) {
                            this.f40582a = obj;
                            this.f40583b |= Integer.MIN_VALUE;
                            return C0489a.this.emit(null, this);
                        }
                    }

                    public C0489a(InterfaceC1833h interfaceC1833h) {
                        this.f40581a = interfaceC1833h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // Qj.InterfaceC1833h
                    public final Object emit(Object obj, Continuation continuation) {
                        C0490a c0490a;
                        if (continuation instanceof C0490a) {
                            c0490a = (C0490a) continuation;
                            int i10 = c0490a.f40583b;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c0490a.f40583b = i10 - Integer.MIN_VALUE;
                            } else {
                                c0490a = new C0490a(continuation);
                            }
                        } else {
                            c0490a = new C0490a(continuation);
                        }
                        Object obj2 = c0490a.f40582a;
                        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                        int i11 = c0490a.f40583b;
                        if (i11 == 0) {
                            p020ai.r.b(obj2);
                            Object objC = ((O2.e) obj).c(p202ja.B0.f60400a);
                            c0490a.f40583b = 1;
                            if (this.f40581a.emit(objC, c0490a) == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p020ai.r.b(obj2);
                        }
                        return Unit.f62964a;
                    }
                }

                public C0488a(InterfaceC1832g interfaceC1832g) {
                    this.f40580a = interfaceC1832g;
                }

                @Override // Qj.InterfaceC1832g
                public final Object collect(InterfaceC1833h<? super String> interfaceC1833h, Continuation continuation) {
                    Object objCollect = this.f40580a.collect(new C0489a(interfaceC1833h), continuation);
                    return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0487a(NavTabsViewModel navTabsViewModel, Application application, Continuation<? super C0487a> continuation) {
                super(2, continuation);
                this.f40578c = navTabsViewModel;
                this.f40579d = application;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0487a(this.f40578c, this.f40579d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0487a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                NavTabsViewModel navTabsViewModel;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f40577b;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    Context applicationContext = this.f40579d.getApplicationContext();
                    kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
                    C0488a c0488a = new C0488a(p202ja.C0.a(applicationContext).getData());
                    NavTabsViewModel navTabsViewModel2 = this.f40578c;
                    this.f40576a = navTabsViewModel2;
                    this.f40577b = 1;
                    Object objX = com.apple.android.music.library3.Q0.x(c0488a, this);
                    if (objX == aVar) {
                        return aVar;
                    }
                    obj = objX;
                    navTabsViewModel = navTabsViewModel2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    navTabsViewModel = this.f40576a;
                    p020ai.r.b(obj);
                }
                String str = (String) obj;
                if (str == null) {
                    str = "";
                }
                navTabsViewModel.setLastSeenBottomTabIdentifier(str);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Application application, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40575c = application;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavTabsViewModel.this.new a(this.f40575c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40573a;
            NavTabsViewModel navTabsViewModel = NavTabsViewModel.this;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    C0487a c0487a = new C0487a(navTabsViewModel, this.f40575c, null);
                    this.f40573a = 1;
                    if (Nj.S0.b(NavTabsViewModel.RETRIEVE_PREF_TIMEOUT_MILLIS, c0487a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
            } catch (Nj.Q0 unused) {
                String unused2 = NavTabsViewModel.TAG;
                NavTabsViewModel.INSTANCE.getClass();
                Objects.toString(NavTabsViewModel.DEFAULT_START_TAB);
                navTabsViewModel.setLastSeenBottomTabIdentifier(NavTabsViewModel.DEFAULT_START_TAB.name());
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$getTabs$1", f = "NavTabsViewModel.kt", l = {115, 134}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40585a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$getTabs$1$1", f = "NavTabsViewModel.kt", l = {BR.displayTextTitle}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f40587a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ NavTabsViewModel f40588b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NavTabsViewModel navTabsViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40588b = navTabsViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40588b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Exception {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f40587a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p243lb.b bVarE = D1.v.e();
                    this.f40587a = 1;
                    obj = p243lb.b.b(bVarE, null, this, 3);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                ArrayList arrayList = (ArrayList) ((Bag) obj).valueFromPath((Object) null, "musicTabs/subscriber");
                ArrayList arrayList2 = new ArrayList();
                NavTabsViewModel navTabsViewModel = this.f40588b;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C3569y bottomTab = navTabsViewModel.parseBottomTab((Map) it.next());
                        if (bottomTab != null) {
                            arrayList2.add(bottomTab);
                        }
                    }
                }
                navTabsViewModel.persistLastSeenBottomTabs(arrayList2);
                C4153i c4153i = C4153i.f51285a;
                androidx.lifecycle.H<List<C3569y>> getBottomTabsLiveData = navTabsViewModel.getGetBottomTabsLiveData();
                c4153i.getClass();
                C4153i.B(getBottomTabsLiveData, arrayList2);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<String> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g f40589a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f40590a;

                /* JADX INFO: renamed from: com.apple.android.music.common.NavTabsViewModel$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$getTabs$1$invokeSuspend$$inlined$map$1$2", f = "NavTabsViewModel.kt", l = {50}, m = "emit")
                public static final class C0491a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f40591a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f40592b;

                    public C0491a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40591a = obj;
                        this.f40592b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC1833h interfaceC1833h) {
                    this.f40590a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0491a c0491a;
                    if (continuation instanceof C0491a) {
                        c0491a = (C0491a) continuation;
                        int i10 = c0491a.f40592b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0491a.f40592b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0491a = new C0491a(continuation);
                        }
                    } else {
                        c0491a = new C0491a(continuation);
                    }
                    Object obj2 = c0491a.f40591a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0491a.f40592b;
                    if (i11 == 0) {
                        p020ai.r.b(obj2);
                        Object objC = ((O2.e) obj).c(p202ja.B0.f60401b);
                        c0491a.f40592b = 1;
                        if (this.f40590a.emit(objC, c0491a) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(InterfaceC1832g interfaceC1832g) {
                this.f40589a = interfaceC1832g;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super String> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f40589a.collect(new a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavTabsViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.NavTabsViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$persistLastSeenBottomTabs$1", f = "NavTabsViewModel.kt", l = {BR.iconDrawable}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40594a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<C3569y> f40596c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.NavTabsViewModel$persistLastSeenBottomTabs$1$1", f = "NavTabsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<O2.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f40597a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ List<C3569y> f40598b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<C3569y> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40598b = list;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f40598b, continuation);
                aVar.f40597a = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
                return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                O2.a aVar2 = (O2.a) this.f40597a;
                O2.e.a<String> aVar3 = p202ja.B0.f60401b;
                AbstractC5005c.a aVar4 = AbstractC5005c.f58899d;
                aVar4.getClass();
                aVar2.h(aVar3, aVar4.d(new C4962e(C3569y.Companion.serializer()), this.f40598b));
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<C3569y> list, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f40596c = list;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavTabsViewModel.this.new d(this.f40596c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40594a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Context applicationContext = NavTabsViewModel.this.getApplication().getApplicationContext();
                kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
                InterfaceC1581i<O2.e> interfaceC1581iA = p202ja.C0.a(applicationContext);
                a aVar2 = new a(this.f40596c, null);
                this.f40594a = 1;
                if (O2.j.f(interfaceC1581iA, aVar2, this) == aVar) {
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
    public NavTabsViewModel(Application application) throws Throwable {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.getBottomTabsLiveData = new MutableLiveData();
        this.selectedTab = C4.f.h(DEFAULT_START_TAB);
        this.topNavTabsCoordinates = C4.f.h(null);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.isLastSeenBottomTabRetrieved = mutableLiveData;
        this.liveIsLastSeenBottomTabRetrieved = mutableLiveData;
        C1699g.d(p108ei.f.f57341a, new a(application, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3569y parseBottomTab(Map<String, String> map) {
        String str = map.get("id");
        EnumC3570z enumC3570z = null;
        if (str == null) {
            return null;
        }
        EnumC3570z.Companion.getClass();
        for (EnumC3570z enumC3570z2 : EnumC3570z.a()) {
            if (kotlin.jvm.internal.l.c(enumC3570z2.o(), str)) {
                enumC3570z = enumC3570z2;
                break;
            }
        }
        return new C3569y(enumC3570z, map.get("url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistLastSeenBottomTabs(List<C3569y> tabsList) {
        C1699g.c(androidx.lifecycle.c0.a(this), null, null, new d(tabsList, null), 3);
    }

    public final androidx.lifecycle.H<List<C3569y>> getGetBottomTabsLiveData() {
        return this.getBottomTabsLiveData;
    }

    public final String getLastSeenBottomTabIdentifier() {
        String str = this.lastSeenBottomTabIdentifier;
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.lastSeenBottomTabIdentifier;
    }

    public final androidx.lifecycle.H<Boolean> getLiveIsLastSeenBottomTabRetrieved() {
        return this.liveIsLastSeenBottomTabRetrieved;
    }

    public final List<C3569y> getPreviousTopLevelNavDestinations() {
        return this.previousTopLevelNavDestinations;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EnumC3570z getSelectedTab() {
        return (EnumC3570z) this.selectedTab.getValue();
    }

    public final void getTabs() {
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new c(null), 2);
    }

    public final p252m1.A getTopNavTabsCoordinates() {
        return (p252m1.A) this.topNavTabsCoordinates.getValue();
    }

    public final void setLastSeenBottomTabIdentifier(String str) {
        this.lastSeenBottomTabIdentifier = str;
        boolean z10 = str != null;
        if (Boolean.valueOf(z10).equals(this.isLastSeenBottomTabRetrieved.getValue())) {
            return;
        }
        ExtensionsKt.x(this.isLastSeenBottomTabRetrieved, Boolean.valueOf(z10));
    }

    public final void setPreviousTopLevelNavDestinations(List<C3569y> destinations) {
        kotlin.jvm.internal.l.g(destinations, "destinations");
        this.previousTopLevelNavDestinations = destinations;
    }

    public final void setSelectedTab(EnumC3570z enumC3570z) {
        kotlin.jvm.internal.l.g(enumC3570z, "<set-?>");
        this.selectedTab.setValue(enumC3570z);
    }

    public final void setTopNavTabsCoordinates(p252m1.A a10) {
        this.topNavTabsCoordinates.setValue(a10);
    }
}
