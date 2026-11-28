package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18773a;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19964F;
import p212K.C2971P;
import p419U0.C6543c;
import p683i1.C19072o;
import p683i1.C19074q;
import p683i1.C19080w;
import p683i1.C19081x;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: O.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4178S {

    /* JADX INFO: renamed from: a */
    public static final float f14026a = ((float) 0.125d) / 18;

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
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m6329a(p683i1.InterfaceC19060c r17, long r18, gi.AbstractC18775c r20) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4178S.m6329a(i1.c, long, gi.c):java.lang.Object");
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
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m6330b(p683i1.InterfaceC19060c r21, long r22, p803oi.InterfaceC21237p r24, gi.AbstractC18773a r25) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4178S.m6330b(i1.c, long, oi.p, gi.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.F] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, i1.x] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: c */
    public static final Object m6331c(InterfaceC19060c interfaceC19060c, long j10, AbstractC18773a abstractC18773a) {
        C4163K c4163k;
        Object obj;
        C19960B c19960b;
        Object obj2;
        if (abstractC18773a instanceof C4163K) {
            c4163k = (C4163K) abstractC18773a;
            int i10 = c4163k.f13953e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4163k.f13953e = i10 - Integer.MIN_VALUE;
            } else {
                c4163k = new C4163K(abstractC18773a);
            }
        } else {
            c4163k = new C4163K(abstractC18773a);
        }
        Object obj3 = c4163k.f13952d;
        Object obj4 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4163k.f13953e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj3);
                if (!m6336h(interfaceC19060c.mo25271R0(), j10)) {
                    ?? r12 = interfaceC19060c.mo25271R0().f61080a;
                    int size = ((Collection) r12).size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            obj = null;
                            break;
                        }
                        obj = r12.get(i12);
                        if (C19080w.m25295a(((C19081x) obj).f61093a, j10)) {
                            break;
                        }
                        i12++;
                    }
                    ?? r11 = (C19081x) obj;
                    if (r11 != 0) {
                        C19964F c19964f = new C19964F();
                        C19964F c19964f2 = new C19964F();
                        c19964f2.f64587a = r11;
                        long jMo27611b = interfaceC19060c.getViewConfiguration().mo27611b();
                        C19960B c19960b2 = new C19960B();
                        InterfaceC21237p c4165l = new C4165L(c19960b2, c19964f2, c19964f, null);
                        c4163k.f13949a = r11;
                        c4163k.f13950b = c19964f;
                        c4163k.f13951c = c19960b2;
                        c4163k.f13953e = 1;
                        if (interfaceC19060c.mo25273c1(jMo27611b, c4165l, c4163k) == obj4) {
                            return obj4;
                        }
                        c19960b = c19960b2;
                        j10 = c19964f;
                        obj2 = r11;
                    }
                }
                return null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19960b = c4163k.f13951c;
            C19964F c19964f3 = c4163k.f13950b;
            C19081x c19081x = c4163k.f13949a;
            C8541r.m11034b(obj3);
            j10 = c19964f3;
            obj2 = c19081x;
            if (c19960b.f64583a) {
                C19081x c19081x2 = (C19081x) j10.f64587a;
                return c19081x2 == null ? obj2 : c19081x2;
            }
            return null;
        } catch (C19074q unused) {
            C19081x c19081x3 = (C19081x) j10.f64587a;
            return c19081x3 == null ? obj2 : c19081x3;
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
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m6332d(p683i1.InterfaceC19060c r21, long r22, p740l0.C20040W0 r24, gi.AbstractC18773a r25) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4178S.m6332d(i1.c, long, l0.W0, gi.a):java.lang.Object");
    }

    /* JADX INFO: renamed from: e */
    public static final Object m6333e(InterfaceC19043E interfaceC19043E, final InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC21237p<? super C19081x, ? super C6543c, Unit> interfaceC21237p, Continuation<? super Unit> continuation) {
        Object objM6373b = C4219i0.m6373b(interfaceC19043E, new C4169N(new C4157H(0), new C19963E(), null, new InterfaceC21238q() { // from class: O.G
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                interfaceC21233l.invoke(new C6543c(((C19081x) obj2).f61095c));
                return Unit.f64582a;
            }
        }, interfaceC21237p, interfaceC21222a2, new C2971P(interfaceC21222a, 1), null), continuation);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM6373b != enumC18475a) {
            objM6373b = Unit.f64582a;
        }
        return objM6373b == enumC18475a ? objM6373b : Unit.f64582a;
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
    /* JADX INFO: renamed from: f */
    public static final java.lang.Object m6334f(p683i1.InterfaceC19060c r4, long r5, p803oi.InterfaceC21233l r7, gi.AbstractC18773a r8) {
        /*
            boolean r0 = r8 instanceof p293O.C4173P
            if (r0 == 0) goto L13
            r0 = r8
            O.P r0 = (p293O.C4173P) r0
            int r1 = r0.f14006d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14006d = r1
            goto L18
        L13:
            O.P r0 = new O.P
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f14005c
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f14006d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            oi.l r4 = r0.f14004b
            i1.c r5 = r0.f14003a
            ai.C8541r.m11034b(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            ai.C8541r.m11034b(r8)
        L38:
            r0.f14003a = r4
            r0.f14004b = r7
            r0.f14006d = r3
            java.lang.Object r8 = m6329a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            i1.x r8 = (p683i1.C19081x) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = p306Oc.C4446c.m6769g(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f61093a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4178S.m6334f(i1.c, long, oi.l, gi.a):java.lang.Object");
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
    /* JADX INFO: renamed from: g */
    public static final java.lang.Object m6335g(p683i1.InterfaceC19060c r17, long r18, p803oi.InterfaceC21233l r20, gi.AbstractC18773a r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4178S.m6335g(i1.c, long, oi.l, gi.a):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: h */
    public static final boolean m6336h(C19072o c19072o, long j10) {
        Object obj;
        ?? r10 = c19072o.f61080a;
        int size = ((Collection) r10).size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = r10.get(i10);
            if (C19080w.m25295a(((C19081x) obj).f61093a, j10)) {
                break;
            }
            i10++;
        }
        C19081x c19081x = (C19081x) obj;
        if (c19081x != null && c19081x.f61096d) {
            z10 = true;
        }
        return true ^ z10;
    }

    /* JADX INFO: renamed from: i */
    public static final float m6337i(InterfaceC21475p1 interfaceC21475p1, int i10) {
        return i10 == 2 ? interfaceC21475p1.mo27613g() * f14026a : interfaceC21475p1.mo27613g();
    }
}
