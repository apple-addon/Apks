package Ri;

import Ei.InterfaceC1072e;
import java.util.Collection;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P implements Dj.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f18357a = new P();

    @Override // Dj.a.c
    public final Iterable d(Object obj) {
        int i10 = T.f18362p;
        Collection<AbstractC6333z> collectionB = ((InterfaceC1072e) obj).i().b();
        kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
        return new Fj.r(Fj.t.I(p042bi.v.Q(collectionB), Q.f18358a));
    }
}
