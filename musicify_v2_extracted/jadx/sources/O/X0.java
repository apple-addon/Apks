package O;

import F.C1093a;
import M5.C1645e;
import M5.EnumC1641a;
import android.view.TextureView;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13915c;

    public /* synthetic */ X0(Object obj, int i10, Object obj2) {
        this.f13913a = i10;
        this.f13914b = obj;
        this.f13915c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        int i10;
        long jA;
        int i11 = 2;
        boolean z10 = false;
        int i12 = 1;
        Object obj2 = this.f13915c;
        Object obj3 = this.f13914b;
        switch (this.f13913a) {
            case 0:
                F.b bVar = (F.b) obj;
                float f10 = bVar.f13741b ? -1.0f : 1.0f;
                D0 d10 = ((m1) obj2).f14093d;
                D0 d11 = D0.Horizontal;
                long j10 = bVar.f13740a;
                if (d10 == d11) {
                    i10 = 1;
                    jA = U0.c.a(j10, 0.0f, 1);
                } else {
                    i10 = 1;
                    jA = U0.c.a(j10, 0.0f, 2);
                }
                ((B0) obj3).b(i10, U0.c.g(jA, f10));
                return Unit.f62964a;
            case 1:
                TextureView it = (TextureView) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((p308oi.l) obj3).invoke(null);
                ((Rb.q) obj2).f();
                return Unit.f62964a;
            case 2:
                String str = (String) obj3;
                U5.S s10 = (U5.S) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    cVarJ0.J(1, str);
                    C1093a<String, List<String>> c1093a = new C1093a<>();
                    C1093a<String, List<androidx.work.b>> c1093a2 = new C1093a<>();
                    while (cVarJ0.H0()) {
                        String strY0 = cVarJ0.y0(0);
                        if (!c1093a.containsKey(strY0)) {
                            c1093a.put(strY0, new ArrayList());
                        }
                        String strY1 = cVarJ0.y0(0);
                        if (!c1093a2.containsKey(strY1)) {
                            c1093a2.put(strY1, new ArrayList());
                        }
                    }
                    cVarJ0.reset();
                    s10.D(_connection, c1093a);
                    s10.C(_connection, c1093a2);
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        String strY2 = cVarJ0.y0(0);
                        M5.C.b bVarF = U5.X.f((int) cVarJ0.n0(i12));
                        byte[] bArrI0 = cVarJ0.i0(i11);
                        androidx.work.b bVar2 = androidx.work.b.f34062b;
                        androidx.work.b bVarA = androidx.work.b.C0407b.a(bArrI0);
                        int iN0 = (int) cVarJ0.n0(3);
                        int iN1 = (int) cVarJ0.n0(4);
                        long jN0 = cVarJ0.n0(14);
                        long jN1 = cVarJ0.n0(15);
                        long jN2 = cVarJ0.n0(16);
                        EnumC1641a enumC1641aC = U5.X.c((int) cVarJ0.n0(17));
                        long jN3 = cVarJ0.n0(18);
                        long jN4 = cVarJ0.n0(19);
                        int iN2 = (int) cVarJ0.n0(20);
                        long jN5 = cVarJ0.n0(21);
                        int iN3 = (int) cVarJ0.n0(22);
                        C1645e c1645e = new C1645e(U5.X.j(cVarJ0.i0(6)), U5.X.d((int) cVarJ0.n0(5)), ((int) cVarJ0.n0(7)) != 0, ((int) cVarJ0.n0(8)) != 0, ((int) cVarJ0.n0(9)) != 0, ((int) cVarJ0.n0(10)) != 0, cVarJ0.n0(11), cVarJ0.n0(12), U5.X.a(cVarJ0.i0(13)));
                        Object objQ = p042bi.H.q(cVarJ0.y0(0), c1093a);
                        kotlin.jvm.internal.l.f(objQ, "getValue(...)");
                        List list = (List) objQ;
                        Object objQ2 = p042bi.H.q(cVarJ0.y0(0), c1093a2);
                        kotlin.jvm.internal.l.f(objQ2, "getValue(...)");
                        arrayList.add(new U5.z.c(strY2, bVarF, bVarA, jN0, jN1, jN2, c1645e, iN0, enumC1641aC, jN3, jN4, iN2, iN1, jN5, iN3, list, (List) objQ2));
                        i11 = 2;
                        i12 = 1;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            case 3:
                PlayerLyricsViewModel.e eVar = (PlayerLyricsViewModel.e) obj;
                if (eVar != null && eVar.f47130h) {
                    if (eVar.f47123a == ((com.apple.android.music.player.A) obj3).F(((com.apple.android.music.player.A.a) obj2).c(), true)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 4:
                O1.h hVar = (O1.h) obj;
                O1.c cVar = (O1.c) obj3;
                ((InterfaceC7000t0) obj2).setValue(new O1.l((((long) cVar.x0(O1.h.c(hVar.f14399a))) << 32) | (((long) cVar.x0(O1.h.b(hVar.f14399a))) & 4294967295L)));
                return Unit.f62964a;
            case 5:
                p295o5.a _connection2 = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection2, "_connection");
                ((p319p9.h) obj3).f68190b.insert(_connection2, (Iterable) obj2);
                return Unit.f62964a;
            default:
                String platformId = (String) obj;
                int i13 = MilestoneFullScreenFragment.f48385c;
                kotlin.jvm.internal.l.g(platformId, "platformId");
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj3;
                if (milestoneFullScreenFragment.isAdded()) {
                    Yb.f.dismissModalBottomSheet$default(milestoneFullScreenFragment, null, 1, null);
                    ReplayShareViewModel replayShareViewModel = (ReplayShareViewModel) milestoneFullScreenFragment.f48387b.getValue();
                    ActivityC2871t activityC2871tRequireActivity = milestoneFullScreenFragment.requireActivity();
                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                    replayShareViewModel.shareAssetToPlatform((File) obj2, platformId, activityC2871tRequireActivity);
                }
                return Unit.f62964a;
        }
    }
}
