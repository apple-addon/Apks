package p377S;

import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p234L0.InterfaceC3430w;
import p295O1.C4294h;
import p295O1.EnumC4300n;
import p389Sb.C6049f5;
import p520Z2.C8084S;
import p803oi.InterfaceC21237p;
import p930wa.C24644y0;
import p984z0.InterfaceC25604n;
import p985z1.AbstractC25684o;
import p985z1.C25650H;

/* JADX INFO: renamed from: S.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5578c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18967a;

    public /* synthetic */ C5578c(int i10) {
        this.f18967a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18967a) {
            case 0:
                return Integer.valueOf(Math.round((1 + (((EnumC4300n) obj2) != EnumC4300n.Ltr ? 1.0f * (-1) : 1.0f)) * ((((Integer) obj).intValue() + 0) / 2.0f)));
            case 1:
                ((Integer) obj2).getClass();
                C6049f5.m8405e((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 2:
                ((C8084S) obj).f28072d = ((C4294h) obj2).f14582a;
                return Unit.f64582a;
            case 3:
                ((Integer) obj2).getClass();
                C24644y0.m30681c((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                AbstractC25684o.a aVar = (AbstractC25684o.a) obj2;
                return C10076o.m14386p(aVar.f88302a, C25650H.m31963a(aVar.f88303b, C25650H.f88171j, (InterfaceC3430w) obj));
        }
    }

    public /* synthetic */ C5578c(int i10, int i11) {
        this.f18967a = i11;
    }
}
