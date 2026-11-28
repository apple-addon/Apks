package p010Aa;

import com.apple.android.music.room2.PathRoomFragment;
import com.apple.mediaservices.amskit.mediaapi.MediaTokenService;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p170I.C2137p;
import p253M0.InterfaceC3582o;
import p298O4.C4350G;
import p419U0.C6546f;
import p437V.InterfaceC6952x;
import p438V0.C6981a0;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.C25512C0;
import p984z0.InterfaceC25623t0;
import p984z0.InterfaceC25624t1;

/* JADX INFO: renamed from: Aa.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0101g implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f353a;

    public /* synthetic */ C0101g(int i10) {
        this.f353a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object objInvoke;
        switch (this.f353a) {
            case 0:
                return PathRoomFragment.headers$lambda$2((InterfaceC6952x) obj);
            case 1:
                C6546f c6546f = (C6546f) obj;
                return new C2137p(Float.intBitsToFloat((int) (c6546f.f22033a >> 32)), Float.intBitsToFloat((int) (4294967295L & c6546f.f22033a)));
            case 2:
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj;
                if (!(interfaceC25623t0 instanceof InterfaceC3582o)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                InterfaceC3582o interfaceC3582o = (InterfaceC3582o) interfaceC25623t0;
                if (interfaceC3582o.getValue() != 0) {
                    T value = interfaceC3582o.getValue();
                    C19981l.m26522d(value);
                    objInvoke = ((InterfaceC21233l) C0952L.f3073d.f11483b).invoke(value);
                } else {
                    objInvoke = null;
                }
                InterfaceC25624t1 interfaceC25624t1Mo5551b = interfaceC3582o.mo5551b();
                C19981l.m26523e(interfaceC25624t1Mo5551b, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>");
                return new C25512C0(objInvoke, interfaceC25624t1Mo5551b);
            case 3:
                C4350G it = (C4350G) obj;
                C19981l.m26525g(it, "it");
                return it.f14821c;
            case 4:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9356v0(true);
                graphicsLayer.mo9339B1(C6981a0.f23513a);
                graphicsLayer.mo9351f1(1.25f);
                return Unit.f64582a;
            case 5:
                return MediaTokenService.Options.Companion.invoke$lambda$0((MediaTokenService.OptionsBuilder) obj);
            case 6:
                return ModalBottomSheetState.addModal$lambda$2(obj);
            case 7:
                C24249H.m30474n((InterfaceC24253L) obj, 0);
                return Unit.f64582a;
            default:
                C24249H.m30474n((InterfaceC24253L) obj, 0);
                return Unit.f64582a;
        }
    }
}
