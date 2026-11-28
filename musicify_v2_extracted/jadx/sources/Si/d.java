package Si;

import Bi.p;
import Fi.n;
import Ki.G;
import Qi.k;
import Ui.A;
import Ui.j;
import Ui.u;
import Ui.w;
import com.apple.android.music.library3.X0;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.H;
import p426uj.Y;
import p426uj.c0;
import p426uj.l0;
import p426uj.o0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qi.i f20666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f20667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f20668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f20669d;

    public d(Qi.i c10, k typeParameterResolver) {
        l.g(c10, "c");
        l.g(typeParameterResolver, "typeParameterResolver");
        this.f20666a = c10;
        this.f20667b = typeParameterResolver;
        f fVar = new f();
        this.f20668c = fVar;
        this.f20669d = new c0(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0134  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c8  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0148, code lost:
    
        if (r4 != null) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v9, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [uj.H] */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r5v13, types: [uj.Y] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p426uj.H a(Ui.j r20, Si.a r21, p426uj.H r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Si.d.a(Ui.j, Si.a, uj.H):uj.H");
    }

    public final Y b(j jVar) {
        jVar.A();
        throw null;
    }

    public final o0 c(Ui.f arrayType, a aVar, boolean z10) {
        l.g(arrayType, "arrayType");
        w wVarU = arrayType.u();
        u uVar = wVarU instanceof u ? (u) wVarU : null;
        p type = uVar != null ? uVar.getType() : null;
        Qi.i iVar = this.f20666a;
        Qi.f fVar = new Qi.f(iVar, arrayType, true);
        Qi.c cVar = iVar.f15907a;
        boolean z11 = aVar.f20658e;
        if (type == null) {
            AbstractC6333z abstractC6333zD = d(wVarU, X0.h(l0.COMMON, z11, null, 6));
            if (z11) {
                return cVar.f15887o.f6405d.h(z10 ? p0.OUT_VARIANCE : p0.INVARIANT, abstractC6333zD, fVar);
            }
            return C.a(cVar.f15887o.f6405d.h(p0.INVARIANT, abstractC6333zD, fVar), cVar.f15887o.f6405d.h(p0.OUT_VARIANCE, abstractC6333zD, fVar).L0(true));
        }
        H hR = cVar.f15887o.f6405d.r(type);
        AbstractC6333z abstractC6333zU = D1.c.u(hR, new n(hR.getAnnotations(), fVar));
        l.e(abstractC6333zU, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        H h3 = (H) abstractC6333zU;
        return z11 ? h3 : C.a(h3, h3.L0(true));
    }

    public final AbstractC6333z d(w wVar, a aVar) {
        boolean z10 = wVar instanceof u;
        Qi.i iVar = this.f20666a;
        if (z10) {
            p type = ((u) wVar).getType();
            return type != null ? iVar.f15907a.f15887o.f6405d.t(type) : iVar.f15907a.f15887o.f6405d.x();
        }
        boolean z11 = false;
        if (!(wVar instanceof j)) {
            if (wVar instanceof Ui.f) {
                return c((Ui.f) wVar, aVar, false);
            }
            if (wVar instanceof A) {
                G gM = ((A) wVar).m();
                return gM != null ? d(gM, aVar) : iVar.f15907a.f15887o.f6405d.n();
            }
            if (wVar == null) {
                return iVar.f15907a.f15887o.f6405d.n();
            }
            throw new UnsupportedOperationException("Unsupported type: " + wVar);
        }
        j jVar = (j) wVar;
        if (!aVar.f20658e) {
            if (aVar.f20655b != l0.SUPERTYPE) {
                z11 = true;
            }
        }
        boolean zN = jVar.n();
        if (!zN && !z11) {
            H hA = a(jVar, aVar, null);
            return hA != null ? hA : wj.l.c(wj.k.UNRESOLVED_JAVA_CLASS, jVar.z());
        }
        H hA2 = a(jVar, aVar.c(b.FLEXIBLE_LOWER_BOUND), null);
        if (hA2 == null) {
            return wj.l.c(wj.k.UNRESOLVED_JAVA_CLASS, jVar.z());
        }
        H hA3 = a(jVar, aVar.c(b.FLEXIBLE_UPPER_BOUND), hA2);
        if (hA3 == null) {
            return wj.l.c(wj.k.UNRESOLVED_JAVA_CLASS, jVar.z());
        }
        return zN ? new i(hA2, hA3) : C.a(hA2, hA3);
    }
}
