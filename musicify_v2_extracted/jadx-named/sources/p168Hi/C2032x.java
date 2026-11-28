package p168Hi;

import dj.C18167f;
import java.util.Collection;
import java.util.HashSet;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Hi.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2032x implements InterfaceC21222a<Collection<InterfaceC1150k>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2034z.a f6603a;

    public C2032x(C2034z.a aVar) {
        this.f6603a = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final Collection<InterfaceC1150k> invoke() {
        C2034z.a aVar = this.f6603a;
        aVar.getClass();
        HashSet hashSet = new HashSet();
        for (C18167f c18167f : aVar.f6612e.f6607j.invoke()) {
            EnumC3767c enumC3767c = EnumC3767c.FOR_NON_TRACKED_SCOPE;
            hashSet.addAll(aVar.mo3367f(c18167f, enumC3767c));
            hashSet.addAll(aVar.mo3365b(c18167f, enumC3767c));
        }
        return hashSet;
    }
}
