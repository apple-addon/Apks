package com.apple.android.music.profiles;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p389Sb.C5883I4;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.profiles.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14066O implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14107o0 f48946a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f48947b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C14042D f48948c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC14074W.d f48949d;

    public C14066O(C14107o0 c14107o0, String str, C14042D c14042d, AbstractC14074W.d dVar) {
        this.f48946a = c14107o0;
        this.f48947b = str;
        this.f48948c = c14042d;
        this.f48949d = dVar;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            final C14107o0 c14107o0 = this.f48946a;
            interfaceC25604n2.mo31810P(1494421757);
            final C14042D c14042d = this.f48948c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c14042d);
            final AbstractC14074W.d dVar = this.f48949d;
            boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(dVar) | interfaceC25604n2.mo31797C(c14107o0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.android.music.profiles.L
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        c14042d.f48874a.invoke(dVar.f48972e, c14107o0);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1494426189);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c14042d);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21238q() { // from class: com.apple.android.music.profiles.M
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Integer num2 = (Integer) obj;
                        num2.intValue();
                        List<? extends MediaEntity> entities = (List) obj2;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                        C19981l.m26525g(entities, "entities");
                        C19981l.m26525g(targetType, "targetType");
                        c14042d.f48875b.invoke(num2, entities, targetType);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1494432217);
            boolean zMo31809O3 = interfaceC25604n2.mo31809O(c14042d);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C14065N(c14042d);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            C5883I4.m8336a(null, this.f48947b, null, c14107o0.f49101c, c14107o0.f49102d, c14107o0.f49103e, c14107o0.f49109k, false, c14107o0.f49111m, c14107o0.f49099a, null, interfaceC21222a, interfaceC21238q, (InterfaceC21237p) objMo31795A3, c14107o0.f49110l, interfaceC25604n2, 0, 0, 2317);
        }
        return Unit.f64582a;
    }
}
