package Aa;

import E1.L;
import I.C1257p;
import O4.G;
import V.InterfaceC2532x;
import V0.M;
import V0.a0;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.mediaservices.amskit.mediaapi.MediaTokenService;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import kotlin.Unit;
import p447w1.H;
import p506z0.C0;
import p506z0.InterfaceC7000t0;
import p506z0.t1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f389a;

    public /* synthetic */ g(int i10) {
        this.f389a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object objInvoke;
        switch (this.f389a) {
            case 0:
                return PathRoomFragment.headers$lambda$2((InterfaceC2532x) obj);
            case 1:
                U0.f fVar = (U0.f) obj;
                return new C1257p(Float.intBitsToFloat((int) (fVar.f21757a >> 32)), Float.intBitsToFloat((int) (4294967295L & fVar.f21757a)));
            case 2:
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj;
                if (!(interfaceC7000t0 instanceof M0.o)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                M0.o oVar = (M0.o) interfaceC7000t0;
                if (oVar.getValue() != 0) {
                    T value = oVar.getValue();
                    kotlin.jvm.internal.l.d(value);
                    objInvoke = ((p308oi.l) L.f3070d.f11357b).invoke(value);
                } else {
                    objInvoke = null;
                }
                t1 t1VarB = oVar.b();
                kotlin.jvm.internal.l.e(t1VarB, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>");
                return new C0(objInvoke, t1VarB);
            case 3:
                G it = (G) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.f14634c;
            case 4:
                M graphicsLayer = (M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.v0(true);
                graphicsLayer.B1(a0.f23213a);
                graphicsLayer.f1(1.25f);
                return Unit.f62964a;
            case 5:
                return MediaTokenService.Options.Companion.invoke$lambda$0((MediaTokenService.OptionsBuilder) obj);
            case 6:
                return ModalBottomSheetState.addModal$lambda$2(obj);
            case 7:
                H.n((p447w1.L) obj, 0);
                return Unit.f62964a;
            default:
                H.n((p447w1.L) obj, 0);
                return Unit.f62964a;
        }
    }
}
