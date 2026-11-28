package I;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6987m0;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.D1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1230b0 f6558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0<?> f6559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f6561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f6562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.B0 f6563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.B0 f6564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f6565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M0.q<C0<S>.d<?, ?>> f6566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M0.q<C0<?>> f6567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f6568k;

    /* JADX INFO: compiled from: MusicApp */
    public final class a<T, V extends AbstractC1262s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T0 f6569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p506z0.C0 f6570b = C4.f.h(null);

        /* JADX INFO: renamed from: I.C0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0066a<T, V extends AbstractC1262s> implements D1<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C0<S>.d<T, V> f6572a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public kotlin.jvm.internal.n f6573b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public kotlin.jvm.internal.n f6574c;

            /* JADX WARN: Multi-variable type inference failed */
            public C0066a(C0<S>.d<T, V> dVar, p308oi.l<? super b<S>, ? extends E<T>> lVar, p308oi.l<? super S, ? extends T> lVar2) {
                this.f6572a = dVar;
                this.f6573b = (kotlin.jvm.internal.n) lVar;
                this.f6574c = (kotlin.jvm.internal.n) lVar2;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final void d(b<S> bVar) {
                Object objInvoke = this.f6574c.invoke(bVar.b());
                boolean zF = C0.this.f();
                C0<S>.d<T, V> dVar = this.f6572a;
                if (!zF) {
                    dVar.j((T) objInvoke, (E) this.f6573b.invoke(bVar));
                } else {
                    dVar.h((T) this.f6574c.invoke(bVar.e()), (T) objInvoke, (E) this.f6573b.invoke(bVar));
                }
            }

            @Override // p506z0.D1
            public final T getValue() {
                d(C0.this.e());
                return this.f6572a.f6585h.getValue();
            }
        }

        public a(T0 t9, String str) {
            this.f6569a = t9;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final C0066a a(p308oi.l lVar, p308oi.l lVar2) {
            p506z0.C0 c10 = this.f6570b;
            C0066a c0066a = (C0066a) c10.getValue();
            C0<S> c11 = C0.this;
            if (c0066a == null) {
                Object objInvoke = lVar2.invoke(c11.f6558a.f6712b.getValue());
                Object objInvoke2 = lVar2.invoke(c11.f6558a.f6712b.getValue());
                T0 t9 = this.f6569a;
                AbstractC1262s abstractC1262s = (AbstractC1262s) t9.a().invoke(objInvoke2);
                abstractC1262s.d();
                C0<S>.d<?, ?> dVar = c11.new d<>(objInvoke, abstractC1262s, t9);
                c0066a = new C0066a(dVar, lVar, lVar2);
                c10.setValue(c0066a);
                c11.f6566i.add(dVar);
            }
            c0066a.f6574c = (kotlin.jvm.internal.n) lVar2;
            c0066a.f6573b = (kotlin.jvm.internal.n) lVar;
            c0066a.d(c11.e());
            return c0066a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<S> {
        S b();

        default boolean d(Enum r10, Enum r11) {
            return kotlin.jvm.internal.l.c(r10, e()) && kotlin.jvm.internal.l.c(r11, b());
        }

        S e();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<S> implements b<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S f6576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S f6577b;

        public c(S s10, S s11) {
            this.f6576a = s10;
            this.f6577b = s11;
        }

        @Override // I.C0.b
        public final S b() {
            return this.f6577b;
        }

        @Override // I.C0.b
        public final S e() {
            return this.f6576a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (kotlin.jvm.internal.l.c(this.f6576a, bVar.e())) {
                return kotlin.jvm.internal.l.c(this.f6577b, bVar.b());
            }
            return false;
        }

        public final int hashCode() {
            S s10 = this.f6576a;
            int iHashCode = (s10 != null ? s10.hashCode() : 0) * 31;
            S s11 = this.f6577b;
            return iHashCode + (s11 != null ? s11.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d<T, V extends AbstractC1262s> implements D1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S0<T, V> f6578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p506z0.C0 f6579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p506z0.C0 f6580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p506z0.C0 f6581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p506z0.C0 f6582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C7012z0 f6583f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f6584g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p506z0.C0 f6585h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public V f6586j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p506z0.B0 f6587k;
        public boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final C1250l0 f6588x;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, java.util.Map] */
        public d(Object obj, AbstractC1262s abstractC1262s, S0 s10) {
            this.f6578a = s10;
            p506z0.C0 c0H = C4.f.h(obj);
            this.f6579b = c0H;
            T tInvoke = null;
            p506z0.C0 c0H2 = C4.f.h(C1251m.e(0.0f, 0.0f, null, 7));
            this.f6580c = c0H2;
            this.f6581d = C4.f.h(new C1271w0((E) c0H2.getValue(), s10, obj, c0H.getValue(), abstractC1262s));
            this.f6582e = C4.f.h(Boolean.TRUE);
            this.f6583f = new C7012z0(-1.0f);
            this.f6585h = C4.f.h(obj);
            this.f6586j = abstractC1262s;
            this.f6587k = new p506z0.B0(d().d());
            Float f10 = (Float) x1.f6938a.get(s10);
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                V vInvoke = s10.a().invoke(obj);
                int iB = vInvoke.b();
                for (int i10 = 0; i10 < iB; i10++) {
                    vInvoke.e(fFloatValue, i10);
                }
                tInvoke = this.f6578a.b().invoke(vInvoke);
            }
            this.f6588x = C1251m.e(0.0f, 0.0f, tInvoke, 3);
        }

        public final C1271w0<T, V> d() {
            return (C1271w0) this.f6581d.getValue();
        }

        public final void e() {
            if (this.f6583f.a() == -1.0f) {
                this.l = true;
                boolean zC = kotlin.jvm.internal.l.c(d().f6917c, d().f6918d);
                p506z0.C0 c10 = this.f6585h;
                if (zC) {
                    c10.setValue(d().f6917c);
                } else {
                    c10.setValue(d().f(0L));
                    this.f6586j = (V) d().b(0L);
                }
            }
        }

        public final void g(T t9, boolean z10) {
            p506z0.C0 c10 = this.f6579b;
            boolean zC = kotlin.jvm.internal.l.c(null, c10.getValue());
            p506z0.B0 b10 = this.f6587k;
            p506z0.C0 c11 = this.f6581d;
            E e10 = this.f6588x;
            if (zC) {
                c11.setValue(new C1271w0(e10, this.f6578a, t9, t9, this.f6586j.c()));
                this.f6584g = true;
                b10.r(d().d());
                return;
            }
            p506z0.C0 c12 = this.f6580c;
            if (!z10 || this.l || (((E) c12.getValue()) instanceof C1250l0)) {
                e10 = (E) c12.getValue();
            }
            C0<S> c13 = C0.this;
            long jMax = 0;
            c11.setValue(new C1271w0(c13.d() <= 0 ? e10 : new C1252m0(e10, c13.d()), this.f6578a, t9, c10.getValue(), this.f6586j));
            b10.r(d().d());
            this.f6584g = false;
            Boolean bool = Boolean.TRUE;
            p506z0.C0 c14 = c13.f6565h;
            c14.setValue(bool);
            if (c13.f()) {
                M0.q<C0<S>.d<?, ?>> qVar = c13.f6566i;
                int size = qVar.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C0<S>.d<?, ?> dVar = qVar.get(i10);
                    jMax = Math.max(jMax, dVar.f6587k.m());
                    dVar.e();
                }
                c14.setValue(Boolean.FALSE);
            }
        }

        @Override // p506z0.D1
        public final T getValue() {
            return this.f6585h.getValue();
        }

        public final void h(T t9, T t10, E<T> e10) {
            this.f6579b.setValue(t10);
            this.f6580c.setValue(e10);
            if (kotlin.jvm.internal.l.c(d().f6918d, t9) && kotlin.jvm.internal.l.c(d().f6917c, t10)) {
                return;
            }
            g(t9, false);
        }

        public final void j(T t9, E<T> e10) {
            if (this.f6584g && kotlin.jvm.internal.l.c(t9, null)) {
                return;
            }
            p506z0.C0 c10 = this.f6579b;
            boolean zC = kotlin.jvm.internal.l.c(c10.getValue(), t9);
            C7012z0 c7012z0 = this.f6583f;
            if (zC && c7012z0.a() == -1.0f) {
                return;
            }
            c10.setValue(t9);
            this.f6580c.setValue(e10);
            float fA = c7012z0.a();
            p506z0.C0 c11 = this.f6585h;
            T value = fA == -3.0f ? t9 : c11.getValue();
            p506z0.C0 c12 = this.f6582e;
            g(value, !((Boolean) c12.getValue()).booleanValue());
            c12.setValue(Boolean.valueOf(c7012z0.a() == -3.0f));
            if (c7012z0.a() >= 0.0f) {
                c11.setValue(d().f((long) (c7012z0.a() * d().d())));
            } else if (c7012z0.a() == -3.0f) {
                c11.setValue(t9);
            }
            this.f6584g = false;
            c7012z0.o(-1.0f);
        }

        public final String toString() {
            return "current value: " + this.f6585h.getValue() + ", target: " + this.f6579b.getValue() + ", spec: " + ((E) this.f6580c.getValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", f = "Transition.kt", l = {1202}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f6590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f6592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0<S> f6593d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C0<S> c10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f6593d = c10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f6593d, continuation);
            eVar.f6592c = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            final float fH;
            Nj.G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f6591b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g11 = (Nj.G) this.f6592c;
                fH = C1269v0.h(g11.getCoroutineContext());
                g10 = g11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fH = this.f6590a;
                g10 = (Nj.G) this.f6592c;
                p020ai.r.b(obj);
            }
            while (Nj.H.g(g10)) {
                final C0<S> c10 = this.f6593d;
                p308oi.l lVar = new p308oi.l() { // from class: I.D0
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        long jLongValue = ((Long) obj2).longValue();
                        C0 c11 = c10;
                        if (!c11.f()) {
                            p506z0.B0 b10 = c11.f6564g;
                            if (b10.m() == Long.MIN_VALUE) {
                                b10.r(jLongValue);
                                ((p506z0.C0) c11.f6558a.f6668a).setValue(Boolean.TRUE);
                            }
                            long jM = jLongValue - b10.m();
                            float f10 = fH;
                            if (f10 != 0.0f) {
                                jM = p347qi.a.c(jM / ((double) f10));
                            }
                            if (c11.f6559b == null) {
                                c11.f6563f.r(jM);
                            }
                            c11.g(jM, f10 == 0.0f);
                        }
                        return Unit.f62964a;
                    }
                };
                this.f6592c = g10;
                this.f6590a = fH;
                this.f6591b = 1;
                if (C6987m0.a(getContext()).o(lVar, this) == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
    }

    public C0() {
        throw null;
    }

    public C0(C1230b0 c1230b0, C0 c10, String str) {
        this.f6558a = c1230b0;
        this.f6559b = c10;
        this.f6560c = str;
        this.f6561d = C4.f.h(c1230b0.f6712b.getValue());
        p506z0.C0 c11 = c1230b0.f6712b;
        this.f6562e = C4.f.h(new c(c11.getValue(), c11.getValue()));
        this.f6563f = new p506z0.B0(0L);
        this.f6564g = new p506z0.B0(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f6565h = C4.f.h(bool);
        this.f6566i = new M0.q<>();
        this.f6567j = new M0.q<>();
        this.f6568k = C4.f.h(bool);
        C4.f.f(new A0(this, 0));
    }

    public final void a(S s10, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        int i12 = 0;
        C6994q c6994qI = interfaceC6988n.i(-1493585151);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(s10) : c6994qI.C(s10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(this) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            if (f()) {
                c6994qI.P(416369985);
            } else {
                c6994qI.P(466062241);
                j(s10);
                int i13 = i11 & 112;
                boolean z10 = i13 == 32;
                Object objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (z10 || objA == c0912a) {
                    objA = C4.f.f(new C1273x0(this, i12));
                    c6994qI.t(objA);
                }
                if (((Boolean) ((D1) objA).getValue()).booleanValue()) {
                    c6994qI.P(466470356);
                    Object objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        p506z0.S s11 = p506z0.V.f85954a;
                        objA2 = B0.f(c6994qI.p(), c6994qI);
                    }
                    Nj.G g10 = (Nj.G) objA2;
                    boolean zC = (i13 == 32) | c6994qI.C(g10);
                    Object objA3 = c6994qI.A();
                    if (zC || objA3 == c0912a) {
                        objA3 = new C1275y0(g10, i12, this);
                        c6994qI.t(objA3);
                    }
                    p506z0.V.a(g10, this, (p308oi.l) objA3, c6994qI);
                } else {
                    c6994qI.P(416369985);
                }
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C1277z0(i10, i12, this, s10);
        }
    }

    public final long b() {
        M0.q<C0<S>.d<?, ?>> qVar = this.f6566i;
        int size = qVar.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            jMax = Math.max(jMax, qVar.get(i10).f6587k.m());
        }
        M0.q<C0<?>> qVar2 = this.f6567j;
        int size2 = qVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            jMax = Math.max(jMax, qVar2.get(i11).b());
        }
        return jMax;
    }

    public final boolean c() {
        M0.q<C0<S>.d<?, ?>> qVar = this.f6566i;
        int size = qVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            qVar.get(i10).getClass();
        }
        M0.q<C0<?>> qVar2 = this.f6567j;
        int size2 = qVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (qVar2.get(i11).c()) {
                return true;
            }
        }
        return false;
    }

    public final long d() {
        C0<?> c10 = this.f6559b;
        return c10 != null ? c10.d() : this.f6563f.m();
    }

    public final b<S> e() {
        return (b) this.f6562e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f() {
        return ((Boolean) this.f6568k.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [I.s, V extends I.s] */
    public final void g(long j10, boolean z10) {
        p506z0.B0 b10 = this.f6564g;
        long jM = b10.m();
        C1230b0 c1230b0 = this.f6558a;
        if (jM == Long.MIN_VALUE) {
            b10.r(j10);
            ((p506z0.C0) c1230b0.f6668a).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((p506z0.C0) c1230b0.f6668a).getValue()).booleanValue()) {
            ((p506z0.C0) c1230b0.f6668a).setValue(Boolean.TRUE);
        }
        this.f6565h.setValue(Boolean.FALSE);
        M0.q<C0<S>.d<?, ?>> qVar = this.f6566i;
        int size = qVar.size();
        boolean z11 = true;
        for (int i10 = 0; i10 < size; i10++) {
            C0<S>.d<?, ?> dVar = qVar.get(i10);
            boolean zBooleanValue = ((Boolean) dVar.f6582e.getValue()).booleanValue();
            p506z0.C0 c10 = dVar.f6582e;
            if (!zBooleanValue) {
                long jD = z10 ? dVar.d().d() : j10;
                dVar.f6585h.setValue(dVar.d().f(jD));
                dVar.f6586j = dVar.d().b(jD);
                if (dVar.d().c(jD)) {
                    c10.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c10.getValue()).booleanValue()) {
                z11 = false;
            }
        }
        M0.q<C0<?>> qVar2 = this.f6567j;
        int size2 = qVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            C0<?> c11 = qVar2.get(i11);
            T value = c11.f6561d.getValue();
            C1230b0 c1230b1 = c11.f6558a;
            if (!kotlin.jvm.internal.l.c(value, c1230b1.f6712b.getValue())) {
                c11.g(j10, z10);
            }
            if (!kotlin.jvm.internal.l.c(c11.f6561d.getValue(), c1230b1.f6712b.getValue())) {
                z11 = false;
            }
        }
        if (z11) {
            h();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h() {
        this.f6564g.r(Long.MIN_VALUE);
        C1230b0 c1230b0 = this.f6558a;
        if (c1230b0 != null) {
            c1230b0.F(this.f6561d.getValue());
        }
        if (this.f6559b == null) {
            this.f6563f.r(0L);
        }
        ((p506z0.C0) c1230b0.f6668a).setValue(Boolean.FALSE);
        M0.q<C0<?>> qVar = this.f6567j;
        int size = qVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            qVar.get(i10).h();
        }
    }

    public final void i(Object obj, Object obj2) {
        this.f6564g.r(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        C1230b0 c1230b0 = this.f6558a;
        ((p506z0.C0) c1230b0.f6668a).setValue(bool);
        boolean zF = f();
        p506z0.C0 c10 = this.f6561d;
        p506z0.C0 c11 = c1230b0.f6712b;
        if (!zF || !kotlin.jvm.internal.l.c(c11.getValue(), obj) || !kotlin.jvm.internal.l.c(c10.getValue(), obj2)) {
            if (!kotlin.jvm.internal.l.c(c11.getValue(), obj)) {
                c1230b0.F(obj);
            }
            c10.setValue(obj2);
            this.f6568k.setValue(Boolean.TRUE);
            this.f6562e.setValue(new c(obj, obj2));
        }
        M0.q<C0<?>> qVar = this.f6567j;
        int size = qVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0<?> c12 = qVar.get(i10);
            kotlin.jvm.internal.l.e(c12, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c12.f()) {
                c12.i(c12.f6558a.f6712b.getValue(), c12.f6561d.getValue());
            }
        }
        M0.q<C0<S>.d<?, ?>> qVar2 = this.f6566i;
        int size2 = qVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            qVar2.get(i11).e();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(S s10) {
        p506z0.C0 c10 = this.f6561d;
        if (kotlin.jvm.internal.l.c(c10.getValue(), s10)) {
            return;
        }
        this.f6562e.setValue(new c(c10.getValue(), s10));
        C1230b0 c1230b0 = this.f6558a;
        if (!kotlin.jvm.internal.l.c(c1230b0.f6712b.getValue(), c10.getValue())) {
            c1230b0.F(c10.getValue());
        }
        c10.setValue(s10);
        if (this.f6564g.m() == Long.MIN_VALUE) {
            this.f6565h.setValue(Boolean.TRUE);
        }
        M0.q<C0<S>.d<?, ?>> qVar = this.f6566i;
        int size = qVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            qVar.get(i10).f6583f.o(-2.0f);
        }
    }

    public final String toString() {
        M0.q<C0<S>.d<?, ?>> qVar = this.f6566i;
        int size = qVar.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + qVar.get(i10) + ", ";
        }
        return str;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
