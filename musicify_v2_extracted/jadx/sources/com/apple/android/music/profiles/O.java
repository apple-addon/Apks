package com.apple.android.music.profiles;

import Sb.I4;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f47658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f47660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W.d f47661d;

    public O(o0 o0Var, String str, D d10, W.d dVar) {
        this.f47658a = o0Var;
        this.f47659b = str;
        this.f47660c = d10;
        this.f47661d = dVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            final o0 o0Var = this.f47658a;
            interfaceC6988n2.P(1494421757);
            final D d10 = this.f47660c;
            boolean zO = interfaceC6988n2.O(d10);
            final W.d dVar = this.f47661d;
            boolean zC = zO | interfaceC6988n2.C(dVar) | interfaceC6988n2.C(o0Var);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new p308oi.a() { // from class: com.apple.android.music.profiles.L
                    @Override // p308oi.a
                    public final Object invoke() {
                        d10.f47587a.invoke(dVar.f47684e, o0Var);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(1494426189);
            boolean zO2 = interfaceC6988n2.O(d10);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new p308oi.q() { // from class: com.apple.android.music.profiles.M
                    @Override // p308oi.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Integer num2 = (Integer) obj;
                        num2.intValue();
                        List<? extends MediaEntity> entities = (List) obj2;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                        kotlin.jvm.internal.l.g(entities, "entities");
                        kotlin.jvm.internal.l.g(targetType, "targetType");
                        d10.f47588b.invoke(num2, entities, targetType);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            p308oi.q qVar = (p308oi.q) objA2;
            interfaceC6988n2.J();
            interfaceC6988n2.P(1494432217);
            boolean zO3 = interfaceC6988n2.O(d10);
            Object objA3 = interfaceC6988n2.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = new N(d10);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            I4.a(null, this.f47659b, null, o0Var.f47812c, o0Var.f47813d, o0Var.f47814e, o0Var.f47820k, false, o0Var.f47821m, o0Var.f47810a, null, aVar, qVar, (p308oi.p) objA3, o0Var.l, interfaceC6988n2, 0, 0, 2317);
        }
        return Unit.f62964a;
    }
}
