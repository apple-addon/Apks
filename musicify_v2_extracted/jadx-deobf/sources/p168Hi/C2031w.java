package p168Hi;

import dj.C18167f;
import java.util.Collection;
import p106Ei.InterfaceC1124U;
import p271Mi.EnumC3767c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Hi.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2031w implements InterfaceC21233l<C18167f, Collection<? extends InterfaceC1124U>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2034z.a f6602a;

    public C2031w(C2034z.a aVar) {
        this.f6602a = aVar;
    }

    @Override // p803oi.InterfaceC21233l
    public final Collection<? extends InterfaceC1124U> invoke(C18167f c18167f) {
        C18167f c18167f2 = c18167f;
        C2034z.a aVar = this.f6602a;
        if (c18167f2 != null) {
            return aVar.m3369j(c18167f2, aVar.m3368i().mo3365b(c18167f2, EnumC3767c.FOR_NON_TRACKED_SCOPE));
        }
        aVar.getClass();
        C2034z.a.m3363h(4);
        throw null;
    }
}
