package tg;

import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import org.json.JSONException;
import org.json.JSONObject;
import ug.InterfaceC23526a;
import ug.InterfaceC23527b;

/* JADX INFO: renamed from: tg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23342d implements InterfaceC23340b, InterfaceC23527b {

    /* JADX INFO: renamed from: a */
    public InterfaceC23526a f78028a;

    /* JADX INFO: renamed from: c */
    public static String m29649c(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS, jSONObject2);
        return jSONObject.toString();
    }

    @Override // ug.InterfaceC23527b
    /* JADX INFO: renamed from: a */
    public final void mo2678a(InterfaceC23526a interfaceC23526a) {
        this.f78028a = interfaceC23526a;
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // tg.InterfaceC23340b
    /* JADX INFO: renamed from: b */
    public final void mo29648b(String str, Bundle bundle) {
        InterfaceC23526a interfaceC23526a = this.f78028a;
        if (interfaceC23526a != null) {
            try {
                interfaceC23526a.mo29852a("$A$:" + m29649c(str, bundle));
            } catch (JSONException unused) {
            }
        }
    }
}
