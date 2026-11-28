package p712ja;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15497H;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p215K2.InterfaceC3125i;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4311f;
import p296O2.C4315j;
import p355Qj.C4902z;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: ja.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19374E0 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f61990b = 0;

    /* JADX INFO: renamed from: a */
    public final InterfaceC3125i<AbstractC4310e> f61991a;

    /* JADX INFO: renamed from: ja.E0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$editPreferencesAsync$1", m24904f = "PreferencesManager.kt", m24905l = {C13449BR.hasProfile}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f61992a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f61994c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21237p<? super C4306a, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f61994c = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C19374E0.this.new a(this.f61994c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61992a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f61992a = 1;
                if (C19374E0.m25676a(C19374E0.this, this.f61994c, this) == enumC18475a) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ja.E0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4864g<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4902z f61995a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC4310e.a f61996b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f61997c;

        /* JADX INFO: renamed from: ja.E0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f61998a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC4310e.a f61999b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Object f62000c;

            /* JADX INFO: renamed from: ja.E0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$getPreference$$inlined$map$1$2", m24904f = "PreferencesManager.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26230a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f62001a;

                /* JADX INFO: renamed from: b */
                public int f62002b;

                public C26230a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f62001a = obj;
                    this.f62002b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h, AbstractC4310e.a aVar, Object obj) {
                this.f61998a = interfaceC4866h;
                this.f61999b = aVar;
                this.f62000c = obj;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26230a c26230a;
                if (continuation instanceof C26230a) {
                    c26230a = (C26230a) continuation;
                    int i10 = c26230a.f62002b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26230a.f62002b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26230a = new C26230a(continuation);
                    }
                } else {
                    c26230a = new C26230a(continuation);
                }
                Object obj2 = c26230a.f62001a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26230a.f62002b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    Object objMo6534c = ((AbstractC4310e) obj).mo6534c(this.f61999b);
                    if (objMo6534c == null) {
                        objMo6534c = this.f62000c;
                    }
                    c26230a.f62002b = 1;
                    if (this.f61998a.emit(objMo6534c, c26230a) == enumC18475a) {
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

        public b(C4902z c4902z, AbstractC4310e.a aVar, Object obj) {
            this.f61995a = c4902z;
            this.f61996b = aVar;
            this.f61997c = obj;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f61995a.collect(new a(interfaceC4866h, this.f61996b, this.f61997c), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: ja.E0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$getPreference$1", m24904f = "PreferencesManager.kt", m24905l = {C13449BR.highlightScale}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AbstractC4310e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62004a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f62005b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Throwable f62006c;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AbstractC4310e> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            c cVar = new c(3, continuation);
            cVar.f62005b = interfaceC4866h;
            cVar.f62006c = th2;
            return cVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62004a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f62005b;
                this.f62006c.getMessage();
                C4306a c4306aM6541a = C4311f.m6541a();
                this.f62005b = null;
                this.f62004a = 1;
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ja.E0$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$getPreferenceBlocking$1", m24904f = "PreferencesManager.kt", m24905l = {192}, m24906m = "invokeSuspend")
    public static final class d<T> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62007a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC4310e.a<T> f62009c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ T f62010d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC4310e.a<T> aVar, T t9, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f62009c = aVar;
            this.f62010d = t9;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C19374E0.this.new d(this.f62009c, this.f62010d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Object obj) {
            return ((d) create(interfaceC4052G, (Continuation) obj)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62007a;
            T t9 = this.f62010d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g<T> interfaceC4864gM25678c = C19374E0.this.m25678c(this.f62009c, t9);
                this.f62007a = 1;
                obj = C12947Q0.m16692v(interfaceC4864gM25678c, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return obj == null ? t9 : obj;
        }
    }

    /* JADX INFO: renamed from: ja.E0$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager", m24904f = "PreferencesManager.kt", m24905l = {51}, m24906m = "getSavedPreference")
    public static final class e<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public AbstractC4310e.a f62011a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f62012b;

        /* JADX INFO: renamed from: d */
        public int f62014d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f62012b = obj;
            this.f62014d |= Integer.MIN_VALUE;
            return C19374E0.this.m25681f(null, this);
        }
    }

    /* JADX INFO: renamed from: ja.E0$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$getSavedPreference$2", m24904f = "PreferencesManager.kt", m24905l = {51}, m24906m = "invokeSuspend")
    public static final class f extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AbstractC4310e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62015a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f62016b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AbstractC4310e> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            f fVar = new f(3, continuation);
            fVar.f62016b = interfaceC4866h;
            return fVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62015a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f62016b;
                C4306a c4306aM6541a = C4311f.m6541a();
                this.f62015a = 1;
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

    /* JADX INFO: renamed from: ja.E0$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager", m24904f = "PreferencesManager.kt", m24905l = {63}, m24906m = "getSavedPreference")
    public static final class g<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f62017a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f62018b;

        /* JADX INFO: renamed from: d */
        public int f62020d;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f62018b = obj;
            this.f62020d |= Integer.MIN_VALUE;
            return C19374E0.this.m25680e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: ja.E0$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager", m24904f = "PreferencesManager.kt", m24905l = {103, 107}, m24906m = "setPreference")
    public static final class h<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public AbstractC4310e.a f62021a;

        /* JADX INFO: renamed from: b */
        public Object f62022b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f62023c;

        /* JADX INFO: renamed from: e */
        public int f62025e;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f62023c = obj;
            this.f62025e |= Integer.MIN_VALUE;
            return C19374E0.this.m25682g(null, null, this);
        }
    }

    /* JADX INFO: renamed from: ja.E0$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$setPreference$2", m24904f = "PreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class i extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62026a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC4310e.a<T> f62027b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ T f62028c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractC4310e.a<T> aVar, T t9, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f62027b = aVar;
            this.f62028c = t9;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f62027b, this.f62028c, continuation);
            iVar.f62026a = obj;
            return iVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((i) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ((C4306a) this.f62026a).m6537h(this.f62027b, this.f62028c);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: ja.E0$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$setPreference$3", m24904f = "PreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class j extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62029a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC4310e.a<T> f62030b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AbstractC4310e.a<T> aVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f62030b = aVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f62030b, continuation);
            jVar.f62029a = obj;
            return jVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((j) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ((C4306a) this.f62029a).m6536g(this.f62030b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: ja.E0$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager$setPreferenceAsync$1", m24904f = "PreferencesManager.kt", m24905l = {131}, m24906m = "invokeSuspend")
    public static final class k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62031a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC4310e.a<T> f62033c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ T f62034d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(AbstractC4310e.a<T> aVar, T t9, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f62033c = aVar;
            this.f62034d = t9;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C19374E0.this.new k(this.f62033c, this.f62034d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62031a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f62031a = 1;
                if (C19374E0.this.m25682g(this.f62033c, this.f62034d, this) == enumC18475a) {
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

    public C19374E0(InterfaceC3125i<AbstractC4310e> interfaceC3125i) {
        this.f61991a = interfaceC3125i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m25676a(C19374E0 c19374e0, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C19372D0 c19372d0;
        c19374e0.getClass();
        if (abstractC18775c instanceof C19372D0) {
            c19372d0 = (C19372D0) abstractC18775c;
            int i10 = c19372d0.f61987c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19372d0.f61987c = i10 - Integer.MIN_VALUE;
            } else {
                c19372d0 = new C19372D0(c19374e0, abstractC18775c);
            }
        } else {
            c19372d0 = new C19372D0(c19374e0, abstractC18775c);
        }
        Object obj = c19372d0.f61985a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19372d0.f61987c;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC3125i<AbstractC4310e> interfaceC3125i = c19374e0.f61991a;
                    c19372d0.f61987c = 1;
                    if (C4315j.m6551f(interfaceC3125i, interfaceC21237p, c19372d0) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            }
        } catch (IOException | Exception unused) {
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public final void m25677b(InterfaceC21237p<? super C4306a, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        C7858c c7858c = C4087Y.f13770a;
        C15497H.m19337a("E0", ExecutorC7857b.f26834b, new a(interfaceC21237p, null));
    }

    /* JADX INFO: renamed from: c */
    public final <T> InterfaceC4864g<T> m25678c(AbstractC4310e.a<T> key, T t9) {
        C19981l.m26525g(key, "key");
        return C12947Q0.m16685o(new b(new C4902z(this.f61991a.getData(), new c(3, null)), key, t9));
    }

    /* JADX INFO: renamed from: d */
    public final <T> T m25679d(AbstractC4310e.a<T> key, T t9) {
        C19981l.m26525g(key, "key");
        C7858c c7858c = C4087Y.f13770a;
        return (T) C4101g.m6222d(ExecutorC7857b.f26834b, new d(key, t9, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final <T> Object m25680e(AbstractC4310e.a<T> aVar, T t9, Continuation<? super T> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f62020d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f62020d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objM25681f = gVar.f62018b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = gVar.f62020d;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            gVar.f62017a = t9;
            gVar.f62020d = 1;
            objM25681f = m25681f(aVar, gVar);
            if (objM25681f == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t9 = (T) gVar.f62017a;
            C8541r.m11034b(objM25681f);
        }
        return objM25681f == null ? t9 : objM25681f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final <T> Object m25681f(AbstractC4310e.a<T> aVar, Continuation<? super T> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f62014d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f62014d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objM16692v = eVar.f62012b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = eVar.f62014d;
        if (i11 == 0) {
            C8541r.m11034b(objM16692v);
            C4902z c4902z = new C4902z(this.f61991a.getData(), new f(3, null));
            eVar.f62011a = aVar;
            eVar.f62014d = 1;
            objM16692v = C12947Q0.m16692v(c4902z, eVar);
            if (objM16692v == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = eVar.f62011a;
            C8541r.m11034b(objM16692v);
        }
        return ((AbstractC4310e) objM16692v).mo6534c(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r8 == r1) goto L28;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object m25682g(AbstractC4310e.a<T> aVar, T t9, Continuation<? super Unit> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f62025e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f62025e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objM6551f = hVar.f62023c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = hVar.f62025e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6551f);
                InterfaceC3125i<AbstractC4310e> interfaceC3125i = this.f61991a;
                if (t9 != null) {
                    i iVar = new i(aVar, t9, null);
                    hVar.f62021a = aVar;
                    hVar.f62022b = t9;
                    hVar.f62025e = 1;
                    objM6551f = C4315j.m6551f(interfaceC3125i, iVar, hVar);
                    if (objM6551f == enumC18475a) {
                    }
                } else {
                    j jVar = new j(aVar, null);
                    hVar.f62021a = aVar;
                    hVar.f62022b = t9;
                    hVar.f62025e = 2;
                    objM6551f = C4315j.m6551f(interfaceC3125i, jVar, hVar);
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                Object obj = hVar.f62022b;
                AbstractC4310e.a aVar2 = hVar.f62021a;
                C8541r.m11034b(objM6551f);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = hVar.f62022b;
                AbstractC4310e.a aVar3 = hVar.f62021a;
                C8541r.m11034b(objM6551f);
            }
        } catch (IOException unused) {
            String str = aVar.f14605a;
            Objects.toString(t9);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused2) {
            String str2 = aVar.f14605a;
            Objects.toString(t9);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: h */
    public final <T> void m25683h(AbstractC4310e.a<T> key, T t9) {
        C19981l.m26525g(key, "key");
        C7858c c7858c = C4087Y.f13770a;
        C15497H.m19337a("E0", ExecutorC7857b.f26834b, new k(key, t9, null));
    }
}
