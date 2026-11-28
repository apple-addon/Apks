package p520Z2;

import android.widget.RemoteViews;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21237p;
import p920w0.C24177q4;
import p920w0.C24202u1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Z2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8109d implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28133b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28134c;

    public /* synthetic */ C8109d(int i10, int i11, Object obj, Object obj2) {
        this.f28132a = i11;
        this.f28133b = obj;
        this.f28134c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f28132a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C8115f.m10636a((RemoteViews) this.f28133b, (InterfaceC7616s) this.f28134c, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int iM16738m = C13017o.m16738m(1);
                ((C24202u1) this.f28133b).mo30421a((C24177q4) this.f28134c, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
