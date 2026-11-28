package p377s6;

import G8.m;
import android.text.TextUtils;
import com.apple.mediaservices.amskit.AMSException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: s6.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6273q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f75294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75296d;

    public C6273q(String str) throws JSONException {
        this.f75293a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f75294b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f75295c = strOptString;
        this.f75296d = jSONObject.has(AMSException.ErrorStatusCode) ? jSONObject.optInt(AMSException.ErrorStatusCode) : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        jSONObject.optString("serializedDocid");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6273q) {
            return TextUtils.equals(this.f75293a, ((C6273q) obj).f75293a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f75293a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UnfetchedProduct{productId='");
        sb2.append(this.f75294b);
        sb2.append("', productType='");
        sb2.append(this.f75295c);
        sb2.append("', statusCode=");
        return m.b(this.f75296d, "}", sb2);
    }
}
