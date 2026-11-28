package T0;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import kotlin.Unit;
import p173i1.EnumC5059p;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;
import p312p1.C5672n;

/* JADX INFO: renamed from: T0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2350s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f20726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f20727b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2345m f20729d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.F f20731f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J f20733h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f20728c = new J(2, null, 14);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f20730e = new t(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.H<InterfaceC2346n> f20732g = new F.H<>(1);

    /* JADX INFO: renamed from: T0.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20734a;

        static {
            int[] iArr = new int[EnumC2335c.values().length];
            try {
                iArr[EnumC2335c.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2335c.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2335c.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2335c.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20734a = iArr;
        }
    }

    /* JADX INFO: renamed from: T0.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<J, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J f20735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2350s f20736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.n f20737c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(J j10, C2350s c2350s, p308oi.l<? super J, Boolean> lVar) {
            super(1);
            this.f20735a = j10;
            this.f20736b = c2350s;
            this.f20737c = (kotlin.jvm.internal.n) lVar;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p308oi.l
        public final Boolean invoke(J j10) {
            boolean zBooleanValue;
            J j11 = j10;
            if (kotlin.jvm.internal.l.c(j11, this.f20735a)) {
                zBooleanValue = false;
            } else {
                if (kotlin.jvm.internal.l.c(j11, this.f20736b.f20728c)) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = ((Boolean) this.f20737c.invoke(j11)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: T0.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<J, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Boolean> f20738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f20739b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(kotlin.jvm.internal.F<Boolean> f10, int i10) {
            super(1);
            this.f20738a = f10;
            this.f20739b = i10;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Boolean] */
        @Override // p308oi.l
        public final Boolean invoke(J j10) {
            ?? ValueOf = Boolean.valueOf(j10.v(this.f20739b));
            this.f20738a.f62969a = ValueOf;
            return ValueOf;
        }
    }

    /* JADX INFO: renamed from: T0.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<J, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f20740a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10) {
            super(1);
            this.f20740a = i10;
        }

        @Override // p308oi.l
        public final Boolean invoke(J j10) {
            return Boolean.valueOf(j10.v(this.f20740a));
        }
    }

    public C2350s(androidx.compose.ui.platform.a aVar, androidx.compose.ui.platform.a aVar2) {
        this.f20726a = aVar;
        this.f20727b = aVar2;
        this.f20729d = new C2345m(this, aVar2);
    }

    @Override // T0.r
    public final t a() {
        return this.f20730e;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0061 A[PHI: r12
      0x0061: PHI (r12v11 T0.A) = (r12v8 T0.A), (r12v15 T0.A) binds: [B:38:0x0082, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r15v4, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX WARN: Type inference failed for: r15v8, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // T0.r
    public final Boolean b(int i10, U0.d dVar, p308oi.l<? super J, Boolean> lVar) {
        boolean zA;
        C5554b0 c5554b0;
        A a10;
        A a11;
        boolean z10;
        J j10 = this.f20728c;
        J jA = L.a(j10);
        androidx.compose.ui.platform.a aVar = this.f20727b;
        int i11 = 4;
        J j11 = null;
        if (jA != null) {
            O1.n layoutDirection = aVar.getLayoutDirection();
            y yVarT2 = jA.t2();
            if (i10 == 1) {
                a10 = yVarT2.f20747b;
            } else if (i10 == 2) {
                a10 = yVarT2.f20748c;
            } else if (i10 == 5) {
                a10 = yVarT2.f20749d;
            } else if (i10 == 6) {
                a10 = yVarT2.f20750e;
            } else if (i10 == 3) {
                int i12 = L.a.f20697a[layoutDirection.ordinal()];
                if (i12 == 1) {
                    a11 = yVarT2.f20753h;
                } else {
                    if (i12 != 2) {
                        throw new p020ai.n();
                    }
                    a11 = yVarT2.f20754i;
                }
                if (a11 == A.f20678b) {
                    a11 = null;
                }
                if (a11 == null) {
                    a10 = yVarT2.f20751f;
                } else {
                    a10 = a11;
                }
            } else if (i10 == 4) {
                int i13 = L.a.f20697a[layoutDirection.ordinal()];
                if (i13 == 1) {
                    a11 = yVarT2.f20754i;
                } else {
                    if (i13 != 2) {
                        throw new p020ai.n();
                    }
                    a11 = yVarT2.f20753h;
                }
                if (a11 == A.f20678b) {
                    a11 = null;
                }
                if (a11 == null) {
                    a10 = yVarT2.f20752g;
                } else {
                    a10 = a11;
                }
            } else {
                if (i10 != 7 && i10 != 8) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                C2334b c2334b = new C2334b(i10);
                r focusOwner = C5571k.h(jA).getFocusOwner();
                J jF = focusOwner.f();
                if (i10 == 7) {
                    yVarT2.f20755j.invoke(c2334b);
                } else {
                    yVarT2.f20756k.invoke(c2334b);
                }
                a10 = c2334b.f20713b ? A.f20679c : jF != focusOwner.f() ? A.f20680d : A.f20678b;
            }
            A a12 = A.f20679c;
            if (!kotlin.jvm.internal.l.c(a10, a12)) {
                if (kotlin.jvm.internal.l.c(a10, A.f20680d)) {
                    J jA2 = L.a(j10);
                    if (jA2 != null) {
                        return lVar.invoke(jA2);
                    }
                } else {
                    A a13 = A.f20678b;
                    if (!kotlin.jvm.internal.l.c(a10, a13)) {
                        if (a10 == a13) {
                            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        }
                        if (a10 == a12) {
                            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        }
                        B0.c<E> cVar = a10.f20681a;
                        int i14 = cVar.f757c;
                        if (i14 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                            z10 = false;
                        } else {
                            E[] eArr = cVar.f755a;
                            boolean z11 = false;
                            for (int i15 = 0; i15 < i14; i15++) {
                                E e10 = eArr[i15];
                                if (!e10.g().f14366H) {
                                    p234l1.a.b("visitChildren called on an unattached node");
                                }
                                B0.c cVar2 = new B0.c(0, new O0.i.c[16]);
                                O0.i.c cVar3 = e10.g().f14372f;
                                if (cVar3 == null) {
                                    C5571k.a(cVar2, e10.g());
                                } else {
                                    cVar2.e(cVar3);
                                }
                                while (true) {
                                    int i16 = cVar2.f757c;
                                    if (i16 == 0) {
                                        break;
                                    }
                                    O0.i.c cVarB = (O0.i.c) cVar2.t(i16 - 1);
                                    if ((cVarB.f14370d & 1024) == 0) {
                                        C5571k.a(cVar2, cVarB);
                                    } else {
                                        while (cVarB != null) {
                                            if ((cVarB.f14369c & 1024) != 0) {
                                                B0.c cVar4 = null;
                                                while (cVarB != null) {
                                                    if (cVarB instanceof J) {
                                                        if (lVar.invoke((J) cVarB).booleanValue()) {
                                                            z11 = true;
                                                            break;
                                                        }
                                                    } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                                        B0.c cVar5 = cVar4;
                                                        int i17 = 0;
                                                        for (O0.i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                                            if ((cVar6.f14369c & 1024) != 0) {
                                                                i17++;
                                                                if (i17 == 1) {
                                                                    cVarB = cVar6;
                                                                } else {
                                                                    if (cVar5 == null) {
                                                                        cVar5 = new B0.c(0, new O0.i.c[16]);
                                                                    }
                                                                    if (cVarB != null) {
                                                                        cVar5.e(cVarB);
                                                                        cVarB = null;
                                                                    }
                                                                    cVar5.e(cVar6);
                                                                }
                                                            }
                                                        }
                                                        if (i17 == 1) {
                                                            cVar4 = cVar5;
                                                        } else {
                                                            cVar4 = cVar5;
                                                        }
                                                    }
                                                    cVarB = C5571k.b(cVar4);
                                                }
                                                break;
                                            }
                                            cVarB = cVarB.f14372f;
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
        jA = null;
        O1.n layoutDirection2 = aVar.getLayoutDirection();
        b bVar = new b(jA, this, lVar);
        if (i10 == 1 || i10 == 2) {
            if (i10 == 1) {
                zA = N.b(j10, bVar);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                zA = N.a(j10, bVar);
            }
            return Boolean.valueOf(zA);
        }
        if (i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6) {
            return Q.k(i10, bVar, j10, dVar);
        }
        if (i10 == 7) {
            int i18 = L.a.f20697a[layoutDirection2.ordinal()];
            if (i18 != 1) {
                if (i18 != 2) {
                    throw new p020ai.n();
                }
                i11 = 3;
            }
            J jA3 = L.a(j10);
            if (jA3 != null) {
                return Q.k(i11, bVar, jA3, dVar);
            }
            return null;
        }
        if (i10 != 8) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C2339g.a(i10))).toString());
        }
        J jA4 = L.a(j10);
        if (jA4 != null) {
            if (!jA4.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar7 = jA4.f14367a.f14371e;
            p291o1.E eG = C5571k.g(jA4);
            loop5: while (eG != null) {
                if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                    while (cVar7 != null) {
                        if ((cVar7.f14369c & 1024) != 0) {
                            O0.i.c cVarB2 = cVar7;
                            B0.c cVar8 = null;
                            while (cVarB2 != null) {
                                if (cVarB2 instanceof J) {
                                    J j12 = (J) cVarB2;
                                    if (j12.t2().f20746a) {
                                        j11 = j12;
                                        break loop5;
                                    }
                                } else if ((cVarB2.f14369c & 1024) != 0 && (cVarB2 instanceof AbstractC5575m)) {
                                    int i19 = 0;
                                    for (O0.i.c cVar9 = ((AbstractC5575m) cVarB2).f66782M; cVar9 != null; cVar9 = cVar9.f14372f) {
                                        if ((cVar9.f14369c & 1024) != 0) {
                                            i19++;
                                            if (i19 == 1) {
                                                cVarB2 = cVar9;
                                            } else {
                                                if (cVar8 == null) {
                                                    cVar8 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB2 != null) {
                                                    cVar8.e(cVarB2);
                                                    cVarB2 = null;
                                                }
                                                cVar8.e(cVar9);
                                            }
                                        }
                                    }
                                    if (i19 != 1) {
                                        cVarB2 = C5571k.b(cVar8);
                                    }
                                }
                                cVarB2 = C5571k.b(cVar8);
                            }
                        }
                        cVar7 = cVar7.f14371e;
                    }
                }
                eG = eG.H();
                cVar7 = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
            }
        }
        J j13 = j11;
        return Boolean.valueOf((j13 == null || j13.equals(j10)) ? false : ((Boolean) bVar.invoke(j13)).booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Boolean] */
    @Override // T0.r
    public final boolean c(int i10, boolean z10) {
        J jF = f();
        androidx.compose.ui.platform.a aVar = this.f20726a;
        if (jF == null || !jF.f20685L || !aVar.z(i10)) {
            kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
            f10.f62969a = Boolean.FALSE;
            J jF2 = f();
            Boolean boolB = b(i10, aVar.getEmbeddedViewFocusRect(), new c(f10, i10));
            if (!kotlin.jvm.internal.l.c(boolB, Boolean.TRUE) || jF2 == f()) {
                if (boolB != null && f10.f62969a != 0) {
                    if (!boolB.booleanValue() || !((Boolean) f10.f62969a).booleanValue()) {
                        if ((i10 == 1 || i10 == 2) && z10 && r(i10, false, false)) {
                            Boolean boolB2 = b(i10, null, new u(i10));
                            if (boolB2 != null ? boolB2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // T0.InterfaceC2347o
    public final boolean d(int i10) {
        return c(i10, true);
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
    @Override // T0.r
    public final boolean e(KeyEvent keyEvent) {
        p133g1.h hVar;
        int size;
        C5554b0 c5554b0;
        ?? B10;
        C5554b0 c5554b1;
        if (this.f20729d.f20724e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        J jA = L.a(this.f20728c);
        if (jA != null) {
            if (!jA.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar = jA.f14367a;
            p291o1.E eG = C5571k.g(jA);
            loop0: while (true) {
                if (eG == null) {
                    B10 = 0;
                    break;
                }
                if ((eG.f66494i0.f66680f.f14370d & 131072) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14369c & 131072) != 0) {
                            ?? cVar2 = 0;
                            B10 = cVar;
                            while (B10 != 0) {
                                if (B10 instanceof p133g1.h) {
                                    break loop0;
                                }
                                if ((B10.f14369c & 131072) != 0 && (B10 instanceof AbstractC5575m)) {
                                    O0.i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14369c & 131072) != 0) {
                                            i10++;
                                            cVar2 = cVar2;
                                            if (i10 == 1) {
                                                B10 = cVar3;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar2.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar2.e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14372f;
                                        B10 = B10;
                                        cVar2 = cVar2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar2);
                            }
                        }
                        cVar = cVar.f14371e;
                    }
                }
                eG = eG.H();
                cVar = (eG == null || (c5554b1 = eG.f66494i0) == null) ? null : c5554b1.f66679e;
            }
            hVar = (p133g1.h) B10;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            if (!hVar.g().f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar4 = hVar.g().f14371e;
            p291o1.E eG2 = C5571k.g(hVar);
            ArrayList arrayList = null;
            while (eG2 != null) {
                if ((eG2.f66494i0.f66680f.f14370d & 131072) != 0) {
                    while (cVar4 != null) {
                        if ((cVar4.f14369c & 131072) != 0) {
                            O0.i.c cVarB = cVar4;
                            B0.c cVar5 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof p133g1.h) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarB);
                                } else if ((cVarB.f14369c & 131072) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i11 = 0;
                                    for (O0.i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                        if ((cVar6.f14369c & 131072) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarB = cVar6;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar5.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar5.e(cVar6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar5);
                            }
                        }
                        cVar4 = cVar4.f14371e;
                    }
                }
                eG2 = eG2.H();
                cVar4 = (eG2 == null || (c5554b0 = eG2.f66494i0) == null) ? null : c5554b0.f66679e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    if (!((p133g1.h) arrayList.get(size)).E()) {
                        if (i12 < 0) {
                            break;
                        }
                        size = i12;
                    }
                    return true;
                }
            }
            ?? G10 = hVar.g();
            ?? cVar7 = 0;
            while (G10 != 0) {
                if (G10 instanceof p133g1.h) {
                    if (((p133g1.h) G10).E()) {
                        return true;
                    }
                } else if ((G10.f14369c & 131072) != 0 && (G10 instanceof AbstractC5575m)) {
                    O0.i.c cVar8 = ((AbstractC5575m) G10).f66782M;
                    int i13 = 0;
                    cVar7 = cVar7;
                    G10 = G10;
                    while (cVar8 != null) {
                        if ((cVar8.f14369c & 131072) != 0) {
                            i13++;
                            cVar7 = cVar7;
                            if (i13 == 1) {
                                G10 = cVar8;
                            } else {
                                if (cVar7 == 0) {
                                    cVar7 = new B0.c(0, new O0.i.c[16]);
                                }
                                if (G10 != 0) {
                                    cVar7.e(G10);
                                    G10 = 0;
                                }
                                cVar7.e(cVar8);
                            }
                        }
                        cVar8 = cVar8.f14372f;
                        cVar7 = cVar7;
                        G10 = G10;
                    }
                    if (i13 == 1) {
                    }
                }
                G10 = C5571k.b(cVar7);
            }
            ?? G11 = hVar.g();
            ?? cVar9 = 0;
            while (G11 != 0) {
                if (G11 instanceof p133g1.h) {
                    if (((p133g1.h) G11).Q1()) {
                        return true;
                    }
                } else if ((G11.f14369c & 131072) != 0 && (G11 instanceof AbstractC5575m)) {
                    O0.i.c cVar10 = ((AbstractC5575m) G11).f66782M;
                    int i14 = 0;
                    cVar9 = cVar9;
                    G11 = G11;
                    while (cVar10 != null) {
                        if ((cVar10.f14369c & 131072) != 0) {
                            i14++;
                            cVar9 = cVar9;
                            if (i14 == 1) {
                                G11 = cVar10;
                            } else {
                                if (cVar9 == 0) {
                                    cVar9 = new B0.c(0, new O0.i.c[16]);
                                }
                                if (G11 != 0) {
                                    cVar9.e(G11);
                                    G11 = 0;
                                }
                                cVar9.e(cVar10);
                            }
                        }
                        cVar10 = cVar10.f14372f;
                        cVar9 = cVar9;
                        G11 = G11;
                    }
                    if (i14 == 1) {
                    }
                }
                G11 = C5571k.b(cVar9);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    if (((p133g1.h) arrayList.get(i15)).Q1()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // T0.r
    public final J f() {
        J j10 = this.f20733h;
        if (j10 == null || !j10.f14366H) {
            return null;
        }
        return j10;
    }

    @Override // T0.r
    public final void g(J j10) {
        C2345m c2345m = this.f20729d;
        if (c2345m.f20722c.d(j10)) {
            c2345m.a();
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
    @Override // T0.r
    public final boolean h(p214k1.b bVar, C5672n c5672n) {
        p214k1.a aVar;
        int size;
        C5554b0 c5554b0;
        ?? B10;
        C5554b0 c5554b1;
        if (this.f20729d.f20724e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        J jA = L.a(this.f20728c);
        if (jA != null) {
            if (!jA.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar = jA.f14367a;
            p291o1.E eG = C5571k.g(jA);
            loop0: while (true) {
                if (eG == null) {
                    B10 = 0;
                    break;
                }
                if ((eG.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            ?? cVar2 = 0;
                            B10 = cVar;
                            while (B10 != 0) {
                                if (B10 instanceof p214k1.a) {
                                    break loop0;
                                }
                                if ((B10.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (B10 instanceof AbstractC5575m)) {
                                    O0.i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            i10++;
                                            cVar2 = cVar2;
                                            if (i10 == 1) {
                                                B10 = cVar3;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar2.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar2.e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14372f;
                                        B10 = B10;
                                        cVar2 = cVar2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar2);
                            }
                        }
                        cVar = cVar.f14371e;
                    }
                }
                eG = eG.H();
                cVar = (eG == null || (c5554b1 = eG.f66494i0) == null) ? null : c5554b1.f66679e;
            }
            aVar = (p214k1.a) B10;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            if (!aVar.g().f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar4 = aVar.g().f14371e;
            p291o1.E eG2 = C5571k.g(aVar);
            ArrayList arrayList = null;
            while (eG2 != null) {
                if ((eG2.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                    while (cVar4 != null) {
                        if ((cVar4.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            O0.i.c cVarB = cVar4;
                            B0.c cVar5 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof p214k1.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarB);
                                } else if ((cVarB.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i11 = 0;
                                    for (O0.i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                        if ((cVar6.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarB = cVar6;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar5.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar5.e(cVar6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar5);
                            }
                        }
                        cVar4 = cVar4.f14371e;
                    }
                }
                eG2 = eG2.H();
                cVar4 = (eG2 == null || (c5554b0 = eG2.f66494i0) == null) ? null : c5554b0.f66679e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    ((p214k1.a) arrayList.get(size)).getClass();
                    if (i12 < 0) {
                        break;
                    }
                    size = i12;
                }
            }
            ?? G10 = aVar.g();
            ?? cVar7 = 0;
            while (G10 != 0) {
                if (G10 instanceof p214k1.a) {
                } else if ((G10.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (G10 instanceof AbstractC5575m)) {
                    O0.i.c cVar8 = ((AbstractC5575m) G10).f66782M;
                    int i13 = 0;
                    cVar7 = cVar7;
                    G10 = G10;
                    while (cVar8 != null) {
                        if ((cVar8.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            i13++;
                            cVar7 = cVar7;
                            if (i13 == 1) {
                                G10 = cVar8;
                            } else {
                                if (cVar7 == 0) {
                                    cVar7 = new B0.c(0, new O0.i.c[16]);
                                }
                                if (G10 != 0) {
                                    cVar7.e(G10);
                                    G10 = 0;
                                }
                                cVar7.e(cVar8);
                            }
                        }
                        cVar8 = cVar8.f14372f;
                        cVar7 = cVar7;
                        G10 = G10;
                    }
                    if (i13 == 1) {
                    }
                }
                G10 = C5571k.b(cVar7);
            }
            if (((Boolean) c5672n.invoke()).booleanValue()) {
                return true;
            }
            ?? G11 = aVar.g();
            ?? cVar9 = 0;
            while (G11 != 0) {
                if (G11 instanceof p214k1.a) {
                } else if ((G11.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 && (G11 instanceof AbstractC5575m)) {
                    O0.i.c cVar10 = ((AbstractC5575m) G11).f66782M;
                    int i14 = 0;
                    G11 = G11;
                    cVar9 = cVar9;
                    while (cVar10 != null) {
                        if ((cVar10.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            i14++;
                            cVar9 = cVar9;
                            if (i14 == 1) {
                                G11 = cVar10;
                            } else {
                                if (cVar9 == 0) {
                                    cVar9 = new B0.c(0, new O0.i.c[16]);
                                }
                                if (G11 != 0) {
                                    cVar9.e(G11);
                                    G11 = 0;
                                }
                                cVar9.e(cVar10);
                            }
                        }
                        cVar10 = cVar10.f14372f;
                        G11 = G11;
                        cVar9 = cVar9;
                    }
                    if (i14 == 1) {
                    }
                }
                G11 = C5571k.b(cVar9);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    ((p214k1.a) arrayList.get(i15)).getClass();
                }
            }
        }
        return false;
    }

    @Override // T0.r
    public final void i() {
        this.f20729d.a();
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
    @Override // T0.r
    public final void j() {
        p112f1.d dVar;
        C5554b0 c5554b0;
        ?? B10;
        C5554b0 c5554b1;
        J jF = f();
        if (jF != null) {
            if (!jF.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar = jF.f14367a;
            p291o1.E eG = C5571k.g(jF);
            loop0: while (true) {
                if (eG == null) {
                    B10 = 0;
                    break;
                }
                if ((eG.f66494i0.f66680f.f14370d & 2097152) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14369c & 2097152) != 0) {
                            ?? cVar2 = 0;
                            B10 = cVar;
                            while (B10 != 0) {
                                if (B10 instanceof p112f1.d) {
                                    break loop0;
                                }
                                if ((B10.f14369c & 2097152) != 0 && (B10 instanceof AbstractC5575m)) {
                                    O0.i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14369c & 2097152) != 0) {
                                            i10++;
                                            cVar2 = cVar2;
                                            if (i10 == 1) {
                                                B10 = cVar3;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar2.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar2.e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14372f;
                                        B10 = B10;
                                        cVar2 = cVar2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar2);
                            }
                        }
                        cVar = cVar.f14371e;
                    }
                }
                eG = eG.H();
                cVar = (eG == null || (c5554b1 = eG.f66494i0) == null) ? null : c5554b1.f66679e;
            }
            dVar = (p112f1.d) B10;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            if (!dVar.g().f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar4 = dVar.g().f14371e;
            p291o1.E eG2 = C5571k.g(dVar);
            ArrayList arrayList = null;
            while (eG2 != null) {
                if ((eG2.f66494i0.f66680f.f14370d & 2097152) != 0) {
                    while (cVar4 != null) {
                        if ((cVar4.f14369c & 2097152) != 0) {
                            O0.i.c cVarB = cVar4;
                            B0.c cVar5 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof p112f1.d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarB);
                                } else if ((cVarB.f14369c & 2097152) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i11 = 0;
                                    for (O0.i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                        if ((cVar6.f14369c & 2097152) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarB = cVar6;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar5.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar5.e(cVar6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar5);
                            }
                        }
                        cVar4 = cVar4.f14371e;
                    }
                }
                eG2 = eG2.H();
                cVar4 = (eG2 == null || (c5554b0 = eG2.f66494i0) == null) ? null : c5554b0.f66679e;
            }
            dVar.C1();
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((p112f1.d) arrayList.get(i12)).C1();
                }
            }
        }
    }

    @Override // T0.r
    public final boolean k() {
        return false;
    }

    @Override // T0.r
    public final boolean l() {
        J j10 = this.f20728c;
        if (j10.f14366H) {
            if (!j10.f14367a.f14366H) {
                p234l1.a.b("visitSubtreeIf called on an unattached node");
            }
            B0.c cVar = new B0.c(0, new O0.i.c[16]);
            O0.i.c cVar2 = j10.f14367a;
            O0.i.c cVar3 = cVar2.f14372f;
            if (cVar3 == null) {
                C5571k.a(cVar, cVar2);
            } else {
                cVar.e(cVar3);
            }
            while (true) {
                int i10 = cVar.f757c;
                if (i10 == 0) {
                    break;
                }
                O0.i.c cVar4 = (O0.i.c) cVar.t(i10 - 1);
                if ((cVar4.f14370d & 1024) != 0) {
                    for (O0.i.c cVar5 = cVar4; cVar5 != null && cVar5.f14366H; cVar5 = cVar5.f14372f) {
                        if ((cVar5.f14369c & 1024) != 0) {
                            O0.i.c cVarB = cVar5;
                            B0.c cVar6 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof J) {
                                    J j11 = (J) cVarB;
                                    if (j11.f14366H) {
                                        y yVarT2 = j11.t2();
                                        if (j11.f14366H && !j11.f20685L && yVarT2.f20746a) {
                                            return true;
                                        }
                                    }
                                } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i11 = 0;
                                    for (O0.i.c cVar7 = ((AbstractC5575m) cVarB).f66782M; cVar7 != null; cVar7 = cVar7.f14372f) {
                                        if ((cVar7.f14369c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarB = cVar7;
                                            } else {
                                                if (cVar6 == null) {
                                                    cVar6 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar6.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar6.e(cVar7);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar6);
                            }
                        }
                    }
                }
                C5571k.a(cVar, cVar4);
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
    @Override // T0.r
    public final boolean m(KeyEvent keyEvent, p308oi.a<Boolean> aVar) {
        O0.i.c cVar;
        p291o1.E eG;
        Object obj;
        p133g1.f fVar;
        O0.i.c cVarG;
        C5554b0 c5554b0;
        O0.i.c cVarB;
        B0.c cVar2;
        O0.i.c cVar3;
        p291o1.E eG2;
        Object obj2;
        p133g1.f fVar2;
        C5554b0 c5554b1;
        B0.c cVar4;
        O0.i.c cVarB2;
        C5554b0 c5554b2;
        J j10 = this.f20728c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.f20729d.f20724e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            long jI = p133g1.c.i(keyEvent);
            int iJ = p133g1.c.j(keyEvent);
            if (iJ == 2) {
                F.F f10 = this.f20731f;
                if (f10 == null) {
                    f10 = new F.F(3);
                    this.f20731f = f10;
                }
                f10.d(jI);
            } else if (iJ == 1) {
                F.F f11 = this.f20731f;
                if (f11 == null || !f11.a(jI)) {
                    Trace.endSection();
                    return false;
                }
                F.F f12 = this.f20731f;
                if (f12 != null) {
                    f12.e(jI);
                }
            }
            J jA = L.a(j10);
            if (jA != null) {
                if (!jA.f14367a.f14366H) {
                    p234l1.a.b("visitLocalDescendants called on an unattached node");
                }
                O0.i.c cVar5 = jA.f14367a;
                if ((cVar5.f14370d & 9216) != 0) {
                    cVarG = null;
                    for (O0.i.c cVar6 = cVar5.f14372f; cVar6 != null; cVar6 = cVar6.f14372f) {
                        int i10 = cVar6.f14369c;
                        if ((i10 & 9216) != 0) {
                            if ((i10 & 1024) != 0) {
                                break;
                            }
                            cVarG = cVar6;
                        }
                    }
                } else {
                    cVarG = null;
                }
                if (cVarG == null) {
                    if (jA == null) {
                        if (!j10.f14367a.f14366H) {
                            p234l1.a.b("visitAncestors called on an unattached node");
                        }
                        cVar = j10.f14367a.f14371e;
                        eG = C5571k.g(j10);
                        loop15: while (true) {
                            if (eG != null) {
                                obj = null;
                                break;
                            }
                            if ((eG.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                while (cVar != null) {
                                    if ((cVar.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                        cVarB = cVar;
                                        cVar2 = null;
                                        while (cVarB != null) {
                                            if (cVarB instanceof p133g1.f) {
                                                obj = cVarB;
                                                break loop15;
                                            }
                                            if ((cVarB.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                            }
                                            cVarB = C5571k.b(cVar2);
                                        }
                                    }
                                    cVar = cVar.f14371e;
                                }
                            }
                            eG = eG.H();
                            if (eG != null) {
                            }
                        }
                        fVar = (p133g1.f) obj;
                        if (fVar != null) {
                            cVarG = fVar.g();
                        } else {
                            cVarG = null;
                        }
                    } else {
                        if (!jA.f14367a.f14366H) {
                            p234l1.a.b("visitAncestors called on an unattached node");
                        }
                        cVar3 = jA.f14367a;
                        eG2 = C5571k.g(jA);
                        loop11: while (true) {
                            if (eG2 != null) {
                                obj2 = null;
                                break;
                            }
                            if ((eG2.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                while (cVar3 != null) {
                                    if ((cVar3.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                        cVar4 = null;
                                        cVarB2 = cVar3;
                                        while (cVarB2 != null) {
                                            if (cVarB2 instanceof p133g1.f) {
                                                obj2 = cVarB2;
                                                break loop11;
                                            }
                                            if ((cVarB2.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                            }
                                            cVarB2 = C5571k.b(cVar4);
                                        }
                                    }
                                    cVar3 = cVar3.f14371e;
                                }
                            }
                            eG2 = eG2.H();
                            if (eG2 != null) {
                            }
                        }
                        fVar2 = (p133g1.f) obj2;
                        if (fVar2 != null) {
                            cVarG = fVar2.g();
                        } else {
                            if (!j10.f14367a.f14366H) {
                                p234l1.a.b("visitAncestors called on an unattached node");
                            }
                            cVar = j10.f14367a.f14371e;
                            eG = C5571k.g(j10);
                            loop15: while (true) {
                                if (eG != null) {
                                    obj = null;
                                    break;
                                }
                                if ((eG.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                    while (cVar != null) {
                                        if ((cVar.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                            cVarB = cVar;
                                            cVar2 = null;
                                            while (cVarB != null) {
                                                if (cVarB instanceof p133g1.f) {
                                                    obj = cVarB;
                                                    break loop15;
                                                }
                                                if ((cVarB.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                                }
                                                cVarB = C5571k.b(cVar2);
                                            }
                                        }
                                        cVar = cVar.f14371e;
                                    }
                                }
                                eG = eG.H();
                                if (eG != null) {
                                }
                            }
                            fVar = (p133g1.f) obj;
                            if (fVar != null) {
                                cVarG = fVar.g();
                            } else {
                                cVarG = null;
                            }
                        }
                    }
                }
            } else if (jA == null) {
                if (!j10.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                cVar = j10.f14367a.f14371e;
                eG = C5571k.g(j10);
                loop15: while (true) {
                    if (eG != null) {
                        obj = null;
                        break;
                    }
                    if ((eG.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                cVarB = cVar;
                                cVar2 = null;
                                while (cVarB != null) {
                                    if (cVarB instanceof p133g1.f) {
                                        obj = cVarB;
                                        break loop15;
                                    }
                                    if ((cVarB.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0 && (cVarB instanceof AbstractC5575m)) {
                                        O0.i.c cVar7 = ((AbstractC5575m) cVarB).f66782M;
                                        int i11 = 0;
                                        cVarB = cVarB;
                                        cVar2 = cVar2;
                                        while (cVar7 != null) {
                                            if ((cVar7.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                                i11++;
                                                cVar2 = cVar2;
                                                if (i11 == 1) {
                                                    Unit unit = Unit.f62964a;
                                                    cVarB = cVar7;
                                                } else {
                                                    if (cVar2 == null) {
                                                        cVar2 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (cVarB != null) {
                                                        cVar2.e(cVarB);
                                                        cVarB = null;
                                                    }
                                                    cVar2.e(cVar7);
                                                }
                                            }
                                            cVar7 = cVar7.f14372f;
                                            cVarB = cVarB;
                                            cVar2 = cVar2;
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    cVarB = C5571k.b(cVar2);
                                }
                            }
                            cVar = cVar.f14371e;
                        }
                    }
                    eG = eG.H();
                    cVar = (eG != null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
                }
                fVar = (p133g1.f) obj;
                if (fVar != null) {
                    cVarG = fVar.g();
                } else {
                    cVarG = null;
                }
            } else {
                if (!jA.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                cVar3 = jA.f14367a;
                eG2 = C5571k.g(jA);
                loop11: while (true) {
                    if (eG2 != null) {
                        obj2 = null;
                        break;
                    }
                    if ((eG2.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                        while (cVar3 != null) {
                            if ((cVar3.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                cVar4 = null;
                                cVarB2 = cVar3;
                                while (cVarB2 != null) {
                                    if (cVarB2 instanceof p133g1.f) {
                                        obj2 = cVarB2;
                                        break loop11;
                                    }
                                    if ((cVarB2.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0 && (cVarB2 instanceof AbstractC5575m)) {
                                        O0.i.c cVar8 = ((AbstractC5575m) cVarB2).f66782M;
                                        int i12 = 0;
                                        cVarB2 = cVarB2;
                                        cVar4 = cVar4;
                                        while (cVar8 != null) {
                                            if ((cVar8.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                                i12++;
                                                cVar4 = cVar4;
                                                if (i12 == 1) {
                                                    Unit unit2 = Unit.f62964a;
                                                    cVarB2 = cVar8;
                                                } else {
                                                    if (cVar4 == null) {
                                                        cVar4 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (cVarB2 != null) {
                                                        cVar4.e(cVarB2);
                                                        cVarB2 = null;
                                                    }
                                                    cVar4.e(cVar8);
                                                }
                                            }
                                            cVar8 = cVar8.f14372f;
                                            cVarB2 = cVarB2;
                                            cVar4 = cVar4;
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    cVarB2 = C5571k.b(cVar4);
                                }
                            }
                            cVar3 = cVar3.f14371e;
                        }
                    }
                    eG2 = eG2.H();
                    cVar3 = (eG2 != null || (c5554b1 = eG2.f66494i0) == null) ? null : c5554b1.f66679e;
                }
                fVar2 = (p133g1.f) obj2;
                if (fVar2 != null) {
                    cVarG = fVar2.g();
                } else {
                    if (!j10.f14367a.f14366H) {
                        p234l1.a.b("visitAncestors called on an unattached node");
                    }
                    cVar = j10.f14367a.f14371e;
                    eG = C5571k.g(j10);
                    loop15: while (true) {
                        if (eG != null) {
                            obj = null;
                            break;
                        }
                        if ((eG.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                            while (cVar != null) {
                                if ((cVar.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                    cVarB = cVar;
                                    cVar2 = null;
                                    while (cVarB != null) {
                                        if (cVarB instanceof p133g1.f) {
                                            obj = cVarB;
                                            break loop15;
                                        }
                                        if ((cVarB.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0) {
                                        }
                                        cVarB = C5571k.b(cVar2);
                                    }
                                }
                                cVar = cVar.f14371e;
                            }
                        }
                        eG = eG.H();
                        if (eG != null) {
                        }
                    }
                    fVar = (p133g1.f) obj;
                    if (fVar != null) {
                        cVarG = fVar.g();
                    } else {
                        cVarG = null;
                    }
                }
            }
            if (cVarG != null) {
                if (!cVarG.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                O0.i.c cVar9 = cVarG.f14367a.f14371e;
                p291o1.E eG3 = C5571k.g(cVarG);
                ArrayList arrayList = null;
                while (eG3 != null) {
                    if ((eG3.f66494i0.f66680f.f14370d & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                        while (cVar9 != null) {
                            if ((cVar9.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                O0.i.c cVarB3 = cVar9;
                                B0.c cVar10 = null;
                                while (cVarB3 != null) {
                                    if (cVarB3 instanceof p133g1.f) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(cVarB3);
                                    } else if ((cVarB3.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 && (cVarB3 instanceof AbstractC5575m)) {
                                        int i13 = 0;
                                        for (O0.i.c cVar11 = ((AbstractC5575m) cVarB3).f66782M; cVar11 != null; cVar11 = cVar11.f14372f) {
                                            if ((cVar11.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                                i13++;
                                                if (i13 == 1) {
                                                    Unit unit3 = Unit.f62964a;
                                                    cVarB3 = cVar11;
                                                } else {
                                                    if (cVar10 == null) {
                                                        cVar10 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (cVarB3 != null) {
                                                        cVar10.e(cVarB3);
                                                        cVarB3 = null;
                                                    }
                                                    cVar10.e(cVar11);
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                        }
                                    }
                                    cVarB3 = C5571k.b(cVar10);
                                }
                            }
                            cVar9 = cVar9.f14371e;
                        }
                    }
                    eG3 = eG3.H();
                    cVar9 = (eG3 == null || (c5554b2 = eG3.f66494i0) == null) ? null : c5554b2.f66679e;
                }
                if (arrayList != null) {
                    int size = arrayList.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i14 = size - 1;
                            if (((p133g1.f) arrayList.get(size)).O0(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                            if (i14 < 0) {
                                break;
                            }
                            size = i14;
                        }
                    }
                    Unit unit4 = Unit.f62964a;
                }
                ?? B10 = cVarG.f14367a;
                ?? cVar12 = 0;
                while (B10 != 0) {
                    if (B10 instanceof p133g1.f) {
                        if (((p133g1.f) B10).O0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((B10.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 && (B10 instanceof AbstractC5575m)) {
                        O0.i.c cVar13 = ((AbstractC5575m) B10).f66782M;
                        int i15 = 0;
                        cVar12 = cVar12;
                        B10 = B10;
                        while (cVar13 != null) {
                            if ((cVar13.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                i15++;
                                cVar12 = cVar12;
                                if (i15 == 1) {
                                    Unit unit5 = Unit.f62964a;
                                    B10 = cVar13;
                                } else {
                                    if (cVar12 == 0) {
                                        cVar12 = new B0.c(0, new O0.i.c[16]);
                                    }
                                    if (B10 != 0) {
                                        cVar12.e(B10);
                                        B10 = 0;
                                    }
                                    cVar12.e(cVar13);
                                }
                            }
                            cVar13 = cVar13.f14372f;
                            cVar12 = cVar12;
                            B10 = B10;
                        }
                        if (i15 == 1) {
                        }
                    }
                    B10 = C5571k.b(cVar12);
                }
                if (aVar.invoke().booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? B11 = cVarG.f14367a;
                ?? cVar14 = 0;
                while (B11 != 0) {
                    if (B11 instanceof p133g1.f) {
                        if (((p133g1.f) B11).g1(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((B11.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 && (B11 instanceof AbstractC5575m)) {
                        O0.i.c cVar15 = ((AbstractC5575m) B11).f66782M;
                        int i16 = 0;
                        B11 = B11;
                        cVar14 = cVar14;
                        while (cVar15 != null) {
                            if ((cVar15.f14369c & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                                i16++;
                                cVar14 = cVar14;
                                if (i16 == 1) {
                                    Unit unit6 = Unit.f62964a;
                                    B11 = cVar15;
                                } else {
                                    if (cVar14 == 0) {
                                        cVar14 = new B0.c(0, new O0.i.c[16]);
                                    }
                                    if (B11 != 0) {
                                        cVar14.e(B11);
                                        B11 = 0;
                                    }
                                    cVar14.e(cVar15);
                                }
                            }
                            cVar15 = cVar15.f14372f;
                            B11 = B11;
                            cVar14 = cVar14;
                        }
                        if (i16 == 1) {
                        }
                    }
                    B11 = C5571k.b(cVar14);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        if (((p133g1.f) arrayList.get(i17)).g1(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                    Unit unit7 = Unit.f62964a;
                }
                Unit unit8 = Unit.f62964a;
            }
            Trace.endSection();
            return false;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // T0.r
    public final boolean n() {
        return this.f20726a.K();
    }

    @Override // T0.r
    public final boolean o() {
        J j10 = this.f20728c;
        if (j10.f14366H) {
            if (!j10.f14367a.f14366H) {
                p234l1.a.b("visitSubtreeIf called on an unattached node");
            }
            B0.c cVar = new B0.c(0, new O0.i.c[16]);
            O0.i.c cVar2 = j10.f14367a;
            O0.i.c cVar3 = cVar2.f14372f;
            if (cVar3 == null) {
                C5571k.a(cVar, cVar2);
            } else {
                cVar.e(cVar3);
            }
            while (true) {
                int i10 = cVar.f757c;
                if (i10 == 0) {
                    break;
                }
                O0.i.c cVar4 = (O0.i.c) cVar.t(i10 - 1);
                if ((cVar4.f14370d & 1024) != 0) {
                    for (O0.i.c cVar5 = cVar4; cVar5 != null && cVar5.f14366H; cVar5 = cVar5.f14372f) {
                        if ((cVar5.f14369c & 1024) != 0) {
                            O0.i.c cVarB = cVar5;
                            B0.c cVar6 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof J) {
                                    J j11 = (J) cVarB;
                                    if (j11.f14366H && j11.t2().f20746a) {
                                        return true;
                                    }
                                } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i11 = 0;
                                    for (O0.i.c cVar7 = ((AbstractC5575m) cVarB).f66782M; cVar7 != null; cVar7 = cVar7.f14372f) {
                                        if ((cVar7.f14369c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarB = cVar7;
                                            } else {
                                                if (cVar6 == null) {
                                                    cVar6 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar6.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar6.e(cVar7);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar6);
                            }
                        }
                    }
                }
                C5571k.a(cVar, cVar4);
            }
        }
        return false;
    }

    @Override // T0.r
    public final boolean p(int i10) {
        if (!r(i10, false, false)) {
            return false;
        }
        Boolean boolB = b(i10, null, new d(i10));
        boolean zBooleanValue = boolB != null ? boolB.booleanValue() : false;
        if (!zBooleanValue) {
            z();
        }
        return zBooleanValue;
    }

    @Override // T0.r
    public final U0.d q() {
        J jA = L.a(this.f20728c);
        if (jA != null) {
            return L.b(jA);
        }
        return null;
    }

    @Override // T0.r
    public final boolean r(int i10, boolean z10, boolean z11) {
        boolean z12 = true;
        if (z10) {
            y(z10);
        } else {
            int i11 = a.f20734a[K.b(this.f20728c, i10).ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                z12 = false;
            } else {
                if (i11 != 4) {
                    throw new p020ai.n();
                }
                y(z10);
            }
        }
        if (z12 && z11) {
            z();
        }
        return z12;
    }

    @Override // T0.r
    public final void s(J j10) {
        J j11 = this.f20733h;
        this.f20733h = j10;
        F.H<InterfaceC2346n> h3 = this.f20732g;
        Object[] objArr = h3.f3526a;
        int i10 = h3.f3527b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((InterfaceC2346n) objArr[i11]).a(j11, j10);
        }
    }

    @Override // T0.r
    public final void t() {
        K.a(this.f20728c, true);
        if (f() != null) {
            J jF = f();
            s(null);
            if (jF != null) {
                jF.s2(H.Active, H.Inactive);
            }
        }
    }

    @Override // T0.r
    public final F.H<InterfaceC2346n> u() {
        return this.f20732g;
    }

    @Override // T0.r
    public final void v(InterfaceC2342j interfaceC2342j) {
        C2345m c2345m = this.f20729d;
        if (c2345m.f20723d.d(interfaceC2342j)) {
            c2345m.a();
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
    @Override // T0.r
    public final boolean w(p112f1.a aVar) {
        p112f1.d dVar;
        int size;
        int size2;
        C5554b0 c5554b0;
        ?? B10;
        C5554b0 c5554b1;
        if (this.f20729d.f20724e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
            return false;
        }
        J jF = f();
        if (jF != null) {
            if (!jF.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar = jF.f14367a;
            p291o1.E eG = C5571k.g(jF);
            loop0: while (true) {
                if (eG == null) {
                    B10 = 0;
                    break;
                }
                if ((eG.f66494i0.f66680f.f14370d & 2097152) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14369c & 2097152) != 0) {
                            ?? cVar2 = 0;
                            B10 = cVar;
                            while (B10 != 0) {
                                if (B10 instanceof p112f1.d) {
                                    break loop0;
                                }
                                if ((B10.f14369c & 2097152) != 0 && (B10 instanceof AbstractC5575m)) {
                                    O0.i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14369c & 2097152) != 0) {
                                            i10++;
                                            cVar2 = cVar2;
                                            if (i10 == 1) {
                                                B10 = cVar3;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar2.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar2.e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14372f;
                                        B10 = B10;
                                        cVar2 = cVar2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar2);
                            }
                        }
                        cVar = cVar.f14371e;
                    }
                }
                eG = eG.H();
                cVar = (eG == null || (c5554b1 = eG.f66494i0) == null) ? null : c5554b1.f66679e;
            }
            dVar = (p112f1.d) B10;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            if (!dVar.g().f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar4 = dVar.g().f14371e;
            p291o1.E eG2 = C5571k.g(dVar);
            ArrayList arrayList = null;
            while (eG2 != null) {
                if ((eG2.f66494i0.f66680f.f14370d & 2097152) != 0) {
                    while (cVar4 != null) {
                        if ((cVar4.f14369c & 2097152) != 0) {
                            O0.i.c cVarB = cVar4;
                            B0.c cVar5 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof p112f1.d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarB);
                                } else if ((cVarB.f14369c & 2097152) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i11 = 0;
                                    for (O0.i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                        if ((cVar6.f14369c & 2097152) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarB = cVar6;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar5.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar5.e(cVar6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar5);
                            }
                        }
                        cVar4 = cVar4.f14371e;
                    }
                }
                eG2 = eG2.H();
                cVar4 = (eG2 == null || (c5554b0 = eG2.f66494i0) == null) ? null : c5554b0.f66679e;
            }
            if (arrayList != null && (size2 = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size2 - 1;
                    ((p112f1.d) arrayList.get(size2)).V0(aVar, EnumC5059p.Initial);
                    if (i12 < 0) {
                        break;
                    }
                    size2 = i12;
                }
            }
            dVar.V0(aVar, EnumC5059p.Initial);
            dVar.V0(aVar, EnumC5059p.Main);
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((p112f1.d) arrayList.get(i13)).V0(aVar, EnumC5059p.Main);
                }
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i14 = size - 1;
                    ((p112f1.d) arrayList.get(size)).V0(aVar, EnumC5059p.Final);
                    if (i14 < 0) {
                        break;
                    }
                    size = i14;
                }
            }
            dVar.V0(aVar, EnumC5059p.Final);
        }
        ArrayList arrayList2 = aVar.f57472a;
        int size4 = arrayList2.size();
        for (int i15 = 0; i15 < size4; i15++) {
            if (((p112f1.c) arrayList2.get(i15)).f57484i) {
                return true;
            }
        }
        return false;
    }

    @Override // T0.InterfaceC2347o
    public final void x(boolean z10) {
        r(8, z10, true);
    }

    public final boolean y(boolean z10) {
        C5554b0 c5554b0;
        if (f() != null) {
            J jF = f();
            s(null);
            if (jF != null) {
                jF.s2(H.Active, H.Inactive);
                if (!jF.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                O0.i.c cVar = jF.f14367a.f14371e;
                p291o1.E eG = C5571k.g(jF);
                while (eG != null) {
                    if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14369c & 1024) != 0) {
                                O0.i.c cVarB = cVar;
                                B0.c cVar2 = null;
                                while (cVarB != null) {
                                    if (cVarB instanceof J) {
                                        ((J) cVarB).s2(H.ActiveParent, H.Inactive);
                                    } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                        int i10 = 0;
                                        for (O0.i.c cVar3 = ((AbstractC5575m) cVarB).f66782M; cVar3 != null; cVar3 = cVar3.f14372f) {
                                            if ((cVar3.f14369c & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    cVarB = cVar3;
                                                } else {
                                                    if (cVar2 == null) {
                                                        cVar2 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (cVarB != null) {
                                                        cVar2.e(cVarB);
                                                        cVarB = null;
                                                    }
                                                    cVar2.e(cVar3);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    cVarB = C5571k.b(cVar2);
                                }
                            }
                            cVar = cVar.f14371e;
                        }
                    }
                    eG = eG.H();
                    cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
                }
            }
        }
        return true;
    }

    public final void z() {
        androidx.compose.ui.platform.a aVar = this.f20726a;
        if (aVar.isFocused() || aVar.hasFocus()) {
            aVar.clearFocus();
        } else if (aVar.hasFocus()) {
            View viewFindFocus = aVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            aVar.clearFocus();
        }
    }
}
