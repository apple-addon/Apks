package p389Sb;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p466W8.EnumC7427d;
import p529Zb.InterfaceC8260g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.N3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5917N3 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f19900a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19901b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<MediaEntity> f19902c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f19903d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19904e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f19905f;

    /* JADX WARN: Multi-variable type inference failed */
    public C5917N3(InterfaceC4280i interfaceC4280i, int i10, List<? extends MediaEntity> list, String str, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p) {
        this.f19900a = interfaceC4280i;
        this.f19901b = i10;
        this.f19902c = list;
        this.f19903d = str;
        this.f19904e = interfaceC21238q;
        this.f19905f = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC8260g interfaceC8260g = (InterfaceC8260g) interfaceC25604n2.mo31835y(C5068n.f17229h);
            EnumC7427d enumC7427d = EnumC7427d.Stacked;
            int i10 = this.f19901b;
            interfaceC8260g.mo6746a(this.f19900a, i10, this.f19902c, enumC7427d, i10 > 0, this.f19903d, this.f19904e, this.f19905f, false, interfaceC25604n2, 100666368);
        }
        return Unit.f64582a;
    }
}
