package p190ij;

import Bi.m;
import Bi.s;
import D1.c;
import Ei.C1087u;
import Ei.D;
import Ei.InterfaceC1072e;
import kotlin.jvm.internal.l;
import p020ai.n;
import p087dj.b;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.H;
import p426uj.W;
import p426uj.f0;
import p426uj.o0;
import p426uj.p0;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends g<a> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: ij.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0711a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final AbstractC6333z f59914a;

            public C0711a(AbstractC6333z abstractC6333z) {
                this.f59914a = abstractC6333z;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0711a) && l.c(this.f59914a, ((C0711a) obj).f59914a);
            }

            public final int hashCode() {
                return this.f59914a.hashCode();
            }

            public final String toString() {
                return "LocalClass(type=" + this.f59914a + ')';
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final f f59915a;

            public b(f fVar) {
                this.f59915a = fVar;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && l.c(this.f59915a, ((b) obj).f59915a);
            }

            public final int hashCode() {
                return this.f59915a.hashCode();
            }

            public final String toString() {
                return "NormalClass(value=" + this.f59915a + ')';
            }
        }
    }

    public t(b bVar, int i10) {
        super(new a.b(new f(bVar, i10)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        AbstractC6333z abstractC6333zC;
        l.g(module, "module");
        W.f77019b.getClass();
        W w = W.f77020c;
        m mVarJ = module.j();
        mVarJ.getClass();
        InterfaceC1072e interfaceC1072eJ = mVarJ.j(s.a.f1509Q.g());
        T t9 = this.f59905a;
        a aVar = (a) t9;
        if (aVar instanceof a.C0711a) {
            abstractC6333zC = ((a.C0711a) t9).f59914a;
        } else {
            if (!(aVar instanceof a.b)) {
                throw new n();
            }
            f fVar = ((a.b) t9).f59915a;
            b bVar = fVar.f59903a;
            InterfaceC1072e interfaceC1072eA = C1087u.a(module, bVar);
            int i10 = fVar.f59904b;
            if (interfaceC1072eA == null) {
                abstractC6333zC = wj.l.c(k.UNRESOLVED_KCLASS_CONSTANT_VALUE, bVar.toString(), String.valueOf(i10));
            } else {
                H hM = interfaceC1072eA.m();
                l.f(hM, "getDefaultType(...)");
                o0 o0VarV = c.v(hM);
                for (int i11 = 0; i11 < i10; i11++) {
                    o0VarV = module.j().i(p0.INVARIANT, o0VarV);
                }
                abstractC6333zC = o0VarV;
            }
        }
        return C.b(w, interfaceC1072eJ, Bd.c.l(new f0(abstractC6333zC)));
    }
}
