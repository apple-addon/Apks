package W;

import I.C1231c;
import I.C1250l0;
import I.C1255o;
import I.C1257p;
import I.i1;
import Nj.C1699g;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: W.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2659s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final long f24578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f24579t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.G f24580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.I f24581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N5.P f24582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1250l0 f24583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1250l0 f24584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1250l0 f24585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f24587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.C0 f24588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f24589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f24590k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f24591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Y0.e f24592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C1231c<O1.j, C1257p> f24593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C1231c<Float, C1255o> f24594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p506z0.C0 f24595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f24596r;

    /* JADX INFO: renamed from: W.s$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", l = {BR.hideEndMargin}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24597a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2659s.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24597a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1231c<Float, C1255o> c1231c = C2659s.this.f24594p;
                Float f10 = new Float(1.0f);
                this.f24597a = 1;
                if (c1231c.e(f10, this) == aVar) {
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

    /* JADX INFO: renamed from: W.s$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", f = "LazyLayoutItemAnimation.kt", l = {BR.horizontalPaddingOverride, BR.iconDrawable}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f24600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C2659s f24601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1250l0 f24602d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Y0.e f24603e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, C2659s c2659s, C1250l0 c1250l0, Y0.e eVar, Continuation continuation) {
            super(2, continuation);
            this.f24600b = z10;
            this.f24601c = c2659s;
            this.f24602d = c1250l0;
            this.f24603e = eVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f24600b, this.f24601c, this.f24602d, this.f24603e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
        
            if (r13 == r0) goto L22;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                r1 = 0
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r12.f24599a
                r3 = 2
                r4 = 1
                W.s r5 = r12.f24601c
                if (r2 == 0) goto L22
                if (r2 == r4) goto L1e
                if (r2 != r3) goto L16
                p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L13
                goto L57
            L13:
                r0 = move-exception
                r12 = r0
                goto L61
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1e:
                p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L13
                goto L3a
            L22:
                p020ai.r.b(r13)
                boolean r13 = r12.f24600b     // Catch: java.lang.Throwable -> L13
                if (r13 == 0) goto L3a
                I.c<java.lang.Float, I.o> r13 = r5.f24594p     // Catch: java.lang.Throwable -> L13
                java.lang.Float r2 = new java.lang.Float     // Catch: java.lang.Throwable -> L13
                r6 = 0
                r2.<init>(r6)     // Catch: java.lang.Throwable -> L13
                r12.f24599a = r4     // Catch: java.lang.Throwable -> L13
                java.lang.Object r13 = r13.e(r2, r12)     // Catch: java.lang.Throwable -> L13
                if (r13 != r0) goto L3a
                goto L56
            L3a:
                I.c<java.lang.Float, I.o> r6 = r5.f24594p     // Catch: java.lang.Throwable -> L13
                java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L13
                r13 = 1065353216(0x3f800000, float:1.0)
                r7.<init>(r13)     // Catch: java.lang.Throwable -> L13
                I.l0 r8 = r12.f24602d     // Catch: java.lang.Throwable -> L13
                Y0.e r13 = r12.f24603e     // Catch: java.lang.Throwable -> L13
                W.t r9 = new W.t     // Catch: java.lang.Throwable -> L13
                r9.<init>(r13, r1, r5)     // Catch: java.lang.Throwable -> L13
                r12.f24599a = r3     // Catch: java.lang.Throwable -> L13
                r11 = 4
                r10 = r12
                java.lang.Object r13 = I.C1231c.c(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L13
                if (r13 != r0) goto L57
            L56:
                return r0
            L57:
                I.j r13 = (I.C1245j) r13     // Catch: java.lang.Throwable -> L13
                int r12 = W.C2659s.f24579t
                r5.d(r1)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L61:
                int r13 = W.C2659s.f24579t
                r5.d(r1)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: W.C2659s.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: W.s$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", f = "LazyLayoutItemAnimation.kt", l = {BR.isDownloading}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24604a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2659s.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24604a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1231c<O1.j, C1257p> c1231c = C2659s.this.f24593o;
                this.f24604a = 1;
                if (c1231c.f(this) == aVar) {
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

    /* JADX INFO: renamed from: W.s$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", f = "LazyLayoutItemAnimation.kt", l = {BR.isExplanationVisible}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24606a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2659s.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24606a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1231c<Float, C1255o> c1231c = C2659s.this.f24594p;
                this.f24606a = 1;
                if (c1231c.f(this) == aVar) {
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

    /* JADX INFO: renamed from: W.s$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", f = "LazyLayoutItemAnimation.kt", l = {BR.isFloatingSearchBarHidden}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24608a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2659s.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24608a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1231c<Float, C1255o> c1231c = C2659s.this.f24594p;
                this.f24608a = 1;
                if (c1231c.f(this) == aVar) {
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

    static {
        long j10 = Log.LOG_LEVEL_OFF;
        f24578s = (j10 & 4294967295L) | (j10 << 32);
    }

    public C2659s(Nj.G g10, V0.I i10, N5.P p8) {
        this.f24580a = g10;
        this.f24581b = i10;
        this.f24582c = p8;
        Boolean bool = Boolean.FALSE;
        this.f24587h = C4.f.h(bool);
        this.f24588i = C4.f.h(bool);
        this.f24589j = C4.f.h(bool);
        this.f24590k = C4.f.h(bool);
        long j10 = f24578s;
        this.l = j10;
        this.f24591m = 0L;
        Object obj = null;
        this.f24592n = i10 != null ? i10.c() : null;
        int i11 = 12;
        this.f24593o = new C1231c<>(new O1.j(0L), i1.f6774g, obj, i11);
        this.f24594p = new C1231c<>(Float.valueOf(1.0f), i1.f6768a, obj, i11);
        this.f24595q = C4.f.h(new O1.j(0L));
        this.f24596r = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        Y0.e eVar = this.f24592n;
        C1250l0 c1250l0 = this.f24583d;
        boolean zBooleanValue = ((Boolean) this.f24588i.getValue()).booleanValue();
        Nj.G g10 = this.f24580a;
        if (zBooleanValue || c1250l0 == null || eVar == null) {
            if (b()) {
                if (eVar != null) {
                    eVar.h(1.0f);
                }
                C1699g.c(g10, null, null, new a(null), 3);
                return;
            }
            return;
        }
        d(true);
        boolean zB = b();
        boolean z10 = !zB;
        if (!zB) {
            eVar.h(0.0f);
        }
        C1699g.c(g10, null, null, new b(z10, this, c1250l0, eVar, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b() {
        return ((Boolean) this.f24589j.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        V0.I i10;
        boolean zBooleanValue = ((Boolean) this.f24587h.getValue()).booleanValue();
        Nj.G g10 = this.f24580a;
        if (zBooleanValue) {
            f(false);
            C1699g.c(g10, null, null, new c(null), 3);
        }
        if (((Boolean) this.f24588i.getValue()).booleanValue()) {
            d(false);
            C1699g.c(g10, null, null, new d(null), 3);
        }
        if (b()) {
            e(false);
            C1699g.c(g10, null, null, new e(null), 3);
        }
        this.f24586g = false;
        g(0L);
        this.l = f24578s;
        Y0.e eVar = this.f24592n;
        if (eVar != null && (i10 = this.f24581b) != null) {
            i10.a(eVar);
        }
        this.f24592n = null;
        this.f24583d = null;
        this.f24585f = null;
        this.f24584e = null;
    }

    public final void d(boolean z10) {
        this.f24588i.setValue(Boolean.valueOf(z10));
    }

    public final void e(boolean z10) {
        this.f24589j.setValue(Boolean.valueOf(z10));
    }

    public final void f(boolean z10) {
        this.f24587h.setValue(Boolean.valueOf(z10));
    }

    public final void g(long j10) {
        this.f24595q.setValue(new O1.j(j10));
    }
}
