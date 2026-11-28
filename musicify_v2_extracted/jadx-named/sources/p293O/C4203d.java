package p293O;

import ai.C8537n;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3072d;
import p438V0.InterfaceC6967M;
import p550ab.AbstractC8472f;
import p660gk.C18812g;
import p710j8.C19328B;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: O.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4203d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14143a;

    public /* synthetic */ C4203d(int i10) {
        this.f14143a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f14143a) {
            case 0:
                ((Integer) obj).getClass();
                return Float.valueOf(Float.NaN);
            case 1:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60473d = true;
                Json.f60474e = true;
                return Unit.f64582a;
            case 2:
                return SettingsViewModel.getPreferenceItems$lambda$10(((Integer) obj).intValue());
            case 3:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30463c(semantics);
                return Unit.f64582a;
            case 4:
                AbstractC8472f section = (AbstractC8472f) obj;
                C19981l.m26525g(section, "section");
                if (section instanceof AbstractC8472f.c) {
                    return "header";
                }
                if (section instanceof AbstractC8472f.d) {
                    return "pending_requests";
                }
                if (section instanceof AbstractC8472f.a) {
                    return "content_" + ((AbstractC8472f.a) section).f29363c;
                }
                if (section instanceof AbstractC8472f.e) {
                    return "people_" + ((AbstractC8472f.e) section).f29370c;
                }
                if (section instanceof AbstractC8472f.b) {
                    return "find_more_friends";
                }
                if (section instanceof AbstractC8472f.f) {
                    return "private_notice";
                }
                throw new C8537n();
            case 5:
                return String.valueOf(((Integer) obj).intValue());
            case 6:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9350e(21);
                return Unit.f64582a;
            case 7:
                C19328B coordinate = (C19328B) obj;
                C19981l.m26525g(coordinate, "coordinate");
                return coordinate.f61811a + "," + coordinate.f61812b;
            case 8:
                C24249H.m30466f((InterfaceC24253L) obj);
                return Unit.f64582a;
            case 9:
                Throwable it = (Throwable) obj;
                C19981l.m26525g(it, "it");
                Throwable cause = it.getCause();
                return cause != null ? cause.getClass().getSimpleName() : PlaybackSource.UNKNOWN;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3072d(((Integer) obj).intValue());
        }
    }
}
