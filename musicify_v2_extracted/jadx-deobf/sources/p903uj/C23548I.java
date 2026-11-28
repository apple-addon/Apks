package p903uj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;
import p938wj.C24719g;
import p938wj.C24725m;

/* JADX INFO: renamed from: uj.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23548I extends AbstractC23547H {

    /* JADX INFO: renamed from: b */
    public final InterfaceC23563Y f78758b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC23572d0> f78759c;

    /* JADX INFO: renamed from: d */
    public final boolean f78760d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20897l f78761e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21233l<AbstractC23843g, AbstractC23547H> f78762f;

    /* JADX WARN: Multi-variable type inference failed */
    public C23548I(InterfaceC23563Y constructor, List<? extends InterfaceC23572d0> arguments, boolean z10, InterfaceC20897l memberScope, InterfaceC21233l<? super AbstractC23843g, ? extends AbstractC23547H> interfaceC21233l) {
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(arguments, "arguments");
        C19981l.m26525g(memberScope, "memberScope");
        this.f78758b = constructor;
        this.f78759c = arguments;
        this.f78760d = z10;
        this.f78761e = memberScope;
        this.f78762f = interfaceC21233l;
        if (!(memberScope instanceof C24719g) || (memberScope instanceof C24725m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return this.f78760d;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC23607z mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC23547H abstractC23547HInvoke = this.f78762f.invoke(kotlinTypeRefiner);
        return abstractC23547HInvoke == null ? this : abstractC23547HInvoke;
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: M0 */
    public final AbstractC23594o0 mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC23547H abstractC23547HInvoke = this.f78762f.invoke(kotlinTypeRefiner);
        return abstractC23547HInvoke == null ? this : abstractC23547HInvoke;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        if (z10 == this.f78760d) {
            return this;
        }
        return z10 ? new C23546G(this) : new C23545F(this);
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C23549J(this, newAttributes);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public final C23561W mo25156U() {
        C23561W.f78775b.getClass();
        return C23561W.f78776c;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo8499l() {
        return this.f78761e;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC23563Y mo25157n0() {
        return this.f78758b;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: y */
    public final List<InterfaceC23572d0> mo25158y() {
        return this.f78759c;
    }
}
