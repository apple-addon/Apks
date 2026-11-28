package Vi;

import Ni.C1677c;
import Ni.EnumC1676b;
import Ri.C2030i;
import java.util.ArrayList;
import java.util.Iterator;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Vi.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2604a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f24289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2607d.a f24290b;

    public C2604a(a0 a0Var, AbstractC2607d.a aVar) {
        this.f24289a = a0Var;
        this.f24290b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:23:0x0063->B:36:?, LOOP_END, SYNTHETIC] */
    @Override // p308oi.l
    public final Object invoke(Object extractNullability) {
        p484xj.f fVar;
        boolean z10;
        C1677c c1677cE;
        Fi.b bVarC;
        boolean z11;
        ArrayList arrayListA;
        Iterator it;
        kotlin.jvm.internal.l.g(extractNullability, "$this$extractNullability");
        AbstractC2607d.a aVar = this.f24290b;
        a0 a0Var = this.f24289a;
        Fi.b annotation = (Fi.b) extractNullability;
        if ((annotation instanceof Pi.g) && ((Pi.g) annotation).b()) {
            z10 = true;
        } else {
            boolean z12 = annotation instanceof C2030i;
            Qi.i iVar = a0Var.f24293c;
            if (z12) {
                iVar.f15907a.f15892t.getClass();
                if (!((C2030i) annotation).f18395h) {
                    if (a0Var.f24294d != EnumC1676b.TYPE_PARAMETER_BOUNDS) {
                        fVar = aVar.f24302a;
                        if (fVar != null && Bi.m.G((AbstractC6333z) fVar)) {
                            c1677cE = a0Var.e();
                            c1677cE.getClass();
                            kotlin.jvm.internal.l.g(annotation, "annotation");
                            bVarC = c1677cE.c(annotation, Bi.s.a.f1541t);
                            z11 = false;
                            if (bVarC != null) {
                                arrayListA = c1677cE.a(bVarC, false);
                                if (!arrayListA.isEmpty()) {
                                    it = arrayListA.iterator();
                                    while (it.hasNext()) {
                                        if (kotlin.jvm.internal.l.c((String) it.next(), "TYPE")) {
                                            z11 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (z11) {
                                iVar.f15907a.f15892t.getClass();
                            }
                        }
                        z10 = false;
                    }
                }
                z10 = true;
            } else {
                fVar = aVar.f24302a;
                if (fVar != null) {
                    c1677cE = a0Var.e();
                    c1677cE.getClass();
                    kotlin.jvm.internal.l.g(annotation, "annotation");
                    bVarC = c1677cE.c(annotation, Bi.s.a.f1541t);
                    z11 = false;
                    if (bVarC != null) {
                        arrayListA = c1677cE.a(bVarC, false);
                        if (!arrayListA.isEmpty()) {
                            it = arrayListA.iterator();
                            while (it.hasNext()) {
                                if (kotlin.jvm.internal.l.c((String) it.next(), "TYPE")) {
                                    z11 = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (z11) {
                        iVar.f15907a.f15892t.getClass();
                        z10 = true;
                    }
                }
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
