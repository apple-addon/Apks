package U5;

import com.apple.android.music.concerts.ConcertHubRoomFragment;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22114b;

    public /* synthetic */ Q(String str, int i10) {
        this.f22113a = i10;
        this.f22114b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22114b;
        switch (this.f22113a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    cVarJ0.J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        String id2 = cVarJ0.y0(0);
                        M5.C.b state = X.f((int) cVarJ0.n0(1));
                        kotlin.jvm.internal.l.g(id2, "id");
                        kotlin.jvm.internal.l.g(state, "state");
                        z.b bVar = new z.b();
                        bVar.f22192a = id2;
                        bVar.f22193b = state;
                        arrayList.add(bVar);
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            default:
                V.M StackedGridScreen = (V.M) obj;
                int i10 = ConcertHubRoomFragment.f42801e;
                kotlin.jvm.internal.l.g(StackedGridScreen, "$this$StackedGridScreen");
                V.M.c(StackedGridScreen, null, new E1.K(8), new H0.h(462871593, new ConcertHubRoomFragment.c(str), true), 5);
                return Unit.f62964a;
        }
    }
}
