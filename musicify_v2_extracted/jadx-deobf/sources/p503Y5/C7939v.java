package p503Y5;

import kotlin.jvm.internal.AbstractC19983n;
import p518Z0.AbstractC8041c;
import p688i6.C19100e;
import p688i6.C19105j;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Y5.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7939v extends AbstractC19983n implements InterfaceC21233l<C7919b.b, C7919b.b> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC8041c f27148a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8041c f27149b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC8041c f27150c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7939v(AbstractC8041c abstractC8041c, AbstractC8041c abstractC8041c2, AbstractC8041c abstractC8041c3) {
        super(1);
        this.f27148a = abstractC8041c;
        this.f27149b = abstractC8041c2;
        this.f27150c = abstractC8041c3;
    }

    @Override // p803oi.InterfaceC21233l
    public final C7919b.b invoke(C7919b.b bVar) {
        C7919b.b bVar2 = bVar;
        if (bVar2 instanceof C7919b.b.c) {
            AbstractC8041c abstractC8041c = this.f27148a;
            C7919b.b.c cVar = (C7919b.b.c) bVar2;
            if (abstractC8041c == null) {
                return cVar;
            }
            cVar.getClass();
            return new C7919b.b.c(abstractC8041c);
        }
        if (!(bVar2 instanceof C7919b.b.C26068b)) {
            return bVar2;
        }
        C7919b.b.C26068b c26068b = (C7919b.b.C26068b) bVar2;
        C19100e c19100e = c26068b.f27092b;
        if (c19100e.f61145c instanceof C19105j) {
            AbstractC8041c abstractC8041c2 = this.f27149b;
            return abstractC8041c2 != null ? new C7919b.b.C26068b(abstractC8041c2, c19100e) : c26068b;
        }
        AbstractC8041c abstractC8041c3 = this.f27150c;
        return abstractC8041c3 != null ? new C7919b.b.C26068b(abstractC8041c3, c19100e) : c26068b;
    }
}
