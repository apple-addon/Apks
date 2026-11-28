package E1;

import Gj.C1149a;
import I.C1257p;
import V.C2512c;
import V.InterfaceC2532x;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.mediaservices.amskit.metrics.MetricsProvider;
import java.util.List;
import kotlin.Unit;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3069a;

    public /* synthetic */ K(int i10) {
        this.f3069a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f3069a) {
            case 0:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                L0.u uVar = p507z1.H.f86247a;
                Boolean bool = Boolean.FALSE;
                C7015c c7015c = (kotlin.jvm.internal.l.c(obj2, bool) || obj2 == null) ? null : (C7015c) ((p308oi.l) uVar.f11357b).invoke(obj2);
                kotlin.jvm.internal.l.d(c7015c);
                Object obj3 = list.get(1);
                int i10 = p507z1.W.f86328c;
                p507z1.W w = (kotlin.jvm.internal.l.c(obj3, bool) || obj3 == null) ? null : (p507z1.W) ((p308oi.l) p507z1.H.f86261p.f11357b).invoke(obj3);
                kotlin.jvm.internal.l.d(w);
                return new L(c7015c, w.f86329a, (p507z1.W) null);
            case 1:
                long j10 = ((O1.j) obj).f14400a;
                return new C1257p((int) (j10 >> 32), (int) (j10 & 4294967295L));
            case 2:
                View it = (View) obj;
                kotlin.jvm.internal.l.g(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 3:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 4:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                try {
                    return Integer.valueOf(cVarJ0.H0() ? (int) cVarJ0.n0(0) : 0);
                } finally {
                    cVarJ0.close();
                }
            case 5:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                return new ContentArtDancingBarView(context);
            case 6:
                ((Bundle) obj).putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, 1);
                return Unit.f62964a;
            case 7:
                return MetricsProvider.Event._init_$lambda$0((MetricsProvider.Event) obj);
            default:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                int i11 = ConcertHubRoomFragment.f42801e;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(item.a()));
        }
    }
}
