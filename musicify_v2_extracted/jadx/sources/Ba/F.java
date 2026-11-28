package Ba;

import Ck.C1034t;
import Ck.InterfaceC1027l;
import Ck.u0;
import Ck.y0;
import Nj.C1699g;
import W.v0;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.icloud2.model.FamilyInfoViewModel;
import com.apple.android.music.player2.FullScreenVideoActivity;
import java.util.HashMap;
import kotlin.Unit;
import p446w0.C6461n4;
import p506z0.C0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1023c;

    public /* synthetic */ F(Object obj, int i10, Object obj2) {
        this.f1021a = i10;
        this.f1022b = obj;
        this.f1023c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f1023c;
        Object obj2 = this.f1022b;
        switch (this.f1021a) {
            case 0:
                ((C.d) obj2).f1006e.invoke();
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                return Unit.f62964a;
            case 1:
                Ck.K<?> k10 = ((C1034t) obj2).f2402a;
                InterfaceC1027l<?> interfaceC1027lD = k10.d();
                O1.j jVar = interfaceC1027lD != null ? new O1.j(interfaceC1027lD.d()) : null;
                InterfaceC1027l<?> interfaceC1027lD2 = k10.d();
                Integer numValueOf = interfaceC1027lD2 != null ? Integer.valueOf(interfaceC1027lD2.getIndex()) : null;
                C0 c10 = k10.f2228k;
                if (numValueOf != null) {
                    k10.f2235s.setValue(c10.getValue());
                    k10.e();
                    C1699g.c(k10.f2219b, null, null, new Ck.U(k10, null), 3);
                }
                k10.f2229m.setValue(new U0.c(0L));
                c10.setValue(null);
                k10.f2230n.setValue(new O1.j(jVar != null ? jVar.f14400a : 0L));
                u0 u0Var = k10.f2223f;
                u0Var.getClass();
                C1699g.c(u0Var.f2413b, null, null, new y0(u0Var, null), 3);
                k10.f2231o.setValue(null);
                k10.f2232p.setValue(null);
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 2:
                return new v0((L0.n) obj2, p042bi.y.f36259a, (L0.l) obj);
            case 3:
                return FamilyInfoViewModel.getPreferenceItems$lambda$16$lambda$15((p308oi.l) obj2, (com.apple.android.music.icloud2.model.a.c) obj);
            case 4:
                C6461n4 c6461n4 = (C6461n4) obj;
                return C1699g.c((Nj.G) obj2, null, null, new com.apple.android.music.browse.m.a(c6461n4, null), 3).G(new com.apple.android.music.browse.l(c6461n4, 0));
            case 5:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                J9.a playlistEditSession = playlistEditFragment.A1().getPlaylistEditSession();
                if (playlistEditSession == null || !playlistEditSession.B()) {
                    playlistEditFragment.onBackPressed();
                } else {
                    ((InterfaceC7000t0) obj).setValue(Boolean.TRUE);
                }
                return Unit.f62964a;
            default:
                ((FullScreenVideoActivity) obj2).a((FullScreenVideoActivity.c.a) obj);
                return Unit.f62964a;
        }
    }
}
