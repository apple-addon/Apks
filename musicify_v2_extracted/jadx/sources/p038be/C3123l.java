package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: renamed from: be.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3123l extends a {
    public static final Parcelable.Creator<C3123l> CREATOR = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f36025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f36026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f36027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f36028e;

    public C3123l() {
        throw null;
    }

    public final JSONObject a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i10 = this.f36024a;
            if (i10 == 0) {
                jSONObject.put("containerType", "GENERIC_CONTAINER");
            } else if (i10 == 1) {
                jSONObject.put("containerType", "AUDIOBOOK_CONTAINER");
            }
            if (!TextUtils.isEmpty(this.f36025b)) {
                jSONObject.put("title", this.f36025b);
            }
            ArrayList arrayList = this.f36026c;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f36026c.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C3122k) it.next()).d0());
                }
                jSONObject.put("sections", jSONArray);
            }
            ArrayList arrayList2 = this.f36027d;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                jSONObject.put("containerImages", p165he.a.b(this.f36027d));
            }
            jSONObject.put("containerDuration", this.f36028e);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3123l)) {
            return false;
        }
        C3123l c3123l = (C3123l) obj;
        return this.f36024a == c3123l.f36024a && TextUtils.equals(this.f36025b, c3123l.f36025b) && C5537l.a(this.f36026c, c3123l.f36026c) && C5537l.a(this.f36027d, c3123l.f36027d) && this.f36028e == c3123l.f36028e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f36024a), this.f36025b, this.f36026c, this.f36027d, Double.valueOf(this.f36028e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        int i11 = this.f36024a;
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(i11);
        C4609h0.s(parcel, 3, this.f36025b);
        ArrayList arrayList = this.f36026c;
        C4609h0.v(parcel, 4, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        ArrayList arrayList2 = this.f36027d;
        C4609h0.v(parcel, 5, arrayList2 != null ? Collections.unmodifiableList(arrayList2) : null);
        double d10 = this.f36028e;
        C4609h0.w(parcel, 6, 8);
        parcel.writeDouble(d10);
        C4609h0.y(parcel, iX);
    }
}
