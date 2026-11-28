package p271n1;

import B0.c;
import O0.i;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p291o1.AbstractC5575m;
import p291o1.C5555c;
import p291o1.C5571k;
import p291o1.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f65661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c<C5555c> f65662b = new c<>(0, new C5555c[16]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c<c<?>> f65663c = new c<>(0, new c[16]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c<E> f65664d = new c<>(0, new E[16]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c<c<?>> f65665e = new c<>(0, new c[16]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65666f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Unit> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            c<c<?>> cVar;
            c<c<?>> cVar2;
            e eVar = e.this;
            int i10 = 0;
            eVar.f65666f = false;
            HashSet hashSet = new HashSet();
            c<E> cVar3 = eVar.f65664d;
            E[] eArr = cVar3.f755a;
            int i11 = cVar3.f757c;
            int i12 = 0;
            while (true) {
                cVar = eVar.f65665e;
                if (i12 >= i11) {
                    break;
                }
                E e10 = eArr[i12];
                c<?> cVar4 = cVar.f755a[i12];
                i.c cVar5 = e10.f66494i0.f66680f;
                if (cVar5.f14366H) {
                    e.b(cVar5, cVar4, hashSet);
                }
                i12++;
            }
            cVar3.o();
            cVar.o();
            c<C5555c> cVar6 = eVar.f65662b;
            C5555c[] c5555cArr = cVar6.f755a;
            int i13 = cVar6.f757c;
            while (true) {
                cVar2 = eVar.f65663c;
                if (i10 >= i13) {
                    break;
                }
                C5555c c5555c = c5555cArr[i10];
                c<?> cVar7 = cVar2.f755a[i10];
                if (c5555c.f14366H) {
                    e.b(c5555c, cVar7, hashSet);
                }
                i10++;
            }
            cVar6.o();
            cVar2.o();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((C5555c) it.next()).t2();
            }
            return Unit.f62964a;
        }
    }

    public e(androidx.compose.ui.platform.a aVar) {
        this.f65661a = aVar;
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
    public static void b(i.c cVar, c cVar2, HashSet hashSet) {
        if (!cVar.f14367a.f14366H) {
            p234l1.a.b("visitSubtreeIf called on an unattached node");
        }
        c cVar3 = new c(0, new i.c[16]);
        i.c cVar4 = cVar.f14367a;
        i.c cVar5 = cVar4.f14372f;
        if (cVar5 == null) {
            C5571k.a(cVar3, cVar4);
        } else {
            cVar3.e(cVar5);
        }
        while (true) {
            int i10 = cVar3.f757c;
            if (i10 == 0) {
                return;
            }
            i.c cVar6 = (i.c) cVar3.t(i10 - 1);
            if ((cVar6.f14370d & 32) != 0) {
                i.c cVar7 = cVar6;
                while (true) {
                    if (cVar7 != null && cVar7.f14366H) {
                        if ((cVar7.f14369c & 32) != 0) {
                            ?? B10 = cVar7;
                            ?? cVar8 = 0;
                            while (B10 != 0) {
                                if (B10 instanceof f) {
                                    f fVar = (f) B10;
                                    if (fVar instanceof C5555c) {
                                        C5555c c5555c = (C5555c) fVar;
                                        if ((c5555c.f66691L instanceof d) && c5555c.f66694T.contains(cVar2)) {
                                            hashSet.add(fVar);
                                        }
                                    }
                                    if (fVar.e0().H0(cVar2)) {
                                        break;
                                    }
                                } else if ((B10.f14369c & 32) != 0 && (B10 instanceof AbstractC5575m)) {
                                    i.c cVar9 = ((AbstractC5575m) B10).f66782M;
                                    int i11 = 0;
                                    B10 = B10;
                                    cVar8 = cVar8;
                                    while (cVar9 != null) {
                                        if ((cVar9.f14369c & 32) != 0) {
                                            i11++;
                                            cVar8 = cVar8;
                                            if (i11 == 1) {
                                                B10 = cVar9;
                                            } else {
                                                if (cVar8 == 0) {
                                                    cVar8 = new c(0, new i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar8.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar8.e(cVar9);
                                            }
                                        }
                                        cVar9 = cVar9.f14372f;
                                        B10 = B10;
                                        cVar8 = cVar8;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar8);
                            }
                        }
                        cVar7 = cVar7.f14372f;
                    }
                }
            }
            C5571k.a(cVar3, cVar6);
        }
    }

    public final void a() {
        if (this.f65666f) {
            return;
        }
        this.f65666f = true;
        this.f65661a.I(new a());
    }
}
