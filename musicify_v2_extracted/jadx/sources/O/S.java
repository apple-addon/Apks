package O;

import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.C5058o;
import p173i1.C5060q;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f13850a = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a A[LOOP:0: B:23:0x0076->B:27:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x008e A[EDGE_INSN: B:54:0x008e->B:29:0x008e BREAK  A[LOOP:0: B:23:0x0076->B:27:0x008a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0064 -> B:22:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(p173i1.InterfaceC5046c r17, long r18, p150gi.c r20) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.S.a(i1.c, long, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd A[LOOP:0: B:25:0x00b4->B:29:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8 A[EDGE_INSN: B:67:0x00d8->B:31:0x00d8 BREAK  A[LOOP:0: B:25:0x00b4->B:29:0x00cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x016c -> B:61:0x0173). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(p173i1.InterfaceC5046c r21, long r22, p308oi.p r24, p150gi.a r25) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.S.b(i1.c, long, oi.p, gi.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.F] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, i1.x] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, java.util.List] */
    public static final Object c(InterfaceC5046c interfaceC5046c, long j10, p150gi.a aVar) {
        K k10;
        Object obj;
        kotlin.jvm.internal.B b10;
        Object obj2;
        if (aVar instanceof K) {
            k10 = (K) aVar;
            int i10 = k10.f13778e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                k10.f13778e = i10 - Integer.MIN_VALUE;
            } else {
                k10 = new K(aVar);
            }
        } else {
            k10 = new K(aVar);
        }
        Object obj3 = k10.f13777d;
        Object obj4 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = k10.f13778e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj3);
                if (!h(interfaceC5046c.R0(), j10)) {
                    ?? r12 = interfaceC5046c.R0().f59518a;
                    int size = ((Collection) r12).size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            obj = null;
                            break;
                        }
                        obj = r12.get(i12);
                        if (p173i1.w.a(((p173i1.x) obj).f59531a, j10)) {
                            break;
                        }
                        i12++;
                    }
                    ?? r11 = (p173i1.x) obj;
                    if (r11 != 0) {
                        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                        kotlin.jvm.internal.F f11 = new kotlin.jvm.internal.F();
                        f11.f62969a = r11;
                        long jB = interfaceC5046c.getViewConfiguration().b();
                        kotlin.jvm.internal.B b11 = new kotlin.jvm.internal.B();
                        p308oi.p l = new L(b11, f11, f10, null);
                        k10.f13774a = r11;
                        k10.f13775b = f10;
                        k10.f13776c = b11;
                        k10.f13778e = 1;
                        if (interfaceC5046c.c1(jB, l, k10) == obj4) {
                            return obj4;
                        }
                        b10 = b11;
                        j10 = f10;
                        obj2 = r11;
                    }
                }
                return null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b10 = k10.f13776c;
            kotlin.jvm.internal.F f12 = k10.f13775b;
            p173i1.x xVar = k10.f13774a;
            p020ai.r.b(obj3);
            j10 = f12;
            obj2 = xVar;
            if (b10.f62965a) {
                p173i1.x xVar2 = (p173i1.x) j10.f62969a;
                return xVar2 == null ? obj2 : xVar2;
            }
            return null;
        } catch (C5060q unused) {
            p173i1.x xVar3 = (p173i1.x) j10.f62969a;
            return xVar3 == null ? obj2 : xVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d0 A[LOOP:0: B:25:0x00b7->B:29:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00db A[EDGE_INSN: B:67:0x00db->B:31:0x00db BREAK  A[LOOP:0: B:25:0x00b7->B:29:0x00d0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0165 -> B:61:0x016b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(p173i1.InterfaceC5046c r21, long r22, p233l0.W0 r24, p150gi.a r25) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.S.d(i1.c, long, l0.W0, gi.a):java.lang.Object");
    }

    public static final Object e(p173i1.E e10, final p308oi.l<? super U0.c, Unit> lVar, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, p308oi.p<? super p173i1.x, ? super U0.c, Unit> pVar, Continuation<? super Unit> continuation) {
        Object objB = C1755i0.b(e10, new N(new H(0), new kotlin.jvm.internal.E(), null, new p308oi.q() { // from class: O.G
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                lVar.invoke(new U0.c(((p173i1.x) obj2).f59533c));
                return Unit.f62964a;
            }
        }, pVar, aVar2, new K.P(aVar, 1), null), continuation);
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        if (objB != aVar3) {
            objB = Unit.f62964a;
        }
        return objB == aVar3 ? objB : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(p173i1.InterfaceC5046c r4, long r5, p308oi.l r7, p150gi.a r8) {
        /*
            boolean r0 = r8 instanceof O.P
            if (r0 == 0) goto L13
            r0 = r8
            O.P r0 = (O.P) r0
            int r1 = r0.f13830d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13830d = r1
            goto L18
        L13:
            O.P r0 = new O.P
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f13829c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13830d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            oi.l r4 = r0.f13828b
            i1.c r5 = r0.f13827a
            p020ai.r.b(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r8)
        L38:
            r0.f13827a = r4
            r0.f13828b = r7
            r0.f13830d = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            i1.x r8 = (p173i1.x) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = Oc.c.g(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f59531a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: O.S.f(i1.c, long, oi.l, gi.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3 A[LOOP:0: B:24:0x008b->B:28:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x00af A[EDGE_INSN: B:72:0x00af->B:30:0x00af BREAK  A[LOOP:0: B:24:0x008b->B:28:0x00a3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0079 -> B:23:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object g(p173i1.InterfaceC5046c r17, long r18, p308oi.l r20, p150gi.a r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.S.g(i1.c, long, oi.l, gi.a):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final boolean h(C5058o c5058o, long j10) {
        Object obj;
        ?? r10 = c5058o.f59518a;
        int size = ((Collection) r10).size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = r10.get(i10);
            if (p173i1.w.a(((p173i1.x) obj).f59531a, j10)) {
                break;
            }
            i10++;
        }
        p173i1.x xVar = (p173i1.x) obj;
        if (xVar != null && xVar.f59534d) {
            z10 = true;
        }
        return true ^ z10;
    }

    public static final float i(p312p1.p1 p1Var, int i10) {
        return i10 == 2 ? p1Var.g() * f13850a : p1Var.g();
    }
}
