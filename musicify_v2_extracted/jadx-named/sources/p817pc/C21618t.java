package p817pc;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.InterfaceC20626a;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18646f;
import p651g3.C18650j;
import p651g3.C18660t;
import p651g3.InterfaceC18666z;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21618t implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f70220a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC20626a f70221b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f70222c;

    public C21618t(float f10, InterfaceC20626a interfaceC20626a, float f11) {
        this.f70220a = f10;
        this.f70221b = interfaceC20626a;
        this.f70222c = f11;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        float f10 = C21181b.f69019m;
        InterfaceC7616s interfaceC7616sM24789d = C18660t.m24789d(aVar, 0.0f, f10, 0.0f, f10, 5);
        float f11 = this.f70220a;
        InterfaceC20626a interfaceC20626a = this.f70221b;
        C18646f.m24781a(interfaceC7616sM24789d, null, C1853i.m3073c(-1926436667, true, new C21616r(f11, interfaceC20626a), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 2);
        C18650j.m24782a(Row.mo24767a(C18660t.m24789d(C18637B.m24774g(aVar), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10)), 1, 0, C1853i.m3073c(1268710317, true, new C21617s(this.f70222c, interfaceC20626a), interfaceC25604n2), interfaceC25604n2, 3072, 4);
        return Unit.f64582a;
    }
}
