package p480X2;

import com.apple.android.music.library.model.LibrarySections;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p118F9.C1360f;
import p235L1.C3433c;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p625ei.C18308c;
import p625ei.C18311f;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p822q0.C21787c0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X2.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7622y implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25893a;

    public /* synthetic */ C7622y(int i10) {
        this.f25893a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        C18308c c18308c;
        switch (this.f25893a) {
            case 0:
                ((C7611n) obj).f25868a = (InterfaceC7616s) obj2;
                return Unit.f64582a;
            case 1:
                ((Integer) obj).intValue();
                LibrarySections librarySection = (LibrarySections) obj2;
                C19981l.m26525g(librarySection, "librarySection");
                return C1357c.m2282a(librarySection.getTitleResourceId(), "library-section-item-");
            case 2:
                InterfaceC18310e acc = (InterfaceC18310e) obj;
                InterfaceC18310e.a element = (InterfaceC18310e.a) obj2;
                C19981l.m26525g(acc, "acc");
                C19981l.m26525g(element, "element");
                InterfaceC18310e interfaceC18310eMinusKey = acc.minusKey(element.getKey());
                C18311f c18311f = C18311f.f58862a;
                if (interfaceC18310eMinusKey == c18311f) {
                    return element;
                }
                InterfaceC18309d.a aVar = InterfaceC18309d.a.f58861a;
                InterfaceC18309d interfaceC18309d = (InterfaceC18309d) interfaceC18310eMinusKey.get(aVar);
                if (interfaceC18309d == null) {
                    c18308c = new C18308c(element, interfaceC18310eMinusKey);
                } else {
                    InterfaceC18310e interfaceC18310eMinusKey2 = interfaceC18310eMinusKey.minusKey(aVar);
                    if (interfaceC18310eMinusKey2 == c18311f) {
                        return new C18308c(interfaceC18309d, element);
                    }
                    c18308c = new C18308c(interfaceC18309d, new C18308c(element, interfaceC18310eMinusKey2));
                }
                return c18308c;
            default:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    float f10 = C21787c0.f70804a;
                    float f11 = C21787c0.f70806c;
                    InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(InterfaceC4280i.a.f14547a, f11, 0.0f, f11, 0.0f, 10);
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n, 48);
                    int iM31805K = interfaceC25604n.m31805K();
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n.mo31801G();
                    if (interfaceC25604n.mo31817g()) {
                        interfaceC25604n.mo31802H(aVar2);
                    } else {
                        interfaceC25604n.mo31828r();
                    }
                    C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
                    InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                    if (interfaceC25604n.mo31817g() || !C19981l.m26521c(interfaceC25604n.mo31795A(), Integer.valueOf(iM31805K))) {
                        C1360f.m2288d(iM31805K, interfaceC25604n, iM31805K, bVar);
                    }
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
                    interfaceC25604n.mo31810P(177573899);
                    interfaceC25604n.mo31804J();
                    C3433c.f11486a.invoke(interfaceC25604n, 0);
                    interfaceC25604n.mo31831u();
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
        }
    }
}
