package p371Re;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.apple.android.music.mediaapi.models.RadioStation;
import java.util.ArrayList;
import ne.C20856m;

/* JADX INFO: renamed from: Re.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5316m1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18232a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC5218V0 f18233b;

    public RunnableC5316m1(BinderC5218V0 binderC5218V0, C5307k4 c5307k4) {
        this.f18232a = c5307k4;
        this.f18233b = binderC5218V0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC5218V0 binderC5218V0 = this.f18233b;
        binderC5218V0.f17883f.m7696i0();
        C5259c4 c5259c4 = binderC5218V0.f17883f;
        if (c5259c4.f17987a0 != null) {
            ArrayList arrayList = new ArrayList();
            c5259c4.f17989b0 = arrayList;
            arrayList.addAll(c5259c4.f17987a0);
        }
        C5326o c5326o = c5259c4.f17990c;
        C5259c4.m7656t(c5326o);
        C5307k4 c5307k4 = this.f18232a;
        String str = c5307k4.f18174a;
        C20856m.m27427h(str);
        C20856m.m27424e(str);
        c5326o.mo7517g();
        c5326o.m7639m();
        try {
            SQLiteDatabase sQLiteDatabaseM7845p = c5326o.m7845p();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseM7845p.delete("apps", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete(RadioStation.Relationship.EVENTS, "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("queue", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseM7845p.delete("upload_queue", "app_id=?", strArr);
            if (iDelete > 0) {
                c5326o.mo7589j().f18220H.m7869c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j = c5326o.mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Error resetting analytics data. appId, error", C5315m0.m7789m(str), e10);
        }
        if (c5307k4.f18188h) {
            c5259c4.m7682X(c5307k4);
        }
    }
}
