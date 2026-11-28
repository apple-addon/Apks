package p868s6;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: s6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23061e {

    /* JADX INFO: renamed from: a */
    public final String f77012a;

    public C23061e(String str, int i10) {
        this.f77012a = str;
    }

    public C23061e(String str) throws JSONException {
        this.f77012a = new JSONObject(str).optString("countryCode");
    }
}
