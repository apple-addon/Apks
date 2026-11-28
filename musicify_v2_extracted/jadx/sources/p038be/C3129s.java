package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: renamed from: be.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3129s extends a {
    public static final Parcelable.Creator<C3129s> CREATOR = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36093b;

    public C3129s(String str, String str2) {
        this.f36092a = str;
        this.f36093b = str2;
    }

    public final JSONObject a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f36092a;
            if (str != null) {
                jSONObject.put("adTagUrl", str);
            }
            String str2 = this.f36093b;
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
        if (!(obj instanceof C3129s)) {
            return false;
        }
        C3129s c3129s = (C3129s) obj;
        return C4992a.d(this.f36092a, c3129s.f36092a) && C4992a.d(this.f36093b, c3129s.f36093b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36092a, this.f36093b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f36092a);
        C4609h0.s(parcel, 3, this.f36093b);
        C4609h0.y(parcel, iX);
    }
}
