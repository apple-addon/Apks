package me;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import java.util.Locale;
import ne.C20854l;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: me.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20653a extends AbstractC21206a {
    public static final Parcelable.Creator<C20653a> CREATOR = new C20654b();

    /* JADX INFO: renamed from: a */
    public final int f67122a;

    /* JADX INFO: renamed from: b */
    public final Uri f67123b;

    /* JADX INFO: renamed from: c */
    public final int f67124c;

    /* JADX INFO: renamed from: d */
    public final int f67125d;

    public C20653a(int i10, Uri uri, int i11, int i12) {
        this.f67122a = i10;
        this.f67123b = uri;
        this.f67124c = i11;
        this.f67125d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C20653a)) {
            C20653a c20653a = (C20653a) obj;
            if (C20854l.m27418a(this.f67123b, c20653a.f67123b) && this.f67124c == c20653a.f67124c && this.f67125d == c20653a.f67125d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f67123b, Integer.valueOf(this.f67124c), Integer.valueOf(this.f67125d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "Image " + this.f67124c + "x" + this.f67125d + " " + this.f67123b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f67122a);
        C17167h0.m21490r(parcel, 2, this.f67123b, i10);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f67124c);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f67125d);
        C17167h0.m21497y(parcel, iM21496x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20653a(JSONObject jSONObject) throws IllegalArgumentException {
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
