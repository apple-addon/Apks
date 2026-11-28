package p149Gj;

import com.apple.android.music.library3.C12891H;
import com.apple.android.music.library3.C13039v0;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Gj.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1733x implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5618a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5619b;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5618a) {
            case 0:
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                C19981l.m26525g(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iM2859P = C1708A.m2859P(DelimitedRangesSequence, (char[]) this.f5619b, iIntValue, false);
                if (iM2859P < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iM2859P), 1);
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C13039v0.m16778g((C12891H) this.f5619b, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C1733x(char[] cArr) {
        this.f5619b = cArr;
    }
}
