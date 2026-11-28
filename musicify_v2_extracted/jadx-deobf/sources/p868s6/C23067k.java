package p868s6;

import android.text.TextUtils;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.gms.internal.play_billing.AbstractC17327H;
import com.google.android.gms.internal.play_billing.C17359P;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: s6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23067k {

    /* JADX INFO: renamed from: a */
    public final String f77015a;

    /* JADX INFO: renamed from: b */
    public final String f77016b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f77017c;

    public C23067k(String str, String str2) throws JSONException {
        this.f77015a = str;
        this.f77016b = str2;
        this.f77017c = new JSONObject(str);
        int i10 = AbstractC17327H.f55402c;
        Object[] objArr = C17359P.f55446j;
    }

    /* JADX INFO: renamed from: a */
    public final String m29391a() {
        JSONObject jSONObject = this.f77017c;
        return jSONObject.optString(MVPDLinkQueryParameters.TOKEN, jSONObject.optString("purchaseToken"));
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m29392b() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f77017c;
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
        if (!(obj instanceof C23067k)) {
            return false;
        }
        C23067k c23067k = (C23067k) obj;
        return TextUtils.equals(this.f77015a, c23067k.f77015a) && TextUtils.equals(this.f77016b, c23067k.f77016b);
    }

    public final int hashCode() {
        return this.f77015a.hashCode();
    }

    public final String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f77015a));
    }
}
