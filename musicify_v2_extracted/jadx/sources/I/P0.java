package I;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0 f6663a = new H0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f6664b = p020ai.l.a(p020ai.m.NONE, new I0(0));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p506z0.Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0 f6665a;

        public a(C0 c10) {
            this.f6665a = c10;
        }

        @Override // p506z0.Q
        public final void dispose() {
            C0 c10 = this.f6665a;
            c10.h();
            c10.f6558a.getClass();
        }
    }

    public static final <S, T, V extends AbstractC1262s> void a(final C0<S> c10, final C0<S>.d<T, V> dVar, final T t9, final T t10, final E<T> e10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(867041821);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(dVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c6994qI.O(t9) : c6994qI.C(t9) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c6994qI.O(t10) : c6994qI.C(t10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c6994qI.O(e10) : c6994qI.C(e10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if (!c6994qI.s(i11 & 1, (i11 & 9363) != 9362)) {
            c6994qI.I();
        } else if (c10.f()) {
            dVar.h(t9, t10, e10);
        } else {
            dVar.j(t10, e10);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: I.K0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    P0.a(c10, dVar, t9, t10, e10, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static final C0.a b(C0 c10, T0 t9, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        C0.a.C0066a c0066a;
        if ((i11 & 2) != 0) {
            str = "DeferredAnimation";
        }
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i12 > 4 && interfaceC6988n.O(c10)) || (i10 & 6) == 4;
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (z11 || objA == c0912a) {
            objA = new C0.a(t9, str);
            interfaceC6988n.t(objA);
        }
        C0.a aVar = (C0.a) objA;
        if ((i12 <= 4 || !interfaceC6988n.O(c10)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zC = interfaceC6988n.C(aVar) | z10;
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == c0912a) {
            objA2 = new G0(c10, 0, aVar);
            interfaceC6988n.t(objA2);
        }
        p506z0.V.c(aVar, (p308oi.l) objA2, interfaceC6988n);
        if (c10.f() && (c0066a = (C0.a.C0066a) aVar.f6570b.getValue()) != null) {
            kotlin.jvm.internal.n nVar = c0066a.f6574c;
            C0<S> c11 = C0.this;
            c0066a.f6572a.h((T) nVar.invoke(c11.e().e()), (T) c0066a.f6574c.invoke(c11.e().b()), (E<T>) ((E) c0066a.f6573b.invoke(c11.e())));
        }
        return aVar;
    }

    public static final C0.d c(C0 c10, Object obj, Object obj2, E e10, S0 s10, InterfaceC6988n interfaceC6988n, int i10) {
        boolean zO = interfaceC6988n.O(c10);
        Object objA = interfaceC6988n.A();
        Object obj3 = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj3) {
            M0.g gVarA = M0.g.a.a();
            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            M0.g gVarB = M0.g.a.b(gVarA);
            try {
                AbstractC1262s abstractC1262s = (AbstractC1262s) s10.a().invoke(obj2);
                abstractC1262s.d();
                objA = new C0.d(obj, abstractC1262s, s10);
                M0.g.a.d(gVarA, gVarB, lVarE);
                interfaceC6988n.t(objA);
            } catch (Throwable th2) {
                M0.g.a.d(gVarA, gVarB, lVarE);
                throw th2;
            }
        }
        C0.d dVar = (C0.d) objA;
        a(c10, dVar, obj, obj2, e10, interfaceC6988n, 0);
        boolean zO2 = interfaceC6988n.O(c10) | interfaceC6988n.O(dVar);
        Object objA2 = interfaceC6988n.A();
        if (zO2 || objA2 == obj3) {
            objA2 = new D1.h(c10, 1, dVar);
            interfaceC6988n.t(objA2);
        }
        p506z0.V.c(dVar, (p308oi.l) objA2, interfaceC6988n);
        return dVar;
    }

    public static final C0 d(C1230b0 c1230b0, String str, InterfaceC6988n interfaceC6988n, int i10) {
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(c1230b0)) || (i10 & 6) == 4;
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (z10 || objA == obj) {
            M0.g gVarA = M0.g.a.a();
            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            M0.g gVarB = M0.g.a.b(gVarA);
            try {
                Object c10 = new C0(c1230b0, null, str);
                M0.g.a.d(gVarA, gVarB, lVarE);
                interfaceC6988n.t(c10);
                objA = c10;
            } catch (Throwable th2) {
                M0.g.a.d(gVarA, gVarB, lVarE);
                throw th2;
            }
        }
        C0 c11 = (C0) objA;
        interfaceC6988n.P(-1357145920);
        c11.a(c1230b0.f6713c.getValue(), interfaceC6988n, 0);
        interfaceC6988n.J();
        boolean zO = interfaceC6988n.O(c11);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new E0(c11, 0);
            interfaceC6988n.t(objA2);
        }
        p506z0.V.c(c11, (p308oi.l) objA2, interfaceC6988n);
        return c11;
    }

    public static final <T> C0<T> e(T t9, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new C0(new C1230b0(t9), null, str);
            interfaceC6988n.t(objA);
        }
        C0<T> c10 = (C0) objA;
        c10.a(t9, interfaceC6988n, (i10 & 8) | 48 | (i10 & 14));
        Object objA2 = interfaceC6988n.A();
        if (objA2 == c0912a) {
            objA2 = new D1.g(c10, 1);
            interfaceC6988n.t(objA2);
        }
        p506z0.V.c(c10, (p308oi.l) objA2, interfaceC6988n);
        return c10;
    }
}
