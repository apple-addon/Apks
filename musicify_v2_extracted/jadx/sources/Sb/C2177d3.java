package Sb;

import java.util.TreeMap;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2177d3 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20120a;

    public /* synthetic */ C2177d3(int i10) {
        this.f20120a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20120a) {
            case 0:
                X0.e Track = (X0.e) obj;
                kotlin.jvm.internal.l.g(Track, "$this$Track");
                return Unit.f62964a;
            case 1:
                ((X2.n) obj).f25527e = ((p135g3.m) obj2).f58571a;
                return Unit.f62964a;
            case 2:
                int[] keysTextSize = (int[]) obj;
                int[] valuesFontUnit = (int[]) obj2;
                kotlin.jvm.internal.l.g(keysTextSize, "keysTextSize");
                kotlin.jvm.internal.l.g(valuesFontUnit, "valuesFontUnit");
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
                return ((G1.b) obj2).f4536a.toLanguageTag();
        }
    }
}
