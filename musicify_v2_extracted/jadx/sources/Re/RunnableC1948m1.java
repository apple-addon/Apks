package Re;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.apple.android.music.mediaapi.models.RadioStation;
import java.util.ArrayList;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1948m1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f17999b;

    public RunnableC1948m1(V0 v9, k4 k4Var) {
        this.f17998a = k4Var;
        this.f17999b = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        V0 v9 = this.f17999b;
        v9.f17654f.i0();
        c4 c4Var = v9.f17654f;
        if (c4Var.f17757a0 != null) {
            ArrayList arrayList = new ArrayList();
            c4Var.f17759b0 = arrayList;
            arrayList.addAll(c4Var.f17757a0);
        }
        C1956o c1956o = c4Var.f17760c;
        c4.t(c1956o);
        k4 k4Var = this.f17998a;
        String str = k4Var.f17942a;
        C5538m.h(str);
        C5538m.e(str);
        c1956o.g();
        c1956o.m();
        try {
            SQLiteDatabase sQLiteDatabaseP = c1956o.p();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete(RadioStation.Relationship.EVENTS, "app_id=?", strArr) + sQLiteDatabaseP.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("queue", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseP.delete("upload_queue", "app_id=?", strArr);
            if (iDelete > 0) {
                c1956o.j().f17987H.c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J = c1956o.j();
            c1947m0J.f17991f.c("Error resetting analytics data. appId, error", C1947m0.m(str), e10);
        }
        if (k4Var.f17956h) {
            c4Var.X(k4Var);
        }
    }
}
