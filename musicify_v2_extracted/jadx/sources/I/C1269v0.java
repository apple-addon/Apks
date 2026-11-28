package I;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p506z0.C6987m0;

/* JADX INFO: renamed from: I.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1269v0 {
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static final Object a(float f10, float f11, float f12, InterfaceC1249l interfaceC1249l, p308oi.p pVar, p150gi.i iVar) {
        T0 t9 = i1.f6768a;
        Object f13 = new Float(f10);
        Float f14 = new Float(f11);
        Object f15 = new Float(f12);
        p308oi.l<T, V> lVar = t9.f6679a;
        AbstractC1262s abstractC1262sC = (AbstractC1262s) lVar.invoke((T) f15);
        if (abstractC1262sC == null) {
            abstractC1262sC = ((AbstractC1262s) lVar.invoke((T) f13)).c();
        }
        AbstractC1262s abstractC1262s = abstractC1262sC;
        Object objB = b(new C1253n(t9, f13, abstractC1262s, 56), new C1271w0(interfaceC1249l, t9, f13, f14, abstractC1262s), Long.MIN_VALUE, new C1256o0(0, pVar), iVar);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objB != aVar) {
            objB = Unit.f62964a;
        }
        return objB == aVar ? objB : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:69:0x0173  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [I.k, T] */
    public static final Object b(C1253n c1253n, InterfaceC1241h interfaceC1241h, long j10, final p308oi.l lVar, p150gi.c cVar) {
        C1267u0 c1267u0;
        final kotlin.jvm.internal.F f10;
        final C1253n c1253n2;
        C1253n c1253n3;
        kotlin.jvm.internal.F f11;
        Object objO;
        p308oi.l lVar2;
        C1247k c1247k;
        C1247k c1247k2;
        Object objO2;
        final InterfaceC1241h interfaceC1241h2 = interfaceC1241h;
        if (cVar instanceof C1267u0) {
            c1267u0 = (C1267u0) cVar;
            int i10 = c1267u0.f6896f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1267u0.f6896f = i10 - Integer.MIN_VALUE;
            } else {
                c1267u0 = new C1267u0(cVar);
            }
        } else {
            c1267u0 = new C1267u0(cVar);
        }
        C1267u0 c1267u1 = c1267u0;
        Object obj = c1267u1.f6895e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1267u1.f6896f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            final Object objF = interfaceC1241h2.f(0L);
            final AbstractC1262s abstractC1262sB = interfaceC1241h2.b(0L);
            f10 = new kotlin.jvm.internal.F();
            if (j10 == Long.MIN_VALUE) {
                try {
                    final float fH = h(c1267u1.getContext());
                    c1253n2 = c1253n;
                    try {
                        p308oi.l lVar3 = new p308oi.l() { // from class: I.p0
                            /* JADX WARN: Type inference failed for: r0v0, types: [I.k, T] */
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) {
                                long jLongValue = ((Long) obj2).longValue();
                                InterfaceC1241h interfaceC1241h3 = interfaceC1241h2;
                                S0 s0E = interfaceC1241h3.e();
                                Object objG = interfaceC1241h3.g();
                                C1253n c1253n4 = c1253n2;
                                ?? c1247k3 = new C1247k(objF, s0E, abstractC1262sB, jLongValue, objG, jLongValue, new C1263s0(c1253n4, 0));
                                C1269v0.g(c1247k3, jLongValue, fH, interfaceC1241h3, c1253n4, lVar);
                                f10.f62969a = c1247k3;
                                return Unit.f62964a;
                            }
                        };
                        f11 = f10;
                        try {
                            c1267u1.f6891a = c1253n2;
                            c1267u1.f6892b = interfaceC1241h2;
                            c1267u1.f6893c = lVar;
                            c1267u1.f6894d = f11;
                            c1267u1.f6896f = 1;
                            if (interfaceC1241h2.a()) {
                                objO = L.a(lVar3, c1267u1);
                            } else {
                                objO = C6987m0.a(c1267u1.getContext()).o(new C1265t0(lVar3, 0), c1267u1);
                            }
                            if (objO != aVar) {
                                c1253n3 = c1253n2;
                                lVar2 = lVar;
                                f10 = f11;
                            }
                            return aVar;
                        } catch (CancellationException e10) {
                            e = e10;
                            c1253n3 = c1253n2;
                            f10 = f11;
                            c1247k = (C1247k) f10.f62969a;
                            if (c1247k != null) {
                                c1247k.f6788i.setValue(Boolean.FALSE);
                            }
                            c1247k2 = (C1247k) f10.f62969a;
                            if (c1247k2 != null) {
                                c1253n3.f6807f = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        c1253n3 = c1253n2;
                        c1247k = (C1247k) f10.f62969a;
                        if (c1247k != null) {
                            c1247k.f6788i.setValue(Boolean.FALSE);
                        }
                        c1247k2 = (C1247k) f10.f62969a;
                        if (c1247k2 != null && c1247k2.f6786g == c1253n3.f6805d) {
                            c1253n3.f6807f = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    c1253n2 = c1253n;
                }
            } else {
                f11 = f10;
                try {
                    ?? c1247k3 = new C1247k(objF, interfaceC1241h2.e(), abstractC1262sB, j10, interfaceC1241h2.g(), j10, new C1260q0(c1253n, 0));
                    g(c1247k3, j10, h(c1267u1.getContext()), interfaceC1241h2, c1253n, lVar);
                    f11.f62969a = c1247k3;
                    c1253n3 = c1253n;
                    interfaceC1241h2 = interfaceC1241h;
                    lVar2 = lVar;
                    f10 = f11;
                } catch (CancellationException e13) {
                    e = e13;
                    c1253n3 = c1253n;
                    f10 = f11;
                    c1247k = (C1247k) f10.f62969a;
                    if (c1247k != null) {
                        c1247k.f6788i.setValue(Boolean.FALSE);
                    }
                    c1247k2 = (C1247k) f10.f62969a;
                    if (c1247k2 != null) {
                        c1253n3.f6807f = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = c1267u1.f6894d;
            lVar2 = c1267u1.f6893c;
            interfaceC1241h2 = c1267u1.f6892b;
            c1253n3 = c1267u1.f6891a;
            try {
                p020ai.r.b(obj);
            } catch (CancellationException e14) {
                e = e14;
                c1247k = (C1247k) f10.f62969a;
                if (c1247k != null) {
                    c1247k.f6788i.setValue(Boolean.FALSE);
                }
                c1247k2 = (C1247k) f10.f62969a;
                if (c1247k2 != null) {
                    c1253n3.f6807f = false;
                }
                throw e;
            }
        }
        do {
            T t9 = f10.f62969a;
            kotlin.jvm.internal.l.d(t9);
            if (!((Boolean) ((C1247k) t9).f6788i.getValue()).booleanValue()) {
                return Unit.f62964a;
            }
            final float fH2 = h(c1267u1.getContext());
            final kotlin.jvm.internal.F f12 = f10;
            final p308oi.l lVar4 = lVar2;
            final InterfaceC1241h interfaceC1241h3 = interfaceC1241h2;
            final C1253n c1253n4 = c1253n3;
            try {
                p308oi.l lVar5 = new p308oi.l() { // from class: I.r0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        long jLongValue = ((Long) obj2).longValue();
                        T t10 = f12.f62969a;
                        kotlin.jvm.internal.l.d(t10);
                        C1269v0.g((C1247k) t10, jLongValue, fH2, interfaceC1241h3, c1253n4, lVar4);
                        return Unit.f62964a;
                    }
                };
                f10 = f12;
                interfaceC1241h2 = interfaceC1241h3;
                c1253n3 = c1253n4;
                lVar2 = lVar4;
                c1267u1.f6891a = c1253n3;
                c1267u1.f6892b = interfaceC1241h2;
                c1267u1.f6893c = lVar2;
                c1267u1.f6894d = f10;
                c1267u1.f6896f = 2;
                if (interfaceC1241h2.a()) {
                    objO2 = L.a(lVar5, c1267u1);
                } else {
                    objO2 = C6987m0.a(c1267u1.getContext()).o(new C1265t0(lVar5, 0), c1267u1);
                }
            } catch (CancellationException e15) {
                e = e15;
                f10 = f12;
                c1253n3 = c1253n4;
                c1247k = (C1247k) f10.f62969a;
                if (c1247k != null) {
                    c1247k.f6788i.setValue(Boolean.FALSE);
                }
                c1247k2 = (C1247k) f10.f62969a;
                if (c1247k2 != null) {
                    c1253n3.f6807f = false;
                }
                throw e;
            }
        } while (objO2 != aVar);
        return aVar;
    }

    public static /* synthetic */ Object c(float f10, float f11, InterfaceC1249l interfaceC1249l, p308oi.p pVar, p150gi.i iVar, int i10) {
        if ((i10 & 8) != 0) {
            interfaceC1249l = C1251m.e(0.0f, 0.0f, null, 7);
        }
        return a(f10, f11, 0.0f, interfaceC1249l, pVar, iVar);
    }

    public static final Object d(C1253n c1253n, InterfaceC1274y interfaceC1274y, boolean z10, p308oi.l lVar, p150gi.c cVar) {
        Object objB = b(c1253n, new C1272x(interfaceC1274y, c1253n.f6802a, c1253n.f6803b.getValue(), c1253n.f6804c), z10 ? c1253n.f6805d : Long.MIN_VALUE, lVar, cVar);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    public static final Object e(C1253n c1253n, Float f10, InterfaceC1249l interfaceC1249l, boolean z10, p308oi.l lVar, p150gi.c cVar) {
        Object objB = b(c1253n, new C1271w0(interfaceC1249l, c1253n.f6802a, c1253n.f6803b.getValue(), f10, c1253n.f6804c), z10 ? c1253n.f6805d : Long.MIN_VALUE, lVar, cVar);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    public static /* synthetic */ Object f(C1253n c1253n, Float f10, InterfaceC1249l interfaceC1249l, boolean z10, p308oi.l lVar, p150gi.c cVar, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC1249l = C1251m.e(0.0f, 0.0f, null, 7);
        }
        InterfaceC1249l interfaceC1249l2 = interfaceC1249l;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            lVar = new Fj.o(1);
        }
        return e(c1253n, f10, interfaceC1249l2, z11, lVar, cVar);
    }

    public static final <T, V extends AbstractC1262s> void g(C1247k<T, V> c1247k, long j10, float f10, InterfaceC1241h<T, V> interfaceC1241h, C1253n<T, V> c1253n, p308oi.l<? super C1247k<T, V>, Unit> lVar) {
        long jD = f10 == 0.0f ? interfaceC1241h.d() : (long) ((j10 - c1247k.f6782c) / f10);
        c1247k.f6786g = j10;
        c1247k.f6784e.setValue(interfaceC1241h.f(jD));
        c1247k.f6785f = (V) interfaceC1241h.b(jD);
        if (interfaceC1241h.c(jD)) {
            c1247k.f6787h = c1247k.f6786g;
            c1247k.f6788i.setValue(Boolean.FALSE);
        }
        i(c1247k, c1253n);
        lVar.invoke(c1247k);
    }

    public static final float h(p108ei.e eVar) {
        O0.k kVar = (O0.k) eVar.get(O0.k.a.f14379a);
        float fM = kVar != null ? kVar.m() : 1.0f;
        if (fM >= 0.0f) {
            return fM;
        }
        C1240g0.b("negative scale factor");
        return fM;
    }

    public static final <T, V extends AbstractC1262s> void i(C1247k<T, V> c1247k, C1253n<T, V> c1253n) {
        c1253n.f6803b.setValue(c1247k.f6784e.getValue());
        V v9 = c1253n.f6804c;
        V v10 = c1247k.f6785f;
        int iB = v9.b();
        for (int i10 = 0; i10 < iB; i10++) {
            v9.e(v10.a(i10), i10);
        }
        c1253n.f6806e = c1247k.f6787h;
        c1253n.f6805d = c1247k.f6786g;
        c1253n.f6807f = ((Boolean) c1247k.f6788i.getValue()).booleanValue();
    }
}
