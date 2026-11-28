package p213k0;

import A.c;
import C4.f;
import M0.g;
import M0.q;
import kotlin.Unit;
import p042bi.s;
import p270n0.a;
import p270n0.b;
import p270n0.d;
import p270n0.e;
import p308oi.l;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<d> f61756a = new e<>(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f61757b = f.h(null);

    public h(int i10) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        q<d> qVar;
        C0 c10 = this.f61757b;
        g gVarA = g.a.a();
        l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        g gVarB = g.a.b(gVarA);
        try {
            d dVar = (d) c10.getValue();
            g.a.d(gVarA, gVarB, lVarE);
            if (dVar != null) {
                e<d> eVar = this.f61756a;
                q<d> qVar2 = eVar.f65657c;
                qVar2.clear();
                while (true) {
                    qVar = eVar.f65656b;
                    if (qVar2.size() + qVar.size() <= eVar.f65655a - 1) {
                        break;
                    } else {
                        s.L(qVar);
                    }
                }
                qVar.add(dVar);
            }
            c10.setValue(null);
        } catch (Throwable th2) {
            g.a.d(gVarA, gVarB, lVarE);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(d dVar) {
        d dVar2;
        C0 c10 = this.f61757b;
        g gVarA = g.a.a();
        d dVar3 = null;
        l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        g gVarB = g.a.b(gVarA);
        try {
            d dVar4 = (d) c10.getValue();
            g.a.d(gVarA, gVarB, lVarE);
            if (dVar4 == null) {
                c10.setValue(dVar);
                return;
            }
            if (dVar4.f65653g && dVar.f65653g) {
                long j10 = dVar.f65652f;
                long j11 = dVar4.f65652f;
                if (j10 >= j11 && j10 - j11 < 5000) {
                    String str = dVar4.f65649c;
                    if (!kotlin.jvm.internal.l.c(str, "\n") && !kotlin.jvm.internal.l.c(str, "\r\n")) {
                        String str2 = dVar.f65649c;
                        if (!kotlin.jvm.internal.l.c(str2, "\n") && !kotlin.jvm.internal.l.c(str2, "\r\n")) {
                            b bVar = dVar.f65654h;
                            b bVar2 = dVar4.f65654h;
                            if (bVar2 == bVar) {
                                b bVar3 = b.Insert;
                                int i10 = dVar4.f65647a;
                                int i11 = dVar.f65647a;
                                if (bVar2 == bVar3 && str.length() + i10 == i11) {
                                    dVar2 = new d(dVar4.f65647a, "", c.d(str, str2), dVar4.f65650d, dVar.f65651e, dVar4.f65652f, false, 64);
                                } else if (bVar2 == b.Delete && dVar4.a() == dVar.a() && (dVar4.a() == a.Start || dVar4.a() == a.End)) {
                                    String str3 = dVar.f65648b;
                                    int length = str3.length() + i11;
                                    String str4 = dVar4.f65648b;
                                    if (i10 == length) {
                                        dVar2 = new d(dVar.f65647a, c.d(str3, str4), "", dVar4.f65650d, dVar.f65651e, dVar4.f65652f, false, 64);
                                    } else {
                                        int i12 = dVar4.f65647a;
                                        if (i12 == i11) {
                                            dVar3 = new d(i12, c.d(str4, str3), "", dVar4.f65650d, dVar.f65651e, dVar4.f65652f, false, 64);
                                        }
                                    }
                                }
                                dVar3 = dVar2;
                            }
                        }
                    }
                }
            }
            if (dVar3 != null) {
                c10.setValue(dVar3);
            } else {
                a();
                c10.setValue(dVar);
            }
        } catch (Throwable th2) {
            g.a.d(gVarA, gVarB, lVarE);
            throw th2;
        }
    }
}
