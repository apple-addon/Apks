package p405tg;

import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import org.json.JSONException;
import org.json.JSONObject;
import ug.a;
import ug.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements b, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f76282a;

    public static String c(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS, jSONObject2);
        return jSONObject.toString();
    }

    @Override // ug.b
    public final void a(a aVar) {
        this.f76282a = aVar;
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // p405tg.b
    public final void b(String str, Bundle bundle) {
        a aVar = this.f76282a;
        if (aVar != null) {
            try {
                aVar.a("$A$:" + c(str, bundle));
            } catch (JSONException unused) {
            }
        }
    }
}
