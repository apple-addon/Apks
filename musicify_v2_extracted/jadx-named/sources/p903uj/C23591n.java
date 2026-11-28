package p903uj;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p168Hi.C2007c0;
import p234L0.C3408a;
import p918vj.C23837a;
import p918vj.C23845i;
import p918vj.InterfaceC23852p;
import p960xj.InterfaceC25196g;

/* JADX INFO: renamed from: uj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23591n extends AbstractC23593o implements InterfaceC23587l, InterfaceC25196g {

    /* JADX INFO: renamed from: b */
    public final AbstractC23547H f78826b;

    /* JADX INFO: renamed from: c */
    public final boolean f78827c;

    /* JADX INFO: renamed from: uj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C23591n m29957a(AbstractC23594o0 type, boolean z10) {
            boolean zM29947e;
            C19981l.m26525g(type, "type");
            if (type instanceof C23591n) {
                return (C23591n) type;
            }
            if (!(type.mo25157n0() instanceof InterfaceC23852p) && !(type.mo25157n0().mo1235d() instanceof InterfaceC1143g0) && !(type instanceof C23845i) && !(type instanceof C23556Q)) {
                zM29947e = false;
            } else if (type instanceof C23556Q) {
                zM29947e = C23590m0.m29947e(type);
            } else {
                InterfaceC1144h interfaceC1144hMo1235d = type.mo25157n0().mo1235d();
                C2007c0 c2007c0 = interfaceC1144hMo1235d instanceof C2007c0 ? (C2007c0) interfaceC1144hMo1235d : null;
                if (c2007c0 == null || c2007c0.f6544x) {
                    zM29947e = (z10 && (type.mo25157n0().mo1235d() instanceof InterfaceC1143g0)) ? C23590m0.m29947e(type) : !C23569c.m29908a(C23837a.m30184a(false, null, null, 24), C3408a.m5313r(type), C23562X.b.C26273b.f78785a);
                } else {
                    zM29947e = true;
                }
            }
            if (!zM29947e) {
                return null;
            }
            if (type instanceof AbstractC23601t) {
                AbstractC23601t abstractC23601t = (AbstractC23601t) type;
                C19981l.m26521c(abstractC23601t.f78833b.mo25157n0(), abstractC23601t.f78834c.mo25157n0());
            }
            return new C23591n(C3408a.m5313r(type).mo8493L0(false), z10);
        }
    }

    public C23591n(AbstractC23547H abstractC23547H, boolean z10) {
        this.f78826b = abstractC23547H;
        this.f78827c = z10;
    }

    @Override // p903uj.AbstractC23593o, p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return false;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        return z10 ? this.f78826b.mo8493L0(z10) : this;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C23591n(this.f78826b.mo8495N0(newAttributes), this.f78827c);
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: Q0 */
    public final AbstractC23547H mo9722Q0() {
        return this.f78826b;
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: S0 */
    public final AbstractC23593o mo9723S0(AbstractC23547H abstractC23547H) {
        return new C23591n(abstractC23547H, this.f78827c);
    }

    @Override // p903uj.InterfaceC23587l
    /* JADX INFO: renamed from: o */
    public final AbstractC23594o0 mo9724o(AbstractC23607z replacement) {
        C19981l.m26525g(replacement, "replacement");
        return C23551L.m29878a(replacement.mo29958K0(), this.f78827c);
    }

    @Override // p903uj.AbstractC23547H
    public final String toString() {
        return this.f78826b + " & Any";
    }

    @Override // p903uj.InterfaceC23587l
    /* JADX INFO: renamed from: u */
    public final boolean mo9725u() {
        AbstractC23547H abstractC23547H = this.f78826b;
        return (abstractC23547H.mo25157n0() instanceof InterfaceC23852p) || (abstractC23547H.mo25157n0().mo1235d() instanceof InterfaceC1143g0);
    }
}
