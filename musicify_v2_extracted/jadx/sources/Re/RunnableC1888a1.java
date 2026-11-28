package Re;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.apple.android.music.model.notifications.InappNotificationsDB;

/* JADX INFO: renamed from: Re.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC1888a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ V0 f17695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Bundle f17696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ String f17697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ k4 f17698d;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        V0 v9 = this.f17695a;
        boolean zR = v9.f17654f.Y().r(null, I.f17356c1);
        c4 c4Var = v9.f17654f;
        boolean zR2 = c4Var.Y().r(null, I.f17362e1);
        Bundle bundle = this.f17696b;
        boolean zIsEmpty = bundle.isEmpty();
        String str = this.f17697c;
        if (zIsEmpty && zR) {
            C1956o c1956o = c4Var.f17760c;
            c4.t(c1956o);
            c1956o.g();
            c1956o.m();
            try {
                c1956o.p().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e10) {
                c1956o.j().f17991f.a(e10, "Error clearing default event params");
                return;
            }
        }
        C1956o c1956o2 = c4Var.f17760c;
        c4.t(c1956o2);
        c1956o2.g();
        c1956o2.m();
        byte[] bArrJ = c1956o2.h().w(new D(c1956o2.f18141a, "", str, "dep", 0L, 0L, bundle)).j();
        C1947m0 c1947m0J = c1956o2.j();
        c1947m0J.f17987H.c("Saving default event parameters, appId, data size", c1956o2.f18141a.f17603y.c(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS, bArrJ);
        try {
            if (c1956o2.p().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c1956o2.j().f17991f.a(C1947m0.m(str), "Failed to insert default event parameters (got -1). appId");
            }
        } catch (SQLiteException e11) {
            C1947m0 c1947m0J2 = c1956o2.j();
            c1947m0J2.f17991f.c("Error storing default event parameters. appId", C1947m0.m(str), e11);
        }
        C1956o c1956o3 = c4Var.f17760c;
        c4.t(c1956o3);
        k4 k4Var = this.f17698d;
        long j10 = k4Var.f17957h0;
        R0 r10 = c1956o3.f18141a;
        if (!r10.f17595g.r(null, I.f17362e1)) {
            r10.f17572H.getClass();
            if (System.currentTimeMillis() > 15000 + j10) {
                return;
            }
        }
        try {
            if (c1956o3.r(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j10)}) <= 0 && c1956o3.r(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j10)}) > 0) {
                if (zR2) {
                    C1956o c1956o4 = c4Var.f17760c;
                    c4.t(c1956o4);
                    c1956o4.M(str, Long.valueOf(k4Var.f17957h0), null, bundle);
                } else {
                    C1956o c1956o5 = c4Var.f17760c;
                    c4.t(c1956o5);
                    c1956o5.M(str, null, null, bundle);
                }
            }
        } catch (SQLiteException e12) {
            c1956o3.j().f17991f.a(e12, "Error checking backfill conditions");
        }
    }
}
