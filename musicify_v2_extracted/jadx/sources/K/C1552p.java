package K;

import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import p268mh.InterfaceC5518o;

/* JADX INFO: renamed from: K.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1552p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9754a;

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f9754a) {
            case 0:
                return Unit.f62964a;
            case 1:
                Map.Entry it = (Map.Entry) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return "    " + it.getKey() + "=" + it.getValue();
            case 2:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 3:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.e(15);
                return Unit.f62964a;
            case 4:
                InterfaceC5518o hazeEffect = (InterfaceC5518o) obj;
                kotlin.jvm.internal.l.g(hazeEffect, "$this$hazeEffect");
                hazeEffect.P1();
                return Unit.f62964a;
            default:
                ((Integer) obj).intValue();
                return Unit.f62964a;
        }
    }
}
