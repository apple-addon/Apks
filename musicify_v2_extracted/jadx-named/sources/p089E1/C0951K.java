package p089E1;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.mediaservices.amskit.metrics.MetricsProvider;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p170I.C2137p;
import p234L0.C3428u;
import p295O1.C4296j;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p985z1.C25650H;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0951K implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3072a;

    public /* synthetic */ C0951K(int i10) {
        this.f3072a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f3072a) {
            case 0:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C3428u c3428u = C25650H.f88162a;
                Boolean bool = Boolean.FALSE;
                C25672c c25672c = (C19981l.m26521c(obj2, bool) || obj2 == null) ? null : (C25672c) ((InterfaceC21233l) c3428u.f11483b).invoke(obj2);
                C19981l.m26522d(c25672c);
                Object obj3 = list.get(1);
                int i10 = C25664W.f88246c;
                C25664W c25664w = (C19981l.m26521c(obj3, bool) || obj3 == null) ? null : (C25664W) ((InterfaceC21233l) C25650H.f88177p.f11483b).invoke(obj3);
                C19981l.m26522d(c25664w);
                return new C0952L(c25672c, c25664w.f88247a, (C25664W) null);
            case 1:
                long j10 = ((C4296j) obj).f14583a;
                return new C2137p((int) (j10 >> 32), (int) (j10 & 4294967295L));
            case 2:
                View it = (View) obj;
                C19981l.m26525g(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 3:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 4:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                try {
                    return Integer.valueOf(interfaceC21052cMo24558J0.mo13839H0() ? (int) interfaceC21052cMo24558J0.mo13845n0(0) : 0);
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 5:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                return new ContentArtDancingBarView(context);
            case 6:
                ((Bundle) obj).putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, 1);
                return Unit.f64582a;
            case 7:
                return MetricsProvider.Event._init_$lambda$0((MetricsProvider.Event) obj);
            default:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                int i11 = ConcertHubRoomFragment.f44008e;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(item.mo9313a()));
        }
    }
}
