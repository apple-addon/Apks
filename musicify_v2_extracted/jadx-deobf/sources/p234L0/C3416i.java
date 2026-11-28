package p234L0;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import p108F.C1184K;
import p298O4.AbstractC4361S;
import p298O4.C4350G;
import p298O4.C4355L;
import p298O4.C4386s;
import p361R4.C5006c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: L0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3416i implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11453a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11454b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11455c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f11456d;

    public /* synthetic */ C3416i(Object obj, Object obj2, Object obj3, int i10) {
        this.f11453a = i10;
        this.f11454b = obj;
        this.f11455c = obj2;
        this.f11456d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f11453a) {
            case 0:
                C3419l c3419l = (C3419l) this.f11454b;
                C1184K<Object, InterfaceC3421n> c1184k = c3419l.f11466b;
                Object obj2 = this.f11455c;
                if (c1184k.m2069a(obj2)) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                c3419l.f11465a.remove(obj2);
                C1184K<Object, InterfaceC3421n> c1184k2 = c3419l.f11466b;
                C3425r c3425r = (C3425r) this.f11456d;
                c1184k2.m2046m(obj2, c3425r);
                return new C3418k(c3419l, obj2, c3425r);
            default:
                C4386s backStackEntry = (C4386s) obj;
                C19981l.m26525g(backStackEntry, "backStackEntry");
                C4350G c4350g = backStackEntry.f14909b;
                if (c4350g == null) {
                    c4350g = null;
                }
                if (c4350g != null) {
                    C5006c c5006c = backStackEntry.f14915h;
                    Bundle bundleM7299a = c5006c.m7299a();
                    C4355L c4355l = (C4355L) this.f11455c;
                    AbstractC4361S.a aVar = (AbstractC4361S.a) this.f11456d;
                    AbstractC4361S abstractC4361S = (AbstractC4361S) this.f11454b;
                    C4350G c4350gMo6692c = abstractC4361S.mo6692c(c4350g, bundleM7299a, c4355l, aVar);
                    if (c4350gMo6692c != null) {
                        return c4350gMo6692c.equals(c4350g) ? backStackEntry : abstractC4361S.m6691b().mo6699a(c4350gMo6692c, c4350gMo6692c.m6662d(c5006c.m7299a()));
                    }
                }
                return null;
        }
    }
}
