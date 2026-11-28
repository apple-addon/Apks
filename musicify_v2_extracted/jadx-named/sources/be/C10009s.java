package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10009s extends AbstractC21206a {
    public static final Parcelable.Creator<C10009s> CREATOR = new C9993h0();

    /* JADX INFO: renamed from: a */
    public final String f36653a;

    /* JADX INFO: renamed from: b */
    public final String f36654b;

    public C10009s(String str, String str2) {
        this.f36653a = str;
        this.f36654b = str2;
    }

    /* JADX INFO: renamed from: a0 */
    public final JSONObject m14257a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f36653a;
            if (str != null) {
                jSONObject.put("adTagUrl", str);
            }
            String str2 = this.f36654b;
            if (str2 != null) {
                jSONObject.put("adsResponse", str2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10009s)) {
            return false;
        }
        C10009s c10009s = (C10009s) obj;
        return C18731a.m24853d(this.f36653a, c10009s.f36653a) && C18731a.m24853d(this.f36654b, c10009s.f36654b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36653a, this.f36654b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f36653a);
        C17167h0.m21491s(parcel, 3, this.f36654b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
