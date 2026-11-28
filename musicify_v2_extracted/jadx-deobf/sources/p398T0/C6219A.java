package p398T0;

import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C21008k;

/* JADX INFO: renamed from: T0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6219A {

    /* JADX INFO: renamed from: b */
    public static final C6219A f20940b = new C6219A();

    /* JADX INFO: renamed from: c */
    public static final C6219A f20941c = new C6219A();

    /* JADX INFO: renamed from: d */
    public static final C6219A f20942d = new C6219A();

    /* JADX INFO: renamed from: a */
    public final C0212c<InterfaceC6223E> f20943a = new C0212c<>(0, new InterfaceC6223E[16]);

    /* JADX INFO: renamed from: a */
    public static boolean m8502a(C6219A c6219a) {
        c6219a.getClass();
        if (c6219a == f20940b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (c6219a == f20941c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        C0212c<InterfaceC6223E> c0212c = c6219a.f20943a;
        int i10 = c0212c.f734c;
        if (i10 == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        InterfaceC6223E[] interfaceC6223EArr = c0212c.f732a;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            InterfaceC6223E interfaceC6223E = interfaceC6223EArr[i11];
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
                int i12 = c0212c2.f734c;
                if (i12 == 0) {
                    break;
                }
                InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c2.m412t(i12 - 1);
                if ((cVarM27765b.f14552d & 1024) == 0) {
                    C21008k.m27764a(c0212c2, cVarM27765b);
                } else {
                    while (cVarM27765b != null) {
                        if ((cVarM27765b.f14551c & 1024) != 0) {
                            C0212c c0212c3 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof C6228J) {
                                    if (((C6228J) cVarM27765b).mo8508v(7)) {
                                        z10 = true;
                                        break;
                                    }
                                } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i13 = 0;
                                    for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                        if ((cVar2.f14551c & 1024) != 0) {
                                            i13++;
                                            if (i13 == 1) {
                                                cVarM27765b = cVar2;
                                            } else {
                                                if (c0212c3 == null) {
                                                    c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c3.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c3.m403e(cVar2);
                                            }
                                        }
                                    }
                                    if (i13 == 1) {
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
        return z10;
    }
}
