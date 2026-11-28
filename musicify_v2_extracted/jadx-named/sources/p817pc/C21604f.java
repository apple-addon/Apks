package p817pc;

import android.content.Intent;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p134G4.C1516L;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p520Z2.C8063H;
import p542a3.C8401n;
import p651g3.C18637B;
import p651g3.C18641a;
import p651g3.C18646f;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21604f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f70176a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f70177b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f70178c;

    public C21604f(float f10, Intent intent, String str) {
        this.f70176a = f10;
        this.f70177b = intent;
        this.f70178c = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
            float f10 = this.f70176a;
            C18646f.m24781a(C1516L.m2613b(C8063H.m10616a(C18637B.m24772e(aVar, f10), f10 / 2), C8401n.m10906a(this.f70177b)), C18641a.f60104f, C1853i.m3073c(1091473108, true, new C21603e(this.f70178c, f10), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
        }
        return Unit.f64582a;
    }
}
