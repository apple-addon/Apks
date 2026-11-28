package p731k8;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p282N8.C3932d;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p568bc.C9927l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19745S implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3932d f63775a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<MediaEntity> f63776b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f63777c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f63778d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Relationship f63779e;

    /* JADX WARN: Multi-variable type inference failed */
    public C19745S(C3932d c3932d, List<? extends MediaEntity> list, String str, int i10, Relationship relationship) {
        this.f63775a = c3932d;
        this.f63776b = list;
        this.f63777c = str;
        this.f63778d = i10;
        this.f63779e = relationship;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        List<MediaEntity> list;
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(1130182291);
            C3932d c3932d = this.f63775a;
            if (c3932d != null && (list = this.f63776b) != null && !list.isEmpty()) {
                interfaceC25604n2.mo31810P(1130185977);
                String str = this.f63777c;
                boolean zMo31809O = interfaceC25604n2.mo31809O(str) | interfaceC25604n2.mo31815e(this.f63778d);
                Relationship relationship = this.f63779e;
                boolean zMo31797C = interfaceC25604n2.mo31797C(c3932d) | zMo31809O | interfaceC25604n2.mo31797C(relationship);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C19740Q c19740q = new C19740Q(this.f63777c, this.f63778d, relationship, this.f63775a, null);
                    interfaceC25604n2.mo31830t(c19740q);
                    objMo31795A = c19740q;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31754g(str, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
