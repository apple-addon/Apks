package p534Zg;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19995z;
import p104Eg.C1097b;
import p215K2.C3111b;
import p215K2.InterfaceC3125i;
import p236L2.C3441b;
import p276N2.C3806c;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4311f;
import p296O2.C4313h;
import p296O2.C4315j;
import p355Qj.C4902z;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import se.C23192f;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Zg.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8337u implements InterfaceC8336t {

    /* JADX INFO: renamed from: e */
    public static final c f28949e = new c();

    /* JADX INFO: renamed from: f */
    public static final C3806c f28950f = C1097b.m1805e(C8335s.f28947a, new C3441b(b.f28958a), null, 12);

    /* JADX INFO: renamed from: a */
    public final Context f28951a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f28952b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<C8329m> f28953c;

    /* JADX INFO: renamed from: d */
    public final f f28954d;

    /* JADX INFO: renamed from: Zg.u$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionDatastoreImpl$1", m24904f = "SessionDatastore.kt", m24905l = {82}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f28955a;

        /* JADX INFO: renamed from: Zg.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26081a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C8337u f28957a;

            public C26081a(C8337u c8337u) {
                this.f28957a = c8337u;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f28957a.f28953c.set((C8329m) obj);
                return Unit.f64582a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C8337u.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f28955a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C8337u c8337u = C8337u.this;
                f fVar = c8337u.f28954d;
                C26081a c26081a = new C26081a(c8337u);
                this.f28955a = 1;
                if (fVar.collect(c26081a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: Zg.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<C3111b, AbstractC4310e> {

        /* JADX INFO: renamed from: a */
        public static final b f28958a = new b(1);

        @Override // p803oi.InterfaceC21233l
        public final AbstractC4310e invoke(C3111b c3111b) {
            C3111b ex = c3111b;
            C19981l.m26525g(ex, "ex");
            if (Build.VERSION.SDK_INT >= 33) {
                C19981l.m26524f(Process.myProcessName(), "myProcessName()");
            } else if (Application.getProcessName() == null) {
                C23192f.m29490a();
            }
            return C4311f.m6541a();
        }
    }

    /* JADX INFO: renamed from: Zg.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f28959a = {C19965G.f64588a.mo26500h(new C19995z("dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", c.class))};
    }

    /* JADX INFO: renamed from: Zg.u$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final AbstractC4310e.a<String> f28960a = C4313h.m6545d("session_id");
    }

    /* JADX INFO: renamed from: Zg.u$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionDatastoreImpl$firebaseSessionDataFlow$1", m24904f = "SessionDatastore.kt", m24905l = {76}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AbstractC4310e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f28961a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f28962b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AbstractC4310e> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            e eVar = new e(3, continuation);
            eVar.f28962b = interfaceC4866h;
            return eVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f28961a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f28962b;
                C4306a c4306aM6541a = C4311f.m6541a();
                this.f28962b = null;
                this.f28961a = 1;
                if (interfaceC4866h.emit(c4306aM6541a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: Zg.u$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC4864g<C8329m> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4902z f28963a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8337u f28964b;

        /* JADX INFO: renamed from: Zg.u$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f28965a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8337u f28966b;

            /* JADX INFO: renamed from: Zg.u$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2", m24904f = "SessionDatastore.kt", m24905l = {C13449BR.isExplicit}, m24906m = "emit")
            public static final class C26082a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f28967a;

                /* JADX INFO: renamed from: b */
                public int f28968b;

                public C26082a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f28967a = obj;
                    this.f28968b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h, C8337u c8337u) {
                this.f28965a = interfaceC4866h;
                this.f28966b = c8337u;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26082a c26082a;
                if (continuation instanceof C26082a) {
                    c26082a = (C26082a) continuation;
                    int i10 = c26082a.f28968b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26082a.f28968b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26082a = new C26082a(continuation);
                    }
                } else {
                    c26082a = new C26082a(continuation);
                }
                Object obj2 = c26082a.f28967a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26082a.f28968b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    c cVar = C8337u.f28949e;
                    this.f28966b.getClass();
                    C8329m c8329m = new C8329m((String) ((AbstractC4310e) obj).mo6534c(d.f28960a));
                    c26082a.f28968b = 1;
                    if (this.f28965a.emit(c8329m, c26082a) == enumC18475a) {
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

        public f(C4902z c4902z, C8337u c8337u) {
            this.f28963a = c4902z;
            this.f28964b = c8337u;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super C8329m> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f28963a.collect(new a(interfaceC4866h, this.f28964b), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Zg.u$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1", m24904f = "SessionDatastore.kt", m24905l = {89}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f28970a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f28972c;

        /* JADX INFO: renamed from: Zg.u$g$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1$1", m24904f = "SessionDatastore.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f28973a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f28974b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f28974b = str;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f28974b, continuation);
                aVar.f28973a = obj;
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
                C4306a c4306a = (C4306a) this.f28973a;
                AbstractC4310e.a<String> aVar = d.f28960a;
                c4306a.m6537h(d.f28960a, this.f28974b);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f28972c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C8337u.this.new g(this.f28972c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f28970a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    c cVar = C8337u.f28949e;
                    Context context = C8337u.this.f28951a;
                    cVar.getClass();
                    InterfaceC3125i interfaceC3125i = (InterfaceC3125i) C8337u.f28950f.m5777a(context, c.f28959a[0]);
                    a aVar = new a(this.f28972c, null);
                    this.f28970a = 1;
                    if (C4315j.m6551f(interfaceC3125i, aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (IOException e10) {
                e10.toString();
            }
            return Unit.f64582a;
        }
    }

    public C8337u(Context context, InterfaceC18310e interfaceC18310e) {
        C19981l.m26525g(context, "context");
        this.f28951a = context;
        this.f28952b = interfaceC18310e;
        this.f28953c = new AtomicReference<>();
        f28949e.getClass();
        this.f28954d = new f(new C4902z(((InterfaceC3125i) f28950f.m5777a(context, c.f28959a[0])).getData(), new e(3, null)), this);
        C4101g.m6221c(C4054H.m6142a(interfaceC18310e), null, null, new a(null), 3);
    }

    @Override // p534Zg.InterfaceC8336t
    /* JADX INFO: renamed from: a */
    public final String mo10866a() {
        C8329m c8329m = this.f28953c.get();
        if (c8329m != null) {
            return c8329m.f28935a;
        }
        return null;
    }

    @Override // p534Zg.InterfaceC8336t
    /* JADX INFO: renamed from: b */
    public final void mo10867b(String sessionId) {
        C19981l.m26525g(sessionId, "sessionId");
        C4101g.m6221c(C4054H.m6142a(this.f28952b), null, null, new g(sessionId, null), 3);
    }
}
