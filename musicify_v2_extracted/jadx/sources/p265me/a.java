package p265me;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p283ne.C5537l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p304oe.a {
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f65467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65469d;

    public a(int i10, Uri uri, int i11, int i12) {
        this.f65466a = i10;
        this.f65467b = uri;
        this.f65468c = i11;
        this.f65469d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            if (C5537l.a(this.f65467b, aVar.f65467b) && this.f65468c == aVar.f65468c && this.f65469d == aVar.f65469d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f65467b, Integer.valueOf(this.f65468c), Integer.valueOf(this.f65469d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "Image " + this.f65468c + "x" + this.f65469d + " " + this.f65467b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f65466a);
        C4609h0.r(parcel, 2, this.f65467b, i10);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f65468c);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f65469d);
        C4609h0.y(parcel, iX);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(JSONObject jSONObject) throws IllegalArgumentException {
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        int iOptInt = jSONObject.optInt("width", 0);
        int iOptInt2 = jSONObject.optInt("height", 0);
        this(1, uri, iOptInt, iOptInt2);
        if (uri == null) {
            throw new IllegalArgumentException("url cannot be null");
        }
        if (iOptInt < 0 || iOptInt2 < 0) {
            throw new IllegalArgumentException("width and height must not be negative");
        }
    }
}
