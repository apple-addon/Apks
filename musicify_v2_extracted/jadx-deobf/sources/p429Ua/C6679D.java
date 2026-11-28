package p429Ua;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p214K1.C3074f;
import p803oi.InterfaceC21237p;
import p920w0.C24154n4;
import p920w0.EnumC24162o4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ua.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6679D implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22558a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22558a) {
            case 0:
                ((Integer) obj2).getClass();
                C6681F.m9044a((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 1:
                return (EnumC24162o4) ((C24154n4) obj2).f81236d.f84562g.getValue();
            default:
                return Integer.valueOf(((C3074f.b) obj2).f9984a);
        }
    }

    public /* synthetic */ C6679D(int i10, byte b10) {
        this.f22558a = i10;
    }
}
