package p212K;

import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.InterfaceC20696o;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3037p implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9866a;

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f9866a) {
            case 0:
                return Unit.f64582a;
            case 1:
                Map.Entry it = (Map.Entry) obj;
                C19981l.m26525g(it, "it");
                return "    " + it.getKey() + "=" + it.getValue();
            case 2:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 3:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9350e(15);
                return Unit.f64582a;
            case 4:
                InterfaceC20696o hazeEffect = (InterfaceC20696o) obj;
                C19981l.m26525g(hazeEffect, "$this$hazeEffect");
                hazeEffect.mo27243P1();
                return Unit.f64582a;
            default:
                ((Integer) obj).intValue();
                return Unit.f64582a;
        }
    }
}
