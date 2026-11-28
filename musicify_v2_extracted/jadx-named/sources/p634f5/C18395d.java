package p634f5;

import ai.C8541r;
import android.database.SQLException;
import androidx.room.AbstractC9482a;
import androidx.room.InterfaceC9464G;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p116F7.C1332o;
import p149Gj.C1710a;
import p152H1.C1865a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p234L0.C3408a;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6869D;
import p477X.C7559v;
import p477X.C7560w;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: f5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18395d implements InterfaceC18393b {

    /* JADX INFO: renamed from: a */
    public final C18399h f59450a;

    /* JADX INFO: renamed from: b */
    public final C18399h f59451b;

    /* JADX INFO: renamed from: c */
    public final ThreadLocal<C18400i> f59452c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f59453d;

    /* JADX INFO: renamed from: e */
    public final long f59454e;

    /* JADX INFO: renamed from: f5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.coroutines.ConnectionPoolImpl", m24904f = "ConnectionPoolImpl.kt", m24905l = {114, C13449BR.drawableResId, 541, C13449BR.forceLyricsButtonEnabled}, m24906m = "useConnection")
    public static final class a<R> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f59455a;

        /* JADX INFO: renamed from: b */
        public Object f59456b;

        /* JADX INFO: renamed from: c */
        public C18399h f59457c;

        /* JADX INFO: renamed from: d */
        public C19964F f59458d;

        /* JADX INFO: renamed from: e */
        public InterfaceC18310e f59459e;

        /* JADX INFO: renamed from: f */
        public C19964F f59460f;

        /* JADX INFO: renamed from: g */
        public boolean f59461g;

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f59462h;

        /* JADX INFO: renamed from: k */
        public int f59464k;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f59462h = obj;
            this.f59464k |= Integer.MIN_VALUE;
            return C18395d.this.mo24556F0(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: f5.d$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", m24904f = "ConnectionPoolImpl.kt", m24905l = {115}, m24906m = "invokeSuspend")
    public static final class b<R> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a */
        public int f59465a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21237p<InterfaceC9464G, Continuation<? super R>, Object> f59466b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C18400i f59467c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC21237p<? super InterfaceC9464G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, C18400i c18400i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f59466b = interfaceC21237p;
            this.f59467c = c18400i;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f59466b, this.f59467c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Object obj) {
            return ((b) create(interfaceC4052G, (Continuation) obj)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f59465a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f59465a = 1;
            Object objInvoke = this.f59466b.invoke(this.f59467c, this);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: f5.d$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", m24904f = "ConnectionPoolImpl.kt", m24905l = {C13449BR.forceLyricsButtonEnabled}, m24906m = "invokeSuspend")
    public static final class c<R> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a */
        public int f59468a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21237p<InterfaceC9464G, Continuation<? super R>, Object> f59469b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<C18400i> f59470c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC21237p<? super InterfaceC9464G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, C19964F<C18400i> c19964f, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f59469b = interfaceC21237p;
            this.f59470c = c19964f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f59469b, this.f59470c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Object obj) {
            return ((c) create(interfaceC4052G, (Continuation) obj)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f59468a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C18400i c18400i = this.f59470c.f64587a;
            this.f59468a = 1;
            Object objInvoke = this.f59469b.invoke(c18400i, this);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        }
    }

    public C18395d(AbstractC9482a.a aVar) {
        this.f59452c = new ThreadLocal<>();
        this.f59453d = new AtomicBoolean(false);
        int i10 = C2035a.f6615d;
        this.f59454e = C1710a.m2907u(30, EnumC2037c.SECONDS);
        C18399h c18399h = new C18399h(1, new C1332o(aVar, 4));
        this.f59450a = c18399h;
        this.f59451b = c18399h;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ac A[Catch: all -> 0x01c2, TRY_LEAVE, TryCatch #1 {all -> 0x01c2, blocks: (B:90:0x01a6, B:92:0x01ac, B:95:0x01b8, B:96:0x01bb), top: B:126:0x01a6 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, f5.i] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // p634f5.InterfaceC18393b
    /* JADX INFO: renamed from: F0 */
    public final <R> Object mo24556F0(boolean z10, InterfaceC21237p<? super InterfaceC9464G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, Continuation<? super R> continuation) throws Throwable {
        a aVar;
        C19964F c19964f;
        Throwable th2;
        C18399h c18399h;
        InterfaceC18310e context;
        C19964F c19964f2;
        C18399h c18399h2;
        C19964F c19964f3;
        InterfaceC21237p<? super InterfaceC9464G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p2;
        InterfaceC18310e context2;
        C18395d c18395d;
        boolean z11;
        C19964F c19964f4;
        C19964F c19964f5;
        ?? c18400i;
        C18400i c18400i2;
        boolean zCompareAndSet;
        C18396e c18396e;
        C18395d c18395d2 = this;
        boolean z12 = z10;
        InterfaceC21237p<? super InterfaceC9464G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p3 = interfaceC21237p;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f59464k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f59464k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = c18395d2.new a(continuation);
            }
        } else {
            aVar = c18395d2.new a(continuation);
        }
        Object objM6224f = aVar.f59462h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f59464k;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6224f);
                if (c18395d2.f59453d.get()) {
                    C1865a.m3099o(21, "Connection pool is closed");
                    throw null;
                }
                ThreadLocal<C18400i> threadLocal = c18395d2.f59452c;
                C18400i c18400i3 = threadLocal.get();
                C18392a.a aVar2 = C18392a.f59444b;
                if (c18400i3 == null) {
                    C18392a c18392a = (C18392a) aVar.getContext().get(aVar2);
                    c18400i3 = c18392a != null ? c18392a.f59445a : null;
                }
                if (c18400i3 == null) {
                    C18399h c18399h3 = z12 ? c18395d2.f59450a : c18395d2.f59451b;
                    c19964f = new C19964F();
                    try {
                        context = aVar.getContext();
                        c19964f2 = new C19964F();
                        try {
                            long j10 = c18395d2.f59454e;
                            C18394c c18394c = new C18394c(c19964f2, c18399h3, null);
                            aVar.f59455a = c18395d2;
                            aVar.f59456b = interfaceC21237p3;
                            aVar.f59457c = c18399h3;
                            aVar.f59458d = c19964f;
                            aVar.f59459e = context;
                            aVar.f59460f = c19964f2;
                            aVar.f59461g = z12;
                            aVar.f59464k = 3;
                            if (C4076S0.m6184c(j10, c18394c, aVar) != enumC18475a) {
                                c18399h2 = c18399h3;
                                c19964f3 = c19964f;
                                interfaceC21237p2 = interfaceC21237p3;
                                context2 = context;
                                c18395d = c18395d2;
                                z11 = z12;
                                c19964f4 = c19964f2;
                                c19964f2 = c19964f4;
                                th = null;
                                z12 = z11;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c18399h2 = c18399h3;
                            c19964f3 = c19964f;
                            interfaceC21237p2 = interfaceC21237p3;
                            context2 = context;
                            c18395d = c18395d2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        c18399h = c18399h3;
                        throw th2;
                    }
                } else {
                    if (!z12 && c18400i3.f59498b) {
                        C1865a.m3099o(1, "Cannot upgrade connection from reader to writer");
                        throw null;
                    }
                    if (aVar.getContext().get(aVar2) == null) {
                        C18392a c18392a2 = new C18392a(c18400i3);
                        C19981l.m26525g(threadLocal, "<this>");
                        InterfaceC18310e interfaceC18310eM24332c = InterfaceC18310e.a.C26213a.m24332c(c18392a2, new C6869D(c18400i3, threadLocal));
                        b bVar = new b(interfaceC21237p3, c18400i3, null);
                        aVar.f59464k = 1;
                        Object objM6224f2 = C4101g.m6224f(interfaceC18310eM24332c, bVar, aVar);
                        if (objM6224f2 != enumC18475a) {
                            return objM6224f2;
                        }
                    } else {
                        aVar.f59464k = 2;
                        Object objInvoke = interfaceC21237p3.invoke(c18400i3, aVar);
                        if (objInvoke != enumC18475a) {
                            return objInvoke;
                        }
                    }
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                C8541r.m11034b(objM6224f);
                return objM6224f;
            }
            if (i11 == 2) {
                C8541r.m11034b(objM6224f);
                return objM6224f;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f5 = (C19964F) aVar.f59456b;
                c18399h = (C18399h) aVar.f59455a;
                try {
                    C8541r.m11034b(objM6224f);
                    try {
                        c18400i2 = (C18400i) c19964f5.f64587a;
                        if (c18400i2 != null) {
                            zCompareAndSet = c18400i2.f59500d.compareAndSet(false, true);
                            c18396e = c18400i2.f59497a;
                            if (zCompareAndSet) {
                                try {
                                    C1865a.m3094j("ROLLBACK TRANSACTION", c18396e);
                                } catch (SQLException unused) {
                                }
                            }
                            c18396e.f59473c = null;
                            c18396e.f59474d = null;
                            c18399h.m24563d(c18396e);
                        }
                    } catch (Throwable unused2) {
                    }
                    return objM6224f;
                } catch (Throwable th5) {
                    th = th5;
                    c19964f = c19964f5;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th6) {
                        try {
                            C18400i c18400i4 = (C18400i) c19964f.f64587a;
                            if (c18400i4 == null) {
                                throw th6;
                            }
                            boolean zCompareAndSet2 = c18400i4.f59500d.compareAndSet(false, true);
                            C18396e c18396e2 = c18400i4.f59497a;
                            if (zCompareAndSet2) {
                                try {
                                    C1865a.m3094j("ROLLBACK TRANSACTION", c18396e2);
                                } catch (SQLException unused3) {
                                }
                            }
                            c18396e2.f59473c = null;
                            c18396e2.f59474d = null;
                            c18399h.m24563d(c18396e2);
                            throw th6;
                        } catch (Throwable th7) {
                            C3408a.m5302g(th2, th7);
                            throw th6;
                        }
                    }
                }
            }
            z11 = aVar.f59461g;
            c19964f4 = aVar.f59460f;
            context2 = aVar.f59459e;
            c19964f3 = aVar.f59458d;
            c18399h2 = aVar.f59457c;
            interfaceC21237p2 = (InterfaceC21237p) aVar.f59456b;
            c18395d = (C18395d) aVar.f59455a;
            try {
                C8541r.m11034b(objM6224f);
                c19964f2 = c19964f4;
                th = null;
                z12 = z11;
            } catch (Throwable th8) {
                th = th8;
                c19964f2 = c19964f4;
                z12 = z11;
                c18395d2 = c18395d;
                context = context2;
                interfaceC21237p3 = interfaceC21237p2;
                interfaceC21237p2 = interfaceC21237p3;
                context2 = context;
                c18395d = c18395d2;
            }
            Pair pair = new Pair(c19964f2.f64587a, th);
            C18396e c18396e3 = (C18396e) pair.component1();
            Throwable th9 = (Throwable) pair.component2();
            if (c18396e3 != null) {
                C19981l.m26525g(context2, "context");
                c18396e3.f59473c = context2;
                c18396e3.f59474d = new Throwable();
                c18400i = new C18400i(c18396e3, c18395d.f59450a != c18395d.f59451b && z12);
            } else {
                c18400i = 0;
            }
            c19964f5.f64587a = c18400i;
            if (th9 instanceof C4073Q0) {
                c18395d.m24557a(z12);
                throw null;
            }
            if (th9 != null) {
                throw th9;
            }
            if (c18400i == 0) {
                throw new IllegalArgumentException("Required value was null.");
            }
            c18395d.getClass();
            C18392a c18392a3 = new C18392a(c18400i);
            ThreadLocal<C18400i> threadLocal2 = c18395d.f59452c;
            C19981l.m26525g(threadLocal2, "<this>");
            InterfaceC18310e interfaceC18310eM24332c2 = InterfaceC18310e.a.C26213a.m24332c(c18392a3, new C6869D(c18400i, threadLocal2));
            c cVar = new c(interfaceC21237p2, c19964f5, null);
            aVar.f59455a = c18399h2;
            aVar.f59456b = c19964f5;
            aVar.f59457c = null;
            aVar.f59458d = null;
            aVar.f59459e = null;
            aVar.f59460f = null;
            aVar.f59464k = 4;
            objM6224f = C4101g.m6224f(interfaceC18310eM24332c2, cVar, aVar);
            if (objM6224f != enumC18475a) {
                c18399h = c18399h2;
                c18400i2 = (C18400i) c19964f5.f64587a;
                if (c18400i2 != null) {
                    zCompareAndSet = c18400i2.f59500d.compareAndSet(false, true);
                    c18396e = c18400i2.f59497a;
                    if (zCompareAndSet) {
                        C1865a.m3094j("ROLLBACK TRANSACTION", c18396e);
                    }
                    c18396e.f59473c = null;
                    c18396e.f59474d = null;
                    c18399h.m24563d(c18396e);
                }
                return objM6224f;
            }
            return enumC18475a;
        } catch (Throwable th10) {
            th = th10;
            c19964f = c19964f5;
            c18399h = c18399h2;
            th2 = th;
            throw th2;
        }
        c19964f5 = c19964f3;
    }

    /* JADX INFO: renamed from: a */
    public final void m24557a(boolean z10) {
        String str = z10 ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append("\n\nWriter pool:\n");
        this.f59451b.m24562c(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.f59450a.m24562c(sb2);
        C1865a.m3099o(5, sb2.toString());
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f59453d.compareAndSet(false, true)) {
            this.f59450a.m24561b();
            this.f59451b.m24561b();
        }
    }

    public C18395d(AbstractC9482a.a aVar, String fileName, int i10) {
        C19981l.m26525g(fileName, "fileName");
        this.f59452c = new ThreadLocal<>();
        this.f59453d = new AtomicBoolean(false);
        int i11 = C2035a.f6615d;
        this.f59454e = C1710a.m2907u(30, EnumC2037c.SECONDS);
        if (i10 > 0) {
            this.f59450a = new C18399h(i10, new C7559v(aVar, 1, fileName));
            this.f59451b = new C18399h(1, new C7560w(aVar, 1, fileName));
            return;
        }
        throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
    }
}
