package p520Z2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.player2.C13995v;
import kotlin.Unit;
import p480X2.InterfaceC7616s;
import p500Y2.C7897b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Z2.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8066I0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28041a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28041a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                if (((InterfaceC7616s.b) obj2) instanceof C7897b) {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 1:
                ((Integer) obj2).getClass();
                C13995v.m17559b((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                return Integer.valueOf((int) (Math.cos((((double) ((Float) obj).floatValue()) * 3.141592653589793d) / ((double) 180.0f)) * ((double) ((Integer) obj2).intValue())));
        }
    }
}
