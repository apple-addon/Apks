package p480X2;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p152H1.C1878n;
import p294O0.InterfaceC4280i;
import p632f3.AbstractC18383a;
import p803oi.InterfaceC21237p;
import p920w0.C23870A5;
import p930wa.C24644y0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X2.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7618u implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25883b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25884c;

    public /* synthetic */ C7618u(int i10, int i11, Object obj, Object obj2) {
        this.f25882a = i11;
        this.f25884c = obj;
        this.f25883b = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f25882a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM16738m = C13017o.m16738m(49);
                C1878n.m3121d((AbstractC18383a) this.f25884c, (C1852h) this.f25883b, interfaceC25604n, iM16738m);
                break;
            case 1:
                int iM16738m2 = C13017o.m16738m(7);
                ((C23870A5) this.f25884c).mo13977a((C1852h) this.f25883b, interfaceC25604n, iM16738m2);
                break;
            default:
                C24644y0.m30679a(C13017o.m16738m(1), (InterfaceC4280i.a) this.f25884c, (String) this.f25883b, interfaceC25604n);
                break;
        }
        return Unit.f64582a;
    }
}
