package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9980b extends AbstractC21206a {
    public static final Parcelable.Creator<C9980b> CREATOR = new C9959G();

    /* JADX INFO: renamed from: a */
    public final long f36522a;

    /* JADX INFO: renamed from: b */
    public final String f36523b;

    /* JADX INFO: renamed from: c */
    public final long f36524c;

    /* JADX INFO: renamed from: d */
    public final boolean f36525d;

    /* JADX INFO: renamed from: e */
    public final String[] f36526e;

    /* JADX INFO: renamed from: f */
    public final boolean f36527f;

    /* JADX INFO: renamed from: g */
    public final boolean f36528g;

    public C9980b(long j10, String str, long j11, boolean z10, String[] strArr, boolean z11, boolean z12) {
        this.f36522a = j10;
        this.f36523b = str;
        this.f36524c = j11;
        this.f36525d = z10;
        this.f36526e = strArr;
        this.f36527f = z11;
        this.f36528g = z12;
    }

    /* JADX INFO: renamed from: a0 */
    public final JSONObject m14229a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f36523b);
            long j10 = this.f36522a;
            Pattern pattern = C18731a.f60326a;
            jSONObject.put("position", j10 / 1000.0d);
            jSONObject.put("isWatched", this.f36525d);
            jSONObject.put("isEmbedded", this.f36527f);
            jSONObject.put("duration", this.f36524c / 1000.0d);
            jSONObject.put(EditorialElement.DisplayStyle.EXPANDED, this.f36528g);
            String[] strArr = this.f36526e;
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
        if (!(obj instanceof C9980b)) {
            return false;
        }
        C9980b c9980b = (C9980b) obj;
        return C18731a.m24853d(this.f36523b, c9980b.f36523b) && this.f36522a == c9980b.f36522a && this.f36524c == c9980b.f36524c && this.f36525d == c9980b.f36525d && Arrays.equals(this.f36526e, c9980b.f36526e) && this.f36527f == c9980b.f36527f && this.f36528g == c9980b.f36528g;
    }

    public final int hashCode() {
        return this.f36523b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(this.f36522a);
        C17167h0.m21491s(parcel, 3, this.f36523b);
        C17167h0.m21495w(parcel, 4, 8);
        parcel.writeLong(this.f36524c);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f36525d ? 1 : 0);
        String[] strArr = this.f36526e;
        if (strArr != null) {
            int iM21496x2 = C17167h0.m21496x(parcel, 6);
            parcel.writeStringArray(strArr);
            C17167h0.m21497y(parcel, iM21496x2);
        }
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(this.f36527f ? 1 : 0);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f36528g ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
