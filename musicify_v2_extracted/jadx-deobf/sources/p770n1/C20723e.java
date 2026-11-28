package p770n1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20992c;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: n1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20723e {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f67317a;

    /* JADX INFO: renamed from: b */
    public final C0212c<C20992c> f67318b = new C0212c<>(0, new C20992c[16]);

    /* JADX INFO: renamed from: c */
    public final C0212c<AbstractC20721c<?>> f67319c = new C0212c<>(0, new AbstractC20721c[16]);

    /* JADX INFO: renamed from: d */
    public final C0212c<C20956E> f67320d = new C0212c<>(0, new C20956E[16]);

    /* JADX INFO: renamed from: e */
    public final C0212c<AbstractC20721c<?>> f67321e = new C0212c<>(0, new AbstractC20721c[16]);

    /* JADX INFO: renamed from: f */
    public boolean f67322f;

    /* JADX INFO: renamed from: n1.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C0212c<AbstractC20721c<?>> c0212c;
            C0212c<AbstractC20721c<?>> c0212c2;
            C20723e c20723e = C20723e.this;
            int i10 = 0;
            c20723e.f67322f = false;
            HashSet hashSet = new HashSet();
            C0212c<C20956E> c0212c3 = c20723e.f67320d;
            C20956E[] c20956eArr = c0212c3.f732a;
            int i11 = c0212c3.f734c;
            int i12 = 0;
            while (true) {
                c0212c = c20723e.f67321e;
                if (i12 >= i11) {
                    break;
                }
                C20956E c20956e = c20956eArr[i12];
                AbstractC20721c<?> abstractC20721c = c0212c.f732a[i12];
                InterfaceC4280i.c cVar = c20956e.f68163i0.f68354f;
                if (cVar.f14548H) {
                    C20723e.m27281b(cVar, abstractC20721c, hashSet);
                }
                i12++;
            }
            c0212c3.m408o();
            c0212c.m408o();
            C0212c<C20992c> c0212c4 = c20723e.f67318b;
            C20992c[] c20992cArr = c0212c4.f732a;
            int i13 = c0212c4.f734c;
            while (true) {
                c0212c2 = c20723e.f67319c;
                if (i10 >= i13) {
                    break;
                }
                C20992c c20992c = c20992cArr[i10];
                AbstractC20721c<?> abstractC20721c2 = c0212c2.f732a[i10];
                if (c20992c.f14548H) {
                    C20723e.m27281b(c20992c, abstractC20721c2, hashSet);
                }
                i10++;
            }
            c0212c4.m408o();
            c0212c2.m408o();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((C20992c) it.next()).m27715t2();
            }
            return Unit.f64582a;
        }
    }

    public C20723e(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        this.f67317a = viewTreeObserverOnGlobalLayoutListenerC8824a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: b */
    public static void m27281b(InterfaceC4280i.c cVar, AbstractC20721c abstractC20721c, HashSet hashSet) {
        if (!cVar.f14549a.f14548H) {
            C20115a.m26657b("visitSubtreeIf called on an unattached node");
        }
        C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar2 = cVar.f14549a;
        InterfaceC4280i.c cVar3 = cVar2.f14554f;
        if (cVar3 == null) {
            C21008k.m27764a(c0212c, cVar2);
        } else {
            c0212c.m403e(cVar3);
        }
        while (true) {
            int i10 = c0212c.f734c;
            if (i10 == 0) {
                return;
            }
            InterfaceC4280i.c cVar4 = (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
            if ((cVar4.f14552d & 32) != 0) {
                InterfaceC4280i.c cVar5 = cVar4;
                while (true) {
                    if (cVar5 != null && cVar5.f14548H) {
                        if ((cVar5.f14551c & 32) != 0) {
                            ?? M27765b = cVar5;
                            ?? c0212c2 = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20724f) {
                                    InterfaceC20724f interfaceC20724f = (InterfaceC20724f) M27765b;
                                    if (interfaceC20724f instanceof C20992c) {
                                        C20992c c20992c = (C20992c) interfaceC20724f;
                                        if ((c20992c.f68365L instanceof InterfaceC20722d) && c20992c.f68368T.contains(abstractC20721c)) {
                                            hashSet.add(interfaceC20724f);
                                        }
                                    }
                                    if (interfaceC20724f.mo27284e0().mo24103H0(abstractC20721c)) {
                                        break;
                                    }
                                } else if ((M27765b.f14551c & 32) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar6 = ((AbstractC21012m) M27765b).f68456M;
                                    int i11 = 0;
                                    M27765b = M27765b;
                                    c0212c2 = c0212c2;
                                    while (cVar6 != null) {
                                        if ((cVar6.f14551c & 32) != 0) {
                                            i11++;
                                            c0212c2 = c0212c2;
                                            if (i11 == 1) {
                                                M27765b = cVar6;
                                            } else {
                                                if (c0212c2 == 0) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c2.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c2.m403e(cVar6);
                                            }
                                        }
                                        cVar6 = cVar6.f14554f;
                                        M27765b = M27765b;
                                        c0212c2 = c0212c2;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                        cVar5 = cVar5.f14554f;
                    }
                }
            }
            C21008k.m27764a(c0212c, cVar4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27282a() {
        if (this.f67322f) {
            return;
        }
        this.f67322f = true;
        this.f67317a.m11464I(new a());
    }
}
