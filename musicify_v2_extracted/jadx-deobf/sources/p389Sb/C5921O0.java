package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p927w7.C24345Z;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5921O0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19918a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f19919b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19920c;

    public /* synthetic */ C5921O0(Object obj, int i10, int i11, long j10) {
        this.f19918a = i11;
        this.f19920c = obj;
        this.f19919b = j10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f19918a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C5928P0.m8353a((InterfaceC4280i) this.f19920c, this.f19919b, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int iM16738m = C13017o.m16738m(1);
                C24345Z.m30545a(this.f19919b, (String) this.f19920c, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
