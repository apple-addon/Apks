package K;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.GenerateTasksKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: K.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1570y0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9846a;

    public /* synthetic */ C1570y0(int i10) {
        this.f9846a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f9846a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$7(((Boolean) obj).booleanValue());
            case 2:
                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                p447w1.K<Unit> k10 = p447w1.D.f80070e;
                Unit unit = Unit.f62964a;
                ((p447w1.L) obj).d(k10, unit);
                return unit;
            case 3:
                p447w1.L semantics = (p447w1.L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 8);
                return Unit.f62964a;
            case 4:
                return Unit.f62964a;
            case 5:
                return GenerateTasksKt.fixSubsequentIndent$lambda$1(((Integer) obj).intValue());
            case 6:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$7$lambda$6$lambda$5((gk.z) obj);
            case 7:
                p258m7.d it = (p258m7.d) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Integer.valueOf(it.f65125b);
            case 8:
                D7.p it2 = (D7.p) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return it2.getContentType();
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.f.b(((Integer) obj).intValue());
        }
    }
}
