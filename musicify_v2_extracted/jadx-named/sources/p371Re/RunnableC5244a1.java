package p371Re;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.apple.android.music.model.notifications.InappNotificationsDB;

/* JADX INFO: renamed from: Re.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5244a1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ BinderC5218V0 f17924a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Bundle f17925b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ String f17926c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ C5307k4 f17927d;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BinderC5218V0 binderC5218V0 = this.f17924a;
        boolean zM7745r = binderC5218V0.f17883f.m7683Y().m7745r(null, C5153I.f17577c1);
        C5259c4 c5259c4 = binderC5218V0.f17883f;
        boolean zM7745r2 = c5259c4.m7683Y().m7745r(null, C5153I.f17583e1);
        Bundle bundle = this.f17925b;
        boolean zIsEmpty = bundle.isEmpty();
        String str = this.f17926c;
        if (zIsEmpty && zM7745r) {
            C5326o c5326o = c5259c4.f17990c;
            C5259c4.m7656t(c5326o);
            c5326o.mo7517g();
            c5326o.m7639m();
            try {
                c5326o.m7845p().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e10) {
                c5326o.mo7589j().f18224f.m7867a(e10, "Error clearing default event params");
                return;
            }
        }
        C5326o c5326o2 = c5259c4.f17990c;
        C5259c4.m7656t(c5326o2);
        c5326o2.mo7517g();
        c5326o2.m7639m();
        byte[] bArrM21248j = c5326o2.m7604h().m7783w(new C5128D(c5326o2.f18376a, "", str, "dep", 0L, 0L, bundle)).m21248j();
        C5315m0 c5315m0Mo7589j = c5326o2.mo7589j();
        c5315m0Mo7589j.f18220H.m7869c("Saving default event parameters, appId, data size", c5326o2.f18376a.f17832y.m7732c(str), Integer.valueOf(bArrM21248j.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS, bArrM21248j);
        try {
            if (c5326o2.m7845p().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c5326o2.mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert default event parameters (got -1). appId");
            }
        } catch (SQLiteException e11) {
            C5315m0 c5315m0Mo7589j2 = c5326o2.mo7589j();
            c5315m0Mo7589j2.f18224f.m7869c("Error storing default event parameters. appId", C5315m0.m7789m(str), e11);
        }
        C5326o c5326o3 = c5259c4.f17990c;
        C5259c4.m7656t(c5326o3);
        C5307k4 c5307k4 = this.f17927d;
        long j10 = c5307k4.f18189h0;
        C5198R0 c5198r0 = c5326o3.f18376a;
        if (!c5198r0.f17823g.m7745r(null, C5153I.f17583e1)) {
            c5198r0.f17800H.getClass();
            if (System.currentTimeMillis() > 15000 + j10) {
                return;
            }
        }
        try {
            if (c5326o3.m7849r(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j10)}) <= 0 && c5326o3.m7849r(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j10)}) > 0) {
                if (zM7745r2) {
                    C5326o c5326o4 = c5259c4.f17990c;
                    C5259c4.m7656t(c5326o4);
                    c5326o4.m7817M(str, Long.valueOf(c5307k4.f18189h0), null, bundle);
                } else {
                    C5326o c5326o5 = c5259c4.f17990c;
                    C5259c4.m7656t(c5326o5);
                    c5326o5.m7817M(str, null, null, bundle);
                }
            }
        } catch (SQLiteException e12) {
            c5326o3.mo7589j().f18224f.m7867a(e12, "Error checking backfill conditions");
        }
    }
}
