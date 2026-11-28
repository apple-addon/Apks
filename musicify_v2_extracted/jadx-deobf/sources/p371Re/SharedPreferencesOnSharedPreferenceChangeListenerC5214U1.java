package p371Re;

import android.content.SharedPreferences;
import java.util.Objects;
import ne.C20856m;

/* JADX INFO: renamed from: Re.U1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class SharedPreferencesOnSharedPreferenceChangeListenerC5214U1 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5155I1 f17878a;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        C5155I1 c5155i1 = this.f17878a;
        if (c5155i1.f18376a.f17823g.m7745r(null, C5153I.f17601k1)) {
            if (!Objects.equals(str, "IABTCF_TCString") && !Objects.equals(str, "IABTCF_gdprApplies") && !Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
                return;
            }
        } else if (!Objects.equals(str, "IABTCF_TCString")) {
            return;
        }
        c5155i1.mo7589j().f18220H.m7868b("IABTCF_TCString change picked up in listener.");
        C5263d2 c5263d2 = c5155i1.f17646X;
        C20856m.m27427h(c5263d2);
        c5263d2.m7968b(500L);
    }
}
