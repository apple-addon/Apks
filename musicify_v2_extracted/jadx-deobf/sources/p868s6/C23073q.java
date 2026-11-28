package p868s6;

import android.text.TextUtils;
import com.apple.mediaservices.amskit.AMSException;
import org.json.JSONException;
import org.json.JSONObject;
import p138G8.C1592m;

/* JADX INFO: renamed from: s6.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23073q {

    /* JADX INFO: renamed from: a */
    public final String f77021a;

    /* JADX INFO: renamed from: b */
    public final String f77022b;

    /* JADX INFO: renamed from: c */
    public final String f77023c;

    /* JADX INFO: renamed from: d */
    public final int f77024d;

    public C23073q(String str) throws JSONException {
        this.f77021a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f77022b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f77023c = strOptString;
        this.f77024d = jSONObject.has(AMSException.ErrorStatusCode) ? jSONObject.optInt(AMSException.ErrorStatusCode) : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        jSONObject.optString("serializedDocid");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23073q) {
            return TextUtils.equals(this.f77021a, ((C23073q) obj).f77021a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f77021a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UnfetchedProduct{productId='");
        sb2.append(this.f77022b);
        sb2.append("', productType='");
        sb2.append(this.f77023c);
        sb2.append("', statusCode=");
        return C1592m.m2677b(this.f77024d, "}", sb2);
    }
}
