package p377s6;

import android.text.TextUtils;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.gms.internal.play_billing.H;
import com.google.android.gms.internal.play_billing.P;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: s6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6267k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f75288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f75289c;

    public C6267k(String str, String str2) throws JSONException {
        this.f75287a = str;
        this.f75288b = str2;
        this.f75289c = new JSONObject(str);
        int i10 = H.f53957c;
        Object[] objArr = P.f54001j;
    }

    public final String a() {
        JSONObject jSONObject = this.f75289c;
        return jSONObject.optString(MVPDLinkQueryParameters.TOKEN, jSONObject.optString("purchaseToken"));
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f75289c;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i10));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6267k)) {
            return false;
        }
        C6267k c6267k = (C6267k) obj;
        return TextUtils.equals(this.f75287a, c6267k.f75287a) && TextUtils.equals(this.f75288b, c6267k.f75288b);
    }

    public final int hashCode() {
        return this.f75287a.hashCode();
    }

    public final String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f75287a));
    }
}
