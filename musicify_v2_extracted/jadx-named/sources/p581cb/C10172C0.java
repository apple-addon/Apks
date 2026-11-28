package p581cb;

import com.apple.android.music.library3.C13039v0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1852h;
import p343Q7.C4746e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24133l;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10172C0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37254a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37255b;

    public /* synthetic */ C10172C0(int i10, int i11, Object obj) {
        this.f37254a = i11;
        this.f37255b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f37255b;
        int i10 = this.f37254a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C10190L0.m14711a((InterfaceC21222a) obj3, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 1:
                C13039v0.m16780i((C4746e) obj3, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int iM16738m = C13017o.m16738m(C13449BR.tilesPerRow);
                float f10 = C24133l.f81137a;
                float f11 = C24133l.f81137a;
                C24133l.m30390b((C1852h) obj3, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10172C0(C1852h c1852h, int i10) {
        this.f37254a = 2;
        float f10 = C24133l.f81137a;
        float f11 = C24133l.f81137a;
        this.f37255b = c1852h;
    }
}
