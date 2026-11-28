package p195J3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.work.AbstractC9554c;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.apple.android.music.C10577L;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p047C3.C0549w;
import p179I8.C2316a;
import p307Od.C4482m;
import p399T1.C6265c;
import p493Xg.C7843f;
import p786o1.InterfaceC21000g;
import p835qg.EnumC22827p;
import p984z0.C25528H1;
import p984z0.C25613q;
import pg.C21654p;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: J3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2533x implements C0549w.a, C6265c.c, C4482m.a, C7843f.a, InterfaceC10425h0, InterfaceC21642d {
    /* JADX INFO: renamed from: b */
    public static Object m4042b(int i10, List list) {
        return list.get(list.size() - i10);
    }

    /* JADX INFO: renamed from: d */
    public static String m4043d(StringBuilder sb2, int i10, char c10) {
        sb2.append(i10);
        sb2.append(c10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m4044f(int i10, C25613q c25613q, InterfaceC21000g.a.b bVar, C25613q c25613q2, InterfaceC21000g.a.C26255a c26255a) {
        C25528H1.m31690a(c25613q, Integer.valueOf(i10), bVar);
        C25528H1.m31691b(c25613q2, c26255a);
    }

    @Override // com.airbnb.epoxy.InterfaceC10425h0
    /* JADX INFO: renamed from: a */
    public void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$26((C10577L) abstractC10432l, aVar, f10, f11, i10, i11);
    }

    @Override // p307Od.C4482m.a
    public Object apply(Object obj) {
        return (List) C4482m.m6818n(((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new C2316a());
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        C21654p<ScheduledExecutorService> c21654p = ExecutorsRegistrar.f57020a;
        return EnumC22827p.INSTANCE;
    }

    @Override // p493Xg.C7843f.a
    /* JADX INFO: renamed from: e */
    public String mo3206e(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? FirebaseCommonRegistrar.m23022a(installerPackageName) : "";
    }

    @Override // p399T1.C6265c.c
    /* JADX INFO: renamed from: g */
    public Object mo833g(C6265c.a aVar) {
        return AbstractC9554c.lambda$getForegroundInfoAsync$0(aVar);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
