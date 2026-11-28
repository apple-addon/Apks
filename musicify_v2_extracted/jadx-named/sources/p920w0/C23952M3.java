package p920w0;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.utils.C15564i;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p151H0.C1852h;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5605l;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.M3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23952M3 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f80159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f80160b;

    public /* synthetic */ C23952M3(Object obj, int i10) {
        this.f80159a = i10;
        this.f80160b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f80159a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    int iM31805K = interfaceC25604n.m31805K();
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n);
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
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
                    InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                    if (interfaceC25604n.mo31817g() || !C19981l.m26521c(interfaceC25604n.mo31795A(), Integer.valueOf(iM31805K))) {
                        C1360f.m2288d(iM31805K, interfaceC25604n, iM31805K, bVar);
                    }
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
                    ((C1852h) this.f80160b).invoke(interfaceC25604n, 0);
                    interfaceC25604n.mo31831u();
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    MediaEntity mediaEntity = (MediaEntity) this.f80160b;
                    Attributes attributes = mediaEntity.getAttributes();
                    String strM19433p = null;
                    Integer year = attributes != null ? attributes.getYear() : null;
                    Attributes attributes2 = mediaEntity.getAttributes();
                    if (C19981l.m26521c(attributes2 != null ? attributes2.getPeriod() : null, "all-time")) {
                        strM19433p = mediaEntity.getTitle();
                    } else if (year != null) {
                        strM19433p = C15564i.m19433p(year.intValue());
                    }
                    String str = strM19433p;
                    if (str != null) {
                        C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
                    }
                }
                return Unit.f64582a;
        }
    }
}
