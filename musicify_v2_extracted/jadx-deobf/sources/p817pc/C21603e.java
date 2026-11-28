package p817pc;

import com.apple.android.music.R;
import kotlin.Unit;
import p480X2.C7593D;
import p480X2.C7595F;
import p480X2.C7598a;
import p480X2.C7603f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21603e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70174a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f70175b;

    public C21603e(String str, float f10) {
        this.f70174a = str;
        this.f70175b = f10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C7593D.m10093a(new C7598a(R.drawable.ic_widgets_appicon_note), this.f70174a, C18637B.m24772e(InterfaceC7616s.a.f25880a, this.f70175b * 0.6f), 0, new C7603f(new C7595F(((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59402r)), interfaceC25604n2, 32768, 8);
        }
        return Unit.f64582a;
    }
}
