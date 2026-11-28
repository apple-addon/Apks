package Re;

import android.content.SharedPreferences;
import java.util.Objects;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class U1 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ I1 f17649a;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        I1 i10 = this.f17649a;
        if (i10.f18141a.f17595g.r(null, I.f17380k1)) {
            if (!Objects.equals(str, "IABTCF_TCString") && !Objects.equals(str, "IABTCF_gdprApplies") && !Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
                return;
            }
        } else if (!Objects.equals(str, "IABTCF_TCString")) {
            return;
        }
        i10.j().f17987H.b("IABTCF_TCString change picked up in listener.");
        C1904d2 c1904d2 = i10.f17423X;
        C5538m.h(c1904d2);
        c1904d2.b(500L);
    }
}
