package K2;

import Nj.C1699g;
import Nj.J0;
import Qj.InterfaceC1832g;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1585m<T> implements InterfaceC1581i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f10047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1575c<T> f10048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.G f10049c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J0 f10053g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1585m<T>.a f10055i;
    public final g0<Z.a<T>> l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qj.m0 f10050d = new Qj.m0(new C1587o(this, null));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zj.c f10051e = Zj.d.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f10054h = new K();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f10056j = p020ai.l.b(new C(this));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p020ai.t f10057k = p020ai.l.b(new C1586n(this));

    /* JADX INFO: renamed from: K2.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Aj.C {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<? extends p308oi.p<? super X<T>, ? super Continuation<? super Unit>, ? extends Object>> f10058c;

        public a(List<? extends p308oi.p<? super X<T>, ? super Continuation<? super Unit>, ? extends Object>> list) {
            super(2);
            this.f10058c = p042bi.v.M0(list);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
        
            if (r7 == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
        
            if (r7 == r1) goto L27;
         */
        @Override // Aj.C
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object d(p150gi.c r7) throws K2.C1574b {
            /*
                r6 = this;
                boolean r0 = r7 instanceof K2.C1582j
                if (r0 == 0) goto L13
                r0 = r7
                K2.j r0 = (K2.C1582j) r0
                int r1 = r0.f10021d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f10021d = r1
                goto L18
            L13:
                K2.j r0 = new K2.j
                r0.<init>(r6, r7)
            L18:
                java.lang.Object r7 = r0.f10019b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f10021d
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                K2.m$a r6 = r0.f10018a
                p020ai.r.b(r7)
                goto L5f
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                K2.m$a r6 = r0.f10018a
                p020ai.r.b(r7)
                goto L6e
            L3a:
                p020ai.r.b(r7)
                java.util.List<? extends oi.p<? super K2.X<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>> r7 = r6.f10058c
                K2.m<T> r2 = K2.C1585m.this
                if (r7 == 0) goto L62
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L4a
                goto L62
            L4a:
                K2.Y r7 = r2.g()
                K2.l r4 = new K2.l
                r5 = 0
                r4.<init>(r2, r6, r5)
                r0.f10018a = r6
                r0.f10021d = r3
                java.lang.Object r7 = r7.c(r4, r0)
                if (r7 != r1) goto L5f
                goto L6d
            L5f:
                K2.d r7 = (K2.C1576d) r7
                goto L70
            L62:
                r0.f10018a = r6
                r0.f10021d = r4
                r7 = 0
                java.lang.Object r7 = K2.C1585m.f(r2, r7, r0)
                if (r7 != r1) goto L6e
            L6d:
                return r1
            L6e:
                K2.d r7 = (K2.C1576d) r7
            L70:
                K2.m<T> r6 = K2.C1585m.this
                K2.K r6 = r6.f10054h
                r6.b(r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: K2.C1585m.a.d(gi.c):java.lang.Object");
        }
    }

    public C1585m(P p8, List list, InterfaceC1575c interfaceC1575c, Nj.G g10) {
        this.f10047a = p8;
        this.f10048b = interfaceC1575c;
        this.f10049c = g10;
        this.f10055i = new a(list);
        this.l = new g0<>(g10, new F(this), G.f9913a, new H(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(C1585m c1585m, p150gi.c cVar) {
        C1588p c1588p;
        Zj.c cVar2;
        c1585m.getClass();
        if (cVar instanceof C1588p) {
            c1588p = (C1588p) cVar;
            int i10 = c1588p.f10085e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1588p.f10085e = i10 - Integer.MIN_VALUE;
            } else {
                c1588p = new C1588p(c1585m, cVar);
            }
        } else {
            c1588p = new C1588p(c1585m, cVar);
        }
        Object obj = c1588p.f10083c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1588p.f10085e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            c1588p.f10081a = c1585m;
            cVar2 = c1585m.f10051e;
            c1588p.f10082b = cVar2;
            c1588p.f10085e = 1;
            if (cVar2.a(c1588p) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Zj.c cVar3 = c1588p.f10082b;
            C1585m c1585m2 = c1588p.f10081a;
            p020ai.r.b(obj);
            cVar2 = cVar3;
            c1585m = c1585m2;
        }
        try {
            int i12 = c1585m.f10052f - 1;
            c1585m.f10052f = i12;
            if (i12 == 0) {
                J0 j10 = c1585m.f10053g;
                if (j10 != null) {
                    j10.a(null);
                }
                c1585m.f10053g = null;
            }
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        } finally {
            cVar2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bd, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [K2.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [K2.m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(K2.C1585m r9, K2.Z.a r10, p150gi.c r11) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.C1585m.c(K2.m, K2.Z$a, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(C1585m c1585m, p150gi.c cVar) {
        C1590s c1590s;
        Zj.c cVar2;
        c1585m.getClass();
        if (cVar instanceof C1590s) {
            c1590s = (C1590s) cVar;
            int i10 = c1590s.f10101e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1590s.f10101e = i10 - Integer.MIN_VALUE;
            } else {
                c1590s = new C1590s(c1585m, cVar);
            }
        } else {
            c1590s = new C1590s(c1585m, cVar);
        }
        Object obj = c1590s.f10099c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1590s.f10101e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            c1590s.f10097a = c1585m;
            cVar2 = c1585m.f10051e;
            c1590s.f10098b = cVar2;
            c1590s.f10101e = 1;
            if (cVar2.a(c1590s) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Zj.c cVar3 = c1590s.f10098b;
            C1585m c1585m2 = c1590s.f10097a;
            p020ai.r.b(obj);
            cVar2 = cVar3;
            c1585m = c1585m2;
        }
        try {
            int i12 = c1585m.f10052f + 1;
            c1585m.f10052f = i12;
            if (i12 == 1) {
                c1585m.f10053g = C1699g.c(c1585m.f10049c, null, null, new C1591t(c1585m, null), 3);
            }
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        } finally {
            cVar2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(C1585m c1585m, boolean z10, Continuation continuation) {
        C1593v c1593v;
        C1585m c1585m2;
        k0 k0Var;
        C1585m c1585m3;
        Pair pair;
        k0 k0Var2;
        c1585m.getClass();
        if (continuation instanceof C1593v) {
            c1593v = (C1593v) continuation;
            int i10 = c1593v.f10115f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1593v.f10115f = i10 - Integer.MIN_VALUE;
            } else {
                c1593v = new C1593v(c1585m, continuation);
            }
        } else {
            c1593v = new C1593v(c1585m, continuation);
        }
        Object objD = c1593v.f10113d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1593v.f10115f;
        if (i11 == 0) {
            p020ai.r.b(objD);
            k0 k0VarA = c1585m.f10054h.a();
            if (k0VarA instanceof n0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            Y yG = c1585m.g();
            c1593v.f10110a = c1585m;
            c1593v.f10111b = k0VarA;
            c1593v.f10112c = z10;
            c1593v.f10115f = 1;
            Integer version = yG.getVersion();
            if (version != aVar) {
                c1585m2 = c1585m;
                k0Var = k0VarA;
                objD = version;
            }
            return aVar;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c1585m3 = c1593v.f10110a;
                p020ai.r.b(objD);
                pair = (Pair) objD;
                k0Var2 = (k0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    c1585m3.f10054h.b(k0Var2);
                }
                return k0Var2;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1585m3 = c1593v.f10110a;
            p020ai.r.b(objD);
            pair = (Pair) objD;
            k0Var2 = (k0) pair.component1();
            if (((Boolean) pair.component2()).booleanValue()) {
                c1585m3.f10054h.b(k0Var2);
            }
            return k0Var2;
        }
        z10 = c1593v.f10112c;
        k0Var = c1593v.f10111b;
        c1585m2 = c1593v.f10110a;
        p020ai.r.b(objD);
        int iIntValue = ((Number) objD).intValue();
        boolean z11 = k0Var instanceof C1576d;
        int i12 = z11 ? k0Var.f10033a : -1;
        if (z11 && iIntValue == i12) {
            return k0Var;
        }
        if (z10) {
            Y yG2 = c1585m2.g();
            C1594w c1594w = new C1594w(c1585m2, null);
            c1593v.f10110a = c1585m2;
            c1593v.f10111b = null;
            c1593v.f10115f = 2;
            objD = yG2.c(c1594w, c1593v);
            if (objD != aVar) {
                c1585m3 = c1585m2;
                pair = (Pair) objD;
                k0Var2 = (k0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    c1585m3.f10054h.b(k0Var2);
                }
                return k0Var2;
            }
        } else {
            Y yG3 = c1585m2.g();
            C1595x c1595x = new C1595x(c1585m2, i12, null);
            c1593v.f10110a = c1585m2;
            c1593v.f10111b = null;
            c1593v.f10115f = 3;
            objD = yG3.d(c1595x, c1593v);
            if (objD != aVar) {
                c1585m3 = c1585m2;
                pair = (Pair) objD;
                k0Var2 = (k0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    c1585m3.f10054h.b(k0Var2);
                }
                return k0Var2;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[Catch: b -> 0x0062, TryCatch #0 {b -> 0x0062, blocks: (B:19:0x005d, B:54:0x0101, B:24:0x006b, B:51:0x00e3, B:32:0x0088, B:40:0x00a2, B:42:0x00a8, B:36:0x0091, B:48:0x00d0), top: B:78:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[Catch: all -> 0x016a, TryCatch #1 {all -> 0x016a, blocks: (B:61:0x012c, B:63:0x013e, B:64:0x0146), top: B:79:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #1 {all -> 0x016a, blocks: (B:61:0x012c, B:63:0x013e, B:64:0x0146), top: B:79:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object f(C1585m c1585m, boolean z10, p150gi.c cVar) throws C1574b {
        C1596y c1596y;
        kotlin.jvm.internal.F f10;
        C1574b c1574b;
        C1585m c1585m2;
        boolean z11;
        kotlin.jvm.internal.F f11;
        kotlin.jvm.internal.D d10;
        C1574b c1574b2;
        A a10;
        Object objC;
        kotlin.jvm.internal.D d11;
        kotlin.jvm.internal.F f12;
        int iHashCode;
        Integer version;
        C1585m c1585m3;
        int i10;
        Object obj;
        c1585m.getClass();
        if (cVar instanceof C1596y) {
            c1596y = (C1596y) cVar;
            int i11 = c1596y.f10132j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1596y.f10132j = i11 - Integer.MIN_VALUE;
            } else {
                c1596y = new C1596y(c1585m, cVar);
            }
        } else {
            c1596y = new C1596y(c1585m, cVar);
        }
        Object obj2 = (T) c1596y.f10130g;
        Object c1576d = p129fi.a.COROUTINE_SUSPENDED;
        try {
            switch (c1596y.f10132j) {
                case 0:
                    p020ai.r.b(obj2);
                    if (z10) {
                        c1596y.f10124a = c1585m;
                        c1596y.f10128e = z10;
                        c1596y.f10132j = 1;
                        obj2 = (T) c1585m.i(c1596y);
                        if (obj2 != c1576d) {
                            if (obj2 != null) {
                                iHashCode = obj2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            Y yG = c1585m.g();
                            c1596y.f10124a = c1585m;
                            c1596y.f10125b = obj2;
                            c1596y.f10128e = z10;
                            c1596y.f10129f = iHashCode;
                            c1596y.f10132j = 2;
                            version = yG.getVersion();
                            if (version != c1576d) {
                                c1585m3 = c1585m;
                                i10 = iHashCode;
                                obj = obj2;
                                obj2 = (T) version;
                                return new C1576d(i10, ((Number) obj2).intValue(), obj);
                            }
                        }
                    } else {
                        Y yG2 = c1585m.g();
                        c1596y.f10124a = c1585m;
                        c1596y.f10128e = z10;
                        c1596y.f10132j = 3;
                        obj2 = (T) yG2.getVersion();
                        if (obj2 != c1576d) {
                            int iIntValue = ((Number) obj2).intValue();
                            Y yG3 = c1585m.g();
                            C1597z c1597z = new C1597z(c1585m, iIntValue, null);
                            c1596y.f10124a = c1585m;
                            c1596y.f10128e = z10;
                            c1596y.f10132j = 4;
                            obj2 = (T) yG3.d(c1597z, c1596y);
                            if (obj2 == c1576d) {
                            }
                            return (C1576d) obj2;
                        }
                    }
                    return c1576d;
                case 1:
                    z10 = c1596y.f10128e;
                    c1585m = (C1585m) c1596y.f10124a;
                    p020ai.r.b(obj2);
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    Y yG4 = c1585m.g();
                    c1596y.f10124a = c1585m;
                    c1596y.f10125b = obj2;
                    c1596y.f10128e = z10;
                    c1596y.f10129f = iHashCode;
                    c1596y.f10132j = 2;
                    version = yG4.getVersion();
                    if (version != c1576d) {
                        c1585m3 = c1585m;
                        i10 = iHashCode;
                        obj = obj2;
                        obj2 = (T) version;
                        return new C1576d(i10, ((Number) obj2).intValue(), obj);
                    }
                    return c1576d;
                case 2:
                    i10 = c1596y.f10129f;
                    z10 = c1596y.f10128e;
                    obj = c1596y.f10125b;
                    c1585m3 = (C1585m) c1596y.f10124a;
                    try {
                        p020ai.r.b(obj2);
                        return new C1576d(i10, ((Number) obj2).intValue(), obj);
                    } catch (C1574b e10) {
                        e = e10;
                        c1585m = c1585m3;
                        f10 = new kotlin.jvm.internal.F();
                        InterfaceC1575c<T> interfaceC1575c = c1585m.f10048b;
                        c1596y.f10124a = c1585m;
                        c1596y.f10125b = e;
                        c1596y.f10126c = f10;
                        c1596y.f10127d = f10;
                        c1596y.f10128e = z10;
                        c1596y.f10132j = 5;
                        Object objA = interfaceC1575c.a(e);
                        if (objA != c1576d) {
                            c1574b = e;
                            obj2 = (T) objA;
                            c1585m2 = c1585m;
                            z11 = z10;
                            f11 = f10;
                            f11.f62969a = (T) obj2;
                            d10 = new kotlin.jvm.internal.D();
                            try {
                                a10 = new A(f10, c1585m2, d10, null);
                                c1596y.f10124a = c1574b;
                                c1596y.f10125b = f10;
                                c1596y.f10126c = d10;
                                c1596y.f10127d = null;
                                c1596y.f10132j = 6;
                                if (z11) {
                                    c1585m2.getClass();
                                    objC = a10.invoke(c1596y);
                                } else {
                                    objC = c1585m2.g().c(new C1589q(a10, null), c1596y);
                                }
                                if (objC != c1576d) {
                                    d11 = d10;
                                    f12 = f10;
                                    T t9 = f12.f62969a;
                                    c1576d = new C1576d(t9 != null ? t9.hashCode() : 0, d11.f62967a, t9);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                c1574b2 = c1574b;
                                L0.a.g(c1574b2, th);
                                throw c1574b2;
                            }
                        }
                        return c1576d;
                    }
                case 3:
                    z10 = c1596y.f10128e;
                    c1585m = (C1585m) c1596y.f10124a;
                    p020ai.r.b(obj2);
                    int iIntValue2 = ((Number) obj2).intValue();
                    Y yG5 = c1585m.g();
                    C1597z c1597z2 = new C1597z(c1585m, iIntValue2, null);
                    c1596y.f10124a = c1585m;
                    c1596y.f10128e = z10;
                    c1596y.f10132j = 4;
                    obj2 = (T) yG5.d(c1597z2, c1596y);
                    if (obj2 == c1576d) {
                        return c1576d;
                    }
                    return (C1576d) obj2;
                case 4:
                    boolean z12 = c1596y.f10128e;
                    p020ai.r.b(obj2);
                    return (C1576d) obj2;
                case 5:
                    z11 = c1596y.f10128e;
                    f11 = c1596y.f10127d;
                    f10 = (kotlin.jvm.internal.F) c1596y.f10126c;
                    c1574b = (C1574b) c1596y.f10125b;
                    c1585m2 = (C1585m) c1596y.f10124a;
                    p020ai.r.b(obj2);
                    f11.f62969a = (T) obj2;
                    d10 = new kotlin.jvm.internal.D();
                    a10 = new A(f10, c1585m2, d10, null);
                    c1596y.f10124a = c1574b;
                    c1596y.f10125b = f10;
                    c1596y.f10126c = d10;
                    c1596y.f10127d = null;
                    c1596y.f10132j = 6;
                    if (z11) {
                        c1585m2.getClass();
                        objC = a10.invoke(c1596y);
                    } else {
                        objC = c1585m2.g().c(new C1589q(a10, null), c1596y);
                    }
                    if (objC != c1576d) {
                        d11 = d10;
                        f12 = f10;
                        T t10 = f12.f62969a;
                        c1576d = new C1576d(t10 != null ? t10.hashCode() : 0, d11.f62967a, t10);
                    }
                    return c1576d;
                case 6:
                    d11 = (kotlin.jvm.internal.D) c1596y.f10126c;
                    f12 = (kotlin.jvm.internal.F) c1596y.f10125b;
                    c1574b2 = (C1574b) c1596y.f10124a;
                    try {
                        p020ai.r.b(obj2);
                        T t11 = f12.f62969a;
                        c1576d = new C1576d(t11 != null ? t11.hashCode() : 0, d11.f62967a, t11);
                        return c1576d;
                    } catch (Throwable th3) {
                        th = th3;
                        L0.a.g(c1574b2, th);
                        throw c1574b2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C1574b e11) {
            e = e11;
        }
    }

    @Override // K2.InterfaceC1581i
    public final Object a(p308oi.p pVar, p150gi.c cVar) {
        q0 q0Var = (q0) cVar.getContext().get(p0.f10086a);
        if (q0Var != null) {
            q0Var.d(this);
        }
        return C1699g.f(new q0(q0Var, this), new E(this, pVar, null), cVar);
    }

    public final Y g() {
        return (Y) this.f10057k.getValue();
    }

    @Override // K2.InterfaceC1581i
    public final InterfaceC1832g<T> getData() {
        return this.f10050d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (r2.i(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(p150gi.c r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof K2.C1592u
            if (r0 == 0) goto L13
            r0 = r7
            K2.u r0 = (K2.C1592u) r0
            int r1 = r0.f10109e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10109e = r1
            goto L18
        L13:
            K2.u r0 = new K2.u
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f10107c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10109e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.f10106b
            K2.m r0 = r0.f10105a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L65
        L2e:
            r7 = move-exception
            goto L6f
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            K2.m r6 = r0.f10105a
            p020ai.r.b(r7)
            goto L50
        L3e:
            p020ai.r.b(r7)
            K2.Y r7 = r6.g()
            r0.f10105a = r6
            r0.f10109e = r4
            java.lang.Integer r7 = r7.getVersion()
            if (r7 != r1) goto L50
            goto L64
        L50:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            K2.m<T>$a r2 = r6.f10055i     // Catch: java.lang.Throwable -> L6d
            r0.f10105a = r6     // Catch: java.lang.Throwable -> L6d
            r0.f10106b = r7     // Catch: java.lang.Throwable -> L6d
            r0.f10109e = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r6 = r2.i(r0)     // Catch: java.lang.Throwable -> L6d
            if (r6 != r1) goto L65
        L64:
            return r1
        L65:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L68:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
            goto L6f
        L6d:
            r0 = move-exception
            goto L68
        L6f:
            K2.K r0 = r0.f10054h
            K2.a0 r1 = new K2.a0
            r1.<init>(r6, r7)
            r0.b(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.C1585m.h(gi.c):java.lang.Object");
    }

    public final Object i(p150gi.c cVar) {
        return ((l0) this.f10056j.getValue()).b(new m0(3, null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Object obj, boolean z10, p150gi.c cVar) {
        I i10;
        kotlin.jvm.internal.D d10;
        if (cVar instanceof I) {
            i10 = (I) cVar;
            int i11 = i10.f9920d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                i10.f9920d = i11 - Integer.MIN_VALUE;
            } else {
                i10 = new I(this, cVar);
            }
        } else {
            i10 = new I(this, cVar);
        }
        Object obj2 = i10.f9918b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = i10.f9920d;
        if (i12 == 0) {
            p020ai.r.b(obj2);
            kotlin.jvm.internal.D d11 = new kotlin.jvm.internal.D();
            l0 l0Var = (l0) this.f10056j.getValue();
            J j10 = new J(d11, this, obj, z10, null);
            i10.f9917a = d11;
            i10.f9920d = 1;
            if (l0Var.a(j10, i10) == aVar) {
                return aVar;
            }
            d10 = d11;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d10 = i10.f9917a;
            p020ai.r.b(obj2);
        }
        return new Integer(d10.f62967a);
    }
}
