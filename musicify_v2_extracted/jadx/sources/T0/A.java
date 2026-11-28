package T0;

import p291o1.AbstractC5575m;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f20678b = new A();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f20679c = new A();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final A f20680d = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<E> f20681a = new B0.c<>(0, new E[16]);

    public static boolean a(A a10) {
        a10.getClass();
        if (a10 == f20678b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (a10 == f20679c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        B0.c<E> cVar = a10.f20681a;
        int i10 = cVar.f757c;
        if (i10 == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        E[] eArr = cVar.f755a;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            E e10 = eArr[i11];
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
                int i12 = cVar2.f757c;
                if (i12 == 0) {
                    break;
                }
                O0.i.c cVarB = (O0.i.c) cVar2.t(i12 - 1);
                if ((cVarB.f14370d & 1024) == 0) {
                    C5571k.a(cVar2, cVarB);
                } else {
                    while (cVarB != null) {
                        if ((cVarB.f14369c & 1024) != 0) {
                            B0.c cVar4 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof J) {
                                    if (((J) cVarB).v(7)) {
                                        z10 = true;
                                        break;
                                    }
                                } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i13 = 0;
                                    for (O0.i.c cVar5 = ((AbstractC5575m) cVarB).f66782M; cVar5 != null; cVar5 = cVar5.f14372f) {
                                        if ((cVar5.f14369c & 1024) != 0) {
                                            i13++;
                                            if (i13 == 1) {
                                                cVarB = cVar5;
                                            } else {
                                                if (cVar4 == null) {
                                                    cVar4 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar4.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar4.e(cVar5);
                                            }
                                        }
                                    }
                                    if (i13 == 1) {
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
        return z10;
    }
}
