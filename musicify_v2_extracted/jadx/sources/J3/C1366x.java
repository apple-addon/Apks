package J3;

import C3.C1004w;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.airbnb.epoxy.AbstractC3235l;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;

/* JADX INFO: renamed from: J3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1366x implements C1004w.a, T1.c.InterfaceC0208c, Od.m.a, Xg.f.a, com.airbnb.epoxy.h0, p326pg.d {
    public static Object b(int i10, List list) {
        return list.get(list.size() - i10);
    }

    public static String d(StringBuilder sb2, int i10, char c10) {
        sb2.append(i10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static void f(int i10, C6994q c6994q, InterfaceC5563g.a.b bVar, C6994q c6994q2, InterfaceC5563g.a.C0784a c0784a) {
        H1.a(c6994q, Integer.valueOf(i10), bVar);
        H1.b(c6994q2, c0784a);
    }

    @Override // com.airbnb.epoxy.h0
    public void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$26((com.apple.android.music.L) abstractC3235l, aVar, f10, f11, i10, i11);
    }

    @Override // Od.m.a
    public Object apply(Object obj) {
        return (List) Od.m.n(((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new I8.a());
    }

    @Override // p326pg.d
    public Object c(p326pg.v vVar) {
        p326pg.p<ScheduledExecutorService> pVar = ExecutorsRegistrar.f55546a;
        return p345qg.p.INSTANCE;
    }

    @Override // Xg.f.a
    public String e(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? FirebaseCommonRegistrar.a(installerPackageName) : "";
    }

    @Override // T1.c.InterfaceC0208c
    public Object g(T1.c.a aVar) {
        return androidx.work.c.lambda$getForegroundInfoAsync$0(aVar);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
