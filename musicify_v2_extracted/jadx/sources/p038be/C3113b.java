package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: renamed from: be.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3113b extends a {
    public static final Parcelable.Creator<C3113b> CREATOR = new G();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f35968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35970g;

    public C3113b(long j10, String str, long j11, boolean z10, String[] strArr, boolean z11, boolean z12) {
        this.f35964a = j10;
        this.f35965b = str;
        this.f35966c = j11;
        this.f35967d = z10;
        this.f35968e = strArr;
        this.f35969f = z11;
        this.f35970g = z12;
    }

    public final JSONObject a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f35965b);
            long j10 = this.f35964a;
            Pattern pattern = C4992a.f58768a;
            jSONObject.put("position", j10 / 1000.0d);
            jSONObject.put("isWatched", this.f35967d);
            jSONObject.put("isEmbedded", this.f35969f);
            jSONObject.put("duration", this.f35966c / 1000.0d);
            jSONObject.put(EditorialElement.DisplayStyle.EXPANDED, this.f35970g);
            String[] strArr = this.f35968e;
            if (strArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : strArr) {
                    jSONArray.put(str);
                }
                jSONObject.put("breakClipIds", jSONArray);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3113b)) {
            return false;
        }
        C3113b c3113b = (C3113b) obj;
        return C4992a.d(this.f35965b, c3113b.f35965b) && this.f35964a == c3113b.f35964a && this.f35966c == c3113b.f35966c && this.f35967d == c3113b.f35967d && Arrays.equals(this.f35968e, c3113b.f35968e) && this.f35969f == c3113b.f35969f && this.f35970g == c3113b.f35970g;
    }

    public final int hashCode() {
        return this.f35965b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(this.f35964a);
        C4609h0.s(parcel, 3, this.f35965b);
        C4609h0.w(parcel, 4, 8);
        parcel.writeLong(this.f35966c);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f35967d ? 1 : 0);
        String[] strArr = this.f35968e;
        if (strArr != null) {
            int iX2 = C4609h0.x(parcel, 6);
            parcel.writeStringArray(strArr);
            C4609h0.y(parcel, iX2);
        }
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(this.f35969f ? 1 : 0);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f35970g ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
