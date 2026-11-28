package p293O;

import android.view.TextureView;
import androidx.fragment.app.ActivityC9033t;
import androidx.work.C9553b;
import bi.C10056H;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1199a;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3622a;
import p295O1.C4294h;
import p295O1.C4298l;
import p295O1.InterfaceC4289c;
import p368Rb.C5071q;
import p419U0.C6543c;
import p424U5.C6634S;
import p424U5.C6639X;
import p424U5.C6665z;
import p508Yb.AbstractC7972f;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p815p9.C21541h;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4189X0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14089a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14090b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14091c;

    public /* synthetic */ C4189X0(Object obj, int i10, Object obj2) {
        this.f14089a = i10;
        this.f14090b = obj;
        this.f14091c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        int i10;
        long jM8811a;
        int i11 = 2;
        boolean z10 = false;
        int i12 = 1;
        Object obj2 = this.f14091c;
        Object obj3 = this.f14090b;
        switch (this.f14089a) {
            case 0:
                AbstractC4153F.b bVar = (AbstractC4153F.b) obj;
                float f10 = bVar.f13916b ? -1.0f : 1.0f;
                EnumC4150D0 enumC4150D0 = ((C4232m1) obj2).f14271d;
                EnumC4150D0 enumC4150D1 = EnumC4150D0.Horizontal;
                long j10 = bVar.f13915a;
                if (enumC4150D0 == enumC4150D1) {
                    i10 = 1;
                    jM8811a = C6543c.m8811a(j10, 0.0f, 1);
                } else {
                    i10 = 1;
                    jM8811a = C6543c.m8811a(j10, 0.0f, 2);
                }
                ((InterfaceC4145B0) obj3).mo6307b(i10, C6543c.m8817g(jM8811a, f10));
                return Unit.f64582a;
            case 1:
                TextureView it = (TextureView) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC21233l) obj3).invoke(null);
                ((C5071q) obj2).m7367f();
                return Unit.f64582a;
            case 2:
                String str = (String) obj3;
                C6634S c6634s = (C6634S) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    C1199a<String, List<String>> c1199a = new C1199a<>();
                    C1199a<String, List<C9553b>> c1199a2 = new C1199a<>();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(0);
                        if (!c1199a.containsKey(strMo13849y0)) {
                            c1199a.put(strMo13849y0, new ArrayList());
                        }
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(0);
                        if (!c1199a2.containsKey(strMo13849y1)) {
                            c1199a2.put(strMo13849y1, new ArrayList());
                        }
                    }
                    interfaceC21052cMo24558J0.reset();
                    c6634s.m8991D(_connection, c1199a);
                    c6634s.m8990C(_connection, c1199a2);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        String strMo13849y2 = interfaceC21052cMo24558J0.mo13849y0(0);
                        C3615C.b bVarM9001f = C6639X.m9001f((int) interfaceC21052cMo24558J0.mo13845n0(i12));
                        byte[] bArrMo13844i0 = interfaceC21052cMo24558J0.mo13844i0(i11);
                        C9553b c9553b = C9553b.f34583b;
                        C9553b c9553bM13930a = C9553b.b.m13930a(bArrMo13844i0);
                        int iMo13845n0 = (int) interfaceC21052cMo24558J0.mo13845n0(3);
                        int iMo13845n1 = (int) interfaceC21052cMo24558J0.mo13845n0(4);
                        long jMo13845n0 = interfaceC21052cMo24558J0.mo13845n0(14);
                        long jMo13845n1 = interfaceC21052cMo24558J0.mo13845n0(15);
                        long jMo13845n2 = interfaceC21052cMo24558J0.mo13845n0(16);
                        EnumC3622a enumC3622aM8998c = C6639X.m8998c((int) interfaceC21052cMo24558J0.mo13845n0(17));
                        long jMo13845n3 = interfaceC21052cMo24558J0.mo13845n0(18);
                        long jMo13845n4 = interfaceC21052cMo24558J0.mo13845n0(19);
                        int iMo13845n2 = (int) interfaceC21052cMo24558J0.mo13845n0(20);
                        long jMo13845n5 = interfaceC21052cMo24558J0.mo13845n0(21);
                        int iMo13845n3 = (int) interfaceC21052cMo24558J0.mo13845n0(22);
                        C3626e c3626e = new C3626e(C6639X.m9005j(interfaceC21052cMo24558J0.mo13844i0(6)), C6639X.m8999d((int) interfaceC21052cMo24558J0.mo13845n0(5)), ((int) interfaceC21052cMo24558J0.mo13845n0(7)) != 0, ((int) interfaceC21052cMo24558J0.mo13845n0(8)) != 0, ((int) interfaceC21052cMo24558J0.mo13845n0(9)) != 0, ((int) interfaceC21052cMo24558J0.mo13845n0(10)) != 0, interfaceC21052cMo24558J0.mo13845n0(11), interfaceC21052cMo24558J0.mo13845n0(12), C6639X.m8996a(interfaceC21052cMo24558J0.mo13844i0(13)));
                        Object objM14322q = C10056H.m14322q(interfaceC21052cMo24558J0.mo13849y0(0), c1199a);
                        C19981l.m26524f(objM14322q, "getValue(...)");
                        List list = (List) objM14322q;
                        Object objM14322q2 = C10056H.m14322q(interfaceC21052cMo24558J0.mo13849y0(0), c1199a2);
                        C19981l.m26524f(objM14322q2, "getValue(...)");
                        arrayList.add(new C6665z.c(strMo13849y2, bVarM9001f, c9553bM13930a, jMo13845n0, jMo13845n1, jMo13845n2, c3626e, iMo13845n0, enumC3622aM8998c, jMo13845n3, jMo13845n4, iMo13845n2, iMo13845n1, jMo13845n5, iMo13845n3, list, (List) objM14322q2));
                        i11 = 2;
                        i12 = 1;
                        break;
                    }
                    return arrayList;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 3:
                PlayerLyricsViewModel.C13896e c13896e = (PlayerLyricsViewModel.C13896e) obj;
                if (c13896e != null && c13896e.f48408h) {
                    if (c13896e.f48401a == ((C13583A) obj3).mo17164F(((C13583A.a) obj2).m13514c(), true)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 4:
                C4294h c4294h = (C4294h) obj;
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) obj3;
                ((InterfaceC25623t0) obj2).setValue(new C4298l((((long) interfaceC4289c.mo6324x0(C4294h.m6477c(c4294h.f14582a))) << 32) | (((long) interfaceC4289c.mo6324x0(C4294h.m6476b(c4294h.f14582a))) & 4294967295L)));
                return Unit.f64582a;
            case 5:
                InterfaceC21050a _connection2 = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection2, "_connection");
                ((C21541h) obj3).f69877b.insert(_connection2, (Iterable) obj2);
                return Unit.f64582a;
            default:
                String platformId = (String) obj;
                int i13 = MilestoneFullScreenFragment.f49743c;
                C19981l.m26525g(platformId, "platformId");
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj3;
                if (milestoneFullScreenFragment.isAdded()) {
                    AbstractC7972f.dismissModalBottomSheet$default(milestoneFullScreenFragment, null, 1, null);
                    ReplayShareViewModel replayShareViewModel = (ReplayShareViewModel) milestoneFullScreenFragment.f49745b.getValue();
                    ActivityC9033t activityC9033tRequireActivity = milestoneFullScreenFragment.requireActivity();
                    C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                    replayShareViewModel.shareAssetToPlatform((File) obj2, platformId, activityC9033tRequireActivity);
                }
                return Unit.f64582a;
        }
    }
}
