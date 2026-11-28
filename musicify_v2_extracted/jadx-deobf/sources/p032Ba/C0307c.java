package p032Ba;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import la.C20286t0;
import mh.C20704w;
import p294O0.InterfaceC4280i;
import p377S.InterfaceC5555R0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0307c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1064a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f1065b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1066c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1067d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1068e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f1069f;

    public /* synthetic */ C0307c(Object obj, Object obj2, Object obj3, InterfaceC21222a interfaceC21222a, int i10, int i11) {
        this.f1064a = i11;
        this.f1067d = obj;
        this.f1068e = obj2;
        this.f1069f = obj3;
        this.f1065b = interfaceC21222a;
        this.f1066c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1064a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f1066c | 1);
                InterfaceC5555R0 interfaceC5555R0 = (InterfaceC5555R0) this.f1069f;
                InterfaceC21222a interfaceC21222a = this.f1065b;
                ((C0280C) this.f1067d).m533g((InterfaceC4280i) this.f1068e, interfaceC5555R0, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f1066c | 1);
                C20704w c20704w = (C20704w) this.f1069f;
                InterfaceC21222a interfaceC21222a2 = this.f1065b;
                C20286t0.m26772c((InterfaceC4280i.a) this.f1067d, (String) this.f1068e, c20704w, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
