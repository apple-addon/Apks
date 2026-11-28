package p375Ri;

import bi.C10083v;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0904a;
import p106Ei.InterfaceC1138e;
import p128Fj.C1469r;
import p128Fj.C1471t;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Ri.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5452P implements C0904a.c {

    /* JADX INFO: renamed from: a */
    public static final C5452P f18595a = new C5452P();

    @Override // p085Dj.C0904a.c
    /* JADX INFO: renamed from: d */
    public final Iterable mo1099d(Object obj) {
        int i10 = C5455T.f18600p;
        Collection<AbstractC23607z> collectionMo3337b = ((InterfaceC1138e) obj).mo1227i().mo3337b();
        C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
        return new C1469r(C1471t.m2517I(C10083v.m14430Q(collectionMo3337b), C5453Q.f18596a));
    }
}
