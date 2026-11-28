package p389Sb;

import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p131G1.C1482b;
import p478X0.InterfaceC7568e;
import p480X2.C7611n;
import p651g3.C18653m;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Sb.d3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6031d3 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20379a;

    public /* synthetic */ C6031d3(int i10) {
        this.f20379a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20379a) {
            case 0:
                InterfaceC7568e Track = (InterfaceC7568e) obj;
                C19981l.m26525g(Track, "$this$Track");
                return Unit.f64582a;
            case 1:
                ((C7611n) obj).f25872e = ((C18653m) obj2).f60126a;
                return Unit.f64582a;
            case 2:
                int[] keysTextSize = (int[]) obj;
                int[] valuesFontUnit = (int[]) obj2;
                C19981l.m26525g(keysTextSize, "keysTextSize");
                C19981l.m26525g(valuesFontUnit, "valuesFontUnit");
                if (keysTextSize.length != valuesFontUnit.length) {
                    throw new IllegalArgumentException("Attempting to build a map of \"textSize\" keys to \"em units\" values, but the individual arrays have different sizes. This should never happen!");
                }
                TreeMap treeMap = new TreeMap();
                int length = keysTextSize.length;
                for (int i10 = 0; i10 < length; i10++) {
                    treeMap.put(Integer.valueOf(keysTextSize[i10]), Float.valueOf(valuesFontUnit[i10] / 2048.0f));
                }
                return treeMap;
            default:
                return ((C1482b) obj2).f4556a.toLanguageTag();
        }
    }
}
