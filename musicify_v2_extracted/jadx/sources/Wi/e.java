package Wi;

import Ei.b0;
import p348qj.EnumC6240c;
import p348qj.H;
import p348qj.InterfaceC6241d;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e<A, C> extends f<A, i<? extends A, ? extends C>> implements InterfaceC6241d<A, C> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.g<u, i<A, C>> f25092b;

    public e(p408tj.c cVar, Ji.g gVar) {
        super(gVar);
        this.f25092b = cVar.e(new C2670a(this));
    }

    @Override // p348qj.InterfaceC6241d
    public final C e(H h3, Yi.m proto, AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(proto, "proto");
        return s(h3, proto, EnumC6240c.PROPERTY_GETTER, abstractC6333z, C2671b.f25083a);
    }

    @Override // p348qj.InterfaceC6241d
    public final C g(H h3, Yi.m proto, AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(proto, "proto");
        return s(h3, proto, EnumC6240c.PROPERTY, abstractC6333z, C2672c.f25084a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C s(H h3, Yi.m mVar, EnumC6240c enumC6240c, AbstractC6333z abstractC6333z, p308oi.p<? super i<? extends A, ? extends C>, ? super x, ? extends C> pVar) {
        C cInvoke;
        u uVarA = f.b.a(h3, true, true, p021aj.b.f29137B.c(mVar.f27235d), p065cj.h.d(mVar), this.f25093a, ((j) this).f25103f);
        if (uVarA == null) {
            if (h3 instanceof H.a) {
                b0 b0Var = ((H.a) h3).f74394c;
                w wVar = b0Var instanceof w ? (w) b0Var : null;
                if (wVar != null) {
                    uVarA = wVar.f25151b;
                } else {
                    uVarA = null;
                }
            } else {
                uVarA = null;
            }
        }
        if (uVarA != null) {
            p065cj.e eVar = uVarA.b().f26434b;
            p065cj.e version = m.f25128e;
            kotlin.jvm.internal.l.g(version, "version");
            x xVarN = f.n(mVar, h3.f74392a, h3.f74393b, enumC6240c, eVar.a(version.f29132b, version.f29133c, version.f29134d));
            if (xVarN != null && (cInvoke = pVar.invoke((Object) ((tj.c.k) this.f25092b).invoke(uVarA), xVarN)) != null) {
                if (Bi.w.a(abstractC6333z)) {
                    cInvoke = (C) ((p190ij.g) cInvoke);
                    if (cInvoke instanceof p190ij.d) {
                        return (C) new p190ij.z(((Number) ((p190ij.d) cInvoke).f59905a).byteValue());
                    }
                    if (cInvoke instanceof p190ij.w) {
                        return (C) new p190ij.C(((Number) ((p190ij.w) cInvoke).f59905a).shortValue());
                    }
                    if (cInvoke instanceof p190ij.m) {
                        return (C) new p190ij.A(((Number) ((p190ij.m) cInvoke).f59905a).intValue());
                    }
                    if (cInvoke instanceof p190ij.u) {
                        return (C) new p190ij.B(((Number) ((p190ij.u) cInvoke).f59905a).longValue());
                    }
                }
                return (C) cInvoke;
            }
        }
        return null;
    }
}
