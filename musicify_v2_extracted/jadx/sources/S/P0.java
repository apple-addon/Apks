package S;

import F.C1093a;
import com.apple.android.music.settings2.model.RestrictionsSettingsViewModel;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18651c;

    public /* synthetic */ P0(Object obj, int i10, Object obj2) {
        this.f18649a = i10;
        this.f18650b = obj;
        this.f18651c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18649a) {
            case 0:
                m1.y0.a aVar = (m1.y0.a) obj;
                Q0 q2 = (Q0) this.f18650b;
                boolean z10 = q2.f18658U;
                p252m1.y0 y0Var = (p252m1.y0) this.f18651c;
                if (z10) {
                    m1.y0.a.k(aVar, y0Var, aVar.x0(q2.f18654L), aVar.x0(q2.f18655M));
                } else {
                    aVar.h(y0Var, aVar.x0(q2.f18654L), aVar.x0(q2.f18655M), 0.0f);
                }
                return Unit.f62964a;
            case 1:
                return RestrictionsSettingsViewModel.getPreferenceItems$lambda$4((p308oi.l) this.f18650b, (RestrictionsSettingsViewModel) this.f18651c, ((Boolean) obj).booleanValue());
            default:
                C1093a<String, List<String>> _tmpMap = (C1093a) obj;
                kotlin.jvm.internal.l.g(_tmpMap, "_tmpMap");
                ((U5.S) this.f18650b).D((p295o5.a) this.f18651c, _tmpMap);
                return Unit.f62964a;
        }
    }
}
