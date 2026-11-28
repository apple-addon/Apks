package p389Sb;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p437V.InterfaceC6950v;
import p466W8.EnumC7427d;
import p529Zb.InterfaceC8260g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.D3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5847D3 implements InterfaceC21239r<InterfaceC6950v, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<MediaEntity> f19652a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f19653b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19654c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f19655d;

    /* JADX WARN: Multi-variable type inference failed */
    public C5847D3(List<? extends MediaEntity> list, String str, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p) {
        this.f19652a = list;
        this.f19653b = str;
        this.f19654c = interfaceC21238q;
        this.f19655d = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6950v interfaceC6950v, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC6950v items = interfaceC6950v;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC8260g interfaceC8260g = (InterfaceC8260g) interfaceC25604n2.mo31835y(C5068n.f17229h);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            EnumC7427d enumC7427d = EnumC7427d.Stacked;
            boolean z10 = iIntValue > 0;
            interfaceC8260g.mo6746a(aVar, iIntValue, this.f19652a, enumC7427d, z10, this.f19653b, this.f19654c, this.f19655d, false, interfaceC25604n2, (iIntValue2 & 112) | 100666374);
        }
        return Unit.f64582a;
    }
}
