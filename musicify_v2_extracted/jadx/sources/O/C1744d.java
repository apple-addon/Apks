package O;

import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;

/* JADX INFO: renamed from: O.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1744d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13967a;

    public /* synthetic */ C1744d(int i10) {
        this.f13967a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f13967a) {
            case 0:
                ((Integer) obj).getClass();
                return Float.valueOf(Float.NaN);
            case 1:
                gk.g Json = (gk.g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58913d = true;
                Json.f58914e = true;
                return Unit.f62964a;
            case 2:
                return SettingsViewModel.getPreferenceItems$lambda$10(((Integer) obj).intValue());
            case 3:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.c(semantics);
                return Unit.f62964a;
            case 4:
                p013ab.f section = (p013ab.f) obj;
                kotlin.jvm.internal.l.g(section, "section");
                if (section instanceof ab.f.c) {
                    return "header";
                }
                if (section instanceof ab.f.d) {
                    return "pending_requests";
                }
                if (section instanceof ab.f.a) {
                    return "content_" + ((ab.f.a) section).f28952c;
                }
                if (section instanceof ab.f.e) {
                    return "people_" + ((ab.f.e) section).f28959c;
                }
                if (section instanceof ab.f.b) {
                    return "find_more_friends";
                }
                if (section instanceof p013ab.f.C0334f) {
                    return "private_notice";
                }
                throw new p020ai.n();
            case 5:
                return String.valueOf(((Integer) obj).intValue());
            case 6:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.e(21);
                return Unit.f62964a;
            case 7:
                p200j8.B coordinate = (p200j8.B) obj;
                kotlin.jvm.internal.l.g(coordinate, "coordinate");
                return coordinate.f60240a + "," + coordinate.f60241b;
            case 8:
                p447w1.H.f((p447w1.L) obj);
                return Unit.f62964a;
            case 9:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                Throwable cause = it.getCause();
                return cause != null ? cause.getClass().getSimpleName() : PlaybackSource.UNKNOWN;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.d(((Integer) obj).intValue());
        }
    }
}
