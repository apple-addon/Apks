package p116f5;

import F7.o;
import Gj.C1149a;
import Nj.C1699g;
import Nj.G;
import Nj.Q0;
import Nj.S0;
import Uj.D;
import X.C2694v;
import X.C2695w;
import android.database.SQLException;
import androidx.room.AbstractC2967a;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p116f5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f57907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f57908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadLocal<i> f57909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f57910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f57911e;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.room.coroutines.ConnectionPoolImpl", f = "ConnectionPoolImpl.kt", l = {114, BR.drawableResId, 541, BR.forceLyricsButtonEnabled}, m = "useConnection")
    public static final class a<R> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f57912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f57913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h f57914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public F f57915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p108ei.e f57916e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public F f57917f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f57918g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public /* synthetic */ Object f57919h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f57921k;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57919h = obj;
            this.f57921k |= Integer.MIN_VALUE;
            return d.this.F0(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", f = "ConnectionPoolImpl.kt", l = {115}, m = "invokeSuspend")
    public static final class b<R> extends i implements p<G, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p<androidx.room.G, Continuation<? super R>, Object> f57923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f57924c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(p<? super androidx.room.G, ? super Continuation<? super R>, ? extends Object> pVar, i iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f57923b = pVar;
            this.f57924c = iVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f57923b, this.f57924c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Object obj) {
            return ((b) create(g10, (Continuation) obj)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f57922a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f57922a = 1;
            Object objInvoke = this.f57923b.invoke(this.f57924c, this);
            return objInvoke == aVar ? aVar : objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", f = "ConnectionPoolImpl.kt", l = {BR.forceLyricsButtonEnabled}, m = "invokeSuspend")
    public static final class c<R> extends i implements p<G, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p<androidx.room.G, Continuation<? super R>, Object> f57926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F<i> f57927c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(p<? super androidx.room.G, ? super Continuation<? super R>, ? extends Object> pVar, F<i> f10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f57926b = pVar;
            this.f57927c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f57926b, this.f57927c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Object obj) {
            return ((c) create(g10, (Continuation) obj)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f57925a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            i iVar = this.f57927c.f62969a;
            this.f57925a = 1;
            Object objInvoke = this.f57926b.invoke(iVar, this);
            return objInvoke == aVar ? aVar : objInvoke;
        }
    }

    public d(AbstractC2967a.C0400a c0400a) {
        this.f57909c = new ThreadLocal<>();
        this.f57910d = new AtomicBoolean(false);
        int i10 = Hj.a.f6551d;
        this.f57911e = C1149a.u(30, Hj.c.SECONDS);
        h hVar = new h(1, new o(c0400a, 4));
        this.f57907a = hVar;
        this.f57908b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ac A[Catch: all -> 0x01c2, TRY_LEAVE, TryCatch #1 {all -> 0x01c2, blocks: (B:90:0x01a6, B:92:0x01ac, B:95:0x01b8, B:96:0x01bb), top: B:126:0x01a6 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, f5.i] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // p116f5.b
    public final <R> Object F0(boolean z10, p<? super androidx.room.G, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) throws Throwable {
        a aVar;
        F f10;
        Throwable th2;
        h hVar;
        p108ei.e context;
        F f11;
        h hVar2;
        F f12;
        p<? super androidx.room.G, ? super Continuation<? super R>, ? extends Object> pVar2;
        p108ei.e context2;
        d dVar;
        boolean z11;
        F f13;
        F f14;
        ?? iVar;
        i iVar2;
        boolean zCompareAndSet;
        e eVar;
        d dVar2 = this;
        boolean z12 = z10;
        p<? super androidx.room.G, ? super Continuation<? super R>, ? extends Object> pVar3 = pVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f57921k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f57921k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = dVar2.new a(continuation);
            }
        } else {
            aVar = dVar2.new a(continuation);
        }
        Object objF = aVar.f57919h;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f57921k;
        try {
            if (i11 == 0) {
                r.b(objF);
                if (dVar2.f57910d.get()) {
                    H1.a.o(21, "Connection pool is closed");
                    throw null;
                }
                ThreadLocal<i> threadLocal = dVar2.f57909c;
                i iVar3 = threadLocal.get();
                p116f5.a.C0680a c0680a = p116f5.a.f57901b;
                if (iVar3 == null) {
                    p116f5.a aVar3 = (p116f5.a) aVar.getContext().get(c0680a);
                    iVar3 = aVar3 != null ? aVar3.f57902a : null;
                }
                if (iVar3 == null) {
                    h hVar3 = z12 ? dVar2.f57907a : dVar2.f57908b;
                    f10 = new F();
                    try {
                        context = aVar.getContext();
                        f11 = new F();
                        try {
                            long j10 = dVar2.f57911e;
                            p116f5.c cVar = new p116f5.c(f11, hVar3, null);
                            aVar.f57912a = dVar2;
                            aVar.f57913b = pVar3;
                            aVar.f57914c = hVar3;
                            aVar.f57915d = f10;
                            aVar.f57916e = context;
                            aVar.f57917f = f11;
                            aVar.f57918g = z12;
                            aVar.f57921k = 3;
                            if (S0.c(j10, cVar, aVar) != aVar2) {
                                hVar2 = hVar3;
                                f12 = f10;
                                pVar2 = pVar3;
                                context2 = context;
                                dVar = dVar2;
                                z11 = z12;
                                f13 = f11;
                                f11 = f13;
                                th = null;
                                z12 = z11;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            hVar2 = hVar3;
                            f12 = f10;
                            pVar2 = pVar3;
                            context2 = context;
                            dVar = dVar2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        hVar = hVar3;
                        throw th2;
                    }
                } else {
                    if (!z12 && iVar3.f57955b) {
                        H1.a.o(1, "Cannot upgrade connection from reader to writer");
                        throw null;
                    }
                    if (aVar.getContext().get(c0680a) == null) {
                        p116f5.a aVar4 = new p116f5.a(iVar3);
                        l.g(threadLocal, "<this>");
                        p108ei.e eVarC = ei.e.a.C0675a.c(aVar4, new D(iVar3, threadLocal));
                        b bVar = new b(pVar3, iVar3, null);
                        aVar.f57921k = 1;
                        Object objF2 = C1699g.f(eVarC, bVar, aVar);
                        if (objF2 != aVar2) {
                            return objF2;
                        }
                    } else {
                        aVar.f57921k = 2;
                        Object objInvoke = pVar3.invoke(iVar3, aVar);
                        if (objInvoke != aVar2) {
                            return objInvoke;
                        }
                    }
                }
                return aVar2;
            }
            if (i11 == 1) {
                r.b(objF);
                return objF;
            }
            if (i11 == 2) {
                r.b(objF);
                return objF;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f14 = (F) aVar.f57913b;
                hVar = (h) aVar.f57912a;
                try {
                    r.b(objF);
                    try {
                        iVar2 = (i) f14.f62969a;
                        if (iVar2 != null) {
                            zCompareAndSet = iVar2.f57957d.compareAndSet(false, true);
                            eVar = iVar2.f57954a;
                            if (zCompareAndSet) {
                                try {
                                    H1.a.j("ROLLBACK TRANSACTION", eVar);
                                } catch (SQLException unused) {
                                }
                            }
                            eVar.f57930c = null;
                            eVar.f57931d = null;
                            hVar.d(eVar);
                        }
                    } catch (Throwable unused2) {
                    }
                    return objF;
                } catch (Throwable th5) {
                    th = th5;
                    f10 = f14;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th6) {
                        try {
                            i iVar4 = (i) f10.f62969a;
                            if (iVar4 == null) {
                                throw th6;
                            }
                            boolean zCompareAndSet2 = iVar4.f57957d.compareAndSet(false, true);
                            e eVar2 = iVar4.f57954a;
                            if (zCompareAndSet2) {
                                try {
                                    H1.a.j("ROLLBACK TRANSACTION", eVar2);
                                } catch (SQLException unused3) {
                                }
                            }
                            eVar2.f57930c = null;
                            eVar2.f57931d = null;
                            hVar.d(eVar2);
                            throw th6;
                        } catch (Throwable th7) {
                            L0.a.g(th2, th7);
                            throw th6;
                        }
                    }
                }
            }
            z11 = aVar.f57918g;
            f13 = aVar.f57917f;
            context2 = aVar.f57916e;
            f12 = aVar.f57915d;
            hVar2 = aVar.f57914c;
            pVar2 = (p) aVar.f57913b;
            dVar = (d) aVar.f57912a;
            try {
                r.b(objF);
                f11 = f13;
                th = null;
                z12 = z11;
            } catch (Throwable th8) {
                th = th8;
                f11 = f13;
                z12 = z11;
                dVar2 = dVar;
                context = context2;
                pVar3 = pVar2;
                pVar2 = pVar3;
                context2 = context;
                dVar = dVar2;
            }
            Pair pair = new Pair(f11.f62969a, th);
            e eVar3 = (e) pair.component1();
            Throwable th9 = (Throwable) pair.component2();
            if (eVar3 != null) {
                l.g(context2, "context");
                eVar3.f57930c = context2;
                eVar3.f57931d = new Throwable();
                iVar = new i(eVar3, dVar.f57907a != dVar.f57908b && z12);
            } else {
                iVar = 0;
            }
            f14.f62969a = iVar;
            if (th9 instanceof Q0) {
                dVar.a(z12);
                throw null;
            }
            if (th9 != null) {
                throw th9;
            }
            if (iVar == 0) {
                throw new IllegalArgumentException("Required value was null.");
            }
            dVar.getClass();
            p116f5.a aVar5 = new p116f5.a(iVar);
            ThreadLocal<i> threadLocal2 = dVar.f57909c;
            l.g(threadLocal2, "<this>");
            p108ei.e eVarC2 = ei.e.a.C0675a.c(aVar5, new D(iVar, threadLocal2));
            c cVar2 = new c(pVar2, f14, null);
            aVar.f57912a = hVar2;
            aVar.f57913b = f14;
            aVar.f57914c = null;
            aVar.f57915d = null;
            aVar.f57916e = null;
            aVar.f57917f = null;
            aVar.f57921k = 4;
            objF = C1699g.f(eVarC2, cVar2, aVar);
            if (objF != aVar2) {
                hVar = hVar2;
                iVar2 = (i) f14.f62969a;
                if (iVar2 != null) {
                    zCompareAndSet = iVar2.f57957d.compareAndSet(false, true);
                    eVar = iVar2.f57954a;
                    if (zCompareAndSet) {
                        H1.a.j("ROLLBACK TRANSACTION", eVar);
                    }
                    eVar.f57930c = null;
                    eVar.f57931d = null;
                    hVar.d(eVar);
                }
                return objF;
            }
            return aVar2;
        } catch (Throwable th10) {
            th = th10;
            f10 = f14;
            hVar = hVar2;
            th2 = th;
            throw th2;
        }
        f14 = f12;
    }

    public final void a(boolean z10) {
        String str = z10 ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append("\n\nWriter pool:\n");
        this.f57908b.c(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.f57907a.c(sb2);
        H1.a.o(5, sb2.toString());
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f57910d.compareAndSet(false, true)) {
            this.f57907a.b();
            this.f57908b.b();
        }
    }

    public d(AbstractC2967a.C0400a c0400a, String fileName, int i10) {
        l.g(fileName, "fileName");
        this.f57909c = new ThreadLocal<>();
        this.f57910d = new AtomicBoolean(false);
        int i11 = Hj.a.f6551d;
        this.f57911e = C1149a.u(30, Hj.c.SECONDS);
        if (i10 > 0) {
            this.f57907a = new h(i10, new C2694v(c0400a, 1, fileName));
            this.f57908b = new h(1, new C2695w(c0400a, 1, fileName));
            return;
        }
        throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
    }
}
