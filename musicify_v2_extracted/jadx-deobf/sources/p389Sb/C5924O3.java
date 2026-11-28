package p389Sb;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5046A;
import p368Rb.C5068n;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.O3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5924O3 implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5046A f19923a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f19924b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<MediaEntity> f19925c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f19926d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19927e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f19928f;

    /* JADX WARN: Multi-variable type inference failed */
    public C5924O3(C5046A c5046a, InterfaceC4280i interfaceC4280i, List<? extends MediaEntity> list, String str, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p) {
        this.f19923a = c5046a;
        this.f19924b = interfaceC4280i;
        this.f19925c = list;
        this.f19926d = str;
        this.f19927e = interfaceC21238q;
        this.f19928f = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC6518d items = interfaceC6518d;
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
            C25520F.m31681a(C5068n.f17236o.mo31680b(this.f19923a), C1853i.m3073c(475217357, true, new C5917N3(this.f19924b, iIntValue, this.f19925c, this.f19926d, this.f19927e, this.f19928f), interfaceC25604n2), interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
