package p377s6;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: s6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6261e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75284a;

    public C6261e(String str, int i10) {
        this.f75284a = str;
    }

    public C6261e(String str) throws JSONException {
        this.f75284a = new JSONObject(str).optString("countryCode");
    }
}
