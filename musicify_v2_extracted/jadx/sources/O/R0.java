package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cc.a f13846a = new Cc.a(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f13847b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13848c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f13849d = new c();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O0.k {
        @Override // p108ei.e
        public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
            return pVar.invoke(r10, this);
        }

        @Override // p108ei.e
        public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
            return (E) ei.e.a.C0675a.a(this, bVar);
        }

        @Override // O0.k
        public final float m() {
            return 1.0f;
        }

        @Override // p108ei.e
        public final p108ei.e minusKey(ei.e.b<?> bVar) {
            return ei.e.a.C0675a.b(this, bVar);
        }

        @Override // p108ei.e
        public final p108ei.e plus(p108ei.e eVar) {
            return ei.e.a.C0675a.c(this, eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements O1.c {
        @Override // O1.c
        public final float getDensity() {
            return 1.0f;
        }

        @Override // O1.c
        public final float y1() {
            return 1.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(m1 m1Var, long j10, p150gi.c cVar) {
        S0 s10;
        kotlin.jvm.internal.C c10;
        m1 m1Var2;
        if (cVar instanceof S0) {
            s10 = (S0) cVar;
            int i10 = s10.f13854d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s10.f13854d = i10 - Integer.MIN_VALUE;
            } else {
                s10 = new S0(cVar);
            }
        } else {
            s10 = new S0(cVar);
        }
        Object obj = s10.f13853c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = s10.f13854d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            c10 = new kotlin.jvm.internal.C();
            K.O0 o10 = K.O0.Default;
            U0 u9 = new U0(m1Var, j10, c10, null);
            s10.f13851a = m1Var;
            s10.f13852b = c10;
            s10.f13854d = 1;
            if (m1Var.f(o10, u9, s10) == aVar) {
                return aVar;
            }
            m1Var2 = m1Var;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.jvm.internal.C c11 = s10.f13852b;
            m1 m1Var3 = s10.f13851a;
            p020ai.r.b(obj);
            c10 = c11;
            m1Var2 = m1Var3;
        }
        return new U0.c(m1Var2.h(c10.f62966a));
    }

    public static O0.i b(O0.i iVar, e1 e1Var, D0 d10, boolean z10, boolean z11, Q.k kVar) {
        return iVar.d1(new Q0(e1Var, d10, z10, z11, kVar));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O0 {
        @Override // O.O0
        public final float c(float f10) {
            return f10;
        }
    }
}
