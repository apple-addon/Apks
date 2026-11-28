package p055c9;

import Ck.C1036v;
import N8.q;
import Nj.C1699g;
import Nj.G;
import Nj.I;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.icloud2.model.FamilyInfoViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.c;
import kotlin.Unit;
import p042bi.s;
import p150gi.i;
import p251m0.J;
import p308oi.a;
import p308oi.l;
import p446w0.F1;
import p446w0.N4;
import p506z0.Q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36633c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b(G g10, l lVar) {
        this.f36631a = 3;
        this.f36632b = g10;
        this.f36633c = (i) lVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [gi.i, oi.l] */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f36631a) {
            case 0:
                return FamilyInfoViewModel.getPreferenceItems$lambda$16$lambda$14((l) this.f36632b, (com.apple.android.music.icloud2.model.a.b) this.f36633c);
            case 1:
                ((l) this.f36632b).invoke((MediaEntity) this.f36633c);
                return Unit.f62964a;
            case 2:
                ((ConcertHubLocationPickerFragment.d) this.f36632b).invoke();
                c.h((q) this.f36633c, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 1008);
                return Unit.f62964a;
            case 3:
                C1699g.c((G) this.f36632b, null, I.UNDISPATCHED, new J((i) this.f36633c, null), 1);
                return Unit.f62964a;
            default:
                F1 f10 = (F1) this.f36633c;
                Object obj = f10.f78157a;
                N4 n10 = (N4) this.f36632b;
                if (!kotlin.jvm.internal.l.c(n10, obj)) {
                    s.K(f10.f78158b, new C1036v(n10, 8));
                    Q0 q2 = f10.f78159c;
                    if (q2 != null) {
                        q2.invalidate();
                    }
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f36631a = i10;
        this.f36632b = obj;
        this.f36633c = obj2;
    }
}
