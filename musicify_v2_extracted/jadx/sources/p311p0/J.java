package p311p0;

import J3.C1346k;
import O.C1755i0;
import O.C1783x;
import O.S;
import Oc.c;
import W.C2655n;
import com.apple.android.music.playback.BR;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import p020ai.r;
import p024b0.InterfaceC3024m1;
import p150gi.e;
import p150gi.h;
import p173i1.C5058o;
import p173i1.E;
import p173i1.InterfaceC5046c;
import p173i1.x;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2", f = "SelectionGestures.kt", l = {111, BR.duration, 122, 124}, m = "invokeSuspend", v = 1)
    public static final class a extends h implements p<InterfaceC5046c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f67522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C5630m f67523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5634q f67524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3024m1 f67525e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5630m c5630m, InterfaceC5634q interfaceC5634q, InterfaceC3024m1 interfaceC3024m1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f67523c = c5630m;
            this.f67524d = interfaceC5634q;
            this.f67525e = interfaceC3024m1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f67523c, this.f67524d, this.f67525e, continuation);
            aVar.f67522b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x007c  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
        
            if (p311p0.J.d(r2, r17.f67524d, r8, r7, r17) == r1) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00c6, code lost:
        
            if (p311p0.J.e(r2, r8, r7, r17) == r1) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
        
            if (p311p0.J.b(r2, r8, r7, r6, r17) == r1) goto L45;
         */
        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.util.List] */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 215
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.J.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c A[LOOP:0: B:19:0x004d->B:23:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(p173i1.InterfaceC5046c r7, p150gi.a r8) {
        /*
            boolean r0 = r8 instanceof p311p0.I
            if (r0 == 0) goto L13
            r0 = r8
            p0.I r0 = (p311p0.I) r0
            int r1 = r0.f67520c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67520c = r1
            goto L18
        L13:
            p0.I r0 = new p0.I
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f67519b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67520c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r7 = r0.f67518a
            p020ai.r.b(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r8)
        L34:
            i1.p r8 = p173i1.EnumC5059p.Main
            r0.f67518a = r7
            r0.f67520c = r3
            java.lang.Object r8 = r7.H1(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            i1.o r8 = (p173i1.C5058o) r8
            java.lang.Object r2 = r8.f59518a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L4d:
            if (r5 >= r4) goto L5f
            java.lang.Object r6 = r2.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = Oc.c.d(r6)
            if (r6 != 0) goto L5c
            goto L34
        L5c:
            int r5 = r5 + 1
            goto L4d
        L5f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p311p0.J.a(i1.c, gi.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c6, code lost:
    
        if (r14 == r1) goto L48;
     */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(p173i1.InterfaceC5046c r10, p024b0.InterfaceC3024m1 r11, p173i1.C5058o r12, int r13, p150gi.a r14) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p311p0.J.b(i1.c, b0.m1, i1.o, int, gi.a):java.lang.Object");
    }

    public static final Object c(E e10, InterfaceC5634q interfaceC5634q, InterfaceC3024m1 interfaceC3024m1, Continuation<? super Unit> continuation) {
        Object objB = C1755i0.b(e10, new a(new C5630m(e10.getViewConfiguration()), interfaceC5634q, interfaceC3024m1, null), continuation);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:20:0x0041, B:31:0x0078, B:33:0x0080, B:35:0x008f, B:37:0x009b, B:28:0x005f), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x008f A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:20:0x0041, B:31:0x0078, B:33:0x0080, B:35:0x008f, B:37:0x009b, B:28:0x005f), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009b A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #1 {all -> 0x0045, blocks: (B:20:0x0041, B:31:0x0078, B:33:0x0080, B:35:0x008f, B:37:0x009b, B:28:0x005f), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0101 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:54:0x00e6, B:56:0x00ee, B:58:0x00f2, B:60:0x0101, B:62:0x010d, B:50:0x00c1), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010d A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:54:0x00e6, B:56:0x00ee, B:58:0x00f2, B:60:0x0101, B:62:0x010d, B:50:0x00c1), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    public static final Object d(InterfaceC5046c interfaceC5046c, InterfaceC5634q interfaceC5634q, C5630m c5630m, C5058o c5058o, p150gi.a aVar) {
        K k10;
        E e10;
        InterfaceC5046c interfaceC5046c2;
        B b10;
        ?? r10;
        int size;
        x xVar;
        ?? r11;
        int size2;
        x xVar2;
        if (aVar instanceof K) {
            k10 = (K) aVar;
            int i10 = k10.f67530e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                k10.f67530e = i10 - Integer.MIN_VALUE;
            } else {
                k10 = new K(aVar);
            }
        } else {
            k10 = new K(aVar);
        }
        Object objF = k10.f67529d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = k10.f67530e;
        int i12 = 0;
        try {
            try {
                if (i11 == 0) {
                    r.b(objF);
                    x xVar3 = (x) c5058o.f59518a.get(0);
                    if ((c5058o.f59522e & 1) == 0) {
                        int i13 = c5630m.f67639b;
                        C1346k c1346k = E.a.f67503a;
                        if (i13 != 1) {
                            e10 = i13 != 2 ? E.a.f67506d : E.a.f67505c;
                        } else {
                            e10 = c1346k;
                        }
                        if (interfaceC5634q.c(xVar3.f59533c, e10, i13)) {
                            B b11 = new B();
                            b11.f62965a = !e10.equals(c1346k);
                            long j10 = xVar3.f59531a;
                            C1783x c1783x = new C1783x(interfaceC5634q, e10, b11);
                            k10.f67526a = interfaceC5046c;
                            k10.f67527b = interfaceC5634q;
                            k10.f67528c = b11;
                            k10.f67530e = 2;
                            objF = S.f(interfaceC5046c, j10, c1783x, k10);
                            if (objF != aVar2) {
                                interfaceC5046c2 = interfaceC5046c;
                                b10 = b11;
                                if (((Boolean) objF).booleanValue()) {
                                    r11 = interfaceC5046c2.R0().f59518a;
                                    size2 = ((Collection) r11).size();
                                    while (i12 < size2) {
                                        xVar2 = (x) r11.get(i12);
                                        if (c.f(xVar2)) {
                                            xVar2.a();
                                        }
                                        i12++;
                                    }
                                }
                                interfaceC5634q.a();
                            }
                            return aVar2;
                        }
                    } else if (interfaceC5634q.e(xVar3.f59533c)) {
                        xVar3.a();
                        long j11 = xVar3.f59531a;
                        C2655n c2655n = new C2655n(interfaceC5634q, 12);
                        k10.f67526a = interfaceC5046c;
                        k10.f67527b = interfaceC5634q;
                        k10.f67530e = 1;
                        objF = S.f(interfaceC5046c, j11, c2655n, k10);
                        if (objF == aVar2) {
                            return aVar2;
                        }
                        if (((Boolean) objF).booleanValue()) {
                            r10 = interfaceC5046c.R0().f59518a;
                            size = ((Collection) r10).size();
                            while (i12 < size) {
                                xVar = (x) r10.get(i12);
                                if (c.f(xVar)) {
                                    xVar.a();
                                }
                                i12++;
                            }
                        }
                        interfaceC5634q.a();
                    }
                } else if (i11 == 1) {
                    interfaceC5634q = k10.f67527b;
                    interfaceC5046c = k10.f67526a;
                    r.b(objF);
                    if (((Boolean) objF).booleanValue()) {
                        r10 = interfaceC5046c.R0().f59518a;
                        size = ((Collection) r10).size();
                        while (i12 < size) {
                            xVar = (x) r10.get(i12);
                            if (c.f(xVar)) {
                                xVar.a();
                            }
                            i12++;
                        }
                    }
                    interfaceC5634q.a();
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b10 = k10.f67528c;
                    interfaceC5634q = k10.f67527b;
                    interfaceC5046c2 = k10.f67526a;
                    r.b(objF);
                    if (((Boolean) objF).booleanValue() && b10.f62965a) {
                        r11 = interfaceC5046c2.R0().f59518a;
                        size2 = ((Collection) r11).size();
                        while (i12 < size2) {
                            xVar2 = (x) r11.get(i12);
                            if (c.f(xVar2)) {
                                xVar2.a();
                            }
                            i12++;
                        }
                    }
                    interfaceC5634q.a();
                }
                return Unit.f62964a;
            } catch (Throwable th2) {
                interfaceC5634q.a();
                throw th2;
            }
        } catch (Throwable th3) {
            interfaceC5634q.a();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r14 == r1) goto L35;
     */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(p173i1.InterfaceC5046c r11, p024b0.InterfaceC3024m1 r12, p173i1.C5058o r13, p150gi.a r14) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p311p0.J.e(i1.c, b0.m1, i1.o, gi.a):java.lang.Object");
    }
}
