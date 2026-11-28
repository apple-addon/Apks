package p731k8;

import androidx.navigation.fragment.C9274f;
import com.apple.android.music.concerts.InterfaceC12265l;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21240s;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19728M implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC12265l f63677a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21240s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> f63678b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC3945q f63679c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63680d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f63681e;

    /* JADX WARN: Multi-variable type inference failed */
    public C19728M(InterfaceC12265l interfaceC12265l, InterfaceC21240s<? super String, ? super LocalDateTime, ? super LocalDateTime, ? super ZoneId, ? super String, Unit> interfaceC21240s, InterfaceC3945q interfaceC3945q, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, InterfaceC21233l<? super String, Unit> interfaceC21233l2) {
        this.f63677a = interfaceC12265l;
        this.f63678b = interfaceC21240s;
        this.f63679c = interfaceC3945q;
        this.f63680d = interfaceC21233l;
        this.f63681e = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC12265l interfaceC12265l = this.f63677a;
            InterfaceC12265l.c cVar = (InterfaceC12265l.c) interfaceC12265l;
            LocalDateTime localDateTime = cVar.f44088b;
            MediaEntity mediaEntity = cVar.f44092f;
            interfaceC25604n2.mo31810P(798587510);
            InterfaceC21240s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> interfaceC21240s = this.f63678b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21240s) | interfaceC25604n2.mo31797C(interfaceC12265l);
            final InterfaceC3945q interfaceC3945q = this.f63679c;
            boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(interfaceC3945q);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C9274f(interfaceC21240s, interfaceC12265l, interfaceC3945q, 2);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(798617292);
            final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l = this.f63680d;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(interfaceC3945q);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: k8.L
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        MediaEntity location = (MediaEntity) obj;
                        C19981l.m26525g(location, "location");
                        interfaceC21233l.invoke(location);
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ConcertVenue", null, null, null, null, null, null, 1008);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC21233l<String, Unit> interfaceC21233l2 = this.f63681e;
            C19695B.m26276a(null, localDateTime, mediaEntity, cVar.f44096j, interfaceC21222a, (InterfaceC21233l) objMo31795A2, interfaceC21233l2, interfaceC25604n2, 0);
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
