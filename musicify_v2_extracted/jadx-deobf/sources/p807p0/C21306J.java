package p807p0;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18773a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19963E;
import p064Ck.C0697j0;
import p064Ck.C0699k0;
import p195J3.C2507k;
import p293O.C4178S;
import p293O.C4219i0;
import p293O.C4263x;
import p306Oc.C4446c;
import p419U0.C6543c;
import p457W.C7340n;
import p558b0.InterfaceC9700m1;
import p683i1.C19072o;
import p683i1.C19081x;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: p0.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21306J {

    /* JADX INFO: renamed from: p0.J$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2", m24904f = "SelectionGestures.kt", m24905l = {111, C13449BR.duration, 122, 124}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f69201a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f69202b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21346m f69203c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21354q f69204d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC9700m1 f69205e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C21346m c21346m, InterfaceC21354q interfaceC21354q, InterfaceC9700m1 interfaceC9700m1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f69203c = c21346m;
            this.f69204d = interfaceC21354q;
            this.f69205e = interfaceC9700m1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f69203c, this.f69204d, this.f69205e, continuation);
            aVar.f69202b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x007c  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
        
            if (p807p0.C21306J.m28067d(r2, r17.f69204d, r8, r7, r17) == r1) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00c6, code lost:
        
            if (p807p0.C21306J.m28068e(r2, r8, r7, r17) == r1) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
        
            if (p807p0.C21306J.m28065b(r2, r8, r7, r6, r17) == r1) goto L45;
         */
        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.util.List] */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC19060c interfaceC19060c;
            Object objM28064a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f69201a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC19060c = (InterfaceC19060c) this.f69202b;
                this.f69202b = interfaceC19060c;
                this.f69201a = 1;
                objM28064a = C21306J.m28064a(interfaceC19060c, this);
                if (objM28064a != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC19060c = (InterfaceC19060c) this.f69202b;
                C8541r.m11034b(obj);
                objM28064a = obj;
            } else {
                if (i10 != 2 && i10 != 3 && i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            C19072o c19072o = (C19072o) objM28064a;
            C21346m c21346m = this.f69203c;
            C19081x c19081x = c21346m.f69320c;
            C19081x c19081x2 = (C19081x) c19072o.f61080a.get(0);
            if (c19081x != null) {
                long j10 = c19081x2.f61094b - c19081x.f61094b;
                InterfaceC21475p1 interfaceC21475p1 = c21346m.f69318a;
                if (j10 < interfaceC21475p1.mo27610a()) {
                    if (C6543c.m8813c(C6543c.m8815e(c19081x.f61095c, c19081x2.f61095c)) < C4178S.m6337i(interfaceC21475p1, c19081x.f61101i)) {
                        c21346m.f69319b++;
                    } else {
                        c21346m.f69319b = 1;
                    }
                } else {
                    c21346m.f69319b = 1;
                }
            } else {
                c21346m.f69319b = 1;
            }
            c21346m.f69320c = c19081x2;
            boolean zM16735j = C13017o.m16735j(c19072o);
            if (zM16735j && (c19072o.f61083d & 33) != 0) {
                ?? r11 = c19072o.f61080a;
                int size = ((Collection) r11).size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        this.f69202b = null;
                        this.f69201a = 2;
                    } else {
                        if (((C19081x) r11.get(i11)).m25298b()) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            if (!zM16735j) {
                int i12 = c21346m.f69319b;
                InterfaceC9700m1 interfaceC9700m1 = this.f69205e;
                if (i12 == 1) {
                    this.f69202b = null;
                    this.f69201a = 3;
                } else {
                    this.f69202b = null;
                    this.f69201a = 4;
                }
            }
            return Unit.f64582a;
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
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m28064a(p683i1.InterfaceC19060c r7, gi.AbstractC18773a r8) {
        /*
            boolean r0 = r8 instanceof p807p0.C21305I
            if (r0 == 0) goto L13
            r0 = r8
            p0.I r0 = (p807p0.C21305I) r0
            int r1 = r0.f69200c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f69200c = r1
            goto L18
        L13:
            p0.I r0 = new p0.I
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f69199b
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f69200c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r7 = r0.f69198a
            ai.C8541r.m11034b(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            ai.C8541r.m11034b(r8)
        L34:
            i1.p r8 = p683i1.EnumC19073p.Main
            r0.f69198a = r7
            r0.f69200c = r3
            java.lang.Object r8 = r7.mo25269H1(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            i1.o r8 = (p683i1.C19072o) r8
            java.lang.Object r2 = r8.f61080a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L4d:
            if (r5 >= r4) goto L5f
            java.lang.Object r6 = r2.get(r5)
            i1.x r6 = (p683i1.C19081x) r6
            boolean r6 = p306Oc.C4446c.m6766d(r6)
            if (r6 != 0) goto L5c
            goto L34
        L5c:
            int r5 = r5 + 1
            goto L4d
        L5f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p807p0.C21306J.m28064a(i1.c, gi.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c6, code lost:
    
        if (r14 == r1) goto L48;
     */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m28065b(InterfaceC19060c interfaceC19060c, InterfaceC9700m1 interfaceC9700m1, C19072o c19072o, int i10, AbstractC18773a abstractC18773a) {
        C21309M c21309m;
        long j10;
        C19963E c19963e;
        if (abstractC18773a instanceof C21309M) {
            c21309m = (C21309M) abstractC18773a;
            int i11 = c21309m.f69221f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21309m.f69221f = i11 - Integer.MIN_VALUE;
            } else {
                c21309m = new C21309M(abstractC18773a);
            }
        } else {
            c21309m = new C21309M(abstractC18773a);
        }
        Object objMo25270J = c21309m.f69220e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c21309m.f69221f;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objMo25270J);
                C19081x c19081x = (C19081x) C10083v.m14446b0(c19072o.f61080a);
                j10 = c19081x.f61093a;
                interfaceC9700m1.mo14032c(c19081x.f61095c, i10 > 2 ? InterfaceC21301E.a.f69186d : InterfaceC21301E.a.f69185c);
                c19963e = new C19963E();
                c19963e.f64586a = 9205357640488583168L;
                long jMo27611b = interfaceC19060c.getViewConfiguration().mo27611b();
                C21310N c21310n = new C21310N(j10, c19963e, null);
                c21309m.f69216a = interfaceC19060c;
                c21309m.f69217b = interfaceC9700m1;
                c21309m.f69218c = c19963e;
                c21309m.f69219d = j10;
                c21309m.f69221f = 1;
                objMo25270J = interfaceC19060c.mo25270J(jMo27611b, c21310n, c21309m);
                if (objMo25270J == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                long j11 = c21309m.f69219d;
                c19963e = c21309m.f69218c;
                InterfaceC9700m1 interfaceC9700m2 = c21309m.f69217b;
                InterfaceC19060c interfaceC19060c2 = c21309m.f69216a;
                try {
                    C8541r.m11034b(objMo25270J);
                    j10 = j11;
                    interfaceC9700m1 = interfaceC9700m2;
                    interfaceC19060c = interfaceC19060c2;
                } catch (CancellationException e10) {
                    e = e10;
                    interfaceC9700m1 = interfaceC9700m2;
                    interfaceC9700m1.onCancel();
                    throw e;
                }
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC9700m1 = c21309m.f69217b;
                interfaceC19060c = c21309m.f69216a;
                C8541r.m11034b(objMo25270J);
            }
            if (((Boolean) objMo25270J).booleanValue()) {
                ?? r10 = interfaceC19060c.mo25271R0().f61080a;
                int size = ((Collection) r10).size();
                for (int i13 = 0; i13 < size; i13++) {
                    C19081x c19081x2 = (C19081x) r10.get(i13);
                    if (C4446c.m6768f(c19081x2)) {
                        c19081x2.m25297a();
                    }
                }
                interfaceC9700m1.mo14030a();
            } else {
                interfaceC9700m1.onCancel();
            }
            return Unit.f64582a;
            EnumC21350o enumC21350o = (EnumC21350o) objMo25270J;
            if (enumC21350o == null) {
                enumC21350o = EnumC21350o.Timeout;
            }
            if (enumC21350o == EnumC21350o.Cancel) {
                interfaceC9700m1.onCancel();
                return Unit.f64582a;
            }
            if (enumC21350o == EnumC21350o.f69325Up) {
                interfaceC9700m1.mo14030a();
                return Unit.f64582a;
            }
            if (enumC21350o == EnumC21350o.Drag) {
                interfaceC9700m1.mo14034e(c19963e.f64586a);
            }
            C0699k0 c0699k0 = new C0699k0(interfaceC9700m1, 7);
            c21309m.f69216a = interfaceC19060c;
            c21309m.f69217b = interfaceC9700m1;
            c21309m.f69218c = null;
            c21309m.f69221f = 2;
            objMo25270J = C4178S.m6334f(interfaceC19060c, j10, c0699k0, c21309m);
        } catch (CancellationException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Object m28066c(InterfaceC19043E interfaceC19043E, InterfaceC21354q interfaceC21354q, InterfaceC9700m1 interfaceC9700m1, Continuation<? super Unit> continuation) {
        Object objM6373b = C4219i0.m6373b(interfaceC19043E, new a(new C21346m(interfaceC19043E.getViewConfiguration()), interfaceC21354q, interfaceC9700m1, null), continuation);
        return objM6373b == EnumC18475a.COROUTINE_SUSPENDED ? objM6373b : Unit.f64582a;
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
    /* JADX INFO: renamed from: d */
    public static final Object m28067d(InterfaceC19060c interfaceC19060c, InterfaceC21354q interfaceC21354q, C21346m c21346m, C19072o c19072o, AbstractC18773a abstractC18773a) {
        C21307K c21307k;
        InterfaceC21301E interfaceC21301E;
        InterfaceC19060c interfaceC19060c2;
        C19960B c19960b;
        ?? r10;
        int size;
        C19081x c19081x;
        ?? r11;
        int size2;
        C19081x c19081x2;
        if (abstractC18773a instanceof C21307K) {
            c21307k = (C21307K) abstractC18773a;
            int i10 = c21307k.f69210e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21307k.f69210e = i10 - Integer.MIN_VALUE;
            } else {
                c21307k = new C21307K(abstractC18773a);
            }
        } else {
            c21307k = new C21307K(abstractC18773a);
        }
        Object objM6334f = c21307k.f69209d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21307k.f69210e;
        int i12 = 0;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(objM6334f);
                    C19081x c19081x3 = (C19081x) c19072o.f61080a.get(0);
                    if ((c19072o.f61084e & 1) == 0) {
                        int i13 = c21346m.f69319b;
                        C2507k c2507k = InterfaceC21301E.a.f69183a;
                        if (i13 != 1) {
                            interfaceC21301E = i13 != 2 ? InterfaceC21301E.a.f69186d : InterfaceC21301E.a.f69185c;
                        } else {
                            interfaceC21301E = c2507k;
                        }
                        if (interfaceC21354q.mo26987c(c19081x3.f61095c, interfaceC21301E, i13)) {
                            C19960B c19960b2 = new C19960B();
                            c19960b2.f64583a = !interfaceC21301E.equals(c2507k);
                            long j10 = c19081x3.f61093a;
                            C4263x c4263x = new C4263x(interfaceC21354q, interfaceC21301E, c19960b2);
                            c21307k.f69206a = interfaceC19060c;
                            c21307k.f69207b = interfaceC21354q;
                            c21307k.f69208c = c19960b2;
                            c21307k.f69210e = 2;
                            objM6334f = C4178S.m6334f(interfaceC19060c, j10, c4263x, c21307k);
                            if (objM6334f != enumC18475a) {
                                interfaceC19060c2 = interfaceC19060c;
                                c19960b = c19960b2;
                                if (((Boolean) objM6334f).booleanValue()) {
                                    r11 = interfaceC19060c2.mo25271R0().f61080a;
                                    size2 = ((Collection) r11).size();
                                    while (i12 < size2) {
                                        c19081x2 = (C19081x) r11.get(i12);
                                        if (C4446c.m6768f(c19081x2)) {
                                            c19081x2.m25297a();
                                        }
                                        i12++;
                                    }
                                }
                                interfaceC21354q.mo26985a();
                            }
                            return enumC18475a;
                        }
                    } else if (interfaceC21354q.mo26989e(c19081x3.f61095c)) {
                        c19081x3.m25297a();
                        long j11 = c19081x3.f61093a;
                        C7340n c7340n = new C7340n(interfaceC21354q, 12);
                        c21307k.f69206a = interfaceC19060c;
                        c21307k.f69207b = interfaceC21354q;
                        c21307k.f69210e = 1;
                        objM6334f = C4178S.m6334f(interfaceC19060c, j11, c7340n, c21307k);
                        if (objM6334f == enumC18475a) {
                            return enumC18475a;
                        }
                        if (((Boolean) objM6334f).booleanValue()) {
                            r10 = interfaceC19060c.mo25271R0().f61080a;
                            size = ((Collection) r10).size();
                            while (i12 < size) {
                                c19081x = (C19081x) r10.get(i12);
                                if (C4446c.m6768f(c19081x)) {
                                    c19081x.m25297a();
                                }
                                i12++;
                            }
                        }
                        interfaceC21354q.mo26985a();
                    }
                } else if (i11 == 1) {
                    interfaceC21354q = c21307k.f69207b;
                    interfaceC19060c = c21307k.f69206a;
                    C8541r.m11034b(objM6334f);
                    if (((Boolean) objM6334f).booleanValue()) {
                        r10 = interfaceC19060c.mo25271R0().f61080a;
                        size = ((Collection) r10).size();
                        while (i12 < size) {
                            c19081x = (C19081x) r10.get(i12);
                            if (C4446c.m6768f(c19081x)) {
                                c19081x.m25297a();
                            }
                            i12++;
                        }
                    }
                    interfaceC21354q.mo26985a();
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c19960b = c21307k.f69208c;
                    interfaceC21354q = c21307k.f69207b;
                    interfaceC19060c2 = c21307k.f69206a;
                    C8541r.m11034b(objM6334f);
                    if (((Boolean) objM6334f).booleanValue() && c19960b.f64583a) {
                        r11 = interfaceC19060c2.mo25271R0().f61080a;
                        size2 = ((Collection) r11).size();
                        while (i12 < size2) {
                            c19081x2 = (C19081x) r11.get(i12);
                            if (C4446c.m6768f(c19081x2)) {
                                c19081x2.m25297a();
                            }
                            i12++;
                        }
                    }
                    interfaceC21354q.mo26985a();
                }
                return Unit.f64582a;
            } catch (Throwable th2) {
                interfaceC21354q.mo26985a();
                throw th2;
            }
        } catch (Throwable th3) {
            interfaceC21354q.mo26985a();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r14 == r1) goto L35;
     */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m28068e(InterfaceC19060c interfaceC19060c, InterfaceC9700m1 interfaceC9700m1, C19072o c19072o, AbstractC18773a abstractC18773a) {
        C21308L c21308l;
        C19081x c19081x;
        if (abstractC18773a instanceof C21308L) {
            c21308l = (C21308L) abstractC18773a;
            int i10 = c21308l.f69215e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21308l.f69215e = i10 - Integer.MIN_VALUE;
            } else {
                c21308l = new C21308L(abstractC18773a);
            }
        } else {
            c21308l = new C21308L(abstractC18773a);
        }
        Object objM6331c = c21308l.f69214d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21308l.f69215e;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6331c);
                c19081x = (C19081x) C10083v.m14446b0(c19072o.f61080a);
                long j10 = c19081x.f61093a;
                c21308l.f69211a = interfaceC19060c;
                c21308l.f69212b = interfaceC9700m1;
                c21308l.f69213c = c19081x;
                c21308l.f69215e = 1;
                objM6331c = C4178S.m6331c(interfaceC19060c, j10, c21308l);
                if (objM6331c == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                C19081x c19081x2 = c21308l.f69213c;
                interfaceC9700m1 = c21308l.f69212b;
                InterfaceC19060c interfaceC19060c2 = c21308l.f69211a;
                C8541r.m11034b(objM6331c);
                c19081x = c19081x2;
                interfaceC19060c = interfaceC19060c2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC9700m1 = c21308l.f69212b;
                interfaceC19060c = c21308l.f69211a;
                C8541r.m11034b(objM6331c);
            }
            if (((Boolean) objM6331c).booleanValue()) {
                ?? r11 = interfaceC19060c.mo25271R0().f61080a;
                int size = ((Collection) r11).size();
                for (int i12 = 0; i12 < size; i12++) {
                    C19081x c19081x3 = (C19081x) r11.get(i12);
                    if (C4446c.m6768f(c19081x3)) {
                        c19081x3.m25297a();
                    }
                }
                interfaceC9700m1.mo14030a();
            } else {
                interfaceC9700m1.onCancel();
            }
            return Unit.f64582a;
            C19081x c19081x4 = (C19081x) objM6331c;
            if (c19081x4 != null) {
                long j11 = c19081x4.f61095c;
                if (C6543c.m8813c(C6543c.m8815e(c19081x.f61095c, j11)) >= C4178S.m6337i(interfaceC19060c.getViewConfiguration(), c19081x.f61101i)) {
                    z10 = false;
                }
                if (z10) {
                    interfaceC9700m1.mo14032c(j11, InterfaceC21301E.a.f69185c);
                    long j12 = c19081x4.f61093a;
                    C0697j0 c0697j0 = new C0697j0(interfaceC9700m1, 4);
                    c21308l.f69211a = interfaceC19060c;
                    c21308l.f69212b = interfaceC9700m1;
                    c21308l.f69213c = null;
                    c21308l.f69215e = 2;
                    objM6331c = C4178S.m6334f(interfaceC19060c, j12, c0697j0, c21308l);
                }
            }
            return Unit.f64582a;
        } catch (CancellationException e10) {
            interfaceC9700m1.onCancel();
            throw e10;
        }
    }
}
