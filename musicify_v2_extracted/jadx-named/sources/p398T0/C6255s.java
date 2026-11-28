package p398T0;

import ai.C8537n;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p108F.C1179F;
import p108F.C1181H;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p630f1.C18354a;
import p630f1.C18356c;
import p630f1.InterfaceC18357d;
import p649g1.C18623c;
import p649g1.InterfaceC18626f;
import p649g1.InterfaceC18628h;
import p683i1.EnumC19073p;
import p724k1.C19640b;
import p724k1.InterfaceC19639a;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.C21467n;

/* JADX INFO: renamed from: T0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6255s implements InterfaceC6254r {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f20988a;

    /* JADX INFO: renamed from: b */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f20989b;

    /* JADX INFO: renamed from: d */
    public final C6249m f20991d;

    /* JADX INFO: renamed from: f */
    public C1179F f20993f;

    /* JADX INFO: renamed from: h */
    public C6228J f20995h;

    /* JADX INFO: renamed from: c */
    public final C6228J f20990c = new C6228J(2, null, 14);

    /* JADX INFO: renamed from: e */
    public final C6256t f20992e = new C6256t(this);

    /* JADX INFO: renamed from: g */
    public final C1181H<InterfaceC6250n> f20994g = new C1181H<>(1);

    /* JADX INFO: renamed from: T0.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20996a;

        static {
            int[] iArr = new int[EnumC6239c.values().length];
            try {
                iArr[EnumC6239c.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6239c.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6239c.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6239c.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20996a = iArr;
        }
    }

    /* JADX INFO: renamed from: T0.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6228J f20997a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6255s f20998b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC19983n f20999c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C6228J c6228j, C6255s c6255s, InterfaceC21233l<? super C6228J, Boolean> interfaceC21233l) {
            super(1);
            this.f20997a = c6228j;
            this.f20998b = c6255s;
            this.f20999c = (AbstractC19983n) interfaceC21233l;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C6228J c6228j) {
            boolean zBooleanValue;
            C6228J c6228j2 = c6228j;
            if (C19981l.m26521c(c6228j2, this.f20997a)) {
                zBooleanValue = false;
            } else {
                if (C19981l.m26521c(c6228j2, this.f20998b.f20990c)) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = ((Boolean) this.f20999c.invoke(c6228j2)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: T0.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<Boolean> f21000a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f21001b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C19964F<Boolean> c19964f, int i10) {
            super(1);
            this.f21000a = c19964f;
            this.f21001b = i10;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Boolean] */
        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C6228J c6228j) {
            ?? ValueOf = Boolean.valueOf(c6228j.mo8508v(this.f21001b));
            this.f21000a.f64587a = ValueOf;
            return ValueOf;
        }
    }

    /* JADX INFO: renamed from: T0.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f21002a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10) {
            super(1);
            this.f21002a = i10;
        }

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C6228J c6228j) {
            return Boolean.valueOf(c6228j.mo8508v(this.f21002a));
        }
    }

    public C6255s(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a2) {
        this.f20988a = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f20989b = viewTreeObserverOnGlobalLayoutListenerC8824a2;
        this.f20991d = new C6249m(this, viewTreeObserverOnGlobalLayoutListenerC8824a2);
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: a */
    public final C6256t mo8558a() {
        return this.f20992e;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0061 A[PHI: r12
      0x0061: PHI (r12v11 T0.A) = (r12v8 T0.A), (r12v15 T0.A) binds: [B:38:0x0082, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r15v4, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX WARN: Type inference failed for: r15v8, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: b */
    public final Boolean mo8559b(int i10, C6544d c6544d, InterfaceC21233l<? super C6228J, Boolean> interfaceC21233l) {
        boolean zM8526a;
        C20991b0 c20991b0;
        C6219A c6219a;
        C6219A c6219a2;
        boolean z10;
        C6228J c6228j = this.f20990c;
        C6228J c6228jM8522a = C6230L.m8522a(c6228j);
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f20989b;
        int i11 = 4;
        C6228J c6228j2 = null;
        if (c6228jM8522a != null) {
            EnumC4300n layoutDirection = viewTreeObserverOnGlobalLayoutListenerC8824a.getLayoutDirection();
            C6261y c6261yM8512t2 = c6228jM8522a.m8512t2();
            if (i10 == 1) {
                c6219a = c6261yM8512t2.f21009b;
            } else if (i10 == 2) {
                c6219a = c6261yM8512t2.f21010c;
            } else if (i10 == 5) {
                c6219a = c6261yM8512t2.f21011d;
            } else if (i10 == 6) {
                c6219a = c6261yM8512t2.f21012e;
            } else if (i10 == 3) {
                int i12 = C6230L.a.f20959a[layoutDirection.ordinal()];
                if (i12 == 1) {
                    c6219a2 = c6261yM8512t2.f21015h;
                } else {
                    if (i12 != 2) {
                        throw new C8537n();
                    }
                    c6219a2 = c6261yM8512t2.f21016i;
                }
                if (c6219a2 == C6219A.f20940b) {
                    c6219a2 = null;
                }
                if (c6219a2 == null) {
                    c6219a = c6261yM8512t2.f21013f;
                } else {
                    c6219a = c6219a2;
                }
            } else if (i10 == 4) {
                int i13 = C6230L.a.f20959a[layoutDirection.ordinal()];
                if (i13 == 1) {
                    c6219a2 = c6261yM8512t2.f21016i;
                } else {
                    if (i13 != 2) {
                        throw new C8537n();
                    }
                    c6219a2 = c6261yM8512t2.f21015h;
                }
                if (c6219a2 == C6219A.f20940b) {
                    c6219a2 = null;
                }
                if (c6219a2 == null) {
                    c6219a = c6261yM8512t2.f21014g;
                } else {
                    c6219a = c6219a2;
                }
            } else {
                if (i10 != 7 && i10 != 8) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                C6238b c6238b = new C6238b(i10);
                InterfaceC6254r focusOwner = C21008k.m27771h(c6228jM8522a).getFocusOwner();
                C6228J c6228jMo8562f = focusOwner.mo8562f();
                if (i10 == 7) {
                    c6261yM8512t2.f21017j.invoke(c6238b);
                } else {
                    c6261yM8512t2.f21018k.invoke(c6238b);
                }
                c6219a = c6238b.f20975b ? C6219A.f20941c : c6228jMo8562f != focusOwner.mo8562f() ? C6219A.f20942d : C6219A.f20940b;
            }
            C6219A c6219a3 = C6219A.f20941c;
            if (!C19981l.m26521c(c6219a, c6219a3)) {
                if (C19981l.m26521c(c6219a, C6219A.f20942d)) {
                    C6228J c6228jM8522a2 = C6230L.m8522a(c6228j);
                    if (c6228jM8522a2 != null) {
                        return interfaceC21233l.invoke(c6228jM8522a2);
                    }
                } else {
                    C6219A c6219a4 = C6219A.f20940b;
                    if (!C19981l.m26521c(c6219a, c6219a4)) {
                        if (c6219a == c6219a4) {
                            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        }
                        if (c6219a == c6219a3) {
                            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        }
                        C0212c<InterfaceC6223E> c0212c = c6219a.f20943a;
                        int i14 = c0212c.f734c;
                        if (i14 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                            z10 = false;
                        } else {
                            InterfaceC6223E[] interfaceC6223EArr = c0212c.f732a;
                            boolean z11 = false;
                            for (int i15 = 0; i15 < i14; i15++) {
                                InterfaceC6223E interfaceC6223E = interfaceC6223EArr[i15];
                                if (!interfaceC6223E.mo6438g().f14548H) {
                                    C20115a.m26657b("visitChildren called on an unattached node");
                                }
                                C0212c c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                InterfaceC4280i.c cVar = interfaceC6223E.mo6438g().f14554f;
                                if (cVar == null) {
                                    C21008k.m27764a(c0212c2, interfaceC6223E.mo6438g());
                                } else {
                                    c0212c2.m403e(cVar);
                                }
                                while (true) {
                                    int i16 = c0212c2.f734c;
                                    if (i16 == 0) {
                                        break;
                                    }
                                    InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c2.m412t(i16 - 1);
                                    if ((cVarM27765b.f14552d & 1024) == 0) {
                                        C21008k.m27764a(c0212c2, cVarM27765b);
                                    } else {
                                        while (cVarM27765b != null) {
                                            if ((cVarM27765b.f14551c & 1024) != 0) {
                                                C0212c c0212c3 = null;
                                                while (cVarM27765b != null) {
                                                    if (cVarM27765b instanceof C6228J) {
                                                        if (interfaceC21233l.invoke((C6228J) cVarM27765b).booleanValue()) {
                                                            z11 = true;
                                                            break;
                                                        }
                                                    } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                                        C0212c c0212c4 = c0212c3;
                                                        int i17 = 0;
                                                        for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                                            if ((cVar2.f14551c & 1024) != 0) {
                                                                i17++;
                                                                if (i17 == 1) {
                                                                    cVarM27765b = cVar2;
                                                                } else {
                                                                    if (c0212c4 == null) {
                                                                        c0212c4 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                                    }
                                                                    if (cVarM27765b != null) {
                                                                        c0212c4.m403e(cVarM27765b);
                                                                        cVarM27765b = null;
                                                                    }
                                                                    c0212c4.m403e(cVar2);
                                                                }
                                                            }
                                                        }
                                                        if (i17 == 1) {
                                                            c0212c3 = c0212c4;
                                                        } else {
                                                            c0212c3 = c0212c4;
                                                        }
                                                    }
                                                    cVarM27765b = C21008k.m27765b(c0212c3);
                                                }
                                                break;
                                            }
                                            cVarM27765b = cVarM27765b.f14554f;
                                        }
                                    }
                                }
                            }
                            z10 = z11;
                        }
                        return Boolean.valueOf(z10);
                    }
                }
            }
            return null;
        }
        c6228jM8522a = null;
        EnumC4300n layoutDirection2 = viewTreeObserverOnGlobalLayoutListenerC8824a.getLayoutDirection();
        b bVar = new b(c6228jM8522a, this, interfaceC21233l);
        if (i10 == 1 || i10 == 2) {
            if (i10 == 1) {
                zM8526a = C6232N.m8527b(c6228j, bVar);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                zM8526a = C6232N.m8526a(c6228j, bVar);
            }
            return Boolean.valueOf(zM8526a);
        }
        if (i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6) {
            return C6235Q.m8542k(i10, bVar, c6228j, c6544d);
        }
        if (i10 == 7) {
            int i18 = C6230L.a.f20959a[layoutDirection2.ordinal()];
            if (i18 != 1) {
                if (i18 != 2) {
                    throw new C8537n();
                }
                i11 = 3;
            }
            C6228J c6228jM8522a3 = C6230L.m8522a(c6228j);
            if (c6228jM8522a3 != null) {
                return C6235Q.m8542k(i11, bVar, c6228jM8522a3, c6544d);
            }
            return null;
        }
        if (i10 != 8) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C6243g.m8548a(i10))).toString());
        }
        C6228J c6228jM8522a4 = C6230L.m8522a(c6228j);
        if (c6228jM8522a4 != null) {
            if (!c6228jM8522a4.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar3 = c6228jM8522a4.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(c6228jM8522a4);
            loop5: while (c20956eM27770g != null) {
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                    while (cVar3 != null) {
                        if ((cVar3.f14551c & 1024) != 0) {
                            InterfaceC4280i.c cVarM27765b2 = cVar3;
                            C0212c c0212c5 = null;
                            while (cVarM27765b2 != null) {
                                if (cVarM27765b2 instanceof C6228J) {
                                    C6228J c6228j3 = (C6228J) cVarM27765b2;
                                    if (c6228j3.m8512t2().f21008a) {
                                        c6228j2 = c6228j3;
                                        break loop5;
                                    }
                                } else if ((cVarM27765b2.f14551c & 1024) != 0 && (cVarM27765b2 instanceof AbstractC21012m)) {
                                    int i19 = 0;
                                    for (InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b2).f68456M; cVar4 != null; cVar4 = cVar4.f14554f) {
                                        if ((cVar4.f14551c & 1024) != 0) {
                                            i19++;
                                            if (i19 == 1) {
                                                cVarM27765b2 = cVar4;
                                            } else {
                                                if (c0212c5 == null) {
                                                    c0212c5 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b2 != null) {
                                                    c0212c5.m403e(cVarM27765b2);
                                                    cVarM27765b2 = null;
                                                }
                                                c0212c5.m403e(cVar4);
                                            }
                                        }
                                    }
                                    if (i19 != 1) {
                                        cVarM27765b2 = C21008k.m27765b(c0212c5);
                                    }
                                }
                                cVarM27765b2 = C21008k.m27765b(c0212c5);
                            }
                        }
                        cVar3 = cVar3.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar3 = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
        }
        C6228J c6228j4 = c6228j2;
        return Boolean.valueOf((c6228j4 == null || c6228j4.equals(c6228j)) ? false : ((Boolean) bVar.invoke(c6228j4)).booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Boolean] */
    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: c */
    public final boolean mo8560c(int i10, boolean z10) {
        C6228J c6228jMo8562f = mo8562f();
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f20988a;
        if (c6228jMo8562f == null || !c6228jMo8562f.f20947L || !viewTreeObserverOnGlobalLayoutListenerC8824a.m11487z(i10)) {
            C19964F c19964f = new C19964F();
            c19964f.f64587a = Boolean.FALSE;
            C6228J c6228jMo8562f2 = mo8562f();
            Boolean boolMo8559b = mo8559b(i10, viewTreeObserverOnGlobalLayoutListenerC8824a.getEmbeddedViewFocusRect(), new c(c19964f, i10));
            if (!C19981l.m26521c(boolMo8559b, Boolean.TRUE) || c6228jMo8562f2 == mo8562f()) {
                if (boolMo8559b != null && c19964f.f64587a != 0) {
                    if (!boolMo8559b.booleanValue() || !((Boolean) c19964f.f64587a).booleanValue()) {
                        if ((i10 == 1 || i10 == 2) && z10 && mo8574r(i10, false, false)) {
                            Boolean boolMo8559b2 = mo8559b(i10, null, new C6257u(i10));
                            if (boolMo8559b2 != null ? boolMo8559b2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // p398T0.InterfaceC6251o
    /* JADX INFO: renamed from: d */
    public final boolean mo8555d(int i10) {
        return mo8560c(i10, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v11, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v8, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v9, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v19 */
    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: e */
    public final boolean mo8561e(KeyEvent keyEvent) {
        InterfaceC18628h interfaceC18628h;
        int size;
        C20991b0 c20991b0;
        ?? M27765b;
        C20991b0 c20991b1;
        if (this.f20991d.f20986e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        C6228J c6228jM8522a = C6230L.m8522a(this.f20990c);
        if (c6228jM8522a != null) {
            if (!c6228jM8522a.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = c6228jM8522a.f14549a;
            C20956E c20956eM27770g = C21008k.m27770g(c6228jM8522a);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    M27765b = 0;
                    break;
                }
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 131072) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 131072) != 0) {
                            ?? c0212c = 0;
                            M27765b = cVar;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC18628h) {
                                    break loop0;
                                }
                                if ((M27765b.f14551c & 131072) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 131072) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b1 = c20956eM27770g.f68163i0) == null) ? null : c20991b1.f68353e;
            }
            interfaceC18628h = (InterfaceC18628h) M27765b;
        } else {
            interfaceC18628h = null;
        }
        if (interfaceC18628h != null) {
            if (!interfaceC18628h.mo6438g().f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar3 = interfaceC18628h.mo6438g().f14553e;
            C20956E c20956eM27770g2 = C21008k.m27770g(interfaceC18628h);
            ArrayList arrayList = null;
            while (c20956eM27770g2 != null) {
                if ((c20956eM27770g2.f68163i0.f68354f.f14552d & 131072) != 0) {
                    while (cVar3 != null) {
                        if ((cVar3.f14551c & 131072) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVar3;
                            C0212c c0212c2 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof InterfaceC18628h) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarM27765b);
                                } else if ((cVarM27765b.f14551c & 131072) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i11 = 0;
                                    for (InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b).f68456M; cVar4 != null; cVar4 = cVar4.f14554f) {
                                        if ((cVar4.f14551c & 131072) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarM27765b = cVar4;
                                            } else {
                                                if (c0212c2 == null) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c2.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c2.m403e(cVar4);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                        cVar3 = cVar3.f14553e;
                    }
                }
                c20956eM27770g2 = c20956eM27770g2.m27563H();
                cVar3 = (c20956eM27770g2 == null || (c20991b0 = c20956eM27770g2.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    if (!((InterfaceC18628h) arrayList.get(size)).m24761E()) {
                        if (i12 < 0) {
                            break;
                        }
                        size = i12;
                    }
                    return true;
                }
            }
            ?? Mo6438g = interfaceC18628h.mo6438g();
            ?? c0212c3 = 0;
            while (Mo6438g != 0) {
                if (Mo6438g instanceof InterfaceC18628h) {
                    if (((InterfaceC18628h) Mo6438g).m24761E()) {
                        return true;
                    }
                } else if ((Mo6438g.f14551c & 131072) != 0 && (Mo6438g instanceof AbstractC21012m)) {
                    InterfaceC4280i.c cVar5 = ((AbstractC21012m) Mo6438g).f68456M;
                    int i13 = 0;
                    c0212c3 = c0212c3;
                    Mo6438g = Mo6438g;
                    while (cVar5 != null) {
                        if ((cVar5.f14551c & 131072) != 0) {
                            i13++;
                            c0212c3 = c0212c3;
                            if (i13 == 1) {
                                Mo6438g = cVar5;
                            } else {
                                if (c0212c3 == 0) {
                                    c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                }
                                if (Mo6438g != 0) {
                                    c0212c3.m403e(Mo6438g);
                                    Mo6438g = 0;
                                }
                                c0212c3.m403e(cVar5);
                            }
                        }
                        cVar5 = cVar5.f14554f;
                        c0212c3 = c0212c3;
                        Mo6438g = Mo6438g;
                    }
                    if (i13 == 1) {
                    }
                }
                Mo6438g = C21008k.m27765b(c0212c3);
            }
            ?? Mo6438g2 = interfaceC18628h.mo6438g();
            ?? c0212c4 = 0;
            while (Mo6438g2 != 0) {
                if (Mo6438g2 instanceof InterfaceC18628h) {
                    if (((InterfaceC18628h) Mo6438g2).m24762Q1()) {
                        return true;
                    }
                } else if ((Mo6438g2.f14551c & 131072) != 0 && (Mo6438g2 instanceof AbstractC21012m)) {
                    InterfaceC4280i.c cVar6 = ((AbstractC21012m) Mo6438g2).f68456M;
                    int i14 = 0;
                    c0212c4 = c0212c4;
                    Mo6438g2 = Mo6438g2;
                    while (cVar6 != null) {
                        if ((cVar6.f14551c & 131072) != 0) {
                            i14++;
                            c0212c4 = c0212c4;
                            if (i14 == 1) {
                                Mo6438g2 = cVar6;
                            } else {
                                if (c0212c4 == 0) {
                                    c0212c4 = new C0212c(0, new InterfaceC4280i.c[16]);
                                }
                                if (Mo6438g2 != 0) {
                                    c0212c4.m403e(Mo6438g2);
                                    Mo6438g2 = 0;
                                }
                                c0212c4.m403e(cVar6);
                            }
                        }
                        cVar6 = cVar6.f14554f;
                        c0212c4 = c0212c4;
                        Mo6438g2 = Mo6438g2;
                    }
                    if (i14 == 1) {
                    }
                }
                Mo6438g2 = C21008k.m27765b(c0212c4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    if (((InterfaceC18628h) arrayList.get(i15)).m24762Q1()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: f */
    public final C6228J mo8562f() {
        C6228J c6228j = this.f20995h;
        if (c6228j == null || !c6228j.f14548H) {
            return null;
        }
        return c6228j;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: g */
    public final void mo8563g(C6228J c6228j) {
        C6249m c6249m = this.f20991d;
        if (c6249m.f20984c.m2047d(c6228j)) {
            c6249m.m8554a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r11v14, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r11v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v8, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r11v9, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: h */
    public final boolean mo8564h(C19640b c19640b, C21467n c21467n) {
        InterfaceC19639a interfaceC19639a;
        int size;
        C20991b0 c20991b0;
        ?? M27765b;
        C20991b0 c20991b1;
        if (this.f20991d.f20986e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        C6228J c6228jM8522a = C6230L.m8522a(this.f20990c);
        if (c6228jM8522a != null) {
            if (!c6228jM8522a.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = c6228jM8522a.f14549a;
            C20956E c20956eM27770g = C21008k.m27770g(c6228jM8522a);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    M27765b = 0;
                    break;
                }
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            ?? c0212c = 0;
                            M27765b = cVar;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC19639a) {
                                    break loop0;
                                }
                                if ((M27765b.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b1 = c20956eM27770g.f68163i0) == null) ? null : c20991b1.f68353e;
            }
            interfaceC19639a = (InterfaceC19639a) M27765b;
        } else {
            interfaceC19639a = null;
        }
        if (interfaceC19639a != null) {
            if (!interfaceC19639a.mo6438g().f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar3 = interfaceC19639a.mo6438g().f14553e;
            C20956E c20956eM27770g2 = C21008k.m27770g(interfaceC19639a);
            ArrayList arrayList = null;
            while (c20956eM27770g2 != null) {
                if ((c20956eM27770g2.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                    while (cVar3 != null) {
                        if ((cVar3.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVar3;
                            C0212c c0212c2 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof InterfaceC19639a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarM27765b);
                                } else if ((cVarM27765b.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i11 = 0;
                                    for (InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b).f68456M; cVar4 != null; cVar4 = cVar4.f14554f) {
                                        if ((cVar4.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarM27765b = cVar4;
                                            } else {
                                                if (c0212c2 == null) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c2.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c2.m403e(cVar4);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                        cVar3 = cVar3.f14553e;
                    }
                }
                c20956eM27770g2 = c20956eM27770g2.m27563H();
                cVar3 = (c20956eM27770g2 == null || (c20991b0 = c20956eM27770g2.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    ((InterfaceC19639a) arrayList.get(size)).getClass();
                    if (i12 < 0) {
                        break;
                    }
                    size = i12;
                }
            }
            ?? Mo6438g = interfaceC19639a.mo6438g();
            ?? c0212c3 = 0;
            while (Mo6438g != 0) {
                if (Mo6438g instanceof InterfaceC19639a) {
                } else if ((Mo6438g.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (Mo6438g instanceof AbstractC21012m)) {
                    InterfaceC4280i.c cVar5 = ((AbstractC21012m) Mo6438g).f68456M;
                    int i13 = 0;
                    c0212c3 = c0212c3;
                    Mo6438g = Mo6438g;
                    while (cVar5 != null) {
                        if ((cVar5.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            i13++;
                            c0212c3 = c0212c3;
                            if (i13 == 1) {
                                Mo6438g = cVar5;
                            } else {
                                if (c0212c3 == 0) {
                                    c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                }
                                if (Mo6438g != 0) {
                                    c0212c3.m403e(Mo6438g);
                                    Mo6438g = 0;
                                }
                                c0212c3.m403e(cVar5);
                            }
                        }
                        cVar5 = cVar5.f14554f;
                        c0212c3 = c0212c3;
                        Mo6438g = Mo6438g;
                    }
                    if (i13 == 1) {
                    }
                }
                Mo6438g = C21008k.m27765b(c0212c3);
            }
            if (((Boolean) c21467n.invoke()).booleanValue()) {
                return true;
            }
            ?? Mo6438g2 = interfaceC19639a.mo6438g();
            ?? c0212c4 = 0;
            while (Mo6438g2 != 0) {
                if (Mo6438g2 instanceof InterfaceC19639a) {
                } else if ((Mo6438g2.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (Mo6438g2 instanceof AbstractC21012m)) {
                    InterfaceC4280i.c cVar6 = ((AbstractC21012m) Mo6438g2).f68456M;
                    int i14 = 0;
                    Mo6438g2 = Mo6438g2;
                    c0212c4 = c0212c4;
                    while (cVar6 != null) {
                        if ((cVar6.f14551c & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            i14++;
                            c0212c4 = c0212c4;
                            if (i14 == 1) {
                                Mo6438g2 = cVar6;
                            } else {
                                if (c0212c4 == 0) {
                                    c0212c4 = new C0212c(0, new InterfaceC4280i.c[16]);
                                }
                                if (Mo6438g2 != 0) {
                                    c0212c4.m403e(Mo6438g2);
                                    Mo6438g2 = 0;
                                }
                                c0212c4.m403e(cVar6);
                            }
                        }
                        cVar6 = cVar6.f14554f;
                        Mo6438g2 = Mo6438g2;
                        c0212c4 = c0212c4;
                    }
                    if (i14 == 1) {
                    }
                }
                Mo6438g2 = C21008k.m27765b(c0212c4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    ((InterfaceC19639a) arrayList.get(i15)).getClass();
                }
            }
        }
        return false;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: i */
    public final void mo8565i() {
        this.f20991d.m8554a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r9v12 */
    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: j */
    public final void mo8566j() {
        InterfaceC18357d interfaceC18357d;
        C20991b0 c20991b0;
        ?? M27765b;
        C20991b0 c20991b1;
        C6228J c6228jMo8562f = mo8562f();
        if (c6228jMo8562f != null) {
            if (!c6228jMo8562f.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = c6228jMo8562f.f14549a;
            C20956E c20956eM27770g = C21008k.m27770g(c6228jMo8562f);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    M27765b = 0;
                    break;
                }
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 2097152) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 2097152) != 0) {
                            ?? c0212c = 0;
                            M27765b = cVar;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC18357d) {
                                    break loop0;
                                }
                                if ((M27765b.f14551c & 2097152) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 2097152) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b1 = c20956eM27770g.f68163i0) == null) ? null : c20991b1.f68353e;
            }
            interfaceC18357d = (InterfaceC18357d) M27765b;
        } else {
            interfaceC18357d = null;
        }
        if (interfaceC18357d != null) {
            if (!interfaceC18357d.mo6438g().f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar3 = interfaceC18357d.mo6438g().f14553e;
            C20956E c20956eM27770g2 = C21008k.m27770g(interfaceC18357d);
            ArrayList arrayList = null;
            while (c20956eM27770g2 != null) {
                if ((c20956eM27770g2.f68163i0.f68354f.f14552d & 2097152) != 0) {
                    while (cVar3 != null) {
                        if ((cVar3.f14551c & 2097152) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVar3;
                            C0212c c0212c2 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof InterfaceC18357d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarM27765b);
                                } else if ((cVarM27765b.f14551c & 2097152) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i11 = 0;
                                    for (InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b).f68456M; cVar4 != null; cVar4 = cVar4.f14554f) {
                                        if ((cVar4.f14551c & 2097152) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarM27765b = cVar4;
                                            } else {
                                                if (c0212c2 == null) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c2.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c2.m403e(cVar4);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                        cVar3 = cVar3.f14553e;
                    }
                }
                c20956eM27770g2 = c20956eM27770g2.m27563H();
                cVar3 = (c20956eM27770g2 == null || (c20991b0 = c20956eM27770g2.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            interfaceC18357d.mo4824C1();
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((InterfaceC18357d) arrayList.get(i12)).mo4824C1();
                }
            }
        }
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: k */
    public final boolean mo8567k() {
        return false;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: l */
    public final boolean mo8568l() {
        C6228J c6228j = this.f20990c;
        if (c6228j.f14548H) {
            if (!c6228j.f14549a.f14548H) {
                C20115a.m26657b("visitSubtreeIf called on an unattached node");
            }
            C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
            InterfaceC4280i.c cVar = c6228j.f14549a;
            InterfaceC4280i.c cVar2 = cVar.f14554f;
            if (cVar2 == null) {
                C21008k.m27764a(c0212c, cVar);
            } else {
                c0212c.m403e(cVar2);
            }
            while (true) {
                int i10 = c0212c.f734c;
                if (i10 == 0) {
                    break;
                }
                InterfaceC4280i.c cVar3 = (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
                if ((cVar3.f14552d & 1024) != 0) {
                    for (InterfaceC4280i.c cVar4 = cVar3; cVar4 != null && cVar4.f14548H; cVar4 = cVar4.f14554f) {
                        if ((cVar4.f14551c & 1024) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVar4;
                            C0212c c0212c2 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof C6228J) {
                                    C6228J c6228j2 = (C6228J) cVarM27765b;
                                    if (c6228j2.f14548H) {
                                        C6261y c6261yM8512t2 = c6228j2.m8512t2();
                                        if (c6228j2.f14548H && !c6228j2.f20947L && c6261yM8512t2.f21008a) {
                                            return true;
                                        }
                                    }
                                } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i11 = 0;
                                    for (InterfaceC4280i.c cVar5 = ((AbstractC21012m) cVarM27765b).f68456M; cVar5 != null; cVar5 = cVar5.f14554f) {
                                        if ((cVar5.f14551c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarM27765b = cVar5;
                                            } else {
                                                if (c0212c2 == null) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c2.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c2.m403e(cVar5);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                    }
                }
                C21008k.m27764a(c0212c, cVar3);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0132 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0137 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x013d A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x017c A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x018a A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x018f  */
    /* JADX WARN: Code duplicated, block: B:330:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0183 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x016e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x008a A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0095 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x009f A[ADDED_TO_REGION, LOOP:12: B:52:0x009f->B:80:0x00ec, LOOP_START, PHI: r6
      0x009f: PHI (r6v28 O0.i$c) = (r6v23 O0.i$c), (r6v29 O0.i$c) binds: [B:51:0x009d, B:80:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0103 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0109 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x010f A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x011c A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0126 A[ADDED_TO_REGION, LOOP:16: B:98:0x0126->B:126:0x0173, LOOP_START, PHI: r12
      0x0126: PHI (r12v13 O0.i$c) = (r12v8 O0.i$c), (r12v14 O0.i$c) binds: [B:97:0x0124, B:126:0x0173] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x0128 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x001a, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0058, B:30:0x005e, B:31:0x0063, B:33:0x006b, B:35:0x0070, B:37:0x0076, B:41:0x007c, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0202, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:166:0x01e6, B:168:0x01ec, B:170:0x01f5, B:171:0x01f9, B:172:0x01fc, B:176:0x0207, B:177:0x020a, B:179:0x0210, B:181:0x0214, B:184:0x021b, B:186:0x0223, B:193:0x023a, B:194:0x023c, B:196:0x0241, B:198:0x0245, B:221:0x0288, B:202:0x0251, B:204:0x0257, B:206:0x025b, B:208:0x0263, B:210:0x0269, B:212:0x026c, B:214:0x0272, B:216:0x027b, B:217:0x027f, B:218:0x0282, B:222:0x028d, B:226:0x029d, B:228:0x02a2, B:230:0x02a6, B:253:0x02e9, B:234:0x02b2, B:236:0x02b8, B:238:0x02bc, B:240:0x02c4, B:242:0x02ca, B:244:0x02cd, B:246:0x02d3, B:248:0x02dc, B:249:0x02e0, B:250:0x02e3, B:255:0x02f0, B:257:0x02f7, B:262:0x0309, B:263:0x030b, B:45:0x0084, B:47:0x008a, B:48:0x008d, B:50:0x0095, B:53:0x00a1, B:57:0x00ab, B:88:0x00ff, B:90:0x0103, B:60:0x00b0, B:62:0x00b6, B:64:0x00ba, B:66:0x00c2, B:68:0x00c8, B:70:0x00cb, B:72:0x00d1, B:74:0x00da, B:75:0x00de, B:76:0x00e1, B:79:0x00e7, B:80:0x00ec, B:81:0x00ef, B:83:0x00f5, B:85:0x00f9, B:91:0x0109, B:93:0x010f, B:94:0x0112, B:96:0x011c, B:99:0x0128, B:103:0x0132, B:134:0x0186, B:136:0x018a, B:106:0x0137, B:108:0x013d, B:110:0x0141, B:112:0x0149, B:114:0x014f, B:116:0x0152, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:269:0x0008 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v23, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v24, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v28, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v29, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v35, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v45, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r12v68 */
    /* JADX WARN: Type inference failed for: r12v69 */
    /* JADX WARN: Type inference failed for: r12v70 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v20, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r6v38 */
    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: m */
    public final boolean mo8569m(KeyEvent keyEvent, InterfaceC21222a<Boolean> interfaceC21222a) {
        InterfaceC4280i.c cVar;
        C20956E c20956eM27770g;
        Object obj;
        InterfaceC18626f interfaceC18626f;
        InterfaceC4280i.c cVarMo6438g;
        C20991b0 c20991b0;
        InterfaceC4280i.c cVarM27765b;
        C0212c c0212c;
        InterfaceC4280i.c cVar2;
        C20956E c20956eM27770g2;
        Object obj2;
        InterfaceC18626f interfaceC18626f2;
        C20991b0 c20991b1;
        C0212c c0212c2;
        InterfaceC4280i.c cVarM27765b2;
        C20991b0 c20991b2;
        C6228J c6228j = this.f20990c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.f20991d.f20986e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            long jM24754i = C18623c.m24754i(keyEvent);
            int iM24755j = C18623c.m24755j(keyEvent);
            if (iM24755j == 2) {
                C1179F c1179f = this.f20993f;
                if (c1179f == null) {
                    c1179f = new C1179F(3);
                    this.f20993f = c1179f;
                }
                c1179f.m2016d(jM24754i);
            } else if (iM24755j == 1) {
                C1179F c1179f2 = this.f20993f;
                if (c1179f2 == null || !c1179f2.m2123a(jM24754i)) {
                    Trace.endSection();
                    return false;
                }
                C1179F c1179f3 = this.f20993f;
                if (c1179f3 != null) {
                    c1179f3.m2017e(jM24754i);
                }
            }
            C6228J c6228jM8522a = C6230L.m8522a(c6228j);
            if (c6228jM8522a != null) {
                if (!c6228jM8522a.f14549a.f14548H) {
                    C20115a.m26657b("visitLocalDescendants called on an unattached node");
                }
                InterfaceC4280i.c cVar3 = c6228jM8522a.f14549a;
                if ((cVar3.f14552d & 9216) != 0) {
                    cVarMo6438g = null;
                    for (InterfaceC4280i.c cVar4 = cVar3.f14554f; cVar4 != null; cVar4 = cVar4.f14554f) {
                        int i10 = cVar4.f14551c;
                        if ((i10 & 9216) != 0) {
                            if ((i10 & 1024) != 0) {
                                break;
                            }
                            cVarMo6438g = cVar4;
                        }
                    }
                } else {
                    cVarMo6438g = null;
                }
                if (cVarMo6438g == null) {
                    if (c6228jM8522a == null) {
                        if (!c6228j.f14549a.f14548H) {
                            C20115a.m26657b("visitAncestors called on an unattached node");
                        }
                        cVar = c6228j.f14549a.f14553e;
                        c20956eM27770g = C21008k.m27770g(c6228j);
                        loop15: while (true) {
                            if (c20956eM27770g != null) {
                                obj = null;
                                break;
                            }
                            if ((c20956eM27770g.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                while (cVar != null) {
                                    if ((cVar.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                        cVarM27765b = cVar;
                                        c0212c = null;
                                        while (cVarM27765b != null) {
                                            if (cVarM27765b instanceof InterfaceC18626f) {
                                                obj = cVarM27765b;
                                                break loop15;
                                            }
                                            if ((cVarM27765b.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                            }
                                            cVarM27765b = C21008k.m27765b(c0212c);
                                        }
                                    }
                                    cVar = cVar.f14553e;
                                }
                            }
                            c20956eM27770g = c20956eM27770g.m27563H();
                            if (c20956eM27770g != null) {
                            }
                        }
                        interfaceC18626f = (InterfaceC18626f) obj;
                        if (interfaceC18626f != null) {
                            cVarMo6438g = interfaceC18626f.mo6438g();
                        } else {
                            cVarMo6438g = null;
                        }
                    } else {
                        if (!c6228jM8522a.f14549a.f14548H) {
                            C20115a.m26657b("visitAncestors called on an unattached node");
                        }
                        cVar2 = c6228jM8522a.f14549a;
                        c20956eM27770g2 = C21008k.m27770g(c6228jM8522a);
                        loop11: while (true) {
                            if (c20956eM27770g2 != null) {
                                obj2 = null;
                                break;
                            }
                            if ((c20956eM27770g2.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                while (cVar2 != null) {
                                    if ((cVar2.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                        c0212c2 = null;
                                        cVarM27765b2 = cVar2;
                                        while (cVarM27765b2 != null) {
                                            if (cVarM27765b2 instanceof InterfaceC18626f) {
                                                obj2 = cVarM27765b2;
                                                break loop11;
                                            }
                                            if ((cVarM27765b2.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                            }
                                            cVarM27765b2 = C21008k.m27765b(c0212c2);
                                        }
                                    }
                                    cVar2 = cVar2.f14553e;
                                }
                            }
                            c20956eM27770g2 = c20956eM27770g2.m27563H();
                            if (c20956eM27770g2 != null) {
                            }
                        }
                        interfaceC18626f2 = (InterfaceC18626f) obj2;
                        if (interfaceC18626f2 != null) {
                            cVarMo6438g = interfaceC18626f2.mo6438g();
                        } else {
                            if (!c6228j.f14549a.f14548H) {
                                C20115a.m26657b("visitAncestors called on an unattached node");
                            }
                            cVar = c6228j.f14549a.f14553e;
                            c20956eM27770g = C21008k.m27770g(c6228j);
                            loop15: while (true) {
                                if (c20956eM27770g != null) {
                                    obj = null;
                                    break;
                                }
                                if ((c20956eM27770g.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                    while (cVar != null) {
                                        if ((cVar.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                            cVarM27765b = cVar;
                                            c0212c = null;
                                            while (cVarM27765b != null) {
                                                if (cVarM27765b instanceof InterfaceC18626f) {
                                                    obj = cVarM27765b;
                                                    break loop15;
                                                }
                                                if ((cVarM27765b.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                                }
                                                cVarM27765b = C21008k.m27765b(c0212c);
                                            }
                                        }
                                        cVar = cVar.f14553e;
                                    }
                                }
                                c20956eM27770g = c20956eM27770g.m27563H();
                                if (c20956eM27770g != null) {
                                }
                            }
                            interfaceC18626f = (InterfaceC18626f) obj;
                            if (interfaceC18626f != null) {
                                cVarMo6438g = interfaceC18626f.mo6438g();
                            } else {
                                cVarMo6438g = null;
                            }
                        }
                    }
                }
            } else if (c6228jM8522a == null) {
                if (!c6228j.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                cVar = c6228j.f14549a.f14553e;
                c20956eM27770g = C21008k.m27770g(c6228j);
                loop15: while (true) {
                    if (c20956eM27770g != null) {
                        obj = null;
                        break;
                    }
                    if ((c20956eM27770g.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                cVarM27765b = cVar;
                                c0212c = null;
                                while (cVarM27765b != null) {
                                    if (cVarM27765b instanceof InterfaceC18626f) {
                                        obj = cVarM27765b;
                                        break loop15;
                                    }
                                    if ((cVarM27765b.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) == 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                        InterfaceC4280i.c cVar5 = ((AbstractC21012m) cVarM27765b).f68456M;
                                        int i11 = 0;
                                        cVarM27765b = cVarM27765b;
                                        c0212c = c0212c;
                                        while (cVar5 != null) {
                                            if ((cVar5.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                                i11++;
                                                c0212c = c0212c;
                                                if (i11 == 1) {
                                                    Unit unit = Unit.f64582a;
                                                    cVarM27765b = cVar5;
                                                } else {
                                                    if (c0212c == null) {
                                                        c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (cVarM27765b != null) {
                                                        c0212c.m403e(cVarM27765b);
                                                        cVarM27765b = null;
                                                    }
                                                    c0212c.m403e(cVar5);
                                                }
                                            }
                                            cVar5 = cVar5.f14554f;
                                            cVarM27765b = cVarM27765b;
                                            c0212c = c0212c;
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    cVarM27765b = C21008k.m27765b(c0212c);
                                }
                            }
                            cVar = cVar.f14553e;
                        }
                    }
                    c20956eM27770g = c20956eM27770g.m27563H();
                    cVar = (c20956eM27770g != null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
                }
                interfaceC18626f = (InterfaceC18626f) obj;
                if (interfaceC18626f != null) {
                    cVarMo6438g = interfaceC18626f.mo6438g();
                } else {
                    cVarMo6438g = null;
                }
            } else {
                if (!c6228jM8522a.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                cVar2 = c6228jM8522a.f14549a;
                c20956eM27770g2 = C21008k.m27770g(c6228jM8522a);
                loop11: while (true) {
                    if (c20956eM27770g2 != null) {
                        obj2 = null;
                        break;
                    }
                    if ((c20956eM27770g2.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                        while (cVar2 != null) {
                            if ((cVar2.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                c0212c2 = null;
                                cVarM27765b2 = cVar2;
                                while (cVarM27765b2 != null) {
                                    if (cVarM27765b2 instanceof InterfaceC18626f) {
                                        obj2 = cVarM27765b2;
                                        break loop11;
                                    }
                                    if ((cVarM27765b2.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) == 0 && (cVarM27765b2 instanceof AbstractC21012m)) {
                                        InterfaceC4280i.c cVar6 = ((AbstractC21012m) cVarM27765b2).f68456M;
                                        int i12 = 0;
                                        cVarM27765b2 = cVarM27765b2;
                                        c0212c2 = c0212c2;
                                        while (cVar6 != null) {
                                            if ((cVar6.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                                i12++;
                                                c0212c2 = c0212c2;
                                                if (i12 == 1) {
                                                    Unit unit2 = Unit.f64582a;
                                                    cVarM27765b2 = cVar6;
                                                } else {
                                                    if (c0212c2 == null) {
                                                        c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (cVarM27765b2 != null) {
                                                        c0212c2.m403e(cVarM27765b2);
                                                        cVarM27765b2 = null;
                                                    }
                                                    c0212c2.m403e(cVar6);
                                                }
                                            }
                                            cVar6 = cVar6.f14554f;
                                            cVarM27765b2 = cVarM27765b2;
                                            c0212c2 = c0212c2;
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    cVarM27765b2 = C21008k.m27765b(c0212c2);
                                }
                            }
                            cVar2 = cVar2.f14553e;
                        }
                    }
                    c20956eM27770g2 = c20956eM27770g2.m27563H();
                    cVar2 = (c20956eM27770g2 != null || (c20991b1 = c20956eM27770g2.f68163i0) == null) ? null : c20991b1.f68353e;
                }
                interfaceC18626f2 = (InterfaceC18626f) obj2;
                if (interfaceC18626f2 != null) {
                    cVarMo6438g = interfaceC18626f2.mo6438g();
                } else {
                    if (!c6228j.f14549a.f14548H) {
                        C20115a.m26657b("visitAncestors called on an unattached node");
                    }
                    cVar = c6228j.f14549a.f14553e;
                    c20956eM27770g = C21008k.m27770g(c6228j);
                    loop15: while (true) {
                        if (c20956eM27770g != null) {
                            obj = null;
                            break;
                        }
                        if ((c20956eM27770g.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                            while (cVar != null) {
                                if ((cVar.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                    cVarM27765b = cVar;
                                    c0212c = null;
                                    while (cVarM27765b != null) {
                                        if (cVarM27765b instanceof InterfaceC18626f) {
                                            obj = cVarM27765b;
                                            break loop15;
                                        }
                                        if ((cVarM27765b.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                        }
                                        cVarM27765b = C21008k.m27765b(c0212c);
                                    }
                                }
                                cVar = cVar.f14553e;
                            }
                        }
                        c20956eM27770g = c20956eM27770g.m27563H();
                        if (c20956eM27770g != null) {
                        }
                    }
                    interfaceC18626f = (InterfaceC18626f) obj;
                    if (interfaceC18626f != null) {
                        cVarMo6438g = interfaceC18626f.mo6438g();
                    } else {
                        cVarMo6438g = null;
                    }
                }
            }
            if (cVarMo6438g != null) {
                if (!cVarMo6438g.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                InterfaceC4280i.c cVar7 = cVarMo6438g.f14549a.f14553e;
                C20956E c20956eM27770g3 = C21008k.m27770g(cVarMo6438g);
                ArrayList arrayList = null;
                while (c20956eM27770g3 != null) {
                    if ((c20956eM27770g3.f68163i0.f68354f.f14552d & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                        while (cVar7 != null) {
                            if ((cVar7.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                InterfaceC4280i.c cVarM27765b3 = cVar7;
                                C0212c c0212c3 = null;
                                while (cVarM27765b3 != null) {
                                    if (cVarM27765b3 instanceof InterfaceC18626f) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(cVarM27765b3);
                                    } else if ((cVarM27765b3.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 && (cVarM27765b3 instanceof AbstractC21012m)) {
                                        int i13 = 0;
                                        for (InterfaceC4280i.c cVar8 = ((AbstractC21012m) cVarM27765b3).f68456M; cVar8 != null; cVar8 = cVar8.f14554f) {
                                            if ((cVar8.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                                i13++;
                                                if (i13 == 1) {
                                                    Unit unit3 = Unit.f64582a;
                                                    cVarM27765b3 = cVar8;
                                                } else {
                                                    if (c0212c3 == null) {
                                                        c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (cVarM27765b3 != null) {
                                                        c0212c3.m403e(cVarM27765b3);
                                                        cVarM27765b3 = null;
                                                    }
                                                    c0212c3.m403e(cVar8);
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                        }
                                    }
                                    cVarM27765b3 = C21008k.m27765b(c0212c3);
                                }
                            }
                            cVar7 = cVar7.f14553e;
                        }
                    }
                    c20956eM27770g3 = c20956eM27770g3.m27563H();
                    cVar7 = (c20956eM27770g3 == null || (c20991b2 = c20956eM27770g3.f68163i0) == null) ? null : c20991b2.f68353e;
                }
                if (arrayList != null) {
                    int size = arrayList.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i14 = size - 1;
                            if (((InterfaceC18626f) arrayList.get(size)).mo4826O0(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                            if (i14 < 0) {
                                break;
                            }
                            size = i14;
                        }
                    }
                    Unit unit4 = Unit.f64582a;
                }
                ?? M27765b = cVarMo6438g.f14549a;
                ?? c0212c4 = 0;
                while (M27765b != 0) {
                    if (M27765b instanceof InterfaceC18626f) {
                        if (((InterfaceC18626f) M27765b).mo4826O0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((M27765b.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 && (M27765b instanceof AbstractC21012m)) {
                        InterfaceC4280i.c cVar9 = ((AbstractC21012m) M27765b).f68456M;
                        int i15 = 0;
                        c0212c4 = c0212c4;
                        M27765b = M27765b;
                        while (cVar9 != null) {
                            if ((cVar9.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                i15++;
                                c0212c4 = c0212c4;
                                if (i15 == 1) {
                                    Unit unit5 = Unit.f64582a;
                                    M27765b = cVar9;
                                } else {
                                    if (c0212c4 == 0) {
                                        c0212c4 = new C0212c(0, new InterfaceC4280i.c[16]);
                                    }
                                    if (M27765b != 0) {
                                        c0212c4.m403e(M27765b);
                                        M27765b = 0;
                                    }
                                    c0212c4.m403e(cVar9);
                                }
                            }
                            cVar9 = cVar9.f14554f;
                            c0212c4 = c0212c4;
                            M27765b = M27765b;
                        }
                        if (i15 == 1) {
                        }
                    }
                    M27765b = C21008k.m27765b(c0212c4);
                }
                if (interfaceC21222a.invoke().booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? M27765b2 = cVarMo6438g.f14549a;
                ?? c0212c5 = 0;
                while (M27765b2 != 0) {
                    if (M27765b2 instanceof InterfaceC18626f) {
                        if (((InterfaceC18626f) M27765b2).mo4829g1(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((M27765b2.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 && (M27765b2 instanceof AbstractC21012m)) {
                        InterfaceC4280i.c cVar10 = ((AbstractC21012m) M27765b2).f68456M;
                        int i16 = 0;
                        M27765b2 = M27765b2;
                        c0212c5 = c0212c5;
                        while (cVar10 != null) {
                            if ((cVar10.f14551c & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                i16++;
                                c0212c5 = c0212c5;
                                if (i16 == 1) {
                                    Unit unit6 = Unit.f64582a;
                                    M27765b2 = cVar10;
                                } else {
                                    if (c0212c5 == 0) {
                                        c0212c5 = new C0212c(0, new InterfaceC4280i.c[16]);
                                    }
                                    if (M27765b2 != 0) {
                                        c0212c5.m403e(M27765b2);
                                        M27765b2 = 0;
                                    }
                                    c0212c5.m403e(cVar10);
                                }
                            }
                            cVar10 = cVar10.f14554f;
                            M27765b2 = M27765b2;
                            c0212c5 = c0212c5;
                        }
                        if (i16 == 1) {
                        }
                    }
                    M27765b2 = C21008k.m27765b(c0212c5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        if (((InterfaceC18626f) arrayList.get(i17)).mo4829g1(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                    Unit unit7 = Unit.f64582a;
                }
                Unit unit8 = Unit.f64582a;
            }
            Trace.endSection();
            return false;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: n */
    public final boolean mo8570n() {
        return this.f20988a.m11466K();
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: o */
    public final boolean mo8571o() {
        C6228J c6228j = this.f20990c;
        if (c6228j.f14548H) {
            if (!c6228j.f14549a.f14548H) {
                C20115a.m26657b("visitSubtreeIf called on an unattached node");
            }
            C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
            InterfaceC4280i.c cVar = c6228j.f14549a;
            InterfaceC4280i.c cVar2 = cVar.f14554f;
            if (cVar2 == null) {
                C21008k.m27764a(c0212c, cVar);
            } else {
                c0212c.m403e(cVar2);
            }
            while (true) {
                int i10 = c0212c.f734c;
                if (i10 == 0) {
                    break;
                }
                InterfaceC4280i.c cVar3 = (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
                if ((cVar3.f14552d & 1024) != 0) {
                    for (InterfaceC4280i.c cVar4 = cVar3; cVar4 != null && cVar4.f14548H; cVar4 = cVar4.f14554f) {
                        if ((cVar4.f14551c & 1024) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVar4;
                            C0212c c0212c2 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof C6228J) {
                                    C6228J c6228j2 = (C6228J) cVarM27765b;
                                    if (c6228j2.f14548H && c6228j2.m8512t2().f21008a) {
                                        return true;
                                    }
                                } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i11 = 0;
                                    for (InterfaceC4280i.c cVar5 = ((AbstractC21012m) cVarM27765b).f68456M; cVar5 != null; cVar5 = cVar5.f14554f) {
                                        if ((cVar5.f14551c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarM27765b = cVar5;
                                            } else {
                                                if (c0212c2 == null) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c2.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c2.m403e(cVar5);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                    }
                }
                C21008k.m27764a(c0212c, cVar3);
            }
        }
        return false;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: p */
    public final boolean mo8572p(int i10) {
        if (!mo8574r(i10, false, false)) {
            return false;
        }
        Boolean boolMo8559b = mo8559b(i10, null, new d(i10));
        boolean zBooleanValue = boolMo8559b != null ? boolMo8559b.booleanValue() : false;
        if (!zBooleanValue) {
            m8581z();
        }
        return zBooleanValue;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: q */
    public final C6544d mo8573q() {
        C6228J c6228jM8522a = C6230L.m8522a(this.f20990c);
        if (c6228jM8522a != null) {
            return C6230L.m8523b(c6228jM8522a);
        }
        return null;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: r */
    public final boolean mo8574r(int i10, boolean z10, boolean z11) {
        boolean z12 = true;
        if (z10) {
            m8580y(z10);
        } else {
            int i11 = a.f20996a[C6229K.m8518b(this.f20990c, i10).ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                z12 = false;
            } else {
                if (i11 != 4) {
                    throw new C8537n();
                }
                m8580y(z10);
            }
        }
        if (z12 && z11) {
            m8581z();
        }
        return z12;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: s */
    public final void mo8575s(C6228J c6228j) {
        C6228J c6228j2 = this.f20995h;
        this.f20995h = c6228j;
        C1181H<InterfaceC6250n> c1181h = this.f20994g;
        Object[] objArr = c1181h.f3536a;
        int i10 = c1181h.f3537b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((InterfaceC6250n) objArr[i11]).mo6860a(c6228j2, c6228j);
        }
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: t */
    public final void mo8576t() {
        C6229K.m8517a(this.f20990c, true);
        if (mo8562f() != null) {
            C6228J c6228jMo8562f = mo8562f();
            mo8575s(null);
            if (c6228jMo8562f != null) {
                c6228jMo8562f.m8511s2(EnumC6226H.Active, EnumC6226H.Inactive);
            }
        }
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: u */
    public final C1181H<InterfaceC6250n> mo8577u() {
        return this.f20994g;
    }

    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: v */
    public final void mo8578v(InterfaceC6246j interfaceC6246j) {
        C6249m c6249m = this.f20991d;
        if (c6249m.f20985d.m2047d(interfaceC6246j)) {
            c6249m.m8554a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r9v12 */
    @Override // p398T0.InterfaceC6254r
    /* JADX INFO: renamed from: w */
    public final boolean mo8579w(C18354a c18354a) {
        InterfaceC18357d interfaceC18357d;
        int size;
        int size2;
        C20991b0 c20991b0;
        ?? M27765b;
        C20991b0 c20991b1;
        if (this.f20991d.f20986e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
            return false;
        }
        C6228J c6228jMo8562f = mo8562f();
        if (c6228jMo8562f != null) {
            if (!c6228jMo8562f.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = c6228jMo8562f.f14549a;
            C20956E c20956eM27770g = C21008k.m27770g(c6228jMo8562f);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    M27765b = 0;
                    break;
                }
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 2097152) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 2097152) != 0) {
                            ?? c0212c = 0;
                            M27765b = cVar;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC18357d) {
                                    break loop0;
                                }
                                if ((M27765b.f14551c & 2097152) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 2097152) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar = cVar.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b1 = c20956eM27770g.f68163i0) == null) ? null : c20991b1.f68353e;
            }
            interfaceC18357d = (InterfaceC18357d) M27765b;
        } else {
            interfaceC18357d = null;
        }
        if (interfaceC18357d != null) {
            if (!interfaceC18357d.mo6438g().f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar3 = interfaceC18357d.mo6438g().f14553e;
            C20956E c20956eM27770g2 = C21008k.m27770g(interfaceC18357d);
            ArrayList arrayList = null;
            while (c20956eM27770g2 != null) {
                if ((c20956eM27770g2.f68163i0.f68354f.f14552d & 2097152) != 0) {
                    while (cVar3 != null) {
                        if ((cVar3.f14551c & 2097152) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVar3;
                            C0212c c0212c2 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof InterfaceC18357d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarM27765b);
                                } else if ((cVarM27765b.f14551c & 2097152) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i11 = 0;
                                    for (InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b).f68456M; cVar4 != null; cVar4 = cVar4.f14554f) {
                                        if ((cVar4.f14551c & 2097152) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarM27765b = cVar4;
                                            } else {
                                                if (c0212c2 == null) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c2.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c2.m403e(cVar4);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                        cVar3 = cVar3.f14553e;
                    }
                }
                c20956eM27770g2 = c20956eM27770g2.m27563H();
                cVar3 = (c20956eM27770g2 == null || (c20991b0 = c20956eM27770g2.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            if (arrayList != null && (size2 = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size2 - 1;
                    ((InterfaceC18357d) arrayList.get(size2)).mo4827V0(c18354a, EnumC19073p.Initial);
                    if (i12 < 0) {
                        break;
                    }
                    size2 = i12;
                }
            }
            interfaceC18357d.mo4827V0(c18354a, EnumC19073p.Initial);
            interfaceC18357d.mo4827V0(c18354a, EnumC19073p.Main);
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((InterfaceC18357d) arrayList.get(i13)).mo4827V0(c18354a, EnumC19073p.Main);
                }
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i14 = size - 1;
                    ((InterfaceC18357d) arrayList.get(size)).mo4827V0(c18354a, EnumC19073p.Final);
                    if (i14 < 0) {
                        break;
                    }
                    size = i14;
                }
            }
            interfaceC18357d.mo4827V0(c18354a, EnumC19073p.Final);
        }
        ArrayList arrayList2 = c18354a.f58993a;
        int size4 = arrayList2.size();
        for (int i15 = 0; i15 < size4; i15++) {
            if (((C18356c) arrayList2.get(i15)).f59005i) {
                return true;
            }
        }
        return false;
    }

    @Override // p398T0.InterfaceC6251o
    /* JADX INFO: renamed from: x */
    public final void mo8556x(boolean z10) {
        mo8574r(8, z10, true);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m8580y(boolean z10) {
        C20991b0 c20991b0;
        if (mo8562f() != null) {
            C6228J c6228jMo8562f = mo8562f();
            mo8575s(null);
            if (c6228jMo8562f != null) {
                c6228jMo8562f.m8511s2(EnumC6226H.Active, EnumC6226H.Inactive);
                if (!c6228jMo8562f.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                InterfaceC4280i.c cVar = c6228jMo8562f.f14549a.f14553e;
                C20956E c20956eM27770g = C21008k.m27770g(c6228jMo8562f);
                while (c20956eM27770g != null) {
                    if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14551c & 1024) != 0) {
                                InterfaceC4280i.c cVarM27765b = cVar;
                                C0212c c0212c = null;
                                while (cVarM27765b != null) {
                                    if (cVarM27765b instanceof C6228J) {
                                        ((C6228J) cVarM27765b).m8511s2(EnumC6226H.ActiveParent, EnumC6226H.Inactive);
                                    } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                        int i10 = 0;
                                        for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                            if ((cVar2.f14551c & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    cVarM27765b = cVar2;
                                                } else {
                                                    if (c0212c == null) {
                                                        c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (cVarM27765b != null) {
                                                        c0212c.m403e(cVarM27765b);
                                                        cVarM27765b = null;
                                                    }
                                                    c0212c.m403e(cVar2);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    cVarM27765b = C21008k.m27765b(c0212c);
                                }
                            }
                            cVar = cVar.f14553e;
                        }
                    }
                    c20956eM27770g = c20956eM27770g.m27563H();
                    cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final void m8581z() {
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f20988a;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a.isFocused() || viewTreeObserverOnGlobalLayoutListenerC8824a.hasFocus()) {
            viewTreeObserverOnGlobalLayoutListenerC8824a.clearFocus();
        } else if (viewTreeObserverOnGlobalLayoutListenerC8824a.hasFocus()) {
            View viewFindFocus = viewTreeObserverOnGlobalLayoutListenerC8824a.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            viewTreeObserverOnGlobalLayoutListenerC8824a.clearFocus();
        }
    }
}
